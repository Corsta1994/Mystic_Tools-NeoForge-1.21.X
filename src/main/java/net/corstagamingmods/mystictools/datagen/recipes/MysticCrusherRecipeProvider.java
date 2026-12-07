package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.datagen.recipes.builders.MysticCrusherRecipeBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class MysticCrusherRecipeProvider extends RecipeProvider {

    public MysticCrusherRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Vanilla Ores & Raw Materials -> 2x Dusts (100 ticks)
//        crushing(output, Tags.Items.ORES_IRON, ItemsRegister.IRON_DUST.get(), 2, 100, "iron_dust_from_ore");
//        crushing(output, Tags.Items.RAW_MATERIALS_IRON, ItemsRegister.IRON_DUST.get(), 2, 100, "iron_dust_from_raw");
//        crushing(output, Items.IRON_INGOT, ItemsRegister.IRON_DUST.get(), 1, 80, "iron_dust_from_ingot");
//
//        crushing(output, Tags.Items.ORES_GOLD, ItemsRegister.GOLD_DUST.get(), 2, 100, "gold_dust_from_ore");
//        crushing(output, Tags.Items.RAW_MATERIALS_GOLD, ItemsRegister.GOLD_DUST.get(), 2, 100, "gold_dust_from_raw");
//        crushing(output, Items.GOLD_INGOT, ItemsRegister.GOLD_DUST.get(), 1, 80, "gold_dust_from_ingot");
//
//        crushing(output, Tags.Items.ORES_COPPER, ItemsRegister.COPPER_DUST.get(), 2, 100, "copper_dust_from_ore");
//        crushing(output, Tags.Items.RAW_MATERIALS_COPPER, ItemsRegister.COPPER_DUST.get(), 2, 100, "copper_dust_from_raw");
//        crushing(output, Items.COPPER_INGOT, ItemsRegister.COPPER_DUST.get(), 1, 80, "copper_dust_from_ingot");
//
//        // Mystic Tools Ores & Raw Materials (120-140 ticks)
//        crushing(output, BlockRegister.TIN_ORE.get(), ItemsRegister.TIN_DUST.get(), 2, 100, "tin_dust_from_ore");
//        crushing(output, BlockRegister.DEEPSLATE_TIN_ORE.get(), ItemsRegister.TIN_DUST.get(), 2, 120, "tin_dust_from_deepslate_ore");
//        crushing(output, ItemsRegister.RAW_TIN.get(), ItemsRegister.TIN_DUST.get(), 2, 100, "tin_dust_from_raw");
//        crushing(output, ItemsRegister.TIN_INGOT.get(), ItemsRegister.TIN_DUST.get(), 1, 80, "tin_dust_from_ingot");
//
//        crushing(output, BlockRegister.END_MYSTIC_ORE.get(), ItemsRegister.MYSTIC_DUST.get(), 2, 140, "mystic_dust_from_end_ore");
//        crushing(output, BlockRegister.NETHER_MYSTIC_ORE.get(), ItemsRegister.MYSTIC_DUST.get(), 2, 160, "mystic_dust_from_nether_ore");
//
//        crushing(output, BlockRegister.END_EXPERIENCE_ORE.get(), ItemsRegister.EXPERIENCE_ITEM.get(), 2, 140, "experience_from_end_ore");
//        crushing(output, BlockRegister.NETHER_EXPERIENCE_ORE.get(), ItemsRegister.EXPERIENCE_ITEM.get(), 2, 160, "experience_from_nether_ore");
//        crushing(output, BlockRegister.EXPERIENCE_ORE.get(), ItemsRegister.EXPERIENCE_ITEM.get(), 2, 100, "experience_from_ore");
//        crushing(output, BlockRegister.DEEPSLATE_EXPERIENCE_ORE.get(), ItemsRegister.EXPERIENCE_ITEM.get(), 2, 120, "experience_from_deepslate_ore");

        // Fast Utility Crushing Recipes (60 ticks)
        crushing(output, Items.COBBLESTONE, Items.GRAVEL, 1, 60, "gravel_from_cobblestone");
        crushing(output, Items.GRAVEL, Items.SAND, 1, 60, "sand_from_gravel");
        crushing(output, Items.BONE, Items.BONE_MEAL, 5, 60, "bonemeal_from_bone");
        crushing(output, Items.BLAZE_ROD, Items.BLAZE_POWDER, 4, 80, "blaze_powder_from_rod");
    }

    private void crushing(RecipeOutput output, ItemLike input, ItemLike result, int count, int ticks, String name) {
        MysticCrusherRecipeBuilder.crushing(input, result, count)
                .crushingTime(ticks)
                .unlockedBy("has_input", has(input))
                .save(output, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "crushing/" + name));
    }

    private void crushing(RecipeOutput output, TagKey<Item> inputTag, ItemLike result, int count, int ticks, String name) {
        MysticCrusherRecipeBuilder.crushing(inputTag, result, count)
                .crushingTime(ticks)
                .unlockedBy("has_input", has(inputTag))
                .save(output, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "crushing/" + name));
    }
}
