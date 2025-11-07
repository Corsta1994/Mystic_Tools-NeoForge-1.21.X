package net.corstagamingmods.mystictools.datagen.recipe;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class MysticTrimRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MysticTrimRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        trimSmithing(recipeOutput, ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get(), ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic"));

    }
}
