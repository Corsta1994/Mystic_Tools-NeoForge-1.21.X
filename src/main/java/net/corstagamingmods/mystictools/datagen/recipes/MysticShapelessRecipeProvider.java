package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.datagen.tags.MysticItemTagProvider;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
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
                .requires(BlocksRegister.RAW_TIN_BLOCK)
                .unlockedBy("has_raw_tin_block", has(BlocksRegister.RAW_TIN_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get(), 9)
                .requires(BlocksRegister.TIN_BLOCK)
                .unlockedBy("has_tin_block", has(BlocksRegister.TIN_BLOCK)).
                save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get(), 9)
                .requires(BlocksRegister.BRONZE_BLOCK)
                .unlockedBy("has_bronze_block", has(BlocksRegister.BRONZE_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_COAL.get(), 9)
                .requires(BlocksRegister.RED_COAL_BLOCK)
                .unlockedBy("has_red_coal_block", has(BlocksRegister.RED_COAL_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.STEEL_INGOT.get(), 9)
                .requires(BlocksRegister.STEEL_BLOCK)
                .unlockedBy("has_steel_block", has(BlocksRegister.STEEL_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT.get(), 9)
                .requires(BlocksRegister.RED_STEEL_BLOCK)
                .unlockedBy("has_red_steel_block", has(BlocksRegister.RED_STEEL_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT.get(), 9)
                .requires(BlocksRegister.MYSTIC_STEEL_BLOCK)
                .unlockedBy("has_mystic_steel_block", has(BlocksRegister.MYSTIC_STEEL_BLOCK))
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
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.BRONZE_DUST.get(), 4)
                .requires(MysticItemTagProvider.TIN_DUST)
                .requires(MysticItemTagProvider.COPPER_DUST)
                .requires(MysticItemTagProvider.COPPER_DUST)
                .requires(MysticItemTagProvider.COPPER_DUST)
                .unlockedBy("has_bronze_dust", has(ItemsRegister.BRONZE_DUST))
                .save(recipeOutput);
        //Woods
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.BLOODWOOD_PLANKS.get(), 4)
                .requires(BlocksRegister.BLOODWOOD_LOG)
                .unlockedBy("has_bloodwood_log", has(BlocksRegister.BLOODWOOD_LOG))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.BLOODWOOD_PLANKS.get(), 4)
                .requires(BlocksRegister.BLOODWOOD_WOOD)
                .unlockedBy("has_bloodwood_wood", has(BlocksRegister.BLOODWOOD_WOOD))
                .save(recipeOutput, "mystictools:bloodwood_planks_from_bloodwood_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.BLOODWOOD_PLANKS.get(), 4)
                .requires(BlocksRegister.STRIPPED_BLOODWOOD_LOG)
                .unlockedBy("has_stripped_bloodwood_log", has(BlocksRegister.STRIPPED_BLOODWOOD_LOG))
                .save(recipeOutput, "mystictools:bloodwood_planks_from_stripped_bloodwood_log");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.BLOODWOOD_PLANKS.get(), 4)
                .requires(BlocksRegister.STRIPPED_BLOODWOOD_WOOD)
                .unlockedBy("has_stripped_bloodwood_wood", has(BlocksRegister.STRIPPED_BLOODWOOD_WOOD))
                .save(recipeOutput, "mystictools:bloodwood_planks_from_stripped_bloodwood_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.BOW_ELDER_PLANKS.get(), 4)
                .requires(BlocksRegister.BOW_ELDER_LOG)
                .unlockedBy("has_bow_elder_log", has(BlocksRegister.BOW_ELDER_LOG))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.BOW_ELDER_PLANKS.get(), 4)
                .requires(BlocksRegister.BOW_ELDER_WOOD)
                .unlockedBy("has_bow_elder_wood", has(BlocksRegister.BOW_ELDER_WOOD))
                .save(recipeOutput, "mystictools:bow_elder_planks_from_bow_elder_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.BOW_ELDER_PLANKS.get(), 4)
                .requires(BlocksRegister.STRIPPED_BOW_ELDER_LOG)
                .unlockedBy("has_stripped_bow_elder_log", has(BlocksRegister.STRIPPED_BOW_ELDER_LOG))
                .save(recipeOutput, "mystictools:bow_elder_planks_from_stripped_bow_elder_log");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.BOW_ELDER_PLANKS.get(), 4)
                .requires(BlocksRegister.STRIPPED_BOW_ELDER_WOOD)
                .unlockedBy("has_stripped_bow_elder_wood", has(BlocksRegister.STRIPPED_BOW_ELDER_WOOD))
                .save(recipeOutput, "mystictools:bow_elder_planks_from_stripped_bow_elder_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.PURPLE_HEART_PLANKS.get(), 4)
                .requires(BlocksRegister.PURPLE_HEART_LOG)
                .unlockedBy("has_purple_heart_log", has(BlocksRegister.PURPLE_HEART_LOG))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.PURPLE_HEART_PLANKS.get(), 4)
                .requires(BlocksRegister.PURPLE_HEART_WOOD)
                .unlockedBy("has_purple_heart_wood", has(BlocksRegister.PURPLE_HEART_WOOD))
                .save(recipeOutput, "mystictools:purple_heart_planks_from_purple_heart_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.PURPLE_HEART_PLANKS.get(), 4)
                .requires(BlocksRegister.STRIPPED_PURPLE_HEART_LOG)
                .unlockedBy("has_stripped_purple_heart_log", has(BlocksRegister.STRIPPED_PURPLE_HEART_LOG))
                .save(recipeOutput, "mystictools:purple_heart_planks_from_stripped_purple_heart_log");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.PURPLE_HEART_PLANKS.get(), 4)
                .requires(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD)
                .unlockedBy("has_stripped_purple_heart_wood", has(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD))
                .save(recipeOutput, "mystictools:purple_heart_planks_from_stripped_purple_heart_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get(), 4)
                .requires(BlocksRegister.ENCHANTED_MYSTIC_LOG)
                .unlockedBy("has_enchanted_mystic_log", has(BlocksRegister.ENCHANTED_MYSTIC_LOG))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get(), 4)
                .requires(BlocksRegister.ENCHANTED_MYSTIC_WOOD)
                .unlockedBy("has_enchanted_mystic_wood", has(BlocksRegister.ENCHANTED_MYSTIC_WOOD))
                .save(recipeOutput, "mystictools:enchanted_mystic_planks_from_enchanted_mystic_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get(), 4)
                .requires(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG)
                .unlockedBy("has_stripped_enchanted_mystic_log", has(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG))
                .save(recipeOutput, "mystictools:enchanted_mystic_planks_from_stripped_enchanted_mystic_log");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get(), 4)
                .requires(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD)
                .unlockedBy("has_stripped_enchanted_mystic_wood", has(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD))
                .save(recipeOutput, "mystictools:enchanted_mystic_planks_from_stripped_enchanted_mystic_wood");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.ANIMATED_RAINBOW_BLOCK.get(), 4)
                .requires(Items.CYAN_DYE)
                .requires(Items.MAGENTA_DYE)
                .requires(Items.ORANGE_DYE)
                .requires(Items.LIME_DYE)
                .requires(Tags.Items.CONCRETES)
                .unlockedBy("has_dye", has(BlocksRegister.ANIMATED_RAINBOW_BLOCK))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get())
                .requires(MysticItemTagProvider.COAL_DUST)
                .requires(MysticItemTagProvider.COAL_DUST)
                .requires(ItemTags.TRIM_TEMPLATES)
                .unlockedBy("has_coal_dust", has(ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get()))
                .save(recipeOutput, "mystictools:mystic_smithing_template");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get(), 3)
                .requires(MysticItemTagProvider.RED_COAL_DUST)
                .requires(MysticItemTagProvider.RED_COAL_DUST)
                .requires(ItemTags.TRIM_TEMPLATES)
                .unlockedBy("has_coal_dust", has(ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get()))
                .save(recipeOutput, "mystictools:mystic_smithing_template_2");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.RED_FOX.get())
                .requires(BlocksRegister.SLEEPING_RED_FOX)
                .unlockedBy("has_red_fox", has(BlocksRegister.RED_FOX.get()))
                .save(recipeOutput, "mystictools:red_fox_from_sleeping");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.SLEEPING_RED_FOX.get())
                .requires(BlocksRegister.RED_FOX)
                .unlockedBy("has_red_fox", has(BlocksRegister.SLEEPING_RED_FOX.get()))
                .save(recipeOutput, "mystictools:sleeping_red_fox_from_awake");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.SNOW_FOX.get())
                .requires(BlocksRegister.SLEEPING_SNOW_FOX)
                .unlockedBy("has_red_fox", has(BlocksRegister.SNOW_FOX.get()))
                .save(recipeOutput, "mystictools:snow_fox_from_sleeping");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BlocksRegister.SLEEPING_SNOW_FOX.get())
                .requires(BlocksRegister.SNOW_FOX)
                .unlockedBy("has_red_fox", has(BlocksRegister.SLEEPING_SNOW_FOX.get()))
                .save(recipeOutput, "mystictools:sleeping_snow_fox_from_awake");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.EXPERIENCE_BOTTLE, 3)
                .requires(Items.GLASS_BOTTLE)
                .requires(Items.GLASS_BOTTLE)
                .requires(Items.GLASS_BOTTLE)
                .requires(ItemsRegister.EXPERIENCE_ITEM)
                .unlockedBy("has_experience", has(ItemsRegister.EXPERIENCE_ITEM))
                .save(recipeOutput, "mystictools:experience_bottle_from_raw");

//        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.DRINK_CAN, 8)
//                .requires(Items.BUCKET)
//                .unlockedBy("has_bucket", has(Items.BUCKET))
//                .save(recipeOutput, "mystictools:drink_can");
//
//        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.MUG)
//                .requires(Items.BOWL)
//                .unlockedBy("has_bowl", has(Items.BOWL))
//                .save(recipeOutput, "mystictools:mug");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.MIXING_BOWL)
                .requires(Items.STICK)
                .requires(Items.BOWL)
                .unlockedBy("has_bowl", has(Items.BOWL))
                .save(recipeOutput, "mystictools:mixing_bowl_shapeless");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_COAL)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .unlockedBy("has_red_coal_chunk", has(ItemsRegister.RED_COAL_CHUNK))
                .save(recipeOutput, "mystictools:red_coal_from_chunks");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_COAL_CHUNK)
                .requires(ItemsRegister.RED_COAL_NUGGET)
                .requires(ItemsRegister.RED_COAL_NUGGET)
                .unlockedBy("has_red_coal_nugget", has(ItemsRegister.RED_COAL_NUGGET))
                .save(recipeOutput, "mystictools:red_coal_chunks_from_nuggets");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_COAL_CHUNK, 8)
                .requires(ItemsRegister.RED_COAL)
                .unlockedBy("has_red_coal", has(ItemsRegister.RED_COAL))
                .save(recipeOutput, "mystictools:red_coal_chunks_from_red_coal");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.RED_COAL_NUGGET, 2)
                .requires(ItemsRegister.RED_COAL_CHUNK)
                .unlockedBy("has_red_coal", has(ItemsRegister.RED_COAL_CHUNK))
                .save(recipeOutput, "mystictools:red_coal_nuggets_from_chunks");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.COAL_NUGGET, 8)
                .requires(Items.COAL)
                .unlockedBy("has_coal", has(Items.COAL))
                .save(recipeOutput, "mystictools:coal_nuggets");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.COAL)
                .requires(ItemsRegister.COAL_NUGGET)
                .requires(ItemsRegister.COAL_NUGGET)
                .requires(ItemsRegister.COAL_NUGGET)
                .requires(ItemsRegister.COAL_NUGGET)
                .requires(ItemsRegister.COAL_NUGGET)
                .requires(ItemsRegister.COAL_NUGGET)
                .requires(ItemsRegister.COAL_NUGGET)
                .requires(ItemsRegister.COAL_NUGGET)
                .unlockedBy("has_coal_nugget", has(ItemsRegister.COAL_NUGGET))
                .save(recipeOutput, "mystictools:coal_from_nuggets");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemsRegister.CARBON_BLOB, 4)
                .requires(MysticItemTagProvider.COAL_DUST)
                .requires(MysticItemTagProvider.COAL_DUST)
                .requires(MysticItemTagProvider.COAL_DUST)
                .requires(MysticItemTagProvider.COAL_DUST)
                .requires(Items.WATER_BUCKET)
                .requires(Items.CLAY_BALL)
                .requires(Items.CLAY_BALL)
                .requires(Items.CLAY_BALL)
                .requires(Items.CLAY_BALL)
                .unlockedBy("has_coal_dust", has(MysticItemTagProvider.COAL_DUST)).save(recipeOutput);
    }
}
