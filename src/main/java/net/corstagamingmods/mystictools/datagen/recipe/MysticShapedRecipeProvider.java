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
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class MysticShapedRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MysticShapedRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Blocks
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.TIN_BLOCK.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.TIN_INGOT.get()).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.RAW_TIN_BLOCK.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.RAW_TIN.get()).unlockedBy("has_raw_tin",
                        has(ItemsRegister.RAW_TIN)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.RED_COAL_BLOCK.get())
                .pattern("RRR")
                .pattern("RRR")
                .pattern("RRR")
                .define('R', ItemsRegister.RED_COAL.get()).unlockedBy("has_red_coal",
                        has(ItemsRegister.RED_COAL)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.BRONZE_BLOCK.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ItemsRegister.BRONZE_INGOT.get()).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);
        //Ingots
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ItemsRegister.BRONZE_NUGGET.get()).unlockedBy("has_bronze_nugget",
                        has(ItemsRegister.BRONZE_NUGGET)).save(recipeOutput, "mystictools:bronze_ingot_from_bronze_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.TIN_NUGGET.get()).unlockedBy("has_tin_nugget",
                        has(ItemsRegister.TIN_NUGGET)).save(recipeOutput, "mystictools:tin_ingot_from_tin_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_COMPOUND.get())
                .pattern("CCC")
                .pattern("CIC")
                .pattern("CCC")
                .define('C', ItemsRegister.COAL_DUST.get())
                .define('I', Items.IRON_INGOT)
                                .unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.COAL_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_COMPOUND.get())
                .pattern("CCC")
                .pattern("CIC")
                .pattern("CCC")
                .define('C', ItemsRegister.RED_COAL_DUST.get())
                .define('I', ItemsRegister.STEEL_INGOT)
                                .unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.RED_COAL_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_COMPOUND.get())
                .pattern("CCC")
                .pattern("CIC")
                .pattern("CCC")
                .define('C', ItemsRegister.MYSTIC_DUST.get())
                .define('I', ItemsRegister.RED_STEEL_INGOT)
                                .unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.MYSTIC_DUST)).save(recipeOutput);
    }
}
