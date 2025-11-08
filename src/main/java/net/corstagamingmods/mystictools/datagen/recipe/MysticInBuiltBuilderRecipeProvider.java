package net.corstagamingmods.mystictools.datagen.recipe;

import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class MysticInBuiltBuilderRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MysticInBuiltBuilderRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        woodFromLogs(recipeOutput, BlockRegister.BLOODWOOD_WOOD.get(), BlockRegister.BLOODWOOD_LOG.get());
        woodFromLogs(recipeOutput, BlockRegister.BOW_ELDER_WOOD.get(), BlockRegister.BOW_ELDER_LOG.get());
        woodFromLogs(recipeOutput, BlockRegister.PURPLE_HEART_WOOD.get(), BlockRegister.PURPLE_HEART_LOG.get());
        woodFromLogs(recipeOutput, BlockRegister.ENCHANTED_MYSTIC_WOOD.get(), BlockRegister.ENCHANTED_MYSTIC_LOG.get());

        stairBuilder(BlockRegister.BLOODWOOD_STAIRS.get(), Ingredient.of(BlockRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlockRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        stairBuilder(BlockRegister.BOW_ELDER_STAIRS.get(), Ingredient.of(BlockRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlockRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        stairBuilder(BlockRegister.PURPLE_HEART_STAIRS.get(), Ingredient.of(BlockRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlockRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        stairBuilder(BlockRegister.ENCHANTED_MYSTIC_STAIRS.get(), Ingredient.of(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlockRegister.BLOODWOOD_SLAB.get(), Ingredient.of(BlockRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlockRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlockRegister.BOW_ELDER_SLAB.get(), Ingredient.of(BlockRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlockRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlockRegister.PURPLE_HEART_SLAB.get(), Ingredient.of(BlockRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlockRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlockRegister.ENCHANTED_MYSTIC_SLAB.get(), Ingredient.of(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);

        buttonBuilder(BlockRegister.BLOODWOOD_BUTTON.get(), Ingredient.of(BlockRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlockRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        buttonBuilder(BlockRegister.BOW_ELDER_BUTTON.get(), Ingredient.of(BlockRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlockRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        buttonBuilder(BlockRegister.PURPLE_HEART_BUTTON.get(), Ingredient.of(BlockRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlockRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        buttonBuilder(BlockRegister.ENCHANTED_MYSTIC_BUTTON.get(), Ingredient.of(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);

        pressurePlateBuilder(RecipeCategory.REDSTONE, BlockRegister.BLOODWOOD_PRESSURE_PLATE.get(), Ingredient.of(BlockRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlockRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        pressurePlateBuilder(RecipeCategory.REDSTONE, BlockRegister.BOW_ELDER_PRESSURE_PLATE.get(), Ingredient.of(BlockRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlockRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        pressurePlateBuilder(RecipeCategory.REDSTONE, BlockRegister.PURPLE_HEART_PRESSURE_PLATE.get(), Ingredient.of(BlockRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlockRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        pressurePlateBuilder(RecipeCategory.REDSTONE, BlockRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE.get(), Ingredient.of(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);

        fenceBuilder(BlockRegister.BLOODWOOD_FENCE.get(), Ingredient.of(BlockRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlockRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        fenceBuilder(BlockRegister.BOW_ELDER_FENCE.get(), Ingredient.of(BlockRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlockRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        fenceBuilder(BlockRegister.PURPLE_HEART_FENCE.get(), Ingredient.of(BlockRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlockRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        fenceBuilder(BlockRegister.ENCHANTED_MYSTIC_FENCE.get(), Ingredient.of(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);

        fenceGateBuilder(BlockRegister.BLOODWOOD_FENCE_GATE.get(), Ingredient.of(BlockRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlockRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        fenceGateBuilder(BlockRegister.BOW_ELDER_FENCE_GATE.get(), Ingredient.of(BlockRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlockRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        fenceGateBuilder(BlockRegister.PURPLE_HEART_FENCE_GATE.get(), Ingredient.of(BlockRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlockRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        fenceGateBuilder(BlockRegister.ENCHANTED_MYSTIC_FENCE_GATE.get(), Ingredient.of(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);

        doorBuilder(BlockRegister.BLOODWOOD_DOOR.get(), Ingredient.of(BlockRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlockRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        doorBuilder(BlockRegister.BOW_ELDER_DOOR.get(), Ingredient.of(BlockRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlockRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        doorBuilder(BlockRegister.PURPLE_HEART_DOOR.get(), Ingredient.of(BlockRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlockRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        doorBuilder(BlockRegister.ENCHANTED_MYSTIC_DOOR.get(), Ingredient.of(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);

        trapdoorBuilder(BlockRegister.BLOODWOOD_TRAPDOOR.get(), Ingredient.of(BlockRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlockRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        trapdoorBuilder(BlockRegister.BOW_ELDER_TRAPDOOR.get(), Ingredient.of(BlockRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlockRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        trapdoorBuilder(BlockRegister.PURPLE_HEART_TRAPDOOR.get(), Ingredient.of(BlockRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlockRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        trapdoorBuilder(BlockRegister.ENCHANTED_MYSTIC_TRAPDOOR.get(), Ingredient.of(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlockRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);

    }
}
