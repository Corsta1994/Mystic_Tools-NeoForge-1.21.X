package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.custom.EnergyStorageBlock;
import net.corstagamingmods.mystictools.block.entity.machine.EnergyStorageBlockEntity;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.SlotItemHandler;

public class EnergyStorageMenu extends AbstractContainerMenu {
    public final EnergyStorageBlockEntity blockEntity;
    private final ContainerData data;

    public EnergyStorageMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(containerId, inv, (EnergyStorageBlockEntity) inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(7));
    }

    public EnergyStorageMenu(int containerId, Inventory inv, EnergyStorageBlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.ENERGY_STORAGE_MENU.get(), containerId);
        this.blockEntity = entity;
        this.data = data;

        // Slot 0: Charge/Discharge Item Slot
        this.addSlot(new SlotItemHandler(entity.getSidedItems(null), EnergyStorageBlockEntity.ITEM_SLOT, 44, 35));

        // Slots 1..N: Dynamic Upgrade Slots
        int upgCount = entity.getUpgradeSlotCount();
        int startY = upgCount == 1 ? 35 : (upgCount == 2 ? 25 : (upgCount == 3 ? 16 : 8));
        int stepY = upgCount == 4 ? 18 : 20;
        for (int i = 0; i != upgCount; i++) {
            this.addSlot(new SlotItemHandler(entity.getSidedItems(null), 1 + i, 148, startY + i * stepY));
        }

        addPlayerInventory(inv);
        addPlayerHotbar(inv);
        addDataSlots(data);
    }

    private long getLongFromData(int lowIdx, int highIdx) {
        return ((long) data.get(highIdx) << 32) | (data.get(lowIdx) & 0xFFFFFFFFL);
    }

    public long getEnergyStored() {
        return getLongFromData(0, 1);
    }

    public long getMaxEnergyStored() {
        return Math.max(1L, getLongFromData(2, 3));
    }

    public long getNetFePerTick() {
        return getLongFromData(4, 5);
    }

    public boolean isDischargeMode() {
        return data.get(6) == 1;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copy = sourceStack.copy();

        int totalMachineSlots = 1 + blockEntity.getUpgradeSlotCount();

        if (index != totalMachineSlots && index <= totalMachineSlots - 1) {
            if (!moveItemStackTo(sourceStack, totalMachineSlots, totalMachineSlots + 36, true)) return ItemStack.EMPTY;
        } else if (sourceStack.getItem() instanceof MachineUpgradeItem && blockEntity.getUpgradeSlotCount() != 0) {
            if (!moveItemStackTo(sourceStack, 1, totalMachineSlots, false)) return ItemStack.EMPTY;
        } else {
            if (!moveItemStackTo(sourceStack, 0, 1, false)) return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty()) sourceSlot.set(ItemStack.EMPTY);
        else sourceSlot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        if (blockEntity.getLevel() == null) return false;
        return blockEntity.getLevel().getBlockState(blockEntity.getBlockPos()).getBlock() instanceof EnergyStorageBlock
                && player.distanceToSqr(blockEntity.getBlockPos().getCenter()) <= 64.0;
    }

    private void addPlayerInventory(Inventory inv) {
        for (int row = 0; row != 3; ++row) {
            for (int col = 0; col != 9; ++col) {
                this.addSlot(new Slot(inv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory inv) {
        for (int col = 0; col != 9; ++col) {
            this.addSlot(new Slot(inv, col, 8 + col * 18, 142));
        }
    }
}
