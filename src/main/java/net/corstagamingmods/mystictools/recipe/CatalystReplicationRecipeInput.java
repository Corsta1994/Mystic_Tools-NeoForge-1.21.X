package net.corstagamingmods.mystictools.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.neoforged.neoforge.fluids.FluidStack;

public record CatalystReplicationRecipeInput(
        ItemStack coreItem,
        ItemStack[] gridItems,
        FluidStack tankFluid
) implements RecipeInput {

    @Override
    public ItemStack getItem(int index) {
        if (index == 0) return coreItem;
        int gridIdx = index - 1;
        return (gridIdx >= 0 && gridIdx <= gridItems.length - 1) ? gridItems[gridIdx] : ItemStack.EMPTY;
    }

    @Override
    public int size() {
        return 10;
    }

    @Override
    public boolean isEmpty() {
        return coreItem.isEmpty();
    }
}
