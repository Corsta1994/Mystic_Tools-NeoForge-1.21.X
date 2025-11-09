package net.corstagamingmods.mystictools.datagen.recipe;

import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class MysticShapelessRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MysticShapelessRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Ingot
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RAW_TIN.get(), 9)
                .requires(BlockRegister.RAW_TIN_BLOCK)
                .unlockedBy("has_raw_tin_block", has(BlockRegister.RAW_TIN_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 9)
                .requires(BlockRegister.TIN_BLOCK)
                .unlockedBy("has_tin_block", has(BlockRegister.TIN_BLOCK)).
                save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 9)
                .requires(BlockRegister.BRONZE_BLOCK)
                .unlockedBy("has_bronze_block", has(BlockRegister.BRONZE_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_COAL.get(), 9)
                .requires(BlockRegister.RED_COAL_BLOCK)
                .unlockedBy("has_red_coal_block", has(BlockRegister.RED_COAL_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.STEEL_INGOT.get(), 9)
                .requires(BlockRegister.STEEL_BLOCK)
                .unlockedBy("has_steel_block", has(BlockRegister.STEEL_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT.get(), 9)
                .requires(BlockRegister.RED_STEEL_BLOCK)
                .unlockedBy("has_red_steel_block", has(BlockRegister.RED_STEEL_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT.get(), 9)
                .requires(BlockRegister.MYSTIC_STEEL_BLOCK)
                .unlockedBy("has_mystic_steel_block", has(BlockRegister.MYSTIC_STEEL_BLOCK))
                .save(recipeOutput);
        //Nugget
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.TIN_NUGGET.get(), 9)
                .requires(ItemsRegister.TIN_INGOT)
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT)).
                save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.BRONZE_NUGGET.get(), 9)
                .requires(ItemsRegister.BRONZE_INGOT)
                .unlockedBy("has_bronze_ingot", has(ItemsRegister.BRONZE_INGOT))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.STEEL_NUGGET.get(), 9)
                .requires(ItemsRegister.STEEL_INGOT)
                .unlockedBy("has_steel_ingot", has(ItemsRegister.STEEL_INGOT))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_STEEL_NUGGET.get(), 9)
                .requires(ItemsRegister.RED_STEEL_INGOT)
                .unlockedBy("has_red_steel_ingot", has(ItemsRegister.RED_STEEL_INGOT))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_NUGGET.get(), 9)
                .requires(ItemsRegister.MYSTIC_STEEL_INGOT)
                .unlockedBy("has_mystic_steel_ingot", has(ItemsRegister.MYSTIC_STEEL_INGOT))
                .save(recipeOutput);

        //Seeds
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.CHILLI_SEEDS.get(), 1)
                .requires(ItemsRegister.CHILLI)
                .unlockedBy("has_chilli_seeds", has(ItemsRegister.CHILLI_SEEDS))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.LETTUCE_SEEDS.get(), 1)
                .requires(ItemsRegister.LETTUCE)
                .unlockedBy("has_lettuce_seeds", has(ItemsRegister.LETTUCE_SEEDS))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.PINEAPPLE_SEEDS.get(), 1)
                .requires(ItemsRegister.PINEAPPLE)
                .unlockedBy("has_pineapple_seeds", has(ItemsRegister.PINEAPPLE_SEEDS))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RICE_SEEDS.get(), 1)
                .requires(ItemsRegister.RICE)
                .unlockedBy("has_rice_seeds", has(ItemsRegister.RICE_SEEDS))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.TOMATO_SEEDS.get(), 1)
                .requires(ItemsRegister.TOMATO)
                .unlockedBy("has_tomato_seeds", has(ItemsRegister.TOMATO_SEEDS))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.PEPPER_SEEDS.get(), 1)
                .requires(ItemsRegister.PEPPER)
                .unlockedBy("has_pepper_seeds", has(ItemsRegister.PEPPER_SEEDS))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.COFFEE_BEAN_SEEDS.get(), 1)
                .requires(ItemsRegister.COFFEE_BEAN)
                .unlockedBy("has_coffee_bean_seeds", has(ItemsRegister.COFFEE_BEAN_SEEDS))
                .save(recipeOutput);
        //Foods
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.MYSTIC_APPLE.get(), 1)
                .requires(Items.GOLDEN_APPLE).requires(ItemsRegister.MYSTIC_DUST)
                .unlockedBy("has_mystic_dust", has(ItemsRegister.MYSTIC_DUST))
                .save(recipeOutput);
        //Alloy
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.BRONZE_DUST.get(), 2)
                .requires(ItemsRegister.TIN_DUST).requires(ItemsRegister.COPPER_DUST).requires(ItemsRegister.COPPER_DUST).requires(ItemsRegister.COPPER_DUST)
                .unlockedBy("has_bronze_dust", has(ItemsRegister.BRONZE_DUST))
                .save(recipeOutput);
        //Woods
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.BLOODWOOD_PLANKS.get(), 4)
                .requires(BlockRegister.BLOODWOOD_LOG)
                .unlockedBy("has_bloodwood_log", has(BlockRegister.BLOODWOOD_LOG))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.BLOODWOOD_PLANKS.get(), 4)
                .requires(BlockRegister.BLOODWOOD_WOOD)
                .unlockedBy("has_bloodwood_wood", has(BlockRegister.BLOODWOOD_WOOD))
                .save(recipeOutput, "mystictools:bloodwood_planks_from_bloodwood_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.BLOODWOOD_PLANKS.get(), 4)
                .requires(BlockRegister.STRIPPED_BLOODWOOD_LOG)
                .unlockedBy("has_stripped_bloodwood_log", has(BlockRegister.STRIPPED_BLOODWOOD_LOG))
                .save(recipeOutput, "mystictools:bloodwood_planks_from_stripped_bloodwood_log");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.BLOODWOOD_PLANKS.get(), 4)
                .requires(BlockRegister.STRIPPED_BLOODWOOD_WOOD)
                .unlockedBy("has_stripped_bloodwood_wood", has(BlockRegister.STRIPPED_BLOODWOOD_WOOD))
                .save(recipeOutput, "mystictools:bloodwood_planks_from_stripped_bloodwood_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.BOW_ELDER_PLANKS.get(), 4)
                .requires(BlockRegister.BOW_ELDER_LOG)
                .unlockedBy("has_bow_elder_log", has(BlockRegister.BOW_ELDER_LOG))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.BOW_ELDER_PLANKS.get(), 4)
                .requires(BlockRegister.BOW_ELDER_WOOD)
                .unlockedBy("has_bow_elder_wood", has(BlockRegister.BOW_ELDER_WOOD))
                .save(recipeOutput, "mystictools:bow_elder_planks_from_bow_elder_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.BOW_ELDER_PLANKS.get(), 4)
                .requires(BlockRegister.STRIPPED_BOW_ELDER_LOG)
                .unlockedBy("has_stripped_bow_elder_log", has(BlockRegister.STRIPPED_BOW_ELDER_LOG))
                .save(recipeOutput, "mystictools:bow_elder_planks_from_stripped_bow_elder_log");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.BOW_ELDER_PLANKS.get(), 4)
                .requires(BlockRegister.STRIPPED_BOW_ELDER_WOOD)
                .unlockedBy("has_stripped_bow_elder_wood", has(BlockRegister.STRIPPED_BOW_ELDER_WOOD))
                .save(recipeOutput, "mystictools:bow_elder_planks_from_stripped_bow_elder_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.PURPLE_HEART_PLANKS.get(), 4)
                .requires(BlockRegister.PURPLE_HEART_LOG)
                .unlockedBy("has_purple_heart_log", has(BlockRegister.PURPLE_HEART_LOG))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.PURPLE_HEART_PLANKS.get(), 4)
                .requires(BlockRegister.PURPLE_HEART_WOOD)
                .unlockedBy("has_purple_heart_wood", has(BlockRegister.PURPLE_HEART_WOOD))
                .save(recipeOutput, "mystictools:purple_heart_planks_from_purple_heart_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.PURPLE_HEART_PLANKS.get(), 4)
                .requires(BlockRegister.STRIPPED_PURPLE_HEART_LOG)
                .unlockedBy("has_stripped_purple_heart_log", has(BlockRegister.STRIPPED_PURPLE_HEART_LOG))
                .save(recipeOutput, "mystictools:purple_heart_planks_from_stripped_purple_heart_log");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.PURPLE_HEART_PLANKS.get(), 4)
                .requires(BlockRegister.STRIPPED_PURPLE_HEART_WOOD)
                .unlockedBy("has_stripped_purple_heart_wood", has(BlockRegister.STRIPPED_PURPLE_HEART_WOOD))
                .save(recipeOutput, "mystictools:purple_heart_planks_from_stripped_purple_heart_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.ENCHANTED_MYSTIC_PLANKS.get(), 4)
                .requires(BlockRegister.ENCHANTED_MYSTIC_LOG)
                .unlockedBy("has_enchanted_mystic_log", has(BlockRegister.ENCHANTED_MYSTIC_LOG))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.ENCHANTED_MYSTIC_PLANKS.get(), 4)
                .requires(BlockRegister.ENCHANTED_MYSTIC_WOOD)
                .unlockedBy("has_enchanted_mystic_wood", has(BlockRegister.ENCHANTED_MYSTIC_WOOD))
                .save(recipeOutput, "mystictools:enchanted_mystic_planks_from_enchanted_mystic_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.ENCHANTED_MYSTIC_PLANKS.get(), 4)
                .requires(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG)
                .unlockedBy("has_stripped_enchanted_mystic_log", has(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG))
                .save(recipeOutput, "mystictools:enchanted_mystic_planks_from_stripped_enchanted_mystic_log");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlockRegister.ENCHANTED_MYSTIC_PLANKS.get(), 4)
                .requires(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD)
                .unlockedBy("has_stripped_enchanted_mystic_wood", has(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD))
                .save(recipeOutput, "mystictools:enchanted_mystic_planks_from_stripped_enchanted_mystic_wood");
    }
}
