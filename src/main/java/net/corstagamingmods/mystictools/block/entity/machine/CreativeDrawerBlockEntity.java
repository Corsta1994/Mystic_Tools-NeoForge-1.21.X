package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.screen.custom.CreativeDrawerMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class CreativeDrawerBlockEntity extends BlockEntity implements MenuProvider {

    private ItemStack coreItem = ItemStack.EMPTY;
    private boolean preserveNbt = true;

    public CreativeDrawerBlockEntity(BlockPos pos, BlockState state) {
        super(CustomBlockEntities.CREATIVE_DRAWER_BE.get(), pos, state);
    }

    public ItemStack getCoreItem() {
        return coreItem;
    }

    public boolean isPreserveNbt() {
        return preserveNbt;
    }

    public void togglePreserveNbt() {
        this.preserveNbt = !this.preserveNbt;
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    /** Produces the output stack respecting Keep NBT vs Fresh Item (with Potion & Enchanted Book bypass) */
    public ItemStack createDispensedStack(int count) {
        if (coreItem.isEmpty()) return ItemStack.EMPTY;
        int safeCount = Math.max(1, Math.min(count, coreItem.getMaxStackSize()));
        boolean isPotionOrBook = coreItem.has(DataComponents.POTION_CONTENTS)
                || coreItem.has(DataComponents.STORED_ENCHANTMENTS)
                || coreItem.is(Items.ENCHANTED_BOOK)
                || coreItem.is(Items.POTION)
                || coreItem.is(Items.SPLASH_POTION)
                || coreItem.is(Items.LINGERING_POTION);

        if (preserveNbt || isPotionOrBook) {
            return coreItem.copyWithCount(safeCount);
        }
        return new ItemStack(coreItem.getItem(), safeCount);
    }

    public void setCoreItem(ItemStack stack) {
        this.coreItem = stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1);
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
        if (!stack.isEmpty()) {
            if (!net.corstagamingmods.mystictools.config.CreativeBlocksConfig.ALLOW_CHANGE_STORED_TYPE.get() && !coreItem.isEmpty()) return;
            if (net.corstagamingmods.mystictools.config.CreativeBlocksConfig.ENFORCE_BLACKLIST_TAGS.get()
                    && stack.is(net.corstagamingmods.mystictools.util.MysticTagRegister.CREATIVE_DRAWER_BLACKLIST)) return;
            if (!stack.getComponentsPatch().isEmpty()
                    && !net.corstagamingmods.mystictools.config.CreativeBlocksConfig.ALLOW_NBT_ITEMS.get()
                    && !stack.is(net.corstagamingmods.mystictools.util.MysticTagRegister.CREATIVE_DRAWER_NBT_WHITELIST)) return;
        } else if (!net.corstagamingmods.mystictools.config.CreativeBlocksConfig.ALLOW_CHANGE_STORED_TYPE.get() && !coreItem.isEmpty()) {
            return;
        }
    }

    public void clearStoredItem() {
        this.coreItem = ItemStack.EMPTY;
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.mystictools.creative_drawer");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new CreativeDrawerMenu(containerId, playerInventory, this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("PreserveNbt", preserveNbt);
        tag.putBoolean("HasStoredItem", !coreItem.isEmpty());
        if (!coreItem.isEmpty()) {
            tag.put("StoredItem", coreItem.save(registries));
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        preserveNbt = !tag.contains("PreserveNbt") || tag.getBoolean("PreserveNbt");
        if (tag.getBoolean("HasStoredItem") && tag.contains("StoredItem")) {
            coreItem = ItemStack.parseOptional(registries, tag.getCompound("StoredItem"));
        } else {
            coreItem = ItemStack.EMPTY;
        }
    }

    @Override public CompoundTag getUpdateTag(HolderLookup.Provider registries) { return saveWithoutMetadata(registries); }
    @Override public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
}
