package net.corstagamingmods.mystictools.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.neoforged.neoforge.fluids.FluidStack;

public record AltarInfusionRecipeInput(
        ItemStack centerItem,
        ItemStack[] pedestalItems,
        FluidStack[] availableFluids,
        boolean hasCrystalLink
) implements RecipeInput {

    @Override
    public ItemStack getItem(int index) {
        if (index == 0) return centerItem;
        int pIdx = index - 1;
        return (pIdx >= 0 && pIdx <= pedestalItems.length - 1) ? pedestalItems[pIdx] : ItemStack.EMPTY;
    }

    @Override
    public int size() {
        return 1 + pedestalItems.length;
    }

    @Override
    public boolean isEmpty() {
        return centerItem.isEmpty();
    }
}
