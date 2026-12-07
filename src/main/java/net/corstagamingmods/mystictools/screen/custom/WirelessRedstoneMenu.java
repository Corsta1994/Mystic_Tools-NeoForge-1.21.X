package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.entity.machine.WirelessRedstoneBlockEntity;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class WirelessRedstoneMenu extends AbstractContainerMenu {

    public final WirelessRedstoneBlockEntity blockEntity;

    public WirelessRedstoneMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public WirelessRedstoneMenu(int containerId, Inventory playerInv, BlockEntity entity) {
        super(CustomMenuTypes.WIRELESS_REDSTONE_MENU.get(), containerId);
        this.blockEntity = (WirelessRedstoneBlockEntity) entity;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return blockEntity != null && !blockEntity.isRemoved()
                && player.distanceToSqr(blockEntity.getBlockPos().getX() + 0.5,
                blockEntity.getBlockPos().getY() + 0.5,
                blockEntity.getBlockPos().getZ() + 0.5) <= 64.0;
    }
}
