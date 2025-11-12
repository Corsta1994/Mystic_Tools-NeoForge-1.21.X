package net.corstagamingmods.mystictools.datagen.recipe;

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

public class RedSteelGearRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public RedSteelGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_HOE.get())
                .pattern("TT ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_AXE.get())
                .pattern("TT ")
                .pattern("TS ")
                .pattern(" S ")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_SHOVEL.get())
                .pattern(" T ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_SWORD.get())
                .pattern(" T ")
                .pattern(" T ")
                .pattern(" S ")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_PICKAXE.get())
                .pattern("TTT")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.REINFORCED_BOW.get())
                .pattern(" TS")
                .pattern("TNS")
                .pattern(" TS")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get())
                .define('S', ItemsRegister.CARBON_FIBER_INFUSED_STRING)
                .define('N', Items.NETHER_STAR).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        //Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_HELMET.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("   ")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get()).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .pattern("T T")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get()).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_LEGGINGS.get())
                .pattern("TTT")
                .pattern("T T")
                .pattern("T T")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get()).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_BOOTS.get())
                .pattern("T T")
                .pattern("T T")
                .pattern("   ")
                .define('T', ItemsRegister.RED_STEEL_INGOT.get()).unlockedBy("has_red_steel",
                        has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);
    }
}
