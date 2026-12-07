package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.recipe.CatalystReplicationRecipe;
import net.corstagamingmods.mystictools.recipe.CatalystReplicationRecipeInput;
import net.corstagamingmods.mystictools.recipe.CustomRecipes;
import net.corstagamingmods.mystictools.screen.custom.CatalystReplicatorMenu;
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
import net.minecraft.world.item.crafting.Ingredient;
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

public class CatalystReplicatorBlockEntity extends AbstractMachineBlockEntity {
    public static final int CORE_SLOT = 0;
    public static final int GRID_START = 1;
    public static final int GRID_END = 9;
    public static final int OUTPUT_SLOT = 10;
    public static final int BUCKET_SLOT = 11;
    public static final int UPGRADE_SLOT_1 = 12;
    public static final int UPGRADE_SLOT_2 = 13;
    public static final int UPGRADE_SLOT_3 = 14;
    public static final int OUTPUT_BUCKET_SLOT = 15;

    private int progress = 0;
    private int maxProgress = 100;

    private int syncedInFluidAmount = 0;
    private int syncedInFluidCap = 16000;
    private int syncedInFluidId = -1;

    private int syncedOutFluidAmount = 0;
    private int syncedOutFluidCap = 16000;
    private int syncedOutFluidId = -1;

    public final FluidTank inputFluidTank = new FluidTank(16000) {
        @Override
        protected void onContentsChanged() {
            setChanged();
            if (level != null && !level.isClientSide()) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }
    };

    public final FluidTank outputFluidTank = new FluidTank(16000) {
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
            FluidStack inF = inputFluidTank.getFluid();
            FluidStack outF = outputFluidTank.getFluid();
            return switch (index) {
                case 0 -> progress;
                case 1 -> maxProgress;
                case 2 -> (int) stored;
                case 3 -> (int) (stored >>> 32);
                case 4 -> (int) max;
                case 5 -> (int) (max >>> 32);
                case 6 -> inputFluidTank.getFluidAmount();
                case 7 -> inputFluidTank.getCapacity();
                case 8 -> inF.isEmpty() ? -1 : BuiltInRegistries.FLUID.getId(inF.getFluid());
                case 9 -> outputFluidTank.getFluidAmount();
                case 10 -> outputFluidTank.getCapacity();
                case 11 -> outF.isEmpty() ? -1 : BuiltInRegistries.FLUID.getId(outF.getFluid());
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 1 -> maxProgress = Math.max(1, value);
                case 6 -> syncedInFluidAmount = value;
                case 7 -> syncedInFluidCap = Math.max(1, value);
                case 8 -> syncedInFluidId = value;
                case 9 -> syncedOutFluidAmount = value;
                case 10 -> syncedOutFluidCap = Math.max(1, value);
                case 11 -> syncedOutFluidId = value;
            }
            if (syncedInFluidId <= -1 || syncedInFluidAmount <= 0) {
                inputFluidTank.setFluid(FluidStack.EMPTY);
            } else {
                inputFluidTank.setCapacity(syncedInFluidCap);
                inputFluidTank.setFluid(new FluidStack(BuiltInRegistries.FLUID.byId(syncedInFluidId), syncedInFluidAmount));
            }
            if (syncedOutFluidId <= -1 || syncedOutFluidAmount <= 0) {
                outputFluidTank.setFluid(FluidStack.EMPTY);
            } else {
                outputFluidTank.setCapacity(syncedOutFluidCap);
                outputFluidTank.setFluid(new FluidStack(BuiltInRegistries.FLUID.byId(syncedOutFluidId), syncedOutFluidAmount));
            }
        }

        @Override
        public int getCount() {
            return 12;
        }
    };

    public CatalystReplicatorBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.CATALYST_REPLICATOR_BE.get(),
                pos,
                state,
                16,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.REPLICATOR_BASE_CAPACITY.get(),
                MachinesConfig.REPLICATOR_MAX_TRANSFER.get(),
                0L
        );
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
        recalculateStats();
    }

    public @Nullable IFluidHandler getSidedFluid(@Nullable Direction worldSide) {
        if (worldSide == null) {
            return createCombinedFluidHandler(SideMode.BOTH);
        }
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, worldSide));
        if (mode == SideMode.NONE) return null;
        return createCombinedFluidHandler(mode);
    }

    private IFluidHandler createCombinedFluidHandler(SideMode mode) {
        return new IFluidHandler() {
            @Override public int getTanks() { return 2; }
            @Override public FluidStack getFluidInTank(int tank) { return tank == 0 ? inputFluidTank.getFluid() : outputFluidTank.getFluid(); }
            @Override public int getTankCapacity(int tank) { return tank == 0 ? inputFluidTank.getCapacity() : outputFluidTank.getCapacity(); }
            @Override public boolean isFluidValid(int tank, FluidStack stack) { return tank == 0 && mode.canInput(); }

            @Override
            public int fill(FluidStack resource, FluidAction action) {
                return mode.canInput() ? inputFluidTank.fill(resource, action) : 0;
            }

            @Override
            public FluidStack drain(FluidStack resource, FluidAction action) {
                return mode.canOutput() ? outputFluidTank.drain(resource, action) : FluidStack.EMPTY;
            }

            @Override
            public FluidStack drain(int maxDrain, FluidAction action) {
                return mode.canOutput() ? outputFluidTank.drain(maxDrain, action) : FluidStack.EMPTY;
            }
        };
    }

    @Override
    public void recalculateStats() {
        super.recalculateStats();
        int capUpgrades = getUpgradeCount(MachineUpgradeItem.Type.CAPACITY);
        double mult = 1.0 + (capUpgrades * MachinesConfig.FLUID_TANK_CAPACITY_MULTIPLIER.get());
        int newFluidCap = Math.max(1000, (int) Math.round(MachinesConfig.REPLICATOR_FLUID_CAPACITY.get() * mult));
        if (inputFluidTank != null) inputFluidTank.setCapacity(newFluidCap);
        if (outputFluidTank != null) outputFluidTank.setCapacity(newFluidCap);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CatalystReplicatorBlockEntity rep) {
        boolean dirty = false;
        // 1. Empty filled fluid container in BUCKET_SLOT -> inputFluidTank
        ItemStack inBucket = rep.inventory.getStackInSlot(BUCKET_SLOT);
        if (!inBucket.isEmpty()) {
            FluidActionResult emptied = FluidUtil.tryEmptyContainer(inBucket, rep.inputFluidTank, Integer.MAX_VALUE, null, true);
            if (emptied.isSuccess()) {
                rep.inventory.setStackInSlot(BUCKET_SLOT, emptied.getResult());
                dirty = true;
            }
        }

        // 2. Fill empty fluid container in OUTPUT_BUCKET_SLOT <- outputFluidTank
        ItemStack outBucket = rep.inventory.getStackInSlot(OUTPUT_BUCKET_SLOT);
        if (!outBucket.isEmpty() && !rep.outputFluidTank.isEmpty()) {
            FluidActionResult filled = FluidUtil.tryFillContainer(outBucket, rep.outputFluidTank, Integer.MAX_VALUE, null, true);
            if (filled.isSuccess()) {
                rep.inventory.setStackInSlot(OUTPUT_BUCKET_SLOT, filled.getResult());
                dirty = true;
            }
        }

        // 3. Auto-transfer items & fluids on configured sides every 8 ticks
        if (level.getGameTime() % 8 == 0) {
            if (rep.autoInput) {
                rep.pullItemsFromNeighbors();
                rep.pullFluidsFromNeighbors();
            }
            if (rep.autoOutput) {
                rep.pushItemsToNeighbors();
                rep.pushFluidsToNeighbors();
            }
        }
// 4. Recipe Matching & Crafting
        CatalystReplicationRecipe recipe = rep.findMatchingRecipe(level);
        if (recipe != null && rep.canRunWithRedstone()) {
            if (rep.canAcceptOutputs(recipe)) {
                double speedMult = rep.getSpeedMultiplier();
                double effMult = rep.getEfficiencyMultiplier();
                int scaledTime = Math.max(1, (int) Math.round(recipe.craftTime() / speedMult));
                long totalEnergyNeeded = Math.max(1L, Math.round(recipe.energyCost() * effMult));
                long energyPerTick = Math.max(1L, totalEnergyNeeded / scaledTime);
                rep.maxProgress = scaledTime;
                if (rep.energyStorage.getLongEnergyStored() >= energyPerTick) {
                    rep.energyStorage.consumeEnergyInternal(energyPerTick);
                    rep.progress++;
                    dirty = true;
                    if (rep.progress >= rep.maxProgress) {
                        rep.craftRecipe(recipe);
                        rep.progress = 0;
                    }
                }
            } else {
                if (rep.progress != 0) {
                    rep.progress = 0;
                    dirty = true;
                }
            }
        } else {
            if (rep.progress != 0) {
                rep.progress = 0;
                dirty = true;
            }
        }
        boolean isRunning = rep.progress > 0;
        if (state.hasProperty(BlockStateProperties.LIT) && state.getValue(BlockStateProperties.LIT) != isRunning) {
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, isRunning), 3);
        }
        if (dirty) {
            rep.setChanged();
        }
    }
    private @Nullable CatalystReplicationRecipe findMatchingRecipe(Level level) {
        ItemStack core = inventory.getStackInSlot(CORE_SLOT);
        if (core.isEmpty()) return null;
        ItemStack[] grid = new ItemStack[9];
        for (int i = 0; i != 9; i++) {
            grid[i] = inventory.getStackInSlot(GRID_START + i);
        }
        CatalystReplicationRecipeInput input = new CatalystReplicationRecipeInput(core, grid, inputFluidTank.getFluid());
        for (var holder : level.getRecipeManager().getAllRecipesFor(CustomRecipes.CATALYST_REPLICATION_TYPE.get())) {
            if (holder.value().matches(input, level)) {
                return holder.value();
            }
        }
        return null;
    }
    private boolean canAcceptOutputs(CatalystReplicationRecipe recipe) {
        ItemStack itemOut = recipe.result();
        if (!itemOut.isEmpty()) {
            ItemStack current = inventory.getStackInSlot(OUTPUT_SLOT);
            if (!current.isEmpty()) {
                if (!ItemStack.isSameItemSameComponents(current, itemOut)
                        || current.getCount() + itemOut.getCount() > current.getMaxStackSize()) {
                    return false;
                }
            }
        }
        FluidStack fluidOut = recipe.fluidResult();
        if (!fluidOut.isEmpty()) {
            int filled = outputFluidTank.fill(fluidOut, IFluidHandler.FluidAction.SIMULATE);
            if (filled <= fluidOut.getAmount() - 1) {
                return false;
            }
        }
        return true;
    }
    private void craftRecipe(CatalystReplicationRecipe recipe) {
// 1. Consume 1 item per recipe ingredient from the 3x3 grid (NEVER touches CORE_SLOT!)
        for (Ingredient req : recipe.getIngredients()) {
            for (int s = GRID_START; s <= GRID_END; s++) {
                ItemStack stack = inventory.getStackInSlot(s);
                if (!stack.isEmpty() && req.test(stack)) {
                    stack.shrink(1);
                    if (stack.isEmpty()) {
                        inventory.setStackInSlot(s, ItemStack.EMPTY);
                    }
                    break;
                }
            }
        }
// 2. Consume required input fluid if specified
        if (!recipe.fluidRequirement().isEmpty()) {
            inputFluidTank.drain(recipe.fluidRequirement().getAmount(), IFluidHandler.FluidAction.EXECUTE);
        }
// 3. Produce item output if specified
        if (!recipe.result().isEmpty()) {
            ItemStack out = inventory.getStackInSlot(OUTPUT_SLOT);
            ItemStack crafted = recipe.result().copy();
            if (out.isEmpty()) {
                inventory.setStackInSlot(OUTPUT_SLOT, crafted);
            } else {
                out.grow(crafted.getCount());
            }
        }
// 4. Produce fluid output if specified
        if (!recipe.fluidResult().isEmpty()) {
            outputFluidTank.fill(recipe.fluidResult().copy(), IFluidHandler.FluidAction.EXECUTE);
        }
    }
    private void pullFluidsFromNeighbors() {
        if (level == null || level.isClientSide()) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        int rate = MachinesConfig.FLUID_TANK_TRANSFER_RATE.get();
        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canInput()) continue;
            IFluidHandler neighbor = level.getCapability(Capabilities.FluidHandler.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (neighbor != null) {
                FluidUtil.tryFluidTransfer(inputFluidTank, neighbor, rate, true);
            }
        }
    }
    private void pushFluidsToNeighbors() {
        if (level == null || level.isClientSide() || outputFluidTank.isEmpty()) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        int rate = MachinesConfig.FLUID_TANK_TRANSFER_RATE.get();
        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canOutput()) continue;
            IFluidHandler neighbor = level.getCapability(Capabilities.FluidHandler.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (neighbor != null) {
                FluidUtil.tryFluidTransfer(neighbor, outputFluidTank, rate, true);
            }
        }
    }
    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot == CORE_SLOT) return true;
        if (slot >= GRID_START && slot <= GRID_END) return true;
        if (slot == BUCKET_SLOT) return FluidUtil.getFluidContained(stack).isPresent();
        if (slot == OUTPUT_BUCKET_SLOT) return FluidUtil.getFluidHandler(stack).isPresent();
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
    protected Set getInputSlots() {
        return Set.of(1, 2, 3, 4, 5, 6, 7, 8, 9, BUCKET_SLOT, OUTPUT_BUCKET_SLOT);
    }
    @Override
    protected Set getOutputSlots() {
        return Set.of(OUTPUT_SLOT, BUCKET_SLOT, OUTPUT_BUCKET_SLOT);
    }
    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i != inventory.getSlots(); i++) {
            container.setItem(i, inventory.getStackInSlot(i));
        }
        Containers.dropContents(level, worldPosition, container);
    }
    @Override
    public Component getDisplayName() {
        return Component.translatable("block.mystictools.catalyst_replicator");
    }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new CatalystReplicatorMenu(containerId, playerInventory, this, this.data);
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
        CompoundTag inTag = new CompoundTag();
        inputFluidTank.writeToNBT(registries, inTag);
        tag.put("InputFluid", inTag);
        CompoundTag outTag = new CompoundTag();
        outputFluidTank.writeToNBT(registries, outTag);
        tag.put("OutputFluid", outTag);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        progress = tag.getInt("Progress");
        maxProgress = Math.max(1, tag.getInt("MaxProgress"));
        if (tag.contains("InputFluid")) inputFluidTank.readFromNBT(registries, tag.getCompound("InputFluid"));
        if (tag.contains("OutputFluid")) outputFluidTank.readFromNBT(registries, tag.getCompound("OutputFluid"));
    }
}