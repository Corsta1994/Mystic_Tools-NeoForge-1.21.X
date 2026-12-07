package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.ElectricSmelterMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.Set;

public class ElectricSmelterBlockEntity extends AbstractMachineBlockEntity {
    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    public static final int UPGRADE_SLOT_1 = 2;
    public static final int UPGRADE_SLOT_2 = 3;
    public static final int UPGRADE_SLOT_3 = 4;

    private int progress = 0;
    private int maxProgress = 100;
    private float storedXp = 0.0F;

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            long stored = energyStorage.getLongEnergyStored();
            long max = energyStorage.getLongMaxEnergyStored();
            return switch (index) {
                case 0 -> progress;
                case 1 -> maxProgress;
                case 2 -> (int) stored;
                case 3 -> (int) (stored >>> 32);
                case 4 -> (int) max;
                case 5 -> (int) (max >>> 32);
                case 6 -> Math.round(storedXp);
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 1 -> maxProgress = Math.max(1, value);
                case 6 -> storedXp = value;
            }
        }

        @Override
        public int getCount() { return 7; }
    };

    public ElectricSmelterBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.ELECTRIC_SMELTER_BE.get(),
                pos,
                state,
                5,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.ELECTRIC_SMELTER_CAPACITY.get(),
                MachinesConfig.ELECTRIC_SMELTER_MAX_TRANSFER.get(),
                0L
        );
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
    }

    public void collectXp(Player player) {
        int points = (int) Math.floor(storedXp);
        if (points > 0) {
            player.giveExperiencePoints(points);
            storedXp -= points;
            setChanged();
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ElectricSmelterBlockEntity smelter) {
        boolean dirty = false;

        if (level.getGameTime() % 8 == 0) {
            if (smelter.autoInput) smelter.pullItemsFromNeighbors();
            if (smelter.autoOutput) smelter.pushItemsToNeighbors();
        }

        ItemStack input = smelter.inventory.getStackInSlot(INPUT_SLOT);
        Optional<RecipeHolder<SmeltingRecipe>> match = input.isEmpty()
                ? Optional.empty()
                : level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), level);

        if (match.isPresent() && smelter.canRunWithRedstone()) {
            SmeltingRecipe recipe = match.get().value();
            ItemStack result = recipe.getResultItem(level.registryAccess());

            if (smelter.canAcceptOutput(result)) {
                int baseTime = MachinesConfig.ELECTRIC_SMELTER_BASE_TIME.get();
                int scaledTime = Math.max(1, (int) Math.round(baseTime / smelter.getSpeedMultiplier()));
                long fePerTick = Math.max(1L, Math.round(MachinesConfig.ELECTRIC_SMELTER_ENERGY_PER_TICK.get() * smelter.getEfficiencyMultiplier()));
                smelter.maxProgress = scaledTime;

                if (smelter.energyStorage.getLongEnergyStored() >= fePerTick) {
                    smelter.energyStorage.consumeEnergyInternal(fePerTick);
                    smelter.progress++;
                    dirty = true;

                    if (smelter.progress >= smelter.maxProgress) {
                        input.shrink(1);
                        if (input.isEmpty()) smelter.inventory.setStackInSlot(INPUT_SLOT, ItemStack.EMPTY);

                        ItemStack out = smelter.inventory.getStackInSlot(OUTPUT_SLOT);
                        if (out.isEmpty()) smelter.inventory.setStackInSlot(OUTPUT_SLOT, result.copy());
                        else out.grow(result.getCount());

                        smelter.storedXp += recipe.getExperience();
                        smelter.progress = 0;
                    }
                }
            } else if (smelter.progress != 0) {
                smelter.progress = 0;
                dirty = true;
            }
        } else if (smelter.progress != 0) {
            smelter.progress = 0;
            dirty = true;
        }

        boolean isLit = smelter.progress > 0;
        if (state.hasProperty(BlockStateProperties.LIT) && state.getValue(BlockStateProperties.LIT) != isLit) {
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, isLit), 3);
        }

        if (dirty) smelter.setChanged();
    }

    private boolean canAcceptOutput(ItemStack result) {
        if (result.isEmpty()) return false;
        ItemStack out = inventory.getStackInSlot(OUTPUT_SLOT);
        if (out.isEmpty()) return true;
        return ItemStack.isSameItemSameComponents(out, result)
                && out.getCount() + result.getCount() <= out.getMaxStackSize();
    }

    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot == INPUT_SLOT) return true;
        if (slot == UPGRADE_SLOT_1) {
            return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.SPEED;
        }
        if (slot == UPGRADE_SLOT_2) {
            return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.EFFICIENCY;
        }
        if (slot == UPGRADE_SLOT_3) {
            return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.CAPACITY;
        }
        return false;
    }

    @Override protected Set<Integer> getInputSlots() { return Set.of(INPUT_SLOT); }
    @Override protected Set<Integer> getOutputSlots() { return Set.of(OUTPUT_SLOT); }

    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < inventory.getSlots(); i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }

    @Override public Component getDisplayName() { return Component.translatable("block.mystictools.electric_smelter"); }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new ElectricSmelterMenu(containerId, playerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
        tag.putFloat("StoredXp", storedXp);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        progress = tag.getInt("Progress");
        maxProgress = Math.max(1, tag.getInt("MaxProgress"));
        storedXp = tag.getFloat("StoredXp");
    }
}
