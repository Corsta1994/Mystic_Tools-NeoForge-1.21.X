package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.recipe.CustomRecipes;
import net.corstagamingmods.mystictools.recipe.FluidMeltingRecipe;
import net.corstagamingmods.mystictools.screen.custom.FluidMelterMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.Set;

public class FluidMelterBlockEntity extends AbstractMachineBlockEntity {
    public static final int INPUT_SLOT = 0;
    public static final int UPGRADE_SLOT_1 = 1;
    public static final int UPGRADE_SLOT_2 = 2;
    public static final int UPGRADE_SLOT_3 = 3;

    private int progress = 0;
    private int maxProgress = 80;

    public final FluidTank outputTank = new FluidTank(16_000) {
        @Override
        protected void onContentsChanged() {
            setChanged();
            if (level != null && !level.isClientSide()) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }
    };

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
                case 6 -> outputTank.getFluidAmount();
                case 7 -> outputTank.getCapacity();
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
        public int getCount() {
            return 8;
        }
    };

    public FluidMelterBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.FLUID_MELTER_BE.get(),
                pos,
                state,
                4,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.FLUID_MELTER_CAPACITY.get(),
                MachinesConfig.FLUID_MELTER_MAX_TRANSFER.get(),
                0L
        );
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, FluidMelterBlockEntity melter) {
        boolean dirty = false;

        if (level.getGameTime() % 8 == 0) {
            if (melter.autoInput) melter.pullItemsFromNeighbors();
            if (melter.autoOutput) melter.pushFluidToNeighbors();
        }

        ItemStack input = melter.inventory.getStackInSlot(INPUT_SLOT);
        Optional<RecipeHolder<FluidMeltingRecipe>> match = input.isEmpty()
                ? Optional.empty()
                : level.getRecipeManager().getRecipeFor(CustomRecipes.FLUID_MELTING_TYPE.get(), new SingleRecipeInput(input), level);

        if (match.isPresent() && melter.canRunWithRedstone()) {
            FluidMeltingRecipe recipe = match.get().value();
            FluidStack resultFluid = recipe.outputFluid();

            if (melter.outputTank.fill(resultFluid.copy(), IFluidHandler.FluidAction.SIMULATE) == resultFluid.getAmount()) {
                int baseTime = recipe.meltTime() > 0 ? recipe.meltTime() : 80;
                melter.maxProgress = Math.max(1, (int) Math.round(baseTime / melter.getSpeedMultiplier()));
                long baseFe = recipe.energyCost() > 0 ? Math.max(1L, recipe.energyCost() / baseTime) : MachinesConfig.FLUID_MELTER_ENERGY_PER_TICK.get();
                long fePerTick = Math.max(1L, Math.round(baseFe * melter.getEfficiencyMultiplier()));

                if (melter.energyStorage.getLongEnergyStored() >= fePerTick) {
                    melter.energyStorage.consumeEnergyInternal(fePerTick);
                    melter.progress++;
                    dirty = true;

                    if (melter.progress >= melter.maxProgress) {
                        input.shrink(1);
                        if (input.isEmpty()) melter.inventory.setStackInSlot(INPUT_SLOT, ItemStack.EMPTY);
                        melter.outputTank.fill(resultFluid.copy(), IFluidHandler.FluidAction.EXECUTE);
                        melter.progress = 0;
                    }
                }
            } else if (melter.progress != 0) {
                melter.progress = 0;
                dirty = true;
            }
        } else if (melter.progress != 0) {
            melter.progress = 0;
            dirty = true;
        }

        boolean isLit = melter.progress > 0;
        if (state.hasProperty(BlockStateProperties.LIT) && state.getValue(BlockStateProperties.LIT) != isLit) {
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, isLit), 3);
        }

        if (dirty) melter.setChanged();
    }

    private void pushFluidToNeighbors() {
        if (level == null || outputTank.isEmpty()) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canOutput()) continue;

            IFluidHandler target = level.getCapability(Capabilities.FluidHandler.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (target != null) {
                FluidUtil.tryFluidTransfer(target, outputTank, 1000, true);
            }
        }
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
    @Override protected Set<Integer> getOutputSlots() { return Set.of(); }

    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i != inventory.getSlots(); i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }

    @Override public Component getDisplayName() { return Component.translatable("block.mystictools.fluid_melter"); }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new FluidMelterMenu(containerId, playerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
        outputTank.writeToNBT(registries, tag);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        progress = tag.getInt("Progress");
        maxProgress = Math.max(1, tag.getInt("MaxProgress"));
        outputTank.readFromNBT(registries, tag);
    }
}
