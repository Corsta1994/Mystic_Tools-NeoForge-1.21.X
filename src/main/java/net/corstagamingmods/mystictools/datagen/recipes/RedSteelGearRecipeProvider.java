package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class RedSteelGearRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public RedSteelGearRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    private static String idPath(Item item) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item).getPath();
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Tools
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_SWORD),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_SWORD.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_SWORD.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_PICKAXE),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_PICKAXE.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_PICKAXE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_AXE),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_AXE.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_AXE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_HOE),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_HOE.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_HOE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_SHOVEL),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_SHOVEL.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_SHOVEL.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Tags.Items.TOOLS_BOW),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.REINFORCED_BOW.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.REINFORCED_BOW.get().asItem()) + "_template").toString());
        //Armor
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_HELMET),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_HELMET.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_HELMET.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_CHESTPLATE),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_CHESTPLATE.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_LEGGINGS),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_LEGGINGS.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_LEGGINGS.get().asItem()) + "_template").toString());

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ItemsRegister.RED_STEEL_TEMPLATE.get()),
                        Ingredient.of(Items.NETHERITE_BOOTS),
                        Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()),
                        RecipeCategory.MISC, ItemsRegister.RED_STEEL_BOOTS.get())
                .unlocks("has_template_red_steel", this.has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, idPath(ItemsRegister.RED_STEEL_BOOTS.get().asItem()) + "_template").toString());
    }
}
