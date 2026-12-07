package net.corstagamingmods.mystictools.block.entity.machine;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;

import java.util.Set;

public record SidedItemHandler(
        AbstractMachineBlockEntity machine,
        IItemHandler internal,
        SideMode mode,
        Set<Integer> inputSlots
) implements IItemHandler {

    @Override public int getSlots() { return internal.getSlots(); }
    @Override public ItemStack getStackInSlot(int slot) { return internal.getStackInSlot(slot); }
    @Override public int getSlotLimit(int slot) { return internal.getSlotLimit(slot); }
    @Override public boolean isItemValid(int slot, ItemStack stack) { return mode.canInput() && inputSlots.contains(slot) && internal.isItemValid(slot, stack); }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (!mode.canInput() || !inputSlots.contains(slot)) {
            return stack;
        }
        return internal.insertItem(slot, stack, simulate);
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        // Checks dynamically whether this slot is currently allowed to be extracted from
        if (!mode.canOutput() || !machine.canExtractFromSlot(slot, internal.getStackInSlot(slot))) {
            return ItemStack.EMPTY;
        }
        return internal.extractItem(slot, amount, simulate);
    }
}
