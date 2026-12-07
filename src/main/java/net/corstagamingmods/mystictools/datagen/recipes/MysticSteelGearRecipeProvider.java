package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

public class MysticSteelGearRecipeProvider extends RecipeProvider {
    public MysticSteelGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }
    private static String idPath(Item item) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item).getPath();
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_SWORD.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_SWORD.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_PICKAXE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_PICKAXE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_AXE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_AXE.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_AXE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_HOE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_HOE.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_HOE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_SHOVEL.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_SHOVEL.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.REINFORCED_BOW.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_BOW.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_BOW.get().asItem()) + "_template").toString());
        //Armor
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_HELMET.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_HELMET.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_CHESTPLATE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_LEGGINGS.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.RED_STEEL_BOOTS.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .unlocks("has_template_mystic_steel", this.has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYSTIC_STEEL_BOOTS.get().asItem()) + "_template").toString());
    }
}
