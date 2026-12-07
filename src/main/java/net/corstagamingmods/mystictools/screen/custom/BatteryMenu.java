package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.custom.BatteryItem;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class BatteryMenu extends AbstractContainerMenu {
    public final int batterySlotIndex;
    public final ItemStack batteryStack;
    public final int upgradeSlotCount;
    public final int upgradeRows;
    private final ItemStackHandler upgradeHandler;
    private final Inventory playerInventory;
    private int clientEnabled = 0;


    public BatteryMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(containerId, inv, extraData.readInt());
    }

    public BatteryMenu(int containerId, Inventory inv, int batterySlotIndex) {
        super(CustomMenuTypes.BATTERY_MENU.get(), containerId);
        this.batterySlotIndex = batterySlotIndex;
        this.batteryStack = inv.getItem(batterySlotIndex);
        this.upgradeHandler = BatteryItem.getUpgradeInventory(this.batteryStack, inv.player.registryAccess());
        this.upgradeSlotCount = this.upgradeHandler.getSlots();
        this.upgradeRows = (int) Math.ceil(upgradeSlotCount / 4.0);
        this.playerInventory = inv;
        this.clientEnabled = BatteryItem.isEnabled(this.batteryStack) ? 1 : 0;

        this.addDataSlot(new net.minecraft.world.inventory.DataSlot() {
            @Override
            public int get() {
                return BatteryItem.isEnabled(getBatteryStack()) ? 1 : 0;
            }

            @Override
            public void set(int value) {
                clientEnabled = value;
                BatteryItem.setEnabled(getBatteryStack(), value == 1);
            }
        });

        // Arrange slots in rows of up to 4 columns
        for (int i = 0; i < upgradeSlotCount; i++) {
            int row = i / 4;
            int col = i % 4;
            int colsInThisRow = Math.min(4, upgradeSlotCount - row * 4);
            int rowWidth = colsInThisRow * 18 + (colsInThisRow - 1) * 4;
            int startX = (176 - rowWidth) / 2;

            this.addSlot(new SlotItemHandler(upgradeHandler, i, startX + col * 22, 34 + row * 20));
        }

        int extraY = (upgradeRows - 1) * 20;
        addPlayerInventory(inv, 84 + extraY);
        addPlayerHotbar(inv, 142 + extraY);
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId >= 0 && slotId < slots.size()) {
            Slot slot = slots.get(slotId);
            if (slot.container == player.getInventory() && slot.getSlotIndex() == batterySlotIndex) {
                return;
            }
        }
        if (clickType == ClickType.SWAP && button == batterySlotIndex) {
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copy = sourceStack.copy();

        if (index < upgradeSlotCount) {
            if (!moveItemStackTo(sourceStack, upgradeSlotCount, upgradeSlotCount + 36, true)) return ItemStack.EMPTY;
        } else if (sourceStack.getItem() instanceof MachineUpgradeItem upg && upg.getType() == MachineUpgradeItem.Type.CAPACITY) {
            if (!moveItemStackTo(sourceStack, 0, upgradeSlotCount, false)) return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty()) sourceSlot.set(ItemStack.EMPTY);
        else sourceSlot.setChanged();
        return copy;
    }
    public ItemStack getBatteryStack() {
        return playerInventory.getItem(batterySlotIndex);
    }
    // Add getter in BatteryMenu.java:
    public boolean isBatteryEnabled() {
        return clientEnabled == 1;
    }

    @Override
    public boolean stillValid(Player player) {
        return player.getInventory().getItem(batterySlotIndex).getItem() instanceof BatteryItem;
    }

    private void addPlayerInventory(Inventory inv, int startY) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(inv, col + row * 9 + 9, 8 + col * 18, startY + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory inv, int startY) {
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(inv, col, 8 + col * 18, startY));
        }
    }
}
