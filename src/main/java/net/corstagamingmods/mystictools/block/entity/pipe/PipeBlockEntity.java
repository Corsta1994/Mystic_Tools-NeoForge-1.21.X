package net.corstagamingmods.mystictools.block.entity.pipe;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class PipeBlockEntity extends BlockEntity {

    public enum PipeKind {
        ITEM, FLUID, ENERGY
    }

    public record NetworkDestination(BlockPos targetPos, Direction accessFace, PipeEndpointConfig outputConfig, int distance) {}

    private final PipeKind kind;
    private final PipeTier tier;
    private final PipeEndpointConfig[] sideConfigs = new PipeEndpointConfig[6];
    private boolean pickedUpByWrench = false;

    private final NetworkDestination[][] cachedDestinations = new NetworkDestination[6][];
    private final long[] lastNetworkScanTick = new long[]{-100L, -100L, -100L, -100L, -100L, -100L};

    public PipeBlockEntity(BlockPos pos, BlockState state, PipeKind kind, PipeTier tier) {
        super(CustomBlockEntities.PIPE_BE.get(), pos, state);
        this.kind = kind;
        this.tier = tier;
        for (int i = 0; i != 6; i++) {
            sideConfigs[i] = new PipeEndpointConfig();
        }
    }

    public PipeKind getKind() { return kind; }
    public PipeTier getTier() { return tier; }
    public PipeEndpointConfig getSideConfig(Direction dir) { return sideConfigs[dir.get3DDataValue()]; }
    public boolean isPickedUpByWrench() { return pickedUpByWrench; }
    public void setPickedUpByWrench(boolean pickedUpByWrench) { this.pickedUpByWrench = pickedUpByWrench; }

    public void invalidateNetwork() {
        Arrays.fill(this.cachedDestinations, null);
        if (level == null || level.isClientSide()) return;

        Set visited = new HashSet();
        Queue queue = new ArrayDeque();
        visited.add(worldPosition);
        queue.add(worldPosition);

        while (!queue.isEmpty() && visited.size() != 512) {
            BlockPos current = (BlockPos) queue.poll();
            if (level.getBlockEntity(current) instanceof PipeBlockEntity pipe) {
                Arrays.fill(pipe.cachedDestinations, null);
                for (Direction dir : Direction.values()) {
                    BlockPos next = current.relative(dir);
                    if (level.getBlockEntity(next) instanceof PipeBlockEntity neighbor && neighbor.kind == this.kind && visited.add(next)) {
                        queue.add(next);
                    }
                }
            }
        }
    }

    public void syncToClient() {
        setChanged();
        invalidateNetwork();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public boolean hasValidMachineEndpoint(Direction side) {
        if (level == null) return false;
        BlockPos neighborPos = worldPosition.relative(side);

        if (level.getBlockEntity(neighborPos) instanceof PipeBlockEntity) {
            return false;
        }

        return switch (this.kind) {
            case ITEM -> level.getCapability(Capabilities.ItemHandler.BLOCK, neighborPos, side.getOpposite()) != null;
            case FLUID -> level.getCapability(Capabilities.FluidHandler.BLOCK, neighborPos, side.getOpposite()) != null;
            case ENERGY -> level.getCapability(Capabilities.EnergyStorage.BLOCK, neighborPos, side.getOpposite()) != null;
        };
    }

    public Direction resolveConfigureSide(@Nullable Direction clickedArm, Direction clickedFace) {
        if (clickedArm != null && hasValidMachineEndpoint(clickedArm)) {
            return clickedArm;
        }
        if (hasValidMachineEndpoint(clickedFace.getOpposite())) {
            return clickedFace.getOpposite();
        }
        Direction singleEndpoint = null;
        for (Direction d : Direction.values()) {
            if (hasValidMachineEndpoint(d)) {
                if (singleEndpoint != null) return (clickedArm != null) ? clickedArm : clickedFace;
                singleEndpoint = d;
            }
        }
        if (singleEndpoint != null) {
            return singleEndpoint;
        }
        return (clickedArm != null) ? clickedArm : clickedFace;
    }

    // --- Wrench Pickup & Restore ---
    public void saveToItem(ItemStack stack, HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag, registries);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public void loadFromItem(ItemStack stack, HolderLookup.Provider registries) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data != null && !data.isEmpty()) {
            loadAdditional(data.copyTag(), registries);
            syncToClient();
        }
    }

    public void dropInstalledUpgrades() {
        if (level == null || pickedUpByWrench) return;
        for (Direction dir : Direction.values()) {
            var upg = getSideConfig(dir).upgrades;
            for (int i = 0; i != upg.getSlots(); i++) {
                ItemStack s = upg.getStackInSlot(i);
                if (!s.isEmpty()) {
                    Containers.dropItemStack(level, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(), s);
                }
            }
        }
    }

    // --- Sided Capabilities for Machine Auto-Output into NORMAL or INPUT Pipe Faces ---
    public @Nullable IItemHandler getSidedItemHandler(@Nullable Direction side) {
        if (this.kind != PipeKind.ITEM || side == null) return null;
        PipeEndpointConfig cfg = getSideConfig(side);
        if (cfg.connectionMode == PipeEndpointConfig.ConnectionMode.DISCONNECTED
                || cfg.connectionMode == PipeEndpointConfig.ConnectionMode.OUTPUT) {
            return null;
        }

        return new IItemHandler() {
            @Override public int getSlots() { return 1; }
            @Override public ItemStack getStackInSlot(int slot) { return ItemStack.EMPTY; }
            @Override public int getSlotLimit(int slot) { return 64; }
            @Override public boolean isItemValid(int slot, ItemStack stack) { return cfg.matchesItemFilter(stack); }
            @Override public ItemStack extractItem(int slot, int amount, boolean simulate) { return ItemStack.EMPTY; }

            @Override
            public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
                if (stack.isEmpty() || !cfg.matchesItemFilter(stack)) return stack;
                if (cfg.hasRedstoneUpgrade() && !cfg.redstoneMode.canRun(level != null && level.hasNeighborSignal(worldPosition))) {
                    return stack;
                }

                ItemStack remaining = stack.copy();
                NetworkDestination[] destinations = getSortedDestinations(side, cfg);
                BlockPos sourcePos = worldPosition.relative(side);

                for (NetworkDestination dest : destinations) {
                    if (remaining.isEmpty()) break;
                    if (dest.targetPos().equals(sourcePos)) continue;
                    if (!dest.outputConfig().matchesItemFilter(remaining)) continue;

                    IItemHandler destInv = level != null
                            ? level.getCapability(Capabilities.ItemHandler.BLOCK, dest.targetPos(), dest.accessFace())
                            : null;
                    if (destInv == null) continue;

                    remaining = ItemHandlerHelper.insertItemStacked(destInv, remaining, simulate);
                }
                return remaining;
            }
        };
    }

    public @Nullable IFluidHandler getSidedFluidHandler(@Nullable Direction side) {
        if (this.kind != PipeKind.FLUID || side == null) return null;
        PipeEndpointConfig cfg = getSideConfig(side);
        if (cfg.connectionMode == PipeEndpointConfig.ConnectionMode.DISCONNECTED
                || cfg.connectionMode == PipeEndpointConfig.ConnectionMode.OUTPUT) {
            return null;
        }

        return new IFluidHandler() {
            @Override public int getTanks() { return 1; }
            @Override public FluidStack getFluidInTank(int tank) { return FluidStack.EMPTY; }
            @Override public int getTankCapacity(int tank) { return tier.getFluidRate(); }
            @Override public boolean isFluidValid(int tank, FluidStack stack) { return cfg.matchesFluidFilter(stack); }
            @Override public FluidStack drain(FluidStack resource, FluidAction action) { return FluidStack.EMPTY; }
            @Override public FluidStack drain(int maxDrain, FluidAction action) { return FluidStack.EMPTY; }

            @Override
            public int fill(FluidStack resource, FluidAction action) {
                if (resource.isEmpty() || !cfg.matchesFluidFilter(resource)) return 0;
                if (cfg.hasRedstoneUpgrade() && !cfg.redstoneMode.canRun(level != null && level.hasNeighborSignal(worldPosition))) {
                    return 0;
                }
                int totalAccepted = 0;
                FluidStack toPush = resource.copy();
                NetworkDestination[] destinations = getSortedDestinations(side, cfg);
                BlockPos sourcePos = worldPosition.relative(side);
                for (NetworkDestination dest : destinations) {
                    if (toPush.isEmpty()) break;
                    if (dest.targetPos().equals(sourcePos)) continue;
                    if (!dest.outputConfig().matchesFluidFilter(toPush)) continue;
                    IFluidHandler destTank = level != null
                            ? level.getCapability(Capabilities.FluidHandler.BLOCK, dest.targetPos(), dest.accessFace())
                            : null;
                    if (destTank == null) continue;
                    int accepted = destTank.fill(toPush, action);
                    if (accepted != 0) {
                        totalAccepted += accepted;
                        toPush.shrink(accepted);
                    }
                }
                return totalAccepted;
            }
        };
    }
    public @Nullable IEnergyStorage getSidedEnergyStorage(@Nullable Direction side) {
        if (this.kind != PipeKind.ENERGY || side == null) return null;
        PipeEndpointConfig cfg = getSideConfig(side);
        if (cfg.connectionMode == PipeEndpointConfig.ConnectionMode.DISCONNECTED
                || cfg.connectionMode == PipeEndpointConfig.ConnectionMode.OUTPUT) {
            return null;
        }
        return new IEnergyStorage() {
            @Override public int getEnergyStored() { return 0; }
            @Override public int getMaxEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, tier.getEnergyRate()); }
            @Override public boolean canExtract() { return false; }
            @Override public boolean canReceive() { return true; }
            @Override public int extractEnergy(int maxExtract, boolean simulate) { return 0; }
            @Override
            public int receiveEnergy(int maxReceive, boolean simulate) {
                if (maxReceive <= 0) return 0;
                int budget = (int) Math.min(maxReceive, Math.min(Integer.MAX_VALUE, tier.getEnergyRate()));
                int totalAccepted = 0;
                NetworkDestination[] destinations = getNetworkDestinations(side);
                BlockPos sourcePos = worldPosition.relative(side);
                for (NetworkDestination dest : destinations) {
                    if (budget <= 0) break;
                    if (dest.targetPos().equals(sourcePos)) continue;
                    IEnergyStorage sink = level != null
                            ? level.getCapability(Capabilities.EnergyStorage.BLOCK, dest.targetPos(), dest.accessFace())
                            : null;
                    if (sink == null || !sink.canReceive()) continue;
                    int accepted = sink.receiveEnergy(budget, simulate);
                    if (accepted != 0) {
                        totalAccepted += accepted;
                        budget -= accepted;
                    }
                }
                return totalAccepted;
            }
        };
    }
    // --- Server Tick ---
    public static void serverTick(Level level, BlockPos pos, BlockState state, PipeBlockEntity pipe) {
        if (pipe.kind == PipeKind.ENERGY) {
            pipe.tickEnergyCable();
            return;
        }
        for (Direction dir : Direction.values()) {
            PipeEndpointConfig cfg = pipe.getSideConfig(dir);
            if (cfg.connectionMode != PipeEndpointConfig.ConnectionMode.INPUT) continue;
            if (cfg.hasRedstoneUpgrade() && !cfg.redstoneMode.canRun(level.hasNeighborSignal(pos))) {
                continue;
            }
            int baseInterval = pipe.kind == PipeKind.ITEM ? pipe.tier.getItemInterval() : pipe.tier.getFluidInterval();
            int reduction = cfg.getSpeedUpgradeCount() * MachinesConfig.PIPE_SPEED_UPGRADE_TICK_REDUCTION.get();
            int interval = Math.max(1, baseInterval - reduction);
            if (level.getGameTime() % interval != 0) continue;
            double rateMult = 1.0 + (cfg.getSpeedUpgradeCount() * MachinesConfig.PIPE_SPEED_UPGRADE_RATE_BONUS.get());
            if (pipe.kind == PipeKind.ITEM) {
                int maxItems = pipe.tier == PipeTier.CREATIVE ? 64 : Math.max(1, (int) Math.round(pipe.tier.getItemRate() * rateMult));
                pipe.extractItems(dir, cfg, maxItems);
            } else if (pipe.kind == PipeKind.FLUID) {
                int maxMb = pipe.tier == PipeTier.CREATIVE ? Integer.MAX_VALUE : Math.max(1, (int) Math.round(pipe.tier.getFluidRate() * rateMult));
                pipe.extractFluids(dir, cfg, maxMb);
            }
        }
    }
    // --- Energy Cable Transfer (Every Tick) ---
    private void tickEnergyCable() {
        if (level == null) return;
        long maxRate = tier.getEnergyRate();
        for (Direction inputDir : Direction.values()) {
            PipeEndpointConfig srcCfg = getSideConfig(inputDir);
            if (srcCfg.connectionMode == PipeEndpointConfig.ConnectionMode.DISCONNECTED
                    || srcCfg.connectionMode == PipeEndpointConfig.ConnectionMode.OUTPUT) continue;
            BlockPos srcPos = worldPosition.relative(inputDir);
            if (level.getBlockEntity(srcPos) instanceof PipeBlockEntity) continue;
            IEnergyStorage sourceEnergy = level.getCapability(Capabilities.EnergyStorage.BLOCK, srcPos, inputDir.getOpposite());
            if (sourceEnergy == null || !sourceEnergy.canExtract() || sourceEnergy.getEnergyStored() <= 0) continue;
            NetworkDestination[] targets = getNetworkDestinations(inputDir);
            if (targets.length == 0) continue;
            int remainingBudget = (int) Math.min(Integer.MAX_VALUE, maxRate);
            for (NetworkDestination dest : targets) {
                if (remainingBudget <= 0) break;
                if (dest.targetPos().equals(srcPos)) continue;
                IEnergyStorage sinkEnergy = level.getCapability(Capabilities.EnergyStorage.BLOCK, dest.targetPos(), dest.accessFace());
                if (sinkEnergy == null || !sinkEnergy.canReceive()) continue;
                int available = sourceEnergy.extractEnergy(remainingBudget, true);
                if (available <= 0) break;
                int accepted = sinkEnergy.receiveEnergy(available, false);
                if (accepted != 0) {
                    sourceEnergy.extractEnergy(accepted, false);
                    remainingBudget -= accepted;
                }
            }
        }
    }
    // --- Item Extraction & Routing ---
    private void extractItems(Direction inputDir, PipeEndpointConfig inputCfg, int maxItems) {
        if (level == null) return;
        BlockPos sourcePos = worldPosition.relative(inputDir);
        IItemHandler sourceInv = level.getCapability(Capabilities.ItemHandler.BLOCK, sourcePos, inputDir.getOpposite());
        if (sourceInv == null) return;

        NetworkDestination[] baseDestinations = getSortedDestinations(inputDir, inputCfg);
        if (baseDestinations.length == 0) return;

        int remainingBudget = maxItems;
        for (int slot = 0; slot != sourceInv.getSlots() && remainingBudget > 0; slot++) {
            ItemStack inSlot = sourceInv.getStackInSlot(slot);
            if (inSlot.isEmpty() || !inputCfg.matchesItemFilter(inSlot)) continue;

            if (inputCfg.routingMode == PipeEndpointConfig.RoutingMode.ROUND_ROBIN && baseDestinations.length > 1) {
                // Distribute 1 item at a time in round-robin order across all accepting destinations!
                while (remainingBudget > 0 && !sourceInv.getStackInSlot(slot).isEmpty()) {
                    boolean movedAnyThisPass = false;
                    int count = baseDestinations.length;
                    for (int step = 0; step != count && remainingBudget > 0; step++) {
                        int idx = Math.floorMod(inputCfg.roundRobinIndex, count);
                        inputCfg.roundRobinIndex++;
                        NetworkDestination dest = baseDestinations[idx];

                        if (dest.targetPos().equals(sourcePos)) continue;
                        ItemStack oneSim = sourceInv.extractItem(slot, 1, true);
                        if (oneSim.isEmpty() || !dest.outputConfig().matchesItemFilter(oneSim)) continue;

                        IItemHandler destInv = level.getCapability(Capabilities.ItemHandler.BLOCK, dest.targetPos(), dest.accessFace());
                        if (destInv == null) continue;

                        if (ItemHandlerHelper.insertItemStacked(destInv, oneSim, true).isEmpty()) {
                            ItemStack extracted = sourceInv.extractItem(slot, 1, false);
                            ItemHandlerHelper.insertItemStacked(destInv, extracted, false);
                            remainingBudget--;
                            movedAnyThisPass = true;
                        }
                    }
                    if (!movedAnyThisPass) break;
                }
            } else {
                ItemStack simulated = sourceInv.extractItem(slot, Math.min(remainingBudget, inSlot.getCount()), true);
                if (simulated.isEmpty()) continue;

                for (NetworkDestination dest : baseDestinations) {
                    if (dest.targetPos().equals(sourcePos)) continue;
                    if (!dest.outputConfig().matchesItemFilter(simulated)) continue;

                    IItemHandler destInv = level.getCapability(Capabilities.ItemHandler.BLOCK, dest.targetPos(), dest.accessFace());
                    if (destInv == null) continue;

                    ItemStack remainder = ItemHandlerHelper.insertItemStacked(destInv, simulated, true);
                    int accepted = simulated.getCount() - remainder.getCount();
                    if (accepted != 0) {
                        ItemStack extracted = sourceInv.extractItem(slot, accepted, false);
                        ItemHandlerHelper.insertItemStacked(destInv, extracted, false);
                        remainingBudget -= accepted;
                        break;
                    }
                }
            }
        }
    }

    // --- Fluid Extraction & Routing ---
    private void extractFluids(Direction inputDir, PipeEndpointConfig inputCfg, int maxMb) {
        if (level == null) return;
        BlockPos sourcePos = worldPosition.relative(inputDir);
        IFluidHandler sourceTank = level.getCapability(Capabilities.FluidHandler.BLOCK, sourcePos, inputDir.getOpposite());
        if (sourceTank == null) return;

        FluidStack simulatedDrain = sourceTank.drain(maxMb, IFluidHandler.FluidAction.SIMULATE);
        if (simulatedDrain.isEmpty() || !inputCfg.matchesFluidFilter(simulatedDrain)) return;

        NetworkDestination[] destinations = getSortedDestinations(inputDir, inputCfg);
        if (destinations.length == 0) return;

        int remainingMb = simulatedDrain.getAmount();
        boolean isRoundRobin = inputCfg.routingMode == PipeEndpointConfig.RoutingMode.ROUND_ROBIN && destinations.length > 1;
        int sharePerDest = isRoundRobin ? Math.max(1, remainingMb / destinations.length) : remainingMb;

        for (NetworkDestination dest : destinations) {
            if (remainingMb <= 0) break;
            if (dest.targetPos().equals(sourcePos)) continue;
            if (!dest.outputConfig().matchesFluidFilter(simulatedDrain)) continue;

            IFluidHandler destTank = level.getCapability(Capabilities.FluidHandler.BLOCK, dest.targetPos(), dest.accessFace());
            if (destTank == null) continue;

            int toSend = isRoundRobin ? Math.min(remainingMb, sharePerDest) : remainingMb;
            FluidStack transferred = FluidUtil.tryFluidTransfer(destTank, sourceTank, toSend, true);
            if (!transferred.isEmpty()) {
                remainingMb -= transferred.getAmount();
                if (isRoundRobin) {
                    inputCfg.roundRobinIndex++;
                }
            }
        }
    }

    // --- Per-Direction BFS Network Pathfinder ---
    private record ScanNode(BlockPos pos, int dist) {}
    private NetworkDestination[] getNetworkDestinations(Direction excludeDir) {
        if (level == null) return new NetworkDestination[0];
        int dirIdx = excludeDir.get3DDataValue();
        NetworkDestination[] cached = cachedDestinations[dirIdx];
        if (cached != null && cached.length > 0 && (level.getGameTime() - lastNetworkScanTick[dirIdx]) <= 20L) {
            return cached;
        }
        List found = new ArrayList();
        Set visited = new HashSet();
        Queue queue = new ArrayDeque();
        visited.add(worldPosition);
        queue.add(new ScanNode(worldPosition, 0));
        while (!queue.isEmpty() && visited.size() != 512) {
            ScanNode node = (ScanNode) queue.poll();
            BlockPos currentPos = node.pos();
            int dist = node.dist();
            if (!(level.getBlockEntity(currentPos) instanceof PipeBlockEntity currentPipe)) continue;
            for (Direction dir : Direction.values()) {
                if (currentPos.equals(worldPosition) && dir == excludeDir) continue;
                PipeEndpointConfig sideCfg = currentPipe.getSideConfig(dir);
                if (sideCfg.connectionMode == PipeEndpointConfig.ConnectionMode.DISCONNECTED) continue;
                BlockPos neighborPos = currentPos.relative(dir);
                if (level.getBlockEntity(neighborPos) instanceof PipeBlockEntity neighborPipe) {
                    if (neighborPipe.kind == this.kind
                            && neighborPipe.getSideConfig(dir.getOpposite()).connectionMode != PipeEndpointConfig.ConnectionMode.DISCONNECTED
                            && visited.add(neighborPos)) {
                        queue.add(new ScanNode(neighborPos, dist + 1));
                    }
                } else if (sideCfg.connectionMode == PipeEndpointConfig.ConnectionMode.OUTPUT
                        || sideCfg.connectionMode == PipeEndpointConfig.ConnectionMode.NORMAL) {
                    found.add(new NetworkDestination(neighborPos, dir.getOpposite(), sideCfg, dist));
                }
            }
        }
        NetworkDestination[] result = new NetworkDestination[found.size()];
        for (int i = 0; i != found.size(); i++) {
            result[i] = (NetworkDestination) found.get(i);
        }
        Arrays.sort(result, Comparator.comparingInt(NetworkDestination::distance));
        this.cachedDestinations[dirIdx] = result;
        this.lastNetworkScanTick[dirIdx] = level.getGameTime();
        return result;
    }
    private NetworkDestination[] getSortedDestinations(Direction excludeDir, PipeEndpointConfig inputCfg) {
        NetworkDestination[] raw = getNetworkDestinations(excludeDir);
        NetworkDestination[] copy = Arrays.copyOf(raw, raw.length);
        if (copy.length <= 1) return copy;
        switch (inputCfg.routingMode) {
            case NEAREST -> Arrays.sort(copy, (a, b) -> {
                int prio = Integer.compare(b.outputConfig().priority, a.outputConfig().priority);
                return prio != 0 ? prio : Integer.compare(a.distance(), b.distance());
            });
            case FURTHEST -> Arrays.sort(copy, (a, b) -> {
                int prio = Integer.compare(b.outputConfig().priority, a.outputConfig().priority);
                return prio != 0 ? prio : Integer.compare(b.distance(), a.distance());
            });
            case ROUND_ROBIN -> {
                Arrays.sort(copy, (a, b) -> Integer.compare(b.outputConfig().priority, a.outputConfig().priority));
                int shift = Math.floorMod(inputCfg.roundRobinIndex, copy.length);
                NetworkDestination[] rotated = new NetworkDestination[copy.length];
                for (int i = 0; i != copy.length; i++) {
                    rotated[i] = copy[(i + shift) % copy.length];
                }
                return rotated;
            }
        }
        return copy;
    }
    // --- NBT & Client Sync ---
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        CompoundTag sidesTag = new CompoundTag();
        for (Direction dir : Direction.values()) {
            sidesTag.put(dir.name(), getSideConfig(dir).save(registries));
        }
        tag.put("PipeSides", sidesTag);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("PipeSides")) {
            CompoundTag sidesTag = tag.getCompound("PipeSides");
            for (Direction dir : Direction.values()) {
                if (sidesTag.contains(dir.name())) {
                    getSideConfig(dir).load(sidesTag.getCompound(dir.name()), registries);
                }
            }
        }
    }
    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }
    @Override
    public @Nullable Packet getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}