package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.datagen.tags.MysticItemTagProvider;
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

public class BronzeGearRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public BronzeGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_HOE.get())
                .pattern("BB ")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', MysticItemTagProvider.BRONZE_INGOT)
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_AXE.get())
                .pattern("BB ")
                .pattern("BS ")
                .pattern(" S ")
                .define('B', MysticItemTagProvider.BRONZE_INGOT)
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_SHOVEL.get())
                .pattern(" B ")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', MysticItemTagProvider.BRONZE_INGOT)
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_SWORD.get())
                .pattern(" B ")
                .pattern(" B ")
                .pattern(" S ")
                .define('B', MysticItemTagProvider.BRONZE_INGOT)
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_PICKAXE.get())
                .pattern("BBB")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', MysticItemTagProvider.BRONZE_INGOT)
                .define('S', Items.STICK).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);
        //Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_HELMET.get())
                .pattern("BBB")
                .pattern("B B")
                .pattern("   ")
                .define('B', MysticItemTagProvider.BRONZE_INGOT).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_CHESTPLATE.get())
                .pattern("B B")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', MysticItemTagProvider.BRONZE_INGOT).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_LEGGINGS.get())
                .pattern("BBB")
                .pattern("B B")
                .pattern("B B")
                .define('B', MysticItemTagProvider.BRONZE_INGOT).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_BOOTS.get())
                .pattern("B B")
                .pattern("B B")
                .pattern("   ")
                .define('B', MysticItemTagProvider.BRONZE_INGOT).unlockedBy("has_bronze_ingot",
                        has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);
    }
}
