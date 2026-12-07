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

public class SteelGearRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public SteelGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_HOE.get())
                .pattern("TT ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .define('S', Items.STICK).unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_AXE.get())
                .pattern("TT ")
                .pattern("TS ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .define('S', Items.STICK).unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_SHOVEL.get())
                .pattern(" T ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .define('S', Items.STICK).unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_SWORD.get())
                .pattern(" T ")
                .pattern(" T ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .define('S', Items.STICK).unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_PICKAXE.get())
                .pattern("TTT")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .define('S', Items.STICK).unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        //Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_HELMET.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("   ")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_CHESTPLATE.get())
                .pattern("T T")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_LEGGINGS.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("T T")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_BOOTS.get())
                .pattern("T T")
                .pattern("T T")
                .pattern("   ")
                .define('T', MysticItemTagProvider.STEEL_INGOT)
                .unlockedBy("has_steel_ingot",
                        has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);
    }
}
