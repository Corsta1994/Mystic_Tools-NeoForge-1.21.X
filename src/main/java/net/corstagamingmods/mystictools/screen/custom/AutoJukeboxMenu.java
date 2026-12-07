package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity;
import net.corstagamingmods.mystictools.item.custom.BatteryItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

public class AutoJukeboxMenu extends AbstractContainerMenu {

    public final AutoJukeboxBlockEntity blockEntity;
    private final ContainerData data;

    public AutoJukeboxMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()), new SimpleContainerData(9));
    }

    public AutoJukeboxMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.AUTO_JUKEBOX_MENU.get(), containerId);
        this.blockEntity = (AutoJukeboxBlockEntity) entity;
        this.data = data;
        this.addDataSlots(data);

        // Slots 0..26: 3x9 Music Disc Queue Grid
        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                int idx = row * 9 + col;
                this.addSlot(new SlotItemHandler(blockEntity.inventory, idx, 26 + col * 18, 18 + row * 18) {
                    @Override
                    public boolean mayPlace(ItemStack stack) {
                        return MusicSynthesizerBlockEntity.isValidTargetDisc(stack.getItem());
                    }

                    @Override
                    public int getMaxStackSize() {
                        return 1;
                    }
                });
            }
        }

        // Slot 27: Single Battery Power Slot (Top-Right, accepts any Mystic Tools Battery including Creative)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, AutoJukeboxBlockEntity.BATTERY_SLOT, 192, 18) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof BatteryItem;
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });

        // Player Inventory (Slots 28..54) & Hotbar (Slots 55..63) centered in 216px width
        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 28 + col * 18, 102 + row * 18));
            }
        }
        for (int col = 0; col != 9; col++) {
            this.addSlot(new Slot(playerInv, col, 28 + col * 18, 160));
        }
    }

    public int getPlayMode() { return data.get(0); }
    public boolean isPlaying() { return data.get(1) == 1; }
    public int getVolumePercent() { return data.get(2); }
    public int getCurrentSlot() { return data.get(3); }
    public int getSpeakerCount() { return data.get(4); }
    public long getEnergyStored() { return ((long) data.get(6) << 32) | (data.get(5) & 0xFFFFFFFFL); }
    public long getMaxEnergyStored() { return ((long) data.get(8) << 32) | (data.get(7) & 0xFFFFFFFFL); }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        switch (id) {
            case 0 -> blockEntity.previousTrack();
            case 1 -> blockEntity.togglePlaying();
            case 2 -> blockEntity.nextTrack();
            case 3 -> blockEntity.cyclePlayMode();
            case 4 -> blockEntity.setVolumePercent(blockEntity.getVolumePercent() - 10);
            case 5 -> blockEntity.setVolumePercent(blockEntity.getVolumePercent() + 10);
            default -> { return false; }
        }
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index <= 27) {
            if (!this.moveItemStackTo(stack, 28, 64, true)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof BatteryItem) {
            if (!this.moveItemStackTo(stack, 27, 28, false)) return ItemStack.EMPTY;
        } else if (MusicSynthesizerBlockEntity.isValidTargetDisc(stack.getItem())) {
            if (!this.moveItemStackTo(stack, 0, 27, false)) return ItemStack.EMPTY;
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
                player, BlocksRegister.AUTO_JUKEBOX.get());
    }
}
