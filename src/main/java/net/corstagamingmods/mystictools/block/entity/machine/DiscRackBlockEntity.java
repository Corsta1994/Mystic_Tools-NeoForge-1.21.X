package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public class DiscRackBlockEntity extends BlockEntity implements net.minecraft.world.MenuProvider {

    public final ItemStackHandler inventory = new ItemStackHandler(16) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (level != null && !level.isClientSide()) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return MusicSynthesizerBlockEntity.isValidTargetDisc(stack.getItem());
        }

        @Override
        public int getSlotLimit(int slot) {
            return 1;
        }
    };

    public DiscRackBlockEntity(BlockPos pos, BlockState state) {
        super(CustomBlockEntities.DISC_RACK_BE.get(), pos, state);
    }

    public boolean insertDisc(ItemStack stack) {
        for (int i = 0; i != 16; i++) {
            if (inventory.getStackInSlot(i).isEmpty()) {
                inventory.setStackInSlot(i, stack.split(1));
                return true;
            }
        }
        return false;
    }

    public ItemStack extractLastDisc() {
        for (int i = 15; i >= 0; i--) {
            ItemStack cur = inventory.getStackInSlot(i);
            if (!cur.isEmpty()) {
                inventory.setStackInSlot(i, ItemStack.EMPTY);
                return cur;
            }
        }
        return ItemStack.EMPTY;
    }

    public int getFilledCount() {
        int count = 0;
        for (int i = 0; i != 16; i++) {
            if (!inventory.getStackInSlot(i).isEmpty()) count++;
        }
        return count;
    }

    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(16);
        for (int i = 0; i != 16; i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Items", inventory.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Items")) inventory.deserializeNBT(registries, tag.getCompound("Items"));
    }

    @Override public CompoundTag getUpdateTag(HolderLookup.Provider registries) { return saveWithoutMetadata(registries); }
    @Override public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }

    @Override
    public net.minecraft.network.chat.Component getDisplayName() {
        return net.minecraft.network.chat.Component.translatable("block.mystictools.disc_rack");
    }

    @Override
    public @Nullable net.minecraft.world.inventory.AbstractContainerMenu createMenu(
            int containerId, net.minecraft.world.entity.player.Inventory playerInventory, net.minecraft.world.entity.player.Player player) {
        return new net.corstagamingmods.mystictools.screen.custom.DiscRackMenu(containerId, playerInventory, this);
    }
}
