package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.DiscRackBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

public class DiscRackMenu extends AbstractContainerMenu {

    public final DiscRackBlockEntity blockEntity;

    public DiscRackMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public DiscRackMenu(int containerId, Inventory playerInv, BlockEntity entity) {
        super(CustomMenuTypes.DISC_RACK_MENU.get(), containerId);
        this.blockEntity = (DiscRackBlockEntity) entity;

        // 2x8 Disc Shelf Grid (16 Slots matching the in-world 2x8 rack!)
        for (int row = 0; row != 2; row++) {
            for (int col = 0; col != 8; col++) {
                int slotIdx = row * 8 + col;
                this.addSlot(new SlotItemHandler(blockEntity.inventory, slotIdx, 17 + col * 18, 20 + row * 20) {
                    @Override public boolean mayPlace(ItemStack stack) { return MusicSynthesizerBlockEntity.isValidTargetDisc(stack.getItem()); }
                    @Override public int getMaxStackSize() { return 1; }
                });
            }
        }

        // Player Inventory & Hotbar
        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 72 + row * 18));
            }
        }
        for (int col = 0; col != 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 130));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < 16) {
            if (!this.moveItemStackTo(stack, 16, 52, true)) return ItemStack.EMPTY;
        } else if (MusicSynthesizerBlockEntity.isValidTargetDisc(stack.getItem())) {
            if (!this.moveItemStackTo(stack, 0, 16, false)) return ItemStack.EMPTY;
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
                player, BlocksRegister.DISC_RACK.get());
    }

}
