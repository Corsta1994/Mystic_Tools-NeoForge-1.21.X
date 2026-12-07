package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.FluidTankMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidActionResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class FluidTankBlockEntity extends AbstractMachineBlockEntity {
    public static final int CONTAINER_INPUT_SLOT = 0;
    public static final int CONTAINER_OUTPUT_SLOT = 1;
    public static final int UPGRADE_SLOT = 2;

    private final boolean isCreative;

    public float getFillRatio() {
        if (isCreative) {
            return getDisplayFluid().isEmpty() ? 0.0F : 1.0F;
        }
        int cap = Math.max(1, fluidTank.getCapacity());
        return Math.max(0.0F, Math.min(1.0F, (float) fluidTank.getFluidAmount() / (float) cap));
    }

    public FluidStack getClientFluid() {
        return getDisplayFluid();
    }

    public int getClientCapacity() {
        return isCreative ? 1000 : Math.max(1, syncedFluidCapacity);
    }


    private final FluidTank fluidTank = new FluidTank(32000) {
        @Override
        protected void onContentsChanged() {
            setChanged();
            if (level != null && !level.isClientSide()) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }
    };

    private int syncedFluidAmount = 0;
    private int syncedFluidCapacity = 32000;
    private int syncedFluidId = -1;

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            FluidStack stack = getDisplayFluid();
            return switch (index) {
                case 0 -> isCreative ? (stack.isEmpty() ? 0 : 1000) : fluidTank.getFluidAmount();
                case 1 -> isCreative ? 1000 : fluidTank.getCapacity();
                case 2 -> stack.isEmpty() ? -1 : BuiltInRegistries.FLUID.getId(stack.getFluid());
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> syncedFluidAmount = value;
                case 1 -> syncedFluidCapacity = Math.max(1, value);
                case 2 -> syncedFluidId = value;
            }
            if (!isCreative) {
                if (syncedFluidId < 0 || syncedFluidAmount <= 0) {
                    fluidTank.setFluid(FluidStack.EMPTY);
                } else {
                    fluidTank.setCapacity(syncedFluidCapacity);
                    fluidTank.setFluid(new FluidStack(BuiltInRegistries.FLUID.byId(syncedFluidId), syncedFluidAmount));
                }
            }
        }

        @Override
        public int getCount() {
            return 3;
        }
    };

    public FluidTankBlockEntity(BlockPos pos, BlockState state, boolean isCreative) {
        super(
                isCreative ? CustomBlockEntities.CREATIVE_FLUID_TANK_BE.get() : CustomBlockEntities.FLUID_TANK_BE.get(),
                pos,
                state,
                isCreative ? 1 : 3,
                isCreative ? new int[]{} : new int[]{UPGRADE_SLOT},
                1000L,
                0L,
                0L
        );
        this.isCreative = isCreative;
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
        recalculateStats();
    }

    public boolean isCreative() {
        sideModes.put(RelativeSide.TOP, SideMode.OUTPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.OUTPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.OUTPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
        return isCreative;
    }

    public FluidStack getDisplayFluid() {
        if (isCreative) {
            ItemStack bucket = inventory.getStackInSlot(CONTAINER_INPUT_SLOT);
            if (bucket.isEmpty()) return FluidStack.EMPTY;
            return FluidUtil.getFluidContained(bucket)
                    .filter(f -> !net.corstagamingmods.mystictools.config.CreativeBlocksConfig.ENFORCE_BLACKLIST_TAGS.get()
                            || !f.getFluid().is(net.corstagamingmods.mystictools.util.MysticTagRegister.CREATIVE_TANK_BLACKLIST))
                    .map(f -> f.copyWithAmount(Integer.MAX_VALUE))
                    .orElse(FluidStack.EMPTY);
        }
        return fluidTank.getFluid();
    }


    @Override
    public void recalculateStats() {
        if (fluidTank == null || isCreative) return;
        int capUpgrades = getUpgradeCount(MachineUpgradeItem.Type.CAPACITY);
        double mult = 1.0 + (capUpgrades * MachinesConfig.FLUID_TANK_CAPACITY_MULTIPLIER.get());
        int newCap = Math.max(1000, (int) Math.round(MachinesConfig.FLUID_TANK_BASE_CAPACITY.get() * mult));
        fluidTank.setCapacity(newCap);
        if (fluidTank.getFluidAmount() > newCap) {
            fluidTank.getFluid().setAmount(newCap);
        }
    }

    // --- Sided Fluid Capability Exposed to Pipes & Machines ---
    public @Nullable IFluidHandler getSidedFluid(@Nullable Direction worldSide) {
        if (worldSide == null) return createFluidWrapper(SideMode.BOTH);
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, worldSide));
        return mode == SideMode.NONE ? null : createFluidWrapper(mode);
    }

    private IFluidHandler createFluidWrapper(SideMode mode) {
        if (isCreative) {
            return new IFluidHandler() {
                @Override public int getTanks() { return 1; }
                @Override public FluidStack getFluidInTank(int tank) { return getDisplayFluid(); }
                @Override public int getTankCapacity(int tank) { return Integer.MAX_VALUE; }
                @Override public boolean isFluidValid(int tank, FluidStack stack) { return true; }

                @Override
                public int fill(FluidStack resource, FluidAction action) {
                    // When bucket slot is empty, Creative Tank acts as a bottomless Void Tank!
                    if (!mode.canInput() || resource.isEmpty()) return 0;
                    return getDisplayFluid().isEmpty() ? resource.getAmount() : 0;
                }

                @Override
                public FluidStack drain(FluidStack resource, FluidAction action) {
                    if (!mode.canOutput() || resource.isEmpty()) return FluidStack.EMPTY;
                    FluidStack infinite = getDisplayFluid();
                    if (infinite.isEmpty() || !FluidStack.isSameFluidSameComponents(infinite, resource)) return FluidStack.EMPTY;
                    return resource.copy();
                }

                @Override
                public FluidStack drain(int maxDrain, FluidAction action) {
                    if (!mode.canOutput() || maxDrain <= 0) return FluidStack.EMPTY;
                    FluidStack infinite = getDisplayFluid();
                    if (infinite.isEmpty()) return FluidStack.EMPTY;
                    return infinite.copyWithAmount(maxDrain);
                }
            };
        }

        // Standard Fluid Tank Wrapper
        return new IFluidHandler() {
            @Override public int getTanks() { return fluidTank.getTanks(); }
            @Override public FluidStack getFluidInTank(int tank) { return fluidTank.getFluidInTank(tank); }
            @Override public int getTankCapacity(int tank) { return fluidTank.getTankCapacity(tank); }
            @Override public boolean isFluidValid(int tank, FluidStack stack) { return fluidTank.isFluidValid(tank, stack); }

            @Override
            public int fill(FluidStack resource, FluidAction action) {
                return mode.canInput() ? fluidTank.fill(resource, action) : 0;
            }

            @Override
            public FluidStack drain(FluidStack resource, FluidAction action) {
                return mode.canOutput() ? fluidTank.drain(resource, action) : FluidStack.EMPTY;
            }

            @Override
            public FluidStack drain(int maxDrain, FluidAction action) {
                return mode.canOutput() ? fluidTank.drain(maxDrain, action) : FluidStack.EMPTY;
            }
        };
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, FluidTankBlockEntity tank) {
        boolean dirty = false;

        // 1. Standard Tank: Fill or drain bucket items in CONTAINER_INPUT_SLOT -> CONTAINER_OUTPUT_SLOT
        if (!tank.isCreative) {
            ItemStack inStack = tank.inventory.getStackInSlot(CONTAINER_INPUT_SLOT);
            if (!inStack.isEmpty()) {
                // Try emptying a filled fluid container into the tank
                FluidActionResult emptyResult = FluidUtil.tryEmptyContainer(inStack, tank.fluidTank, Integer.MAX_VALUE, null, false);
                if (emptyResult.isSuccess() && tank.canInsertOutput(emptyResult.getResult())) {
                    FluidActionResult actual = FluidUtil.tryEmptyContainer(inStack, tank.fluidTank, Integer.MAX_VALUE, null, true);
                    inStack.shrink(1);
                    tank.insertOutput(actual.getResult());
                    dirty = true;
                } else {
                    // Otherwise try filling an empty container from the tank
                    FluidActionResult fillResult = FluidUtil.tryFillContainer(inStack, tank.fluidTank, Integer.MAX_VALUE, null, false);
                    if (fillResult.isSuccess() && tank.canInsertOutput(fillResult.getResult())) {
                        FluidActionResult actual = FluidUtil.tryFillContainer(inStack, tank.fluidTank, Integer.MAX_VALUE, null, true);
                        inStack.shrink(1);
                        tank.insertOutput(actual.getResult());
                        dirty = true;
                    }
                }
            }
        }
// 2. Auto-transfer items & fluids on configured sides every 8 ticks when Redstone allows
        if (level.getGameTime() % 8 == 0) {
            if (!tank.isCreative) {
                if (tank.autoInput) tank.pullItemsFromNeighbors();
                if (tank.autoOutput) tank.pushItemsToNeighbors();
            }
            if (tank.canRunWithRedstone()) {
                if (tank.autoInput) tank.pullFluidsFromNeighbors();
                if (tank.autoOutput) tank.pushFluidsToNeighbors();
            }
        }
        if (dirty) {
            tank.setChanged();
        }
    }
    private void pullFluidsFromNeighbors() {
        if (level == null || level.isClientSide()) return;
// Creative tank only pulls fluids when acting as a Void Tank (empty bucket slot)
        if (isCreative && !getDisplayFluid().isEmpty()) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        int rate = MachinesConfig.FLUID_TANK_TRANSFER_RATE.get();
        IFluidHandler self = getSidedFluid(null);
        if (self == null) return;
        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canInput()) continue;
            IFluidHandler neighbor = level.getCapability(Capabilities.FluidHandler.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (neighbor != null) {
                FluidUtil.tryFluidTransfer(self, neighbor, rate, true);
            }
        }
    }

    private void pushFluidsToNeighbors() {
        if (level == null || level.isClientSide()) return;
        FluidStack available = getDisplayFluid();
        if (available.isEmpty()) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        int rate = MachinesConfig.FLUID_TANK_TRANSFER_RATE.get();
        IFluidHandler self = getSidedFluid(null);
        if (self == null) return;
        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canOutput()) continue;
            IFluidHandler neighbor = level.getCapability(Capabilities.FluidHandler.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (neighbor != null) {
                FluidUtil.tryFluidTransfer(neighbor, self, rate, true);
            }
        }
    }
    private boolean canInsertOutput(ItemStack result) {
        if (result.isEmpty()) return true;
        ItemStack out = inventory.getStackInSlot(CONTAINER_OUTPUT_SLOT);
        if (out.isEmpty()) return true;
        return ItemStack.isSameItemSameComponents(out, result) && out.getCount() + result.getCount() <= out.getMaxStackSize();
    }
    private void insertOutput(ItemStack result) {
        if (result.isEmpty()) return;
        ItemStack out = inventory.getStackInSlot(CONTAINER_OUTPUT_SLOT);
        if (out.isEmpty()) {
            inventory.setStackInSlot(CONTAINER_OUTPUT_SLOT, result);
        } else {
            out.grow(result.getCount());
            inventory.setStackInSlot(CONTAINER_OUTPUT_SLOT, out);
        }
    }
    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (isCreative) {
// Creative tank slot only accepts items holding a fluid (e.g., Water Bucket, Lava Bucket)
            return slot == CONTAINER_INPUT_SLOT && FluidUtil.getFluidContained(stack).isPresent();
        }
        if (slot == UPGRADE_SLOT) {
            return stack.getItem() instanceof MachineUpgradeItem upg && upg.getType() == MachineUpgradeItem.Type.CAPACITY;
        }
        if (slot == CONTAINER_INPUT_SLOT) {
            return FluidUtil.getFluidHandler(stack).isPresent();
        }
        return false;
    }
    @Override
    protected Set getInputSlots() {
        return isCreative ? Set.of() : Set.of(CONTAINER_INPUT_SLOT);
    }
    @Override
    protected Set getOutputSlots() {
        return isCreative ? Set.of() : Set.of(CONTAINER_OUTPUT_SLOT);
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
        return Component.translatable(isCreative ? "block.mystictools.creative_fluid_tank" : "block.mystictools.mystic_fluid_tank");
    }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new FluidTankMenu(containerId, playerInventory, this, this.data);
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!isCreative) {
            fluidTank.writeToNBT(registries, tag);
        }
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (!isCreative) {
            fluidTank.readFromNBT(registries, tag);
        }
    }
}