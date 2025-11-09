package net.corstagamingmods.mystictools.datagen.recipe;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class MysticFurnaceRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MysticFurnaceRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        List<ItemLike> TIN_SMELTABLES = List.of(ItemsRegister.RAW_TIN, BlockRegister.TIN_ORE, BlockRegister.DEEPSLATE_TIN_ORE, ItemsRegister.TIN_DUST);
        List<ItemLike> BRONZE_SMELTABLES = List.of(ItemsRegister.BRONZE_DUST);
        List<ItemLike> COPPER_SMELTABLES = List.of(ItemsRegister.COPPER_DUST);
        List<ItemLike> MYSTIC_DUST_SMELTABLES = List.of(ItemsRegister.MYSTIC_DUST);
        List<ItemLike> STEEL_SMELTABLES = List.of(ItemsRegister.STEEL_COMPOUND);
        List<ItemLike> RED_STEEL_SMELTABLES = List.of(ItemsRegister.RED_STEEL_COMPOUND);
        List<ItemLike> MYSTIC_STEEL_SMELTABLES = List.of(ItemsRegister.MYSTIC_STEEL_COMPOUND);
        List<ItemLike> STEEL_INGOT_SMELTABLES = List.of(ItemsRegister.STEEL_DUST);
        List<ItemLike> RED_STEEL_INGOT_SMELTABLES = List.of(ItemsRegister.RED_STEEL_DUST);
        List<ItemLike> MYSTIC_STEEL_INGOT_SMELTABLES = List.of(ItemsRegister.MYSTIC_STEEL_DUST);

        oreSmelting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 0.25f, 200, "tin_ingot");
        oreBlasting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 0.25f, 100, "tin_ingot");
        oreSmelting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_DUST.get(), 0.25f, 200, "tin_ingot");
        oreBlasting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_DUST.get(), 0.25f, 100, "tin_ingot");
        oreSmelting(recipeOutput, BRONZE_SMELTABLES, RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 0.25f, 200, "bronze_ingot");
        oreBlasting(recipeOutput, BRONZE_SMELTABLES, RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 0.25f, 100, "bronze_ingot");
        oreSmelting(recipeOutput, COPPER_SMELTABLES, RecipeCategory.MISC, Items.COPPER_INGOT, 0.25f, 200, "copper_ingot");
        oreBlasting(recipeOutput, COPPER_SMELTABLES, RecipeCategory.MISC, Items.COPPER_INGOT, 0.25f, 100, "copper_ingot");
        oreSmelting(recipeOutput, STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.STEEL_INGOT, 1, 400, "steel_ingot");
        oreBlasting(recipeOutput, STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.STEEL_INGOT, 1, 200, "steel_ingot");
        oreSmelting(recipeOutput, RED_STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT, 5f, 6400, "red_steel_ingot");
        oreBlasting(recipeOutput, RED_STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT, 5f, 3200, "red_steel_ingot");
        oreSmelting(recipeOutput, MYSTIC_STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT, 100f, 204800, "mystic_steel_ingot");
        oreBlasting(recipeOutput, MYSTIC_STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT, 100f, 102400, "mystic_steel_ingot");
        oreSmelting(recipeOutput, MYSTIC_DUST_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_GEM, 5f, 6400, "mystic_gem");
        oreBlasting(recipeOutput, MYSTIC_DUST_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_GEM, 5f, 3200, "mystic_gem");
        oreSmelting(recipeOutput, STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.STEEL_INGOT, 0.25f, 200, "steel_ingot");
        oreBlasting(recipeOutput, STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.STEEL_INGOT, 0.25f, 100, "steel_ingot");
        oreSmelting(recipeOutput, RED_STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT, 0.25f, 200, "red_steel_ingot");
        oreBlasting(recipeOutput, RED_STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT, 0.25f, 100, "red_steel_ingot");
        oreSmelting(recipeOutput, MYSTIC_STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT, 0.25f, 200, "mystic_steel_ingot");
        oreBlasting(recipeOutput, MYSTIC_STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT, 0.25f, 100, "mystic_steel_ingot");
    }
    protected static void oreSmelting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static <T extends AbstractCookingRecipe> void oreCooking(RecipeOutput recipeOutput, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> factory,
                                                                       List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(recipeOutput, MysticTools.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }
}
