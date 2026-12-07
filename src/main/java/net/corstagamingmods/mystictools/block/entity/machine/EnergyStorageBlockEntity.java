package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.EnergyStorageMenu;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.stream.IntStream;

public class EnergyStorageBlockEntity extends AbstractMachineBlockEntity {
    public static final int ITEM_SLOT = 0;
    public static final IntegerProperty FILL_LEVEL = IntegerProperty.create("fill_level", 0, 5);

    public enum CellTier {
        BASIC(1, "block.mystictools.energy_storage_cell", CustomBlockEntities.ENERGY_STORAGE_BE::get,
                MachinesConfig.ENERGY_CELL_BASE_CAPACITY::get, MachinesConfig.ENERGY_CELL_BASE_MAX_TRANSFER::get, false),
        RED_STEEL(2, "block.mystictools.red_steel_energy_cell", CustomBlockEntities.RED_STEEL_ENERGY_CELL_BE::get,
                MachinesConfig.RED_STEEL_CELL_CAPACITY::get, MachinesConfig.RED_STEEL_CELL_MAX_TRANSFER::get, false),
        MYSTIC(3, "block.mystictools.mystic_energy_cell", CustomBlockEntities.MYSTIC_ENERGY_CELL_BE::get,
                MachinesConfig.MYSTIC_CELL_CAPACITY::get, MachinesConfig.MYSTIC_CELL_MAX_TRANSFER::get, false),
        MYTHIC(4, "block.mystictools.mythic_energy_cell", CustomBlockEntities.MYTHIC_ENERGY_CELL_BE::get,
                MachinesConfig.MYTHIC_CELL_CAPACITY::get, MachinesConfig.MYTHIC_CELL_MAX_TRANSFER::get, false),
        CREATIVE(0, "block.mystictools.creative_energy_cell", CustomBlockEntities.CREATIVE_ENERGY_CELL_BE::get,
                MachinesConfig.CREATIVE_ENERGY_TRANSFER::get, MachinesConfig.CREATIVE_ENERGY_TRANSFER::get, true);

        public final int upgradeSlots;
        public final String translationKey;
        public final Supplier<BlockEntityType<EnergyStorageBlockEntity>> beType;
        public final LongSupplier baseCapacity;
        public final LongSupplier baseTransfer;
        public final boolean isCreative;

        CellTier(int upgradeSlots, String translationKey, Supplier<BlockEntityType<EnergyStorageBlockEntity>> beType,
                 LongSupplier baseCapacity, LongSupplier baseTransfer, boolean isCreative) {
            this.upgradeSlots = upgradeSlots;
            this.translationKey = translationKey;
            this.beType = beType;
            this.baseCapacity = baseCapacity;
            this.baseTransfer = baseTransfer;
            this.isCreative = isCreative;
        }
    }

    private final CellTier tier;
    private boolean dischargeMode = false;
    private long lastEnergyStored = 0L;
    private long netFePerTick = 0L;

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            long stored = energyStorage.getLongEnergyStored();
            long max = energyStorage.getLongMaxEnergyStored();
            return switch (index) {
                case 0 -> (int) stored;
                case 1 -> (int) (stored >>> 32);
                case 2 -> (int) max;
                case 3 -> (int) (max >>> 32);
                case 4 -> (int) netFePerTick;
                case 5 -> (int) (netFePerTick >>> 32);
                case 6 -> dischargeMode ? 1 : 0;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            if (index == 6) dischargeMode = (value == 1);
        }

        @Override
        public int getCount() {
            return 7;
        }
    };

    public EnergyStorageBlockEntity(BlockPos pos, BlockState state, CellTier tier) {
        super(
                tier.beType.get(),
                pos,
                state,
                1 + tier.upgradeSlots,
                IntStream.rangeClosed(1, tier.upgradeSlots).toArray(),
                tier.baseCapacity.getAsLong(),
                tier.baseTransfer.getAsLong(),
                tier.baseTransfer.getAsLong()
        );
        this.tier = tier;
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);

        if (tier.isCreative) {
            energyStorage.setEnergy(energyStorage.getLongMaxEnergyStored());
            sideModes.put(RelativeSide.TOP, SideMode.OUTPUT);
            sideModes.put(RelativeSide.LEFT, SideMode.OUTPUT);
            sideModes.put(RelativeSide.RIGHT, SideMode.OUTPUT);
            sideModes.put(RelativeSide.FRONT, SideMode.OUTPUT);
            sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
            sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
        }
    }

    public CellTier getTier() { return tier; }
    public int getUpgradeSlotCount() { return tier.upgradeSlots; }
    public boolean isCreative() { return tier.isCreative; }
    public boolean isDischargeMode() { return dischargeMode; }

    public void toggleDischargeMode() {
        this.dischargeMode = !this.dischargeMode;
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    @Override
    public void recalculateStats() {
        if (tier == null) return;
        if (tier.isCreative) {
            long cap = MachinesConfig.CREATIVE_ENERGY_TRANSFER.get();
            energyStorage.setCapacityAndTransfer(cap, cap);
            energyStorage.setEnergy(cap);
            return;
        }

        int capUpgrades = getUpgradeCount(MachineUpgradeItem.Type.CAPACITY);
        double capMult = 1.0 + (capUpgrades * MachinesConfig.ENERGY_CELL_CAPACITY_UPGRADE_MULTIPLIER.get());
        double transferMult = 1.0 + (capUpgrades * MachinesConfig.ENERGY_CELL_TRANSFER_UPGRADE_MULTIPLIER.get());

        long newCapacity = Math.max(1L, Math.round(tier.baseCapacity.getAsLong() * capMult));
        long newTransfer = Math.max(1L, Math.round(tier.baseTransfer.getAsLong() * transferMult));
        energyStorage.setCapacityAndTransfer(newCapacity, newTransfer);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, EnergyStorageBlockEntity cell) {
        boolean dirty = false;
        if (state.hasProperty(net.corstagamingmods.mystictools.block.custom.EnergyStorageBlock.FILL_LEVEL)) {
            long cap = Math.max(1L, cell.energyStorage.getLongMaxEnergyStored());
            long stored = cell.energyStorage.getLongEnergyStored();
            int targetLevel = (stored <= 0L) ? 0 : (int) Math.max(1L, Math.min(5L, (stored * 5L) / cap));
            if (state.getValue(net.corstagamingmods.mystictools.block.custom.EnergyStorageBlock.FILL_LEVEL) != targetLevel) {
                level.setBlock(pos, state.setValue(net.corstagamingmods.mystictools.block.custom.EnergyStorageBlock.FILL_LEVEL, targetLevel), 3);
            }
        }



        // Creative Cell keeps its internal buffer permanently full
        if (cell.tier.isCreative) {
            cell.energyStorage.setEnergy(cell.energyStorage.getLongMaxEnergyStored());
        }

        if (cell.dischargeMode) {
            if (cell.dischargeItemInSlot(ITEM_SLOT)) {
                dirty = true;
            }
        } else {
            if (cell.chargeItemInSlot(ITEM_SLOT)) {
                dirty = true;
            }
        }

        if (cell.tier.isCreative) {
            cell.energyStorage.setEnergy(cell.energyStorage.getLongMaxEnergyStored());
        }

        if (cell.canRunWithRedstone()) {
            cell.pushEnergyToNeighbors();
        }

        if (cell.tier.isCreative) {
            cell.energyStorage.setEnergy(cell.energyStorage.getLongMaxEnergyStored());
        }

        if (level.getGameTime() % 8 == 0) {
            if (cell.autoInput) cell.pullItemsFromNeighbors();
            if (cell.autoOutput) cell.pushItemsToNeighbors();
        }

        long currentEnergy = cell.energyStorage.getLongEnergyStored();
        cell.netFePerTick = cell.tier.isCreative ? 0L : (currentEnergy - cell.lastEnergyStored);
        cell.lastEnergyStored = currentEnergy;

        if (dirty) cell.setChanged();
    }
    @Override
    protected boolean allowDuplicateUpgradeTypes() {
        return true;
    }

    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot >= 1 && slot <= tier.upgradeSlots) {
            return stack.getItem() instanceof MachineUpgradeItem upg && upg.getType() == MachineUpgradeItem.Type.CAPACITY;
        }
        if (slot == ITEM_SLOT) {
            return stack.getCapability(Capabilities.EnergyStorage.ITEM) != null;
        }
        return false;
    }

    @Override
    protected Set<Integer> getInputSlots() { return Set.of(ITEM_SLOT); }

    @Override
    protected Set<Integer> getOutputSlots() {
        ItemStack stack = inventory.getStackInSlot(ITEM_SLOT);
        if (stack.isEmpty()) return Set.of();
        IEnergyStorage itemEnergy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (itemEnergy == null) return Set.of(ITEM_SLOT);

        boolean finished = dischargeMode
                ? itemEnergy.getEnergyStored() <= 0
                : itemEnergy.getEnergyStored() >= itemEnergy.getMaxEnergyStored();
        return finished ? Set.of(ITEM_SLOT) : Set.of();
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
        return Component.translatable(tier.translationKey);
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new EnergyStorageMenu(containerId, playerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("DischargeMode", dischargeMode);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("DischargeMode")) {
            dischargeMode = tag.getBoolean("DischargeMode");
        }
        lastEnergyStored = energyStorage.getLongEnergyStored();
    }
}