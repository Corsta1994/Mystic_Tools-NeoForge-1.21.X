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

public class TinGearRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public TinGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_HOE.get())
                .pattern("TT ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.TIN_INGOT)
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_AXE.get())
                .pattern("TT ")
                .pattern("TS ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.TIN_INGOT)
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_SHOVEL.get())
                .pattern(" T ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.TIN_INGOT)
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_SWORD.get())
                .pattern(" T ")
                .pattern(" T ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.TIN_INGOT)
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_PICKAXE.get())
                .pattern("TTT")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', MysticItemTagProvider.TIN_INGOT)
                .define('S', Items.STICK).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        //Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_HELMET.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("   ")
                .define('T', MysticItemTagProvider.TIN_INGOT).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_CHESTPLATE.get())
                .pattern("T T")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', MysticItemTagProvider.TIN_INGOT).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_LEGGINGS.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("T T")
                .define('T', MysticItemTagProvider.TIN_INGOT).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_BOOTS.get())
                .pattern("T T")
                .pattern("T T")
                .pattern("   ")
                .define('T', MysticItemTagProvider.TIN_INGOT).unlockedBy("has_tin_ingot",
                        has(ItemsRegister.TIN_INGOT)).save(recipeOutput);
    }
}
