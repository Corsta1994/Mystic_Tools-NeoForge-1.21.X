package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class MysticInBuiltBuilderRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MysticInBuiltBuilderRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        woodFromLogs(recipeOutput, BlocksRegister.BLOODWOOD_WOOD.get(), BlocksRegister.BLOODWOOD_LOG.get());
        woodFromLogs(recipeOutput, BlocksRegister.BOW_ELDER_WOOD.get(), BlocksRegister.BOW_ELDER_LOG.get());
        woodFromLogs(recipeOutput, BlocksRegister.PURPLE_HEART_WOOD.get(), BlocksRegister.PURPLE_HEART_LOG.get());
        woodFromLogs(recipeOutput, BlocksRegister.ENCHANTED_MYSTIC_WOOD.get(), BlocksRegister.ENCHANTED_MYSTIC_LOG.get());

        stairBuilder(BlocksRegister.BLOODWOOD_STAIRS.get(), Ingredient.of(BlocksRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlocksRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        stairBuilder(BlocksRegister.BOW_ELDER_STAIRS.get(), Ingredient.of(BlocksRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlocksRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        stairBuilder(BlocksRegister.PURPLE_HEART_STAIRS.get(), Ingredient.of(BlocksRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlocksRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        stairBuilder(BlocksRegister.ENCHANTED_MYSTIC_STAIRS.get(), Ingredient.of(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);
        stairBuilder(BlocksRegister.ANIMATED_RAINBOW_STAIRS.get(), Ingredient.of(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).group("test_block")
                .unlockedBy("has_test_block", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).save(recipeOutput);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksRegister.BLOODWOOD_SLAB.get(), Ingredient.of(BlocksRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlocksRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksRegister.BOW_ELDER_SLAB.get(), Ingredient.of(BlocksRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlocksRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksRegister.PURPLE_HEART_SLAB.get(), Ingredient.of(BlocksRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlocksRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksRegister.ENCHANTED_MYSTIC_SLAB.get(), Ingredient.of(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksRegister.ANIMATED_RAINBOW_SLAB.get(), Ingredient.of(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).group("test_block")
                .unlockedBy("has_test_block", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).save(recipeOutput);


        buttonBuilder(BlocksRegister.BLOODWOOD_BUTTON.get(), Ingredient.of(BlocksRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlocksRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        buttonBuilder(BlocksRegister.BOW_ELDER_BUTTON.get(), Ingredient.of(BlocksRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlocksRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        buttonBuilder(BlocksRegister.PURPLE_HEART_BUTTON.get(), Ingredient.of(BlocksRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlocksRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        buttonBuilder(BlocksRegister.ENCHANTED_MYSTIC_BUTTON.get(), Ingredient.of(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);
        buttonBuilder(BlocksRegister.ANIMATED_RAINBOW_BUTTON.get(), Ingredient.of(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).group("test_block")
                .unlockedBy("has_test_block", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).save(recipeOutput);

        pressurePlateBuilder(RecipeCategory.REDSTONE, BlocksRegister.BLOODWOOD_PRESSURE_PLATE.get(), Ingredient.of(BlocksRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlocksRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        pressurePlateBuilder(RecipeCategory.REDSTONE, BlocksRegister.BOW_ELDER_PRESSURE_PLATE.get(), Ingredient.of(BlocksRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlocksRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        pressurePlateBuilder(RecipeCategory.REDSTONE, BlocksRegister.PURPLE_HEART_PRESSURE_PLATE.get(), Ingredient.of(BlocksRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlocksRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        pressurePlateBuilder(RecipeCategory.REDSTONE, BlocksRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE.get(), Ingredient.of(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);
        pressurePlateBuilder(RecipeCategory.REDSTONE, BlocksRegister.ANIMATED_RAINBOW_PRESSURE_PLATE.get(), Ingredient.of(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).group("test_block")
                .unlockedBy("has_test_block", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).save(recipeOutput);

        fenceBuilder(BlocksRegister.BLOODWOOD_FENCE.get(), Ingredient.of(BlocksRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlocksRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        fenceBuilder(BlocksRegister.BOW_ELDER_FENCE.get(), Ingredient.of(BlocksRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlocksRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        fenceBuilder(BlocksRegister.PURPLE_HEART_FENCE.get(), Ingredient.of(BlocksRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlocksRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        fenceBuilder(BlocksRegister.ENCHANTED_MYSTIC_FENCE.get(), Ingredient.of(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);
        fenceBuilder(BlocksRegister.ANIMATED_RAINBOW_FENCE.get(), Ingredient.of(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).group("test_block")
                .unlockedBy("has_test_block", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).save(recipeOutput);

        fenceGateBuilder(BlocksRegister.BLOODWOOD_FENCE_GATE.get(), Ingredient.of(BlocksRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlocksRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        fenceGateBuilder(BlocksRegister.BOW_ELDER_FENCE_GATE.get(), Ingredient.of(BlocksRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlocksRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        fenceGateBuilder(BlocksRegister.PURPLE_HEART_FENCE_GATE.get(), Ingredient.of(BlocksRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlocksRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        fenceGateBuilder(BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE.get(), Ingredient.of(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);
        fenceGateBuilder(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE.get(), Ingredient.of(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).group("test_block")
                .unlockedBy("has_test_block", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).save(recipeOutput);

        doorBuilder(BlocksRegister.BLOODWOOD_DOOR.get(), Ingredient.of(BlocksRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlocksRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        doorBuilder(BlocksRegister.BOW_ELDER_DOOR.get(), Ingredient.of(BlocksRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlocksRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        doorBuilder(BlocksRegister.PURPLE_HEART_DOOR.get(), Ingredient.of(BlocksRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlocksRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        doorBuilder(BlocksRegister.ENCHANTED_MYSTIC_DOOR.get(), Ingredient.of(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);
        doorBuilder(BlocksRegister.ANIMATED_RAINBOW_DOOR.get(), Ingredient.of(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).group("test_block")
                .unlockedBy("has_test_block", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).save(recipeOutput);

        trapdoorBuilder(BlocksRegister.BLOODWOOD_TRAPDOOR.get(), Ingredient.of(BlocksRegister.BLOODWOOD_PLANKS)).group("bloodwood")
                .unlockedBy("has_bloodwood_planks", has(BlocksRegister.BLOODWOOD_PLANKS)).save(recipeOutput);
        trapdoorBuilder(BlocksRegister.BOW_ELDER_TRAPDOOR.get(), Ingredient.of(BlocksRegister.BOW_ELDER_PLANKS)).group("bow_elder")
                .unlockedBy("has_bow_elder_planks", has(BlocksRegister.BOW_ELDER_PLANKS)).save(recipeOutput);
        trapdoorBuilder(BlocksRegister.PURPLE_HEART_TRAPDOOR.get(), Ingredient.of(BlocksRegister.PURPLE_HEART_PLANKS)).group("purple_heart")
                .unlockedBy("has_purple_heart_planks", has(BlocksRegister.PURPLE_HEART_PLANKS)).save(recipeOutput);
        trapdoorBuilder(BlocksRegister.ENCHANTED_MYSTIC_TRAPDOOR.get(), Ingredient.of(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).group("enchanted_mystic")
                .unlockedBy("has_enchanted_mystic_planks", has(BlocksRegister.ENCHANTED_MYSTIC_PLANKS)).save(recipeOutput);
        trapdoorBuilder(BlocksRegister.ANIMATED_RAINBOW_TRAPDOOR.get(), Ingredient.of(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).group("test_block")
                .unlockedBy("has_test_block", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK)).save(recipeOutput);

    }
}
