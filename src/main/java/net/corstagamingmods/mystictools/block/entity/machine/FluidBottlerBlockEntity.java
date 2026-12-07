package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.fluid.ModFluids;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.FluidBottlerMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidActionResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class FluidBottlerBlockEntity extends AbstractMachineBlockEntity {
    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    public static final int UPGRADE_SLOT_1 = 2;
    public static final int UPGRADE_SLOT_2 = 3;
    public static final int UPGRADE_SLOT_3 = 4;

    public static final TagKey<Fluid> COMMON_XP_TAG = TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("c", "experience"));
    public static final TagKey<Fluid> FORGE_XP_TAG = TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("forge", "experience"));

    private boolean drainMode = false; // false = Fill Container from Tank, true = Drain Container into Tank

    public final FluidTank tank = new FluidTank(16_000) {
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
                case 0 -> drainMode ? 1 : 0;
                case 1 -> tank.getFluidAmount();
                case 2 -> tank.getCapacity();
                case 3 -> (int) stored;
                case 4 -> (int) (stored >>> 32);
                case 5 -> (int) max;
                case 6 -> (int) (max >>> 32);
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            if (index == 0) drainMode = (value == 1);
        }

        @Override
        public int getCount() {
            return 7;
        }
    };

    public FluidBottlerBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.FLUID_BOTTLER_BE.get(),
                pos,
                state,
                5,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.FLUID_BOTTLER_CAPACITY.get(),
                MachinesConfig.FLUID_BOTTLER_MAX_TRANSFER.get(),
                0L
        );
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
    }

    public boolean isDrainMode() {
        return drainMode;
    }

    public void toggleDrainMode() {
        this.drainMode = !this.drainMode;
        setChanged();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, FluidBottlerBlockEntity bottler) {
        if (level.getGameTime() % 8 == 0) {
            if (bottler.autoInput) bottler.pullItemsFromNeighbors();
            if (bottler.autoOutput) {
                bottler.pushItemsToNeighbors();
                if (bottler.drainMode) {
                    bottler.pushFluidToNeighbors();
                }
            }
        }

        if (!bottler.canRunWithRedstone()) return;

        int interval = Math.max(2, (int) Math.round(10.0 / bottler.getSpeedMultiplier()));
        if (level.getGameTime() % interval != 0) return;

        ItemStack in = bottler.inventory.getStackInSlot(INPUT_SLOT);
        if (in.isEmpty()) return;

        long feCost = Math.max(1L, Math.round(MachinesConfig.FLUID_BOTTLER_ENERGY_PER_TICK.get() * 10 * bottler.getEfficiencyMultiplier()));
        if (bottler.energyStorage.getLongEnergyStored() < feCost) return;

        if (!bottler.drainMode) {
            bottler.tryFillContainer(in, feCost);
        } else {
            bottler.tryDrainContainer(in, feCost);
        }
    }

    private void tryFillContainer(ItemStack in, long feCost) {
        if (tank.isEmpty()) return;

        // Special Case: Glass Bottle + 250 mB of any Liquid XP (#c:experience / #forge:experience) -> Bottle o' Enchanting!
        FluidStack currentFluid = tank.getFluid();
        boolean isXpFluid = currentFluid.is(COMMON_XP_TAG) || currentFluid.is(FORGE_XP_TAG)
                || currentFluid.getFluid() == ModFluids.LIQUID_EXPERIENCE.source().get();

        if (in.is(Items.GLASS_BOTTLE) && isXpFluid && currentFluid.getAmount() >= 250) {
            ItemStack result = new ItemStack(Items.EXPERIENCE_BOTTLE);
            if (canAcceptOutput(result)) {
                tank.drain(250, IFluidHandler.FluidAction.EXECUTE);
                in.shrink(1);
                if (in.isEmpty()) inventory.setStackInSlot(INPUT_SLOT, ItemStack.EMPTY);
                insertOutput(result);
                energyStorage.consumeEnergyInternal(feCost);
                setChanged();
            }
            return;
        }

        // Standard Fluid Container Filling (Buckets, Tanks, Cells, etc.)
        ItemStack single = in.copyWithCount(1);
        FluidActionResult filledResult = FluidUtil.tryFillContainer(single, tank, tank.getFluidAmount(), null, true);
        if (filledResult.isSuccess()) {
            ItemStack outItem = filledResult.getResult();
            if (canAcceptOutput(outItem)) {
                in.shrink(1);
                if (in.isEmpty()) inventory.setStackInSlot(INPUT_SLOT, ItemStack.EMPTY);
                insertOutput(outItem);
                energyStorage.consumeEnergyInternal(feCost);
                setChanged();
            }
        }
    }

    private void tryDrainContainer(ItemStack in, long feCost) {
        // Special Case: Bottle o' Enchanting -> 250 mB Liquid Experience + Glass Bottle
        if (in.is(Items.EXPERIENCE_BOTTLE)) {
            FluidStack xpFluid = new FluidStack(ModFluids.LIQUID_EXPERIENCE.source().get(), 250);
            ItemStack emptyBottle = new ItemStack(Items.GLASS_BOTTLE);
            if (tank.fill(xpFluid, IFluidHandler.FluidAction.SIMULATE) == 250 && canAcceptOutput(emptyBottle)) {
                tank.fill(xpFluid, IFluidHandler.FluidAction.EXECUTE);
                in.shrink(1);
                if (in.isEmpty()) inventory.setStackInSlot(INPUT_SLOT, ItemStack.EMPTY);
                insertOutput(emptyBottle);
                energyStorage.consumeEnergyInternal(feCost);
                setChanged();
            }
            return;
        }

        // Standard Fluid Container Draining (Filled Buckets, Tanks, Cells -> Tank)
        ItemStack single = in.copyWithCount(1);
        FluidActionResult drainedResult = FluidUtil.tryEmptyContainer(single, tank, tank.getSpace(), null, true);
        if (drainedResult.isSuccess()) {
            ItemStack outItem = drainedResult.getResult();
            if (canAcceptOutput(outItem)) {
                in.shrink(1);
                if (in.isEmpty()) inventory.setStackInSlot(INPUT_SLOT, ItemStack.EMPTY);
                insertOutput(outItem);
                energyStorage.consumeEnergyInternal(feCost);
                setChanged();
            }
        }
    }

    private void pushFluidToNeighbors() {
        if (level == null || tank.isEmpty()) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canOutput()) continue;

            IFluidHandler target = level.getCapability(Capabilities.FluidHandler.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (target != null) {
                FluidUtil.tryFluidTransfer(target, tank, 1000, true);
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
        if (slot == INPUT_SLOT) return true;
        if (slot == OUTPUT_SLOT) return true;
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
    @Override protected Set getInputSlots() { return Set.of(INPUT_SLOT); }
    @Override protected Set getOutputSlots() { return Set.of(OUTPUT_SLOT); }
    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i != inventory.getSlots(); i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }
    @Override public Component getDisplayName() { return Component.translatable("block.mystictools.fluid_bottler"); }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new FluidBottlerMenu(containerId, playerInventory, this, this.data);
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("DrainMode", drainMode);
        tank.writeToNBT(registries, tag);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        drainMode = tag.getBoolean("DrainMode");
        tank.readFromNBT(registries, tag);
    }
}