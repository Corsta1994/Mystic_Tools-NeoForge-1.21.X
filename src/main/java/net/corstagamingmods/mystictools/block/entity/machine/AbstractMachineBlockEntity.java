package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

public abstract class AbstractMachineBlockEntity extends BlockEntity implements MenuProvider {
    public final ItemStackHandler inventory;
    protected final CustomMachineEnergy energyStorage;
    protected final Map<RelativeSide, SideMode> sideModes = new EnumMap<>(RelativeSide.class);
    protected RedstoneMode redstoneMode = RedstoneMode.IGNORED;
    protected boolean autoInput = true;
    protected boolean autoOutput = true;
    private boolean pickedUpByWrench = false;

    private final long baseCapacity;
    private final long maxTransfer;
    private final int[] upgradeSlots;

    public AbstractMachineBlockEntity(
            BlockEntityType<?> type,
            BlockPos pos,
            BlockState state,
            int totalSlots,
            int[] upgradeSlots,
            long baseCapacity,
            long maxReceive,
            long maxExtract
    ) {
        super(type, pos, state);
        this.baseCapacity = baseCapacity;
        this.maxTransfer = Math.max(maxReceive, maxExtract);
        this.upgradeSlots = upgradeSlots;

        this.energyStorage = new CustomMachineEnergy(baseCapacity, maxReceive, maxExtract);
        for (RelativeSide side : RelativeSide.values()) {
            sideModes.put(side, SideMode.NONE);
        }

        this.inventory = new ItemStackHandler(totalSlots) {
            @Override
            protected void onContentsChanged(int slot) {
                setChanged();
                recalculateStats();
                if (level != null && !level.isClientSide()) {
                    level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
                }
            }

            @Override
            public int getSlotLimit(int slot) {
                for (int upgSlot : upgradeSlots) {
                    if (slot == upgSlot) {
                        return MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get();
                    }
                }
                return super.getSlotLimit(slot);
            }

            @Override
            public boolean isItemValid(int slot, ItemStack stack) {
                for (int upgSlot : upgradeSlots) {
                    if (slot == upgSlot) {
                        if (!(stack.getItem() instanceof MachineUpgradeItem incoming)) {
                            return false;
                        }
                        // Also check the subclass's specific slot rule (e.g., Energy Cells only allow CAPACITY upgrades!)
                        if (!isMachineItemValid(slot, stack)) {
                            return false;
                        }
                        // Only block duplicate upgrade types if the machine doesn't allow duplicates
                        if (!allowDuplicateUpgradeTypes()) {
                            for (int otherSlot : upgradeSlots) {
                                if (otherSlot != slot) {
                                    ItemStack other = getStackInSlot(otherSlot);
                                    if (other.getItem() instanceof MachineUpgradeItem existing && existing.getType() == incoming.getType()) {
                                        return false;
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
                return isMachineItemValid(slot, stack);
            }
        };
    }
    protected boolean allowDuplicateUpgradeTypes() {
        return false;
    }

    protected abstract boolean isMachineItemValid(int slot, ItemStack stack);
    protected abstract Set<Integer> getInputSlots();
    protected abstract Set<Integer> getOutputSlots();

    // --- Wrench Pickup & Restore ---
    public boolean isPickedUpByWrench() {
        return pickedUpByWrench;
    }

    public void setPickedUpByWrench(boolean pickedUpByWrench) {
        this.pickedUpByWrench = pickedUpByWrench;
    }

    public void saveToItem(ItemStack stack, HolderLookup.Provider registries) {
        CompoundTag machineTag = new CompoundTag();
        saveAdditional(machineTag, registries);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, machineTag);
    }

    public void loadFromItem(ItemStack stack, HolderLookup.Provider registries) {
        CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
        if (customData != null && !customData.isEmpty()) {
            loadAdditional(customData.copyTag(), registries);
            setChanged();
            if (level != null && !level.isClientSide()) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }
    }

    // --- FE Item Charge / Discharge Helpers ---
    protected boolean chargeItemInSlot(int slot) {
        ItemStack stack = inventory.getStackInSlot(slot);
        if (stack.isEmpty() || energyStorage.getLongEnergyStored() <= 0L) return false;

        IEnergyStorage itemEnergy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (itemEnergy == null || !itemEnergy.canReceive()) return false;

        int toSend = (int) Math.min(Integer.MAX_VALUE, Math.min(energyStorage.getLongMaxTransfer(), energyStorage.getLongEnergyStored()));
        int accepted = itemEnergy.receiveEnergy(toSend, false);
        if (accepted > 0) {
            energyStorage.consumeEnergyInternal(accepted);
            return true;
        }
        return false;
    }

    protected boolean dischargeItemInSlot(int slot) {
        ItemStack stack = inventory.getStackInSlot(slot);
        if (stack.isEmpty() || energyStorage.getLongEnergyStored() >= energyStorage.getLongMaxEnergyStored()) return false;

        IEnergyStorage itemEnergy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (itemEnergy == null || !itemEnergy.canExtract()) return false;

        long space = energyStorage.getLongMaxEnergyStored() - energyStorage.getLongEnergyStored();
        int toPull = (int) Math.min(Integer.MAX_VALUE, Math.min(energyStorage.getLongMaxTransfer(), space));
        int extracted = itemEnergy.extractEnergy(toPull, false);
        if (extracted > 0) {
            energyStorage.addEnergyInternal(extracted);
            return true;
        }
        return false;
    }

    // --- Auto-Input & Auto-Output Toggles ---
    public boolean isAutoInput() { return autoInput; }
    public boolean isAutoOutput() { return autoOutput; }

    public void toggleAutoInput() {
        this.autoInput = !this.autoInput;
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public boolean canExtractFromSlot(int slot, ItemStack stack) {
        return getOutputSlots().contains(slot);
    }

    public void toggleAutoOutput() {
        this.autoOutput = !this.autoOutput;
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    // --- Redstone Control ---
    public RedstoneMode getRedstoneMode() { return redstoneMode; }

    public void cycleRedstoneMode() {
        this.redstoneMode = this.redstoneMode.next();
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public boolean canRunWithRedstone() {
        if (level == null) return false;
        return redstoneMode.canRun(level.hasNeighborSignal(worldPosition));
    }

    // --- Side Configuration ---
    public SideMode getSideMode(RelativeSide side) {
        return sideModes.getOrDefault(side, SideMode.NONE);
    }

    public void cycleSideMode(RelativeSide side) {
        sideModes.put(side, getSideMode(side).next());
        setChanged();
        invalidateCapabilities();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            level.updateNeighborsAt(worldPosition, getBlockState().getBlock());
        }
    }

    public void setSideMode(RelativeSide side, SideMode mode) {
        sideModes.put(side, mode);
        setChanged();
        invalidateCapabilities();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            level.updateNeighborsAt(worldPosition, getBlockState().getBlock());
        }
    }

    public @Nullable IEnergyStorage getSidedEnergy(@Nullable Direction worldSide) {
        if (worldSide == null) return energyStorage;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, worldSide));
        if (mode == SideMode.NONE) return null;

        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int toReceive, boolean simulate) {
                return mode.canInput() ? energyStorage.receiveEnergy(toReceive, simulate) : 0;
            }

            @Override
            public int extractEnergy(int toExtract, boolean simulate) {
                return mode.canOutput() ? energyStorage.extractEnergy(toExtract, simulate) : 0;
            }

            @Override public int getEnergyStored() { return energyStorage.getEnergyStored(); }
            @Override public int getMaxEnergyStored() { return energyStorage.getMaxEnergyStored(); }
            @Override public boolean canExtract() { return mode.canOutput() && energyStorage.canExtract(); }
            @Override public boolean canReceive() { return mode.canInput() && energyStorage.canReceive(); }
        };
    }

    public @Nullable IItemHandler getSidedItems(@Nullable Direction worldSide) {
        if (worldSide == null) return inventory;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, worldSide));
        return mode == SideMode.NONE ? null : new SidedItemHandler(this, inventory, mode, getInputSlots());
    }

// --- Upgrade Calculations ---
protected int getUpgradeCount(MachineUpgradeItem.Type targetType) {
    int count = 0;
    for (int slot : upgradeSlots) {
        ItemStack stack = inventory.getStackInSlot(slot);
        if (stack.getItem() instanceof MachineUpgradeItem upgrade && upgrade.getType() == targetType) {
            count += stack.getCount();
        }
    }
    return count;
}
    public double getSpeedMultiplier() {
        return 1.0 + getUpgradeBonus(MachineUpgradeItem.Type.SPEED);
    }
    public double getEfficiencyMultiplier() {
        return Math.max(0.2, 1.0 - getUpgradeBonus(MachineUpgradeItem.Type.EFFICIENCY));
    }
    public void recalculateStats() {
        double capBonus = 1.0 + getUpgradeBonus(MachineUpgradeItem.Type.CAPACITY);
        long newCapacity = Math.max(1L, Math.round(baseCapacity * capBonus));
        long newTransfer = Math.max(1L, Math.round(maxTransfer * capBonus));
        energyStorage.setCapacityAndTransfer(newCapacity, newTransfer);
    }
    private double getUpgradeBonus(MachineUpgradeItem.Type targetType) {
        double perItem = switch (targetType) {
            case SPEED -> MachinesConfig.SPEED_UPGRADE_BONUS.get();
            case EFFICIENCY -> MachinesConfig.EFFICIENCY_UPGRADE_BONUS.get();
            case CAPACITY -> MachinesConfig.CAPACITY_UPGRADE_BONUS.get();
        };
        return getUpgradeCount(targetType) * perItem;
    }
    // --- Auto-Transfer (Energy + Items) ---
    protected void tickAutoTransfer() {
        if (level == null || level.isClientSide()) return;
        pushEnergyToNeighbors();
        if (level.getGameTime() % 8 == 0) {
            if (autoInput) {
                pullItemsFromNeighbors();
            }
            if (autoOutput) {
                pushItemsToNeighbors();
            }
        }
    }
    protected void pushEnergyToNeighbors() {
        if (level == null || level.isClientSide() || !energyStorage.canExtract() || energyStorage.getLongEnergyStored() <= 0L) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);

        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canOutput()) continue;

            IEnergyStorage neighbor = level.getCapability(Capabilities.EnergyStorage.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (neighbor != null && neighbor.canReceive()) {
                int toSend = (int) Math.min(Integer.MAX_VALUE, Math.min(energyStorage.getLongMaxTransfer(), energyStorage.getLongEnergyStored()));
                int accepted = neighbor.receiveEnergy(toSend, false);
                if (accepted > 0) {
                    energyStorage.consumeEnergyInternal(accepted);
                }
            }
        }
    }

    protected void pullItemsFromNeighbors() {
        if (level == null || level.isClientSide()) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canInput()) continue;
            IItemHandler neighbor = level.getCapability(Capabilities.ItemHandler.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (neighbor == null) continue;
            for (int extSlot = 0; extSlot < neighbor.getSlots(); extSlot++) {
                ItemStack inSlot = neighbor.getStackInSlot(extSlot);
                if (inSlot.isEmpty()) continue;
                int maxToPull = Math.min(16, inSlot.getCount());
                ItemStack simulatedExtract = neighbor.extractItem(extSlot, maxToPull, true);
                if (simulatedExtract.isEmpty()) continue;
                for (int inputSlot : getInputSlots()) {
                    if (!inventory.isItemValid(inputSlot, simulatedExtract)) continue;
                    ItemStack remainder = inventory.insertItem(inputSlot, simulatedExtract, true);
                    int acceptedCount = simulatedExtract.getCount() - remainder.getCount();
                    if (acceptedCount > 0) {
                        ItemStack extracted = neighbor.extractItem(extSlot, acceptedCount, false);
                        inventory.insertItem(inputSlot, extracted, false);
                        return;
                    }
                }
            }
        }
    }
    protected void pushItemsToNeighbors() {
        if (level == null || level.isClientSide()) return;
        Direction facing = getBlockState().getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        for (Direction dir : Direction.values()) {
            SideMode mode = getSideMode(RelativeSide.fromWorldDirection(facing, dir));
            if (!mode.canOutput()) continue;
            IItemHandler neighbor = level.getCapability(Capabilities.ItemHandler.BLOCK, worldPosition.relative(dir), dir.getOpposite());
            if (neighbor == null) continue;
            for (int outSlot : getOutputSlots()) {
                ItemStack toPush = inventory.extractItem(outSlot, 16, true);
                if (toPush.isEmpty()) continue;
                ItemStack remainder = ItemHandlerHelper.insertItemStacked(neighbor, toPush, true);
                int acceptedCount = toPush.getCount() - remainder.getCount();
                if (acceptedCount > 0) {
                    ItemStack extracted = inventory.extractItem(outSlot, acceptedCount, false);
                    ItemHandlerHelper.insertItemStacked(neighbor, extracted, false);
                    return;
                }
            }
        }
    }
    // --- NBT & Client Sync ---
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", inventory.serializeNBT(registries));
        tag.putLong("Energy", energyStorage.getLongEnergyStored());
        tag.putString("RedstoneMode", redstoneMode.name());
        tag.putBoolean("AutoInput", autoInput);
        tag.putBoolean("AutoOutput", autoOutput);
        CompoundTag sidesTag = new CompoundTag();
        for (RelativeSide side : RelativeSide.values()) {
            sidesTag.putString(side.name(), getSideMode(side).name());
        }
        tag.put("SideModes", sidesTag);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Inventory")) {
            CompoundTag invTag = tag.getCompound("Inventory").copy();
            if (invTag.getInt("Size") < inventory.getSlots()) {
                invTag.putInt("Size", inventory.getSlots());
            }
            inventory.deserializeNBT(registries, invTag);
        }
        recalculateStats();
        if (tag.contains("Energy")) {
            energyStorage.setEnergy(tag.getLong("Energy"));
        }
        if (tag.contains("RedstoneMode")) {
            redstoneMode = RedstoneMode.valueOf(tag.getString("RedstoneMode"));
        }
        if (tag.contains("AutoInput")) {
            autoInput = tag.getBoolean("AutoInput");
        }
        if (tag.contains("AutoOutput")) {
            autoOutput = tag.getBoolean("AutoOutput");
        }
        if (tag.contains("SideModes")) {
            CompoundTag sidesTag = tag.getCompound("SideModes");
            for (RelativeSide side : RelativeSide.values()) {
                if (sidesTag.contains(side.name())) {
                    sideModes.put(side, SideMode.valueOf(sidesTag.getString(side.name())));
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
    // --- 64-Bit Long Forge Energy Storage (Safely Clamped to Integer.MAX_VALUE for IEnergyStorage) ---
    public static class CustomMachineEnergy implements IEnergyStorage {
        private long energy;
        private long capacity;
        private long maxReceive;
        private long maxExtract;
        private final boolean canReceiveEnergy;
        private final boolean canExtractEnergy;
        public CustomMachineEnergy(long capacity, long maxReceive, long maxExtract) {
            this.capacity = Math.max(1L, capacity);
            this.maxReceive = Math.max(0L, maxReceive);
            this.maxExtract = Math.max(0L, maxExtract);
            this.canReceiveEnergy = maxReceive > 0L;
            this.canExtractEnergy = maxExtract > 0L;
        }
        public void setCapacityAndTransfer(long newCapacity, long newTransfer) {
            this.capacity = Math.max(1L, newCapacity);
            this.maxReceive = canReceiveEnergy ? Math.max(1L, newTransfer) : 0L;
            this.maxExtract = canExtractEnergy ? Math.max(1L, newTransfer) : 0L;
            if (this.energy > this.capacity) {
                this.energy = this.capacity;
            }
        }
        public long getLongEnergyStored() { return energy; }
        public long getLongMaxEnergyStored() { return capacity; }
        public long getLongMaxTransfer() { return Math.max(maxReceive, maxExtract); }
        public int getCurrentMaxTransfer() { return (int) Math.min(Integer.MAX_VALUE, getLongMaxTransfer()); }
        public void setEnergy(long energy) {
            this.energy = Math.max(0L, Math.min(this.capacity, energy));
        }
        public long addEnergyInternal(long amount) {
            long added = Math.min(capacity - energy, amount);
            energy += added;
            return added;
        }
        public boolean consumeEnergyInternal(long amount) {
            if (energy < amount) return false;
            energy -= amount;
            return true;
        }
        @Override
        public int receiveEnergy(int toReceive, boolean simulate) {
            if (!canReceive() || toReceive <= 0) return 0;
            long accepted = Math.min(capacity - energy, Math.min(maxReceive, (long) toReceive));
            if (!simulate && accepted > 0L) {
                energy += accepted;
            }
            return (int) Math.min(Integer.MAX_VALUE, accepted);
        }
        @Override
        public int extractEnergy(int toExtract, boolean simulate) {
            if (!canExtract() || toExtract <= 0) return 0;
            long extracted = Math.min(energy, Math.min(maxExtract, (long) toExtract));
            if (!simulate && extracted > 0L) {
                energy -= extracted;
            }
            return (int) Math.min(Integer.MAX_VALUE, extracted);
        }
        @Override
        public int getEnergyStored() {
            return (int) Math.min(Integer.MAX_VALUE, energy);
        }
        @Override
        public int getMaxEnergyStored() {
            return (int) Math.min(Integer.MAX_VALUE, capacity);
        }
        @Override
        public boolean canExtract() {
            return canExtractEnergy && maxExtract > 0L;
        }
        @Override
        public boolean canReceive() {
            return canReceiveEnergy && maxReceive > 0L;
        }

    }
}