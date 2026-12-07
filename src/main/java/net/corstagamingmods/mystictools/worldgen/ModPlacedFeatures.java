package net.corstagamingmods.mystictools.worldgen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> TIN_ORE_PLACED_KEY = registerKey("tin_ore_placed");
    public static final ResourceKey<PlacedFeature> RED_COAL_ORE_PLACED_KEY = registerKey("red_coal_ore_placed");
    public static final ResourceKey<PlacedFeature> EXPERIENCE_ORE_PLACED_KEY = registerKey("experience_ore_placed");
    public static final ResourceKey<PlacedFeature> NETHER_EXPERIENCE_ORE_PLACED_KEY = registerKey("nether_experience_ore_placed");
    public static final ResourceKey<PlacedFeature> END_EXPERIENCE_ORE_PLACED_KEY = registerKey("end_experience_ore_placed");
    public static final ResourceKey<PlacedFeature> NETHER_MYSTIC_ORE_PLACED_KEY = registerKey("nether_mystic_ore_placed");
    public static final ResourceKey<PlacedFeature> END_MYSTIC_ORE_PLACED_KEY = registerKey("end_mystic_ore_placed");

    public static final ResourceKey<PlacedFeature> BLOODWOOD_PLACED_KEY = registerKey("bloodwood_placed");
    public static final ResourceKey<PlacedFeature> BOW_ELDER_PLACE_KEY = registerKey("bow_elder_placed");
    public static final ResourceKey<PlacedFeature> PURPLE_HEART_PLACED_KEY = registerKey("purple_heart_placed");
    public static final ResourceKey<PlacedFeature> COFFEE_BUSY_PLACED_KEY = registerKey("coffee_bush_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        register(context, TIN_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_TIN_ORE_KEY),
                ModOrePlacement.commonOrePlacement(12, HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(120))));
        register(context, RED_COAL_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_RED_COAL_ORE_KEY),
                ModOrePlacement.commonOrePlacement(8, HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(120))));
        register(context, EXPERIENCE_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_EXPERIENCE_ORE_KEY),
                ModOrePlacement.commonOrePlacement(10, HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(120))));

        register(context, NETHER_EXPERIENCE_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.NETHER_EXPERIENCE_ORE_KEY),
                ModOrePlacement.commonOrePlacement(10, HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(120))));
        register(context, NETHER_MYSTIC_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.NETHER_MYSTIC_ORE_KEY),
                ModOrePlacement.commonOrePlacement(12, HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(120))));

        register(context, END_EXPERIENCE_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.END_EXPERIENCE_ORE_KEY),
                ModOrePlacement.commonOrePlacement(10, HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(120))));
        register(context, END_MYSTIC_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.END_MYSTIC_ORE_KEY),
                ModOrePlacement.commonOrePlacement(12, HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(120))));



        register(context, BLOODWOOD_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BLOODWOOD_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2,0.1f,2),
                        BlocksRegister.BLOODWOOD_SAPLING.get()));
        register(context, BOW_ELDER_PLACE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BOW_ELDER_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2,0.1f,2),
                        BlocksRegister.BOW_ELDER_SAPLING.get()));
        register(context, PURPLE_HEART_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PURPLE_HEART_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1,0.1f,1),
                        BlocksRegister.PURPLE_HEART_SAPLING.get()));
        register(context, COFFEE_BUSY_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.COFFEE_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(32), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
    }

    public static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, name));
    }
    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
