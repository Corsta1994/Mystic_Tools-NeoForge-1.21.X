package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.datagen.recipes.builders.AltarInfusionRecipeBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;

import java.util.concurrent.CompletableFuture;

public class MysticAltarRecipeProvider extends RecipeProvider {

    public MysticAltarRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Early-Game Example: Infused Diamond (Diamond in center + 2 Gold Ingots + 2 Redstone + 1,000 mB Water + 10,000 FE)
//        AltarInfusionRecipeBuilder.infuse(Items.DIAMOND, Items.EMERALD)
//                .pedestal(Items.GOLD_INGOT, 2)
//                .pedestal(Items.REDSTONE, 2)
//                .fluid(Fluids.WATER, 1000)
//                .energy(10000L)
//                .time(80)
//                .unlockedBy("has_diamond", has(Items.DIAMOND))
//                .save(output, "emerald_transmutation");
//
//        // Late-Game Example: Nether Star Infusion (Beacon / Star catalyst + 4 Netherite + 4 Diamond Blocks + 4,000 mB Lava + 2,500,000 FE)
//        AltarInfusionRecipeBuilder.infuse(Items.WITHER_SKELETON_SKULL, Items.NETHER_STAR)
//                .pedestal(Items.NETHERITE_INGOT, 4)
//                .pedestal(Items.DIAMOND_BLOCK, 4)
//                .fluid(Fluids.LAVA, 4000)
//                .energy(2_500_000L)
//                .time(200)
//                .unlockedBy("has_wither_skull", has(Items.WITHER_SKELETON_SKULL))
//                .save(output, "nether_star_infusion");

        // Add your custom Mystic Tools early-to-endgame Altar recipes here!
    }
}
