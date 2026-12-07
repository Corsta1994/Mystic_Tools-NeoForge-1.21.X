package net.corstagamingmods.mystictools.recipe;

import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.corstagamingmods.mystictools.component.ModDataComponents;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraft.world.level.Level;

public class FlightRingChargeRecipe extends CustomRecipe {
    public static final RecipeSerializer<FlightRingChargeRecipe> SERIALIZER =
            new SimpleCraftingRecipeSerializer<>(FlightRingChargeRecipe::new);

    public FlightRingChargeRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        if (!CuriosCompat.isLoaded() || CuriosAndUtilityConfig.FLIGHT_RING_MODE.get() != CuriosAndUtilityConfig.FlightRingMode.ENERGY) {
            return false;
        }

        ItemStack ringStack = ItemStack.EMPTY;
        int fuelCount = 0;

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }

            if (stack.is(CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING.get())) {
                if (!ringStack.isEmpty()) {
                    return false;
                }
                ringStack = stack;
            } else if (getFuelValue(stack) > 0) {
                fuelCount++;
            } else {
                return false;
            }
        }

        if (ringStack.isEmpty() || fuelCount == 0) {
            return false;
        }

        int currentEnergy = ringStack.getOrDefault(ModDataComponents.ENERGY, 0);
        int capacity = CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_CAPACITY.get();
        return currentEnergy < capacity;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        ItemStack ringStack = ItemStack.EMPTY;
        int addedEnergy = 0;

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }

            if (stack.is(CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING.get())) {
                ringStack = stack.copy();
            } else {
                addedEnergy += getFuelValue(stack);
            }
        }

        if (ringStack.isEmpty() || addedEnergy <= 0) {
            return ItemStack.EMPTY;
        }

        int currentEnergy = ringStack.getOrDefault(ModDataComponents.ENERGY, 0);
        int capacity = CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_CAPACITY.get();
        int finalEnergy = Math.min(capacity, currentEnergy + addedEnergy);

        ringStack.set(ModDataComponents.ENERGY, finalEnergy);
        return ringStack;
    }

    private int getFuelValue(ItemStack stack) {
        if (stack.is(ModTags.Items.FLIGHT_RING_FUEL_HIGH)) {
            return CuriosAndUtilityConfig.FLIGHT_RING_FUEL_HIGH_FE.get();
        }
        if (stack.is(ModTags.Items.FLIGHT_RING_FUEL_MEDIUM)) {
            return CuriosAndUtilityConfig.FLIGHT_RING_FUEL_MEDIUM_FE.get();
        }
        if (stack.is(ModTags.Items.FLIGHT_RING_FUEL_LOW)) {
            return CuriosAndUtilityConfig.FLIGHT_RING_FUEL_LOW_FE.get();
        }
        return 0;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return SERIALIZER;
    }
}
