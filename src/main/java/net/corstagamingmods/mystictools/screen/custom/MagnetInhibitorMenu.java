package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.ArcaneMagnetInhibitorBlockEntity;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class MagnetInhibitorMenu extends AbstractContainerMenu {

    public final ArcaneMagnetInhibitorBlockEntity blockEntity;
    private final ContainerData data;

    public MagnetInhibitorMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()), new SimpleContainerData(4));
    }

    public MagnetInhibitorMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.MAGNET_INHIBITOR_MENU.get(), containerId);
        this.blockEntity = (ArcaneMagnetInhibitorBlockEntity) entity;
        this.data = data;
        this.addDataSlots(data);

        // 2 Upgrade Slots (Pipe Filter Expansion Upgrade)
        for (int i = 0; i < 2; i++) {
            this.addSlot(new Slot(blockEntity.upgradeContainer, i, 152, 22 + i * 20) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.is(ItemsRegister.PIPE_FILTER_EXPANSION_UPGRADE.get());
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }
            });
        }

        // 27 Ghost Filter Slots
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                final int idx = row * 9 + col;
                this.addSlot(new Slot(blockEntity.filterContainer, idx, 8 + col * 18, 68 + row * 18) {
                    @Override public boolean mayPlace(ItemStack stack) { return false; }
                    @Override public boolean mayPickup(Player p) { return false; }
                    @Override public boolean isActive() { return idx < getUnlockedSlots(); }
                });
            }
        }

        // Player Inventory & Hotbar
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 136 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 194));
        }
    }

    public int getRadius() { return data.get(0); }
    public boolean isWhitelist() { return data.get(1) == 1; }
    public int getRedstoneMode() { return data.get(2); }
    public int getUnlockedSlots() { return Math.max(9, data.get(3)); }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId >= 2 && slotId < 29) {
            int filterIdx = slotId - 2;
            if (filterIdx < getUnlockedSlots()) {
                ItemStack carried = getCarried();
                if (carried.isEmpty() || button == 1) {
                    blockEntity.filterContainer.setItem(filterIdx, ItemStack.EMPTY);
                } else {
                    blockEntity.filterContainer.setItem(filterIdx, carried.copyWithCount(1));
                }
            }
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < 2) {
            if (!this.moveItemStackTo(stack, 29, 65, true)) return ItemStack.EMPTY;
        } else if (index >= 29 && stack.is(ItemsRegister.PIPE_FILTER_EXPANSION_UPGRADE.get())) {
            if (!this.moveItemStackTo(stack, 0, 2, false)) return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player, BlocksRegister.ARCANE_MAGNET_INHIBITOR.get());
    }
}
