package net.corstagamingmods.mystictools.datagen.recipe;

import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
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
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.TIN_INGOT.get())
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.RAW_TIN_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.RAW_TIN.get())
                .unlockedBy("has_raw_tin", has(ItemsRegister.RAW_TIN)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.RED_COAL_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.RED_COAL.get())
                .unlockedBy("has_red_coal", has(ItemsRegister.RED_COAL)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.BRONZE_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.BRONZE_INGOT.get())
                .unlockedBy("has_bronze_ingot", has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.STEEL_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.STEEL_INGOT.get())
                .unlockedBy("has_steel_ingot", has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.RED_STEEL_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.RED_STEEL_INGOT.get())
                .unlockedBy("has_red_steel_ingot", has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .unlockedBy("has_mystic_steel_ingot", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);
        //Ingots
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.BRONZE_NUGGET.get())
                .unlockedBy("has_bronze_nugget", has(ItemsRegister.BRONZE_NUGGET)).save(recipeOutput, "mystictools:bronze_ingot_from_bronze_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.TIN_NUGGET.get())
                .unlockedBy("has_tin_nugget", has(ItemsRegister.TIN_NUGGET)).save(recipeOutput, "mystictools:tin_ingot_from_tin_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.STEEL_NUGGET.get())
                .unlockedBy("has_steel_nugget", has(ItemsRegister.STEEL_NUGGET)).save(recipeOutput, "mystictools:steel_ingot_from_steel_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.RED_STEEL_NUGGET.get())
                .unlockedBy("has_red_steel_nugget", has(ItemsRegister.RED_STEEL_NUGGET)).save(recipeOutput, "mystictools:red_steel_ingot_from_red_steel_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', ItemsRegister.MYSTIC_STEEL_NUGGET.get())
                .unlockedBy("has_mystic_steel_nugget", has(ItemsRegister.MYSTIC_STEEL_NUGGET)).save(recipeOutput, "mystictools:mystic_steel_ingot_from_mystic_steel_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_COMPOUND.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', ItemsRegister.COAL_DUST.get()).define('B', ItemsRegister.IRON_DUST)
                .unlockedBy("has_bronze_ingot", has(ItemsRegister.COAL_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_COMPOUND.get())
                .pattern("CAC").pattern("ABA").pattern("CAC")
                .define('A', ItemsRegister.RED_COAL_DUST.get())
                .define('B', ItemsRegister.STEEL_INGOT)
                .define('C', Items.NETHERITE_INGOT)
                .unlockedBy("has_bronze_ingot", has(ItemsRegister.RED_COAL_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_COMPOUND.get())
                .pattern("CAC").pattern("ABA").pattern("CAC")
                .define('A', ItemsRegister.MYSTIC_DUST.get())
                .define('B', ItemsRegister.RED_STEEL_INGOT)
                .define('C', Items.NETHER_STAR)
                .unlockedBy("has_bronze_ingot", has(ItemsRegister.MYSTIC_DUST)).save(recipeOutput);
        //Foods
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.ENCHANTED_MYSTIC_APPLE.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('B', Items.ENCHANTED_GOLDEN_APPLE)
                .unlockedBy("has_mystic_steel_ingot", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_CARROT.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', ItemsRegister.MYSTIC_STEEL_NUGGET.get())
                .define('B', Items.GOLDEN_CARROT)
                .unlockedBy("has_mystic_steel_nugget", has(ItemsRegister.MYSTIC_STEEL_NUGGET)).save(recipeOutput);
        //Misc
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.CARBON_FIBER_INFUSED_STRING.get())
                .pattern(" A ").pattern("ABA").pattern(" A ")
                .define('A', ItemsRegister.COAL_DUST.get())
                .define('B', Items.STRING)
                .unlockedBy("has_coal_dust", has(ItemsRegister.COAL_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_ROD.get())
                .pattern("  A").pattern(" A ").pattern("A  ")
                .define('A', BlockRegister.ENCHANTED_MYSTIC_LOG.get())
                .unlockedBy("has_mystic_log", has(BlockRegister.ENCHANTED_MYSTIC_LOG)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_DIAMOND.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', ItemsRegister.MYSTIC_DUST.get())
                .define('B', Items.DIAMOND)
                .unlockedBy("has_mystic_dust", has(ItemsRegister.MYSTIC_DUST)).save(recipeOutput);
    }
}
