
package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.recipe.FlightRingChargeRecipe;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import java.util.concurrent.CompletableFuture;

public class ModCuriosRecipeProvider extends RecipeProvider {

    public ModCuriosRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        // Wrap all Curios recipes in a ModLoadedCondition so they only load if Curios is installed
        RecipeOutput curiosOutput = recipeOutput.withConditions(new ModLoadedCondition(CuriosCompat.CURIOS_MOD_ID));

        // 1. Crafting Recipe for the Mystic Ring of Flight (adjust pattern/ingredients to fit your progression)
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING.get())
                .pattern("GDG")
                .pattern("IRI")
                .pattern("GDG")
                .define('G', ItemsRegister.MYSTIC_GEM.get())
                .define('D', ItemsRegister.DRAGON_HEART.get())
                .define('I', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('R', ItemsRegister.MYSTIC_ROD.get())
                .unlockedBy("has_dragon_heart", has(ItemsRegister.DRAGON_HEART.get()))
                .save(curiosOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_flight_ring"));

// Mystic Necklace of Vitality
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE.get())
                .pattern(" S ")
                .pattern("S S")
                .pattern("AGA")
                .define('S', ItemsRegister.CARBON_FIBER_INFUSED_STRING.get())
                .define('A', ItemsRegister.MYSTIC_APPLE.get())
                .define('G', ItemsRegister.MYSTIC_GEM.get())
                .unlockedBy("has_mystic_gem", has(ItemsRegister.MYSTIC_GEM.get()))
                .save(curiosOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_vitality_necklace"));

// Mystic Belt of Swiftness
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT.get())
                .pattern("LLL")
                .pattern("SGS")
                .pattern("LLL")
                .define('L', Items.LEATHER)
                .define('S', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .define('G', ItemsRegister.MYSTIC_GEM.get())
                .unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_INGOT.get()))
                .save(curiosOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_swiftness_belt"));

// Mystic Cloak of Warding
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK.get())
                .pattern("SGS")
                .pattern("SCS")
                .pattern("S S")
                .define('S', ItemsRegister.CARBON_FIBER_INFUSED_STRING.get())
                .define('G', ItemsRegister.MYSTIC_GEM.get())
                .define('C', ItemsRegister.RED_STEEL_INGOT.get())
                .unlockedBy("has_red_steel", has(ItemsRegister.RED_STEEL_INGOT.get()))
                .save(curiosOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_warding_cloak"));


        // 2. Special Crafting Grid Charging Recipe (Red Coal, Raw Experience, Mystic Dust, etc.)
        SpecialRecipeBuilder.special(FlightRingChargeRecipe::new)
                .save(curiosOutput, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "flight_ring_charge"));
    }
}
