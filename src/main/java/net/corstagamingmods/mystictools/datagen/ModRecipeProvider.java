package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        List<ItemLike> TIN_SMELTABLES = List.of(ItemsRegister.RAW_TIN,
                BlockRegister.TIN_ORE, BlockRegister.DEEPSLATE_TIN_ORE, ItemsRegister.TIN_DUST);
        List<ItemLike> BRONZE_SMELTABLES = List.of(ItemsRegister.BRONZE_DUST);
        List<ItemLike> COPPER_SMELTABLES = List.of(ItemsRegister.COPPER_DUST);
        List<ItemLike> MYSTIC_DUST_SMELTABLES = List.of(ItemsRegister.MYSTIC_DUST);

//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks(or)ModItems.RESULT.get())
//                .pattern("TTT")
//                .pattern("TTT")
//                .pattern("TTT")
//                .define('T', ModItems.(INGREDIENT FOR "T").get())
//                .unlockedBy("has_ADVANCEMENT", has(ModItems(Or)ModBlocks.(UNKNOWN))).save(recipeOutput, "mystictools:custom_recipe_name");

//        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems(Or)ModBlocks.RESULT.get(), amount))
//                .requires(ModBlocks(Or)ModItems.INGREDIENT)
//                .unlockedBy("has_ADVANCEMENT", has(ModBlocks(Or)ModItems.UNKNOWN)).save(recipeOutput, "mystictools:custom_recipe_name);

        //Shaped
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.TIN_BLOCK.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.RAW_TIN_BLOCK.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.RAW_TIN.get())
                .unlockedBy("has_raw_tin", has(ItemsRegister.RAW_TIN))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.RED_COAL_BLOCK.get())
                .pattern("RRR")
                .pattern("RRR")
                .pattern("RRR")
                .define('R', ItemsRegister.RED_COAL.get())
                .unlockedBy("has_red_coal", has(ItemsRegister.RED_COAL))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegister.BRONZE_BLOCK.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ItemsRegister.BRONZE_INGOT.get())
                .unlockedBy("has_bronze_ingot", has(ItemsRegister.BRONZE_INGOT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ItemsRegister.BRONZE_NUGGET.get())
                .unlockedBy("has_bronze_nugget", has(ItemsRegister.BRONZE_NUGGET))
                .save(recipeOutput, "mystictools:bronze_ingot_from_bronze_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.TIN_NUGGET.get())
                .unlockedBy("has_tin_nugget", has(ItemsRegister.TIN_NUGGET))
                .save(recipeOutput, "mystictools:tin_ingot_from_tin_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_HOE.get())
                .pattern("TT ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_AXE.get())
                .pattern("TT ")
                .pattern("TS ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_SHOVEL.get())
                .pattern(" T ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_SWORD.get())
                .pattern(" T ")
                .pattern(" T ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_PICKAXE.get())
                .pattern("TTT")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_HELMET.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("   ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_CHESTPLATE.get())
                .pattern("T T")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_LEGGINGS.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("T T")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_BOOTS.get())
                .pattern("T T")
                .pattern("T T")
                .pattern("   ")
                .define('T', ItemsRegister.TIN_INGOT.get())
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT))
                .save(recipeOutput);

        //Shapeless
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 9)
                .requires(BlockRegister.TIN_BLOCK)
                .unlockedBy("has_tin_block", has(BlockRegister.TIN_BLOCK)).
                save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.TIN_NUGGET.get(), 9)
                .requires(ItemsRegister.TIN_INGOT)
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT)).
                save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_COAL.get(), 9)
                .requires(BlockRegister.RED_COAL_BLOCK)
                .unlockedBy("has_red_coal_block", has(BlockRegister.RED_COAL_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RAW_TIN.get(), 9)
                .requires(BlockRegister.RAW_TIN_BLOCK)
                .unlockedBy("has_raw_tin_block", has(BlockRegister.RAW_TIN_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 9)
                .requires(BlockRegister.BRONZE_BLOCK)
                .unlockedBy("has_bronze_block", has(BlockRegister.BRONZE_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.BRONZE_NUGGET.get(), 9)
                .requires(ItemsRegister.BRONZE_INGOT)
                .unlockedBy("has_bronze_ingot", has(ItemsRegister.BRONZE_INGOT))
                .save(recipeOutput);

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

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.BRONZE_DUST.get(), 2)
                .requires(ItemsRegister.TIN_DUST)
                .requires(ItemsRegister.COPPER_DUST)
                .requires(ItemsRegister.COPPER_DUST)
                .requires(ItemsRegister.COPPER_DUST)
                .unlockedBy("has_bronze_dust", has(ItemsRegister.BRONZE_DUST))
                .save(recipeOutput);

        //Smelting
        oreSmelting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 0.25f, 200, "tin_ingot");
        oreBlasting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 0.25f, 100, "tin_ingot");
        oreSmelting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_DUST.get(), 0.25f, 200, "tin_ingot");
        oreBlasting(recipeOutput, TIN_SMELTABLES, RecipeCategory.MISC, ItemsRegister.TIN_DUST.get(), 0.25f, 100, "tin_ingot");
        oreSmelting(recipeOutput, BRONZE_SMELTABLES, RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 0.25f, 200, "bronze_ingot");
        oreBlasting(recipeOutput, BRONZE_SMELTABLES, RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 0.25f, 100, "bronze_ingot");
        oreSmelting(recipeOutput, COPPER_SMELTABLES, RecipeCategory.MISC, Items.COPPER_INGOT, 0.25f, 200, "copper_ingot");
        oreBlasting(recipeOutput, COPPER_SMELTABLES, RecipeCategory.MISC, Items.COPPER_INGOT, 0.25f, 100, "copper_ingot");
        oreSmelting(recipeOutput, MYSTIC_DUST_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_GEM, 1f, 6400, "mystic_gem");
        oreBlasting(recipeOutput, MYSTIC_DUST_SMELTABLES, RecipeCategory.MISC, ItemsRegister.MYSTIC_GEM, 1f, 3200, "mystic_gem");

        //Smithing Table
        trimSmithing(recipeOutput, ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get(), ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic"));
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