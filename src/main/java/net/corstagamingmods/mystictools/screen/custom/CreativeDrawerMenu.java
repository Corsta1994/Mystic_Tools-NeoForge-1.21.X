package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.CreativeDrawerBlockEntity;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class CreativeDrawerMenu extends AbstractContainerMenu {

    public final CreativeDrawerBlockEntity blockEntity;
    private final SimpleContainer ghostContainer = new SimpleContainer(1);

    public CreativeDrawerMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public CreativeDrawerMenu(int containerId, Inventory playerInv, BlockEntity entity) {
        super(CustomMenuTypes.CREATIVE_DRAWER_MENU.get(), containerId);
        this.blockEntity = (CreativeDrawerBlockEntity) entity;
        syncGhostSlot();

        // Slot 0: Core / Infinite Template Slot
        this.addSlot(new Slot(ghostContainer, 0, 80, 34) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                if (!stack.isEmpty()) {
                    blockEntity.setCoreItem(stack.copyWithCount(1));
                    syncGhostSlot();
                }
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                blockEntity.clearStoredItem();
                syncGhostSlot();
                return false;
            }
        });

        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col != 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    private void syncGhostSlot() {
        ItemStack core = blockEntity.getCoreItem();
        ghostContainer.setItem(0, core.isEmpty() ? ItemStack.EMPTY : core.copyWithCount(1));
    }

    @Override
    public void broadcastChanges() {
        syncGhostSlot();
        super.broadcastChanges();
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == 0) {
            blockEntity.clearStoredItem();
            syncGhostSlot();
            return true;
        } else if (id == 1) {
            blockEntity.togglePreserveNbt();
            return true;
        }
        return super.clickMenuButton(player, id);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index >= 1 && index < 37) {
            Slot slot = this.slots.get(index);
            if (slot.hasItem()) {
                blockEntity.setCoreItem(slot.getItem().copyWithCount(1));
                syncGhostSlot();
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player, BlocksRegister.CREATIVE_DRAWER.get());
    }
}
