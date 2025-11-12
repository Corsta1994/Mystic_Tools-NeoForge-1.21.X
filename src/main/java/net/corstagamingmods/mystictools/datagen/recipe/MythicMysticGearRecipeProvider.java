package net.corstagamingmods.mystictools.datagen.recipe;

import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.materials.DragonHeartItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class MythicMysticGearRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MythicMysticGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_HOE.get())
                .pattern("AAB")
                .pattern("BC ")
                .pattern(" D ")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .define('D', ItemsRegister.MYSTIC_ROD).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_SHOVEL.get())
                .pattern("BAB")
                .pattern(" C ")
                .pattern(" D ")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .define('D', ItemsRegister.MYSTIC_ROD).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_AXE.get())
                .pattern("AAB")
                .pattern("ACB")
                .pattern(" D ")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .define('D', ItemsRegister.MYSTIC_ROD).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_PICKAXE.get())
                .pattern("AAA")
                .pattern("BCB")
                .pattern(" D ")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .define('D', ItemsRegister.MYSTIC_ROD).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_SWORD.get())
                .pattern(" CA")
                .pattern("BAB")
                .pattern("DB ")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .define('D', ItemsRegister.MYSTIC_ROD).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_BOW.get())
                .pattern(" AD")
                .pattern("BCD")
                .pattern(" AD")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .define('D', ItemsRegister.CARBON_FIBER_INFUSED_STRING).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        //Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_HELMET.get())
                .pattern("BAB")
                .pattern("ACA")
                .pattern("   ")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get()).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get())
                .pattern("BCB")
                .pattern("ABA")
                .pattern("AAA")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get()).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get())
                .pattern("ABA")
                .pattern("BCB")
                .pattern("A A")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get()).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_BOOTS.get())
                .pattern("BCB")
                .pattern("A A")
                .pattern("   ")
                .define('A', BlockRegister.MYSTIC_STEEL_BLOCK.get())
                .define('B', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.DRAGON_HEART.get()).unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART)).save(recipeOutput);
    }
}
