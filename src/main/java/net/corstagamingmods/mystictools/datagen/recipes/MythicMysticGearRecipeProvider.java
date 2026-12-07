package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class MythicMysticGearRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MythicMysticGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    private static String idPath(Item item) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item).getPath();
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
//                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_SWORD.get()),
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()),
//                        RecipeCategory.MISC, ItemsRegister.MYTHIC_SWORD.get())
//                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
//                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_SWORD.get().asItem()) + "_template").toString());
//
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
//                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_PICKAXE.get()),
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()),
//                        RecipeCategory.MISC, ItemsRegister.MYTHIC_PICKAXE.get())
//                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
//                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_PICKAXE.get().asItem()) + "_template").toString());
//
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
//                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_AXE.get()),
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()),
//                        RecipeCategory.MISC, ItemsRegister.MYTHIC_AXE.get())
//                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
//                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_AXE.get().asItem()) + "_template").toString());
//
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
//                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_HOE.get()),
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()),
//                        RecipeCategory.MISC, ItemsRegister.MYTHIC_HOE.get())
//                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
//                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_HOE.get().asItem()) + "_template").toString());
//
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
//                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_SHOVEL.get()),
//                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()),
//                        RecipeCategory.MISC, ItemsRegister.MYTHIC_SHOVEL.get())
//                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
//                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_SHOVEL.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_BOW.get()),
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()),
                        RecipeCategory.MISC, ItemsRegister.MYTHIC_BOW.get())
                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_BOW.get().asItem()) + "_template").toString());
        //Armor
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_HELMET.get()),
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get()),
                        RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_HELMET.get())
                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_MYSTIC_HELMET.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get()),
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get()),
                        RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get())
                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get()),
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get()),
                        RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get())
                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()),
                        Ingredient.of(ItemsRegister.MYSTIC_STEEL_BOOTS.get()),
                        Ingredient.of(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get()),
                        RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_BOOTS.get())
                .unlocks("has_template_mythic_mystic", this.has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get().asItem()) + "_template").toString());
    }
}
