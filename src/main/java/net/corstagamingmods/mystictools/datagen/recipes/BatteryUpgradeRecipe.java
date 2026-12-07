package net.corstagamingmods.mystictools.recipe;

import com.mojang.serialization.MapCodec;
import net.corstagamingmods.mystictools.item.custom.BatteryItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;

public class BatteryUpgradeRecipe extends ShapedRecipe {

    public BatteryUpgradeRecipe(ShapedRecipe base) {
        super(base.getGroup(), base.category(), base.pattern, base.getResultItem(null), base.showNotification());
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        ItemStack result = super.assemble(input, registries);

        // Find the previous-tier battery in the crafting grid and copy its Energy, Upgrades, and Enabled state!
        for (int i = 0; i < input.size(); i++) {
            ItemStack ingredient = input.getItem(i);
            if (ingredient.getItem() instanceof BatteryItem) {
                CustomData oldData = ingredient.get(DataComponents.CUSTOM_DATA);
                if (oldData != null && !oldData.isEmpty()) {
                    result.set(DataComponents.CUSTOM_DATA, oldData);
                }
                break;
            }
        }
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CustomRecipes.BATTERY_UPGRADE_SERIALIZER.get();
    }

    public static class Serializer implements RecipeSerializer<BatteryUpgradeRecipe> {
        public static final MapCodec<BatteryUpgradeRecipe> CODEC =
                RecipeSerializer.SHAPED_RECIPE.codec().xmap(BatteryUpgradeRecipe::new, r -> r);

        public static final StreamCodec<RegistryFriendlyByteBuf, BatteryUpgradeRecipe> STREAM_CODEC =
                RecipeSerializer.SHAPED_RECIPE.streamCodec().map(BatteryUpgradeRecipe::new, r -> r);

        @Override public MapCodec<BatteryUpgradeRecipe> codec() { return CODEC; }
        @Override public StreamCodec<RegistryFriendlyByteBuf, BatteryUpgradeRecipe> streamCodec() { return STREAM_CODEC; }
    }
}
