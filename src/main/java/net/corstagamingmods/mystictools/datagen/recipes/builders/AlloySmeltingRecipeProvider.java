package net.corstagamingmods.mystictools.datagen.recipes.builders;

import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class AlloySmeltingRecipeProvider extends RecipeProvider {
    public AlloySmeltingRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Example 1: Steel Ingot (1x Iron Ingot + 2x Coal)
//        AlloySmeltingRecipeBuilder.alloying(ItemsRegister.STEEL_INGOT.get(), 1)
//                .requires(Items.IRON_INGOT, 1)
//                .requires(Items.COAL, 2)
//                .cookTime(120)
//                .energyCost(4_800L)
//                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
//                .save(output, "steel_ingot_from_coal");

        // Example 2: Steel Ingot from Steel Compound (1x Steel Compound -> 1x Steel Ingot, faster!)
        AlloySmeltingRecipeBuilder.alloying(ItemsRegister.STEEL_INGOT.get(), 1)
                .requires(ItemsRegister.STEEL_COMPOUND.get(), 1)
                .cookTime(80)
                .energyCost(3_200L)
                .unlockedBy("has_steel_compound", has(ItemsRegister.STEEL_COMPOUND.get()))
                .save(output, "steel_ingot_from_compound");

//        // Example 3: Red Steel Ingot (1x Steel Ingot + 2x Redstone + 1x Blaze Powder)
//        AlloySmeltingRecipeBuilder.alloying(ItemsRegister.RED_STEEL_INGOT.get(), 1)
//                .requires(ItemsRegister.STEEL_INGOT.get(), 1)
//                .requires(Items.REDSTONE, 2)
//                .requires(Items.BLAZE_POWDER, 1)
//                .cookTime(160)
//                .energyCost(8_000L)
//                .unlockedBy("has_steel_ingot", has(ItemsRegister.STEEL_INGOT.get()))
//                .save(output, "red_steel_ingot");

//        // Example 4: Mystic Ingot (1x Red Steel Ingot + 2x Mystic Dust + 1x Gold Ingot)
//        AlloySmeltingRecipeBuilder.alloying(ItemsRegister.MYSTIC_INGOT.get(), 1)
//                .requires(ItemsRegister.RED_STEEL_INGOT.get(), 1)
//                .requires(ItemsRegister.MYSTIC_DUST.get(), 2)
//                .requires(Items.GOLD_INGOT, 1)
//                .cookTime(200)
//                .energyCost(16_000L)
//                .unlockedBy("has_mystic_dust", has(ItemsRegister.MYSTIC_DUST.get()))
//                .save(output, "mystic_ingot");
//
//        // Example 5: Mythic Ingot (1x Mystic Ingot + 1x Mythic Steel Compound + 1x Mythic Diamond)
//        AlloySmeltingRecipeBuilder.alloying(ItemsRegister.MYTHIC_INGOT.get(), 1)
//                .requires(ItemsRegister.MYSTIC_INGOT.get(), 1)
//                .requires(ItemsRegister.MYTHIC_STEEL_COMPOUND.get(), 1)
//                .requires(ItemsRegister.MYTHIC_DIAMOND.get(), 1)
//                .cookTime(300)
//                .energyCost(40_000L)
//                .unlockedBy("has_mythic_diamond", has(ItemsRegister.MYTHIC_DIAMOND.get()))
//                .save(output, "mythic_ingot");

    }

}
