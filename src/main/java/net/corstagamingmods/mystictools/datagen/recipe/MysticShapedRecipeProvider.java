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
        //Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_HOE.get())
                .pattern("TT ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_AXE.get())
                .pattern("TT ")
                .pattern("TS ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_SHOVEL.get())
                .pattern(" T ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_SWORD.get())
                .pattern(" T ")
                .pattern(" T ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_PICKAXE.get())
                .pattern("TTT")
                .pattern(" T ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_HOE.get())
                .pattern("BB ")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', ItemsRegister.BRONZE_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_AXE.get())
                .pattern("BB ")
                .pattern("BS ")
                .pattern(" S ")
                .define('B', ItemsRegister.BRONZE_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_SHOVEL.get())
                .pattern(" B ")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', ItemsRegister.BRONZE_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_SWORD.get())
                .pattern(" B ")
                .pattern(" B ")
                .pattern(" S ")
                .define('B', ItemsRegister.BRONZE_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_PICKAXE.get())
                .pattern("BBB")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', ItemsRegister.BRONZE_INGOT.get())
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);
        //Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_HELMET.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("   ")
                .define('T', ItemsRegister.TIN_INGOT.get()).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_CHESTPLATE.get())
                .pattern("T T")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.TIN_INGOT.get()).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_LEGGINGS.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("T T")
                .define('T', ItemsRegister.TIN_INGOT.get()).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_BOOTS.get())
                .pattern("T T")
                .pattern("T T")
                .pattern("   ")
                .define('T', ItemsRegister.TIN_INGOT.get()).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_HELMET.get())
                .pattern("BBB")
                .pattern("B B")
                .pattern("   ")
                .define('B', ItemsRegister.BRONZE_INGOT.get()).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_CHESTPLATE.get())
                .pattern("B B")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ItemsRegister.BRONZE_INGOT.get()).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_LEGGINGS.get())
                .pattern("BBB")
                .pattern("B B")
                .pattern("B B")
                .define('B', ItemsRegister.BRONZE_INGOT.get()).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_BOOTS.get())
                .pattern("B B")
                .pattern("B B")
                .pattern("   ")
                .define('B', ItemsRegister.BRONZE_INGOT.get()).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);
        //Woods
//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.BLOODWOOD_WOOD.get(), 3)
//                .pattern("BB ")
//                .pattern("BB ")
//                .pattern("   ")
//                .define('B', BlockRegister.BLOODWOOD_LOG.get()).unlockedBy("has_bloodwood_log",
//                        has(BlockRegister.BLOODWOOD_LOG)).save(recipeOutput);
//
//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.BOW_ELDER_WOOD.get(), 3)
//                .pattern("BB ")
//                .pattern("BB ")
//                .pattern("   ")
//                .define('B', BlockRegister.BOW_ELDER_LOG.get()).unlockedBy("has_bow_elder_log",
//                        has(BlockRegister.BOW_ELDER_LOG)).save(recipeOutput);
//
//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.PURPLE_HEART_WOOD.get(), 3)
//                .pattern("PP ")
//                .pattern("PP ")
//                .pattern("   ")
//                .define('P', BlockRegister.PURPLE_HEART_LOG.get()).unlockedBy("has_purple_heart_log",
//                        has(BlockRegister.PURPLE_HEART_LOG)).save(recipeOutput);
//
//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.ENCHANTED_MYSTIC_WOOD.get(), 3)
//                .pattern("EE ")
//                .pattern("EE ")
//                .pattern("   ")
//                .define('E', BlockRegister.ENCHANTED_MYSTIC_LOG.get()).unlockedBy("has_enchanted_mystic_log",
//                        has(BlockRegister.ENCHANTED_MYSTIC_LOG)).save(recipeOutput);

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
