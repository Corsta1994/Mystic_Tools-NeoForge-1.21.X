package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.recipe.CustomRecipes;
import net.corstagamingmods.mystictools.recipe.MysticCrusherRecipe;
import net.corstagamingmods.mystictools.recipe.MysticCrusherRecipeInput;
import net.corstagamingmods.mystictools.screen.custom.PoweredMysticCrusherMenu;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.Set;

public class PoweredMysticCrusherBlockEntity extends AbstractMachineBlockEntity {
    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    public static final int UPGRADE_SLOT_1 = 2;
    public static final int UPGRADE_SLOT_2 = 3;
    public static final int UPGRADE_SLOT_3 = 4;

    private double progress = 0.0;
    private int maxProgress = 100;

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            double speedMult = PoweredMysticCrusherBlockEntity.this.getSpeedMultiplier();
            double effMult = PoweredMysticCrusherBlockEntity.this.getEfficiencyMultiplier();
            return switch (index) {
                case 0 -> (int) Math.round(PoweredMysticCrusherBlockEntity.this.progress);
                case 1 -> PoweredMysticCrusherBlockEntity.this.maxProgress;
                case 2 -> PoweredMysticCrusherBlockEntity.this.energyStorage.getEnergyStored();
                case 3 -> PoweredMysticCrusherBlockEntity.this.energyStorage.getMaxEnergyStored();
                case 4 -> {
                    if (PoweredMysticCrusherBlockEntity.this.progress <= 0) yield 0;
                    double remainingRaw = Math.max(0.0, PoweredMysticCrusherBlockEntity.this.maxProgress - PoweredMysticCrusherBlockEntity.this.progress);
                    yield (int) Math.ceil(remainingRaw / speedMult);
                }
                case 5 -> PoweredMysticCrusherBlockEntity.this.progress > 0
                        ? Math.max(1, (int) Math.round(MachinesConfig.CRUSHER_BASE_FE_PER_TICK.get() * speedMult * effMult))
                        : 0;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> PoweredMysticCrusherBlockEntity.this.progress = value;
                case 1 -> PoweredMysticCrusherBlockEntity.this.maxProgress = value;
                case 2 -> PoweredMysticCrusherBlockEntity.this.energyStorage.setEnergy(value);
                case 3 -> PoweredMysticCrusherBlockEntity.this.energyStorage.setCapacityAndTransfer(value, energyStorage.getLongMaxTransfer());
                case 4, 5 -> { }
            }
        }

        @Override
        public int getCount() {
            return 6;
        }
    };

    public PoweredMysticCrusherBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.POWERED_MYSTIC_CRUSHER_BE.get(),
                pos,
                state,
                5,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.CRUSHER_BASE_CAPACITY.get(),
                MachinesConfig.CRUSHER_MAX_TRANSFER.get(),
                0L
        );
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PoweredMysticCrusherBlockEntity crusher) {
        boolean wasActive = crusher.progress > 0;
        boolean dirty = false;

        // 1. Auto-pull input items & auto-push crushed outputs on configured sides
        crusher.tickAutoTransfer();

        // 2. Process recipe if Redstone allows and recipe + output space are valid
        Optional<RecipeHolder<MysticCrusherRecipe>> recipeOpt = crusher.getCurrentRecipe();
        if (crusher.canRunWithRedstone() && recipeOpt.isPresent() && crusher.canOutput(recipeOpt.get().value())) {
            MysticCrusherRecipe activeRecipe = recipeOpt.get().value();
            double configScale = MachinesConfig.CRUSHER_BASE_PROCESS_TICKS.get() / 100.0;
            crusher.maxProgress = Math.max(1, (int) Math.round(activeRecipe.crushingTime() * configScale));

            double speedMult = crusher.getSpeedMultiplier();
            double effMult = crusher.getEfficiencyMultiplier();
            long feCostThisTick = Math.max(1L, Math.round(MachinesConfig.CRUSHER_BASE_FE_PER_TICK.get() * speedMult * effMult));

            if (crusher.energyStorage.consumeEnergyInternal(feCostThisTick)) {
                crusher.progress += speedMult;
                dirty = true;

                if (crusher.progress >= crusher.maxProgress) {
                    crusher.craftItem(activeRecipe);
                    crusher.progress = 0.0;
                }
            }
        } else {
            if (crusher.progress > 0.0) {
                crusher.progress = Math.max(0.0, crusher.progress - 1.0);
                dirty = true;
            }
        }

        // 3. Update LIT blockstate property
        boolean isActiveNow = crusher.progress > 0;
        if (wasActive != isActiveNow && state.hasProperty(BlockStateProperties.LIT)) {
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, isActiveNow), 3);
            dirty = true;
        }
        boolean isRunning = crusher.progress > 0;
        if (state.hasProperty(BlockStateProperties.LIT) && state.getValue(BlockStateProperties.LIT) != isRunning) {
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, isRunning), 3);
        }

        if (dirty) {
            crusher.setChanged();
        }
    }

    private Optional<RecipeHolder<MysticCrusherRecipe>> getCurrentRecipe() {
        if (level == null) return Optional.empty();
        ItemStack input = inventory.getStackInSlot(INPUT_SLOT);
        if (input.isEmpty()) return Optional.empty();
        return level.getRecipeManager().getRecipeFor(
                CustomRecipes.MYSTIC_CRUSHER_TYPE.get(),
                new MysticCrusherRecipeInput(input),
                level
        );
    }

    private boolean canOutput(MysticCrusherRecipe recipe) {
        ItemStack result = recipe.getResultItem(level.registryAccess());
        if (result.isEmpty()) return false;

        ItemStack currentOut = inventory.getStackInSlot(OUTPUT_SLOT);
        if (currentOut.isEmpty()) return true;
        if (!ItemStack.isSameItemSameComponents(currentOut, result)) return false;

        return currentOut.getCount() + result.getCount() <= currentOut.getMaxStackSize();
    }

    private void craftItem(MysticCrusherRecipe recipe) {
        ItemStack result = recipe.getResultItem(level.registryAccess()).copy();
        inventory.extractItem(INPUT_SLOT, 1, false);

        ItemStack currentOut = inventory.getStackInSlot(OUTPUT_SLOT);
        if (currentOut.isEmpty()) {
            inventory.setStackInSlot(OUTPUT_SLOT, result);
        } else {
            currentOut.grow(result.getCount());
            inventory.setStackInSlot(OUTPUT_SLOT, currentOut);
        }
    }

    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot == INPUT_SLOT) {
            return true;
        }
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

    @Override
    protected Set<Integer> getInputSlots() {
        return Set.of(INPUT_SLOT);
    }

    @Override
    protected Set<Integer> getOutputSlots() {
        return Set.of(OUTPUT_SLOT);
    }

    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < inventory.getSlots(); i++) {
            container.setItem(i, inventory.getStackInSlot(i));
        }
        Containers.dropContents(level, worldPosition, container);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.mystictools.powered_mystic_crusher");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new PoweredMysticCrusherMenu(containerId, playerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putDouble("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        progress = tag.getDouble("Progress");
        maxProgress = tag.getInt("MaxProgress");
    }
}
