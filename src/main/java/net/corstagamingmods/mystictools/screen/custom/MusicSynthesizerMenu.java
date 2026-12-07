package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

import java.util.List;

public class MusicSynthesizerMenu extends AbstractContainerMenu {

    public final MusicSynthesizerBlockEntity blockEntity;
    private final ContainerData data;

    public MusicSynthesizerMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()), new SimpleContainerData(6));
    }

    public MusicSynthesizerMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.MUSIC_SYNTHESIZER_MENU.get(), containerId);
        this.blockEntity = (MusicSynthesizerBlockEntity) entity;
        this.data = data;
        this.addDataSlots(data);

        // Slot 0: Blank Disc Input (Moved to Left)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, MusicSynthesizerBlockEntity.BLANK_DISC_SLOT, 28, 20) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(ItemsRegister.BLANK_DISC.get());
            }
        });

        // Slot 1: Synthesized Disc Output (Moved to Left, below Input)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, MusicSynthesizerBlockEntity.OUTPUT_SLOT, 28, 52) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        // Player Inventory (Slots 2..28) & Hotbar (Slots 29..37)
        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col != 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    public int getProgress() { return data.get(0); }
    public int getMaxProgress() { return data.get(1); }
    public long getEnergyStored() { return ((long) data.get(3) << 32) | (data.get(2) & 0xFFFFFFFFL); }
    public long getMaxEnergyStored() { return ((long) data.get(5) << 32) | (data.get(4) & 0xFFFFFFFFL); }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        List<Item> discs = MusicSynthesizerBlockEntity.getAllSynthesizableDiscs();
        if (id >= 0 && id < discs.size()) {
            String rl = BuiltInRegistries.ITEM.getKey(discs.get(id)).toString();
            blockEntity.setSelectedDiscId(rl);
            return true;
        }
        return super.clickMenuButton(player, id);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < 2) {
            if (!this.moveItemStackTo(stack, 2, 38, true)) return ItemStack.EMPTY;
        } else if (stack.is(ItemsRegister.BLANK_DISC.get())) {
            if (!this.moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY;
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
                player, BlocksRegister.MUSIC_SYNTHESIZER.get());
    }
}
