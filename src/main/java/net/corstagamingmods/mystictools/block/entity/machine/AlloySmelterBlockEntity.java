package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.recipe.AlloySmeltingRecipe;
import net.corstagamingmods.mystictools.recipe.AlloySmeltingRecipeInput;
import net.corstagamingmods.mystictools.recipe.CustomRecipes;
import net.corstagamingmods.mystictools.screen.custom.AlloySmelterMenu;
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

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class AlloySmelterBlockEntity extends AbstractMachineBlockEntity {
    public static final int INPUT_SLOT_1 = 0;
    public static final int INPUT_SLOT_2 = 1;
    public static final int INPUT_SLOT_3 = 2;
    public static final int OUTPUT_SLOT = 3;
    public static final int UPGRADE_SLOT_1 = 4;
    public static final int UPGRADE_SLOT_2 = 5;
    public static final int UPGRADE_SLOT_3 = 6;

    private int progress = 0;
    private int maxProgress = 140;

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
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 1 -> maxProgress = Math.max(1, value);
            }
        }

        @Override
        public int getCount() { return 6; }
    };

    public AlloySmelterBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.ALLOY_SMELTER_BE.get(),
                pos,
                state,
                7,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.ALLOY_SMELTER_CAPACITY.get(),
                MachinesConfig.ALLOY_SMELTER_MAX_TRANSFER.get(),
                0L
        );
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, AlloySmelterBlockEntity smelter) {
        boolean dirty = false;

        if (level.getGameTime() % 8 == 0) {
            if (smelter.autoInput) smelter.pullItemsFromNeighbors();
            if (smelter.autoOutput) smelter.pushItemsToNeighbors();
        }

        if (!smelter.canRunWithRedstone()) {
            if (smelter.progress != 0) {
                smelter.progress = 0;
                dirty = true;
            }
            updateLitState(level, pos, state, false);
            if (dirty) smelter.setChanged();
            return;
        }

        List<ItemStack> inputs = List.of(
                smelter.inventory.getStackInSlot(INPUT_SLOT_1),
                smelter.inventory.getStackInSlot(INPUT_SLOT_2),
                smelter.inventory.getStackInSlot(INPUT_SLOT_3)
        );
        AlloySmeltingRecipeInput alloyInput = new AlloySmeltingRecipeInput(inputs);
        Optional<RecipeHolder<AlloySmeltingRecipe>> alloyMatch =
                level.getRecipeManager().getRecipeFor(CustomRecipes.ALLOY_SMELTING_TYPE.get(), alloyInput, level);

        if (alloyMatch.isPresent()) {
            AlloySmeltingRecipe recipe = alloyMatch.get().value();
            ItemStack result = recipe.getResultItem(level.registryAccess());

            if (smelter.canAcceptOutput(result)) {
                int baseTime = recipe.cookTime() > 0 ? recipe.cookTime() : MachinesConfig.ALLOY_SMELTER_BASE_TIME.get();
                int scaledTime = Math.max(1, (int) Math.round(baseTime / smelter.getSpeedMultiplier()));
                long baseFe = recipe.energyCost() > 0 ? Math.max(1L, recipe.energyCost() / baseTime) : MachinesConfig.ALLOY_SMELTER_ENERGY_PER_TICK.get();
                long fePerTick = Math.max(1L, Math.round(baseFe * smelter.getEfficiencyMultiplier()));
                smelter.maxProgress = scaledTime;

                if (smelter.energyStorage.getLongEnergyStored() >= fePerTick) {
                    smelter.energyStorage.consumeEnergyInternal(fePerTick);
                    smelter.progress++;
                    dirty = true;

                    if (smelter.progress >= smelter.maxProgress) {
                        smelter.consumeAlloyInputs(recipe);
                        smelter.insertOutput(result);
                        smelter.progress = 0;
                    }
                }
            } else if (smelter.progress != 0) {
                smelter.progress = 0;
                dirty = true;
            }
        } else {
            // Furnace fallback when only 1 input slot is occupied
            int activeSlot = -1;
            int nonEmptyCount = 0;
            for (int i = 0; i < 3; i++) {
                if (!smelter.inventory.getStackInSlot(i).isEmpty()) {
                    activeSlot = i;
                    nonEmptyCount++;
                }
            }

            Optional<RecipeHolder<SmeltingRecipe>> smeltMatch = (nonEmptyCount == 1 && activeSlot >= 0)
                    ? level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(smelter.inventory.getStackInSlot(activeSlot)), level)
                    : Optional.empty();

            if (smeltMatch.isPresent()) {
                ItemStack result = smeltMatch.get().value().getResultItem(level.registryAccess());
                if (smelter.canAcceptOutput(result)) {
                    int baseTime = MachinesConfig.ELECTRIC_SMELTER_BASE_TIME.get();
                    smelter.maxProgress = Math.max(1, (int) Math.round(baseTime / smelter.getSpeedMultiplier()));
                    long fePerTick = Math.max(1L, Math.round(MachinesConfig.ELECTRIC_SMELTER_ENERGY_PER_TICK.get() * smelter.getEfficiencyMultiplier()));

                    if (smelter.energyStorage.getLongEnergyStored() >= fePerTick) {
                        smelter.energyStorage.consumeEnergyInternal(fePerTick);
                        smelter.progress++;
                        dirty = true;

                        if (smelter.progress >= smelter.maxProgress) {
                            ItemStack in = smelter.inventory.getStackInSlot(activeSlot);
                            in.shrink(1);
                            if (in.isEmpty()) smelter.inventory.setStackInSlot(activeSlot, ItemStack.EMPTY);
                            smelter.insertOutput(result);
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
        }

        updateLitState(level, pos, state, smelter.progress > 0);
        if (dirty) smelter.setChanged();
    }

    private static void updateLitState(Level level, BlockPos pos, BlockState state, boolean isLit) {
        if (state.hasProperty(BlockStateProperties.LIT) && state.getValue(BlockStateProperties.LIT) != isLit) {
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, isLit), 3);
        }
    }

    private void consumeAlloyInputs(AlloySmeltingRecipe recipe) {
        for (AlloySmeltingRecipe.SizedIngredient req : recipe.alloyInputs()) {
            for (int slot = INPUT_SLOT_1; slot <= INPUT_SLOT_3; slot++) {
                ItemStack stack = inventory.getStackInSlot(slot);
                if (!stack.isEmpty() && req.ingredient().test(stack) && stack.getCount() >= req.count()) {
                    stack.shrink(req.count());
                    if (stack.isEmpty()) inventory.setStackInSlot(slot, ItemStack.EMPTY);
                    break;
                }
            }
        }
    }

    private boolean canAcceptOutput(ItemStack result) {
        if (result.isEmpty()) return false;
        ItemStack out = inventory.getStackInSlot(OUTPUT_SLOT);
        if (out.isEmpty()) return true;
        return ItemStack.isSameItemSameComponents(out, result)
                && out.getCount() + result.getCount() <= out.getMaxStackSize();
    }

    private void insertOutput(ItemStack result) {
        ItemStack out = inventory.getStackInSlot(OUTPUT_SLOT);
        if (out.isEmpty()) inventory.setStackInSlot(OUTPUT_SLOT, result.copy());
        else out.grow(result.getCount());
    }

    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot >= INPUT_SLOT_1 && slot <= INPUT_SLOT_3) return true;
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
    @Override protected Set getInputSlots() { return Set.of(INPUT_SLOT_1, INPUT_SLOT_2, INPUT_SLOT_3); }
    @Override protected Set getOutputSlots() { return Set.of(OUTPUT_SLOT); }
    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < inventory.getSlots(); i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }
    @Override public Component getDisplayName() { return Component.translatable("block.mystictools.alloy_smelter"); }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new AlloySmelterMenu(containerId, playerInventory, this, this.data);
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        progress = tag.getInt("Progress");
        maxProgress = Math.max(1, tag.getInt("MaxProgress"));
    }
}