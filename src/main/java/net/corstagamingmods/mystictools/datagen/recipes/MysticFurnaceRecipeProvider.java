package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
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
        List<ItemLike> TIN_SMELTABLES = List.of(
                ItemsRegister.RAW_TIN,
                ItemsRegister.TIN_DUST,
                BlocksRegister.TIN_ORE,
                BlocksRegister.DEEPSLATE_TIN_ORE);
        List<ItemLike> BRONZE_SMELTABLES = List.of(
                ItemsRegister.BRONZE_DUST);
        List<ItemLike> IRON_SMELTABLES = List.of(
                ItemsRegister.IRON_DUST);
        List<ItemLike> GOLD_SMELTABLES = List.of(
                ItemsRegister.GOLD_DUST);
        List<ItemLike> COPPER_SMELTABLES = List.of(
                ItemsRegister.COPPER_DUST);
        List<ItemLike> MYSTIC_DIAMOND_SMELTABLES = List.of(
                ItemsRegister.MYSTIC_DIAMOND);
        List<ItemLike> STEEL_SMELTABLES = List.of(
                ItemsRegister.STEEL_COMPOUND);
        List<ItemLike> RED_STEEL_SMELTABLES = List.of(
                ItemsRegister.RED_STEEL_COMPOUND);
        List<ItemLike> MYSTIC_STEEL_SMELTABLES = List.of(
                ItemsRegister.MYSTIC_STEEL_COMPOUND);
        List<ItemLike> STEEL_INGOT_SMELTABLES = List.of(
                ItemsRegister.STEEL_DUST);
        List<ItemLike> RED_STEEL_INGOT_SMELTABLES = List.of(
                ItemsRegister.RED_STEEL_DUST);
        List<ItemLike> MYSTIC_STEEL_INGOT_SMELTABLES = List.of(
                ItemsRegister.MYSTIC_STEEL_DUST);
        List<ItemLike> RED_COAL_SMELTABLES = List.of(
                BlocksRegister.RED_COAL_ORE,
                BlocksRegister.DEEPSLATE_RED_COAL_ORE);
        List<ItemLike> MYSTIC_SMELTABLES = List.of(
                BlocksRegister.END_MYSTIC_ORE,
                BlocksRegister.NETHER_MYSTIC_ORE);
        List<ItemLike> EXPERIENCE_SMELTABLES = List.of(
                BlocksRegister.EXPERIENCE_ORE,
                BlocksRegister.DEEPSLATE_EXPERIENCE_ORE,
                BlocksRegister.NETHER_EXPERIENCE_ORE,
                BlocksRegister.END_EXPERIENCE_ORE);
        List<ItemLike> CARBON_BLOB_SMELTABLES = List.of(
                ItemsRegister.CARBON_BLOB);

        oreSmelting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 0.25f, 200, "tin_ingot");
        oreBlasting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 0.25f, 100, "tin_ingot");
        oreSmelting(recipeOutput, IRON_SMELTABLES, RecipeCategory.MISC, Items.IRON_INGOT, 0.25f, 200, "iron_ingot");
        oreBlasting(recipeOutput, IRON_SMELTABLES, RecipeCategory.MISC, Items.IRON_INGOT, 0.25f, 100, "iron_ingot");
        oreSmelting(recipeOutput, GOLD_SMELTABLES, RecipeCategory.MISC, Items.GOLD_INGOT, 0.25f, 200, "gold_ingot");
        oreBlasting(recipeOutput, GOLD_SMELTABLES, RecipeCategory.MISC, Items.GOLD_INGOT, 0.25f, 100, "gold_ingot");
        oreSmelting(recipeOutput, BRONZE_SMELTABLES, RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 0.25f, 200, "bronze_ingot");
        oreBlasting(recipeOutput, BRONZE_SMELTABLES, RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 0.25f, 100, "bronze_ingot");
        oreSmelting(recipeOutput, COPPER_SMELTABLES, RecipeCategory.MISC, Items.COPPER_INGOT, 0.25f, 200, "copper_ingot");
        oreBlasting(recipeOutput, COPPER_SMELTABLES, RecipeCategory.MISC, Items.COPPER_INGOT, 0.25f, 100, "copper_ingot");
        oreSmelting(recipeOutput, STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.STEEL_INGOT, 1, 400, "steel_ingot");
        oreBlasting(recipeOutput, STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.STEEL_INGOT, 1, 200, "steel_ingot");
        oreSmelting(recipeOutput, RED_STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT, 5f, 400, "red_steel_ingot");
        oreBlasting(recipeOutput, RED_STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT, 5f, 200, "red_steel_ingot");
        oreSmelting(recipeOutput, MYSTIC_STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT, 100f, 800, "mystic_steel_ingot");
        oreBlasting(recipeOutput, MYSTIC_STEEL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT, 100f, 400, "mystic_steel_ingot");
        oreSmelting(recipeOutput, MYSTIC_DIAMOND_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_GEM, 5f, 6400, "mystic_gem");
        oreBlasting(recipeOutput, MYSTIC_DIAMOND_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_GEM, 5f, 3200, "mystic_gem");
        oreSmelting(recipeOutput, STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.STEEL_INGOT, 0.25f, 200, "steel_ingot");
        oreBlasting(recipeOutput, STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.STEEL_INGOT, 0.25f, 100, "steel_ingot");
        oreSmelting(recipeOutput, RED_STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT, 0.25f, 200, "red_steel_ingot");
        oreBlasting(recipeOutput, RED_STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT, 0.25f, 100, "red_steel_ingot");
        oreSmelting(recipeOutput, MYSTIC_STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT, 0.25f, 200, "mystic_steel_ingot");
        oreBlasting(recipeOutput, MYSTIC_STEEL_INGOT_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT, 0.25f, 100, "mystic_steel_ingot");
        oreSmelting(recipeOutput, RED_COAL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_COAL, 0.25f, 200, "red_coal");
        oreBlasting(recipeOutput, RED_COAL_SMELTABLES, RecipeCategory.MISC, ItemsRegister.RED_COAL, 0.25f, 100, "red_coal");
        oreSmelting(recipeOutput, MYSTIC_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_DUST, 0.25f, 200, "mystic_dust");
        oreBlasting(recipeOutput, MYSTIC_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_DUST, 0.25f, 100, "mystic_dust");
        oreSmelting(recipeOutput, EXPERIENCE_SMELTABLES, RecipeCategory.MISC, ItemsRegister.EXPERIENCE_ITEM, 0.25f, 200, "experience");
        oreBlasting(recipeOutput, EXPERIENCE_SMELTABLES, RecipeCategory.MISC, ItemsRegister.EXPERIENCE_ITEM, 0.25f, 100, "experience");
        oreSmelting(recipeOutput, CARBON_BLOB_SMELTABLES, RecipeCategory.MISC, ItemsRegister.DISC_FRAGMENT, 0.25f, 200, "carbon_blob");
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
