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

public class MysticSteelGearRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MysticSteelGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_HOE.get())
                .pattern("AA ")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD.get()).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_AXE.get())
                .pattern("AA ")
                .pattern("AS ")
                .pattern(" S ")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD.get()).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .pattern(" A ")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD.get()).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .pattern("AAA")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD.get()).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .pattern(" A ")
                .pattern(" A ")
                .pattern(" S ")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('S', ItemsRegister.MYSTIC_ROD.get()).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_BOW.get())
                .pattern(" AS")
                .pattern("AES")
                .pattern(" AS")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('S', ItemsRegister.CARBON_FIBER_INFUSED_STRING.get())
                .define('E', Items.ECHO_SHARD).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);
        //Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .pattern("AEA")
                .pattern("A A")
                .pattern("   ")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('E', Items.ECHO_SHARD).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .pattern("A A")
                .pattern("AEA")
                .pattern("AAA")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('E', Items.ECHO_SHARD).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .pattern("AEA")
                .pattern("A A")
                .pattern("A A")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('E', Items.ECHO_SHARD).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .pattern("E A")
                .pattern("A A")
                .pattern("   ")
                .define('A', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('E', Items.ECHO_SHARD).unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);
    }
}
