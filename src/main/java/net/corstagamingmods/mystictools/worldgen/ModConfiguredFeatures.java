package net.corstagamingmods.mystictools.worldgen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_TIN_ORE_KEY = registerKey("tin_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_RED_COAL_ORE_KEY = registerKey("red_coal_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_EXPERIENCE_ORE_KEY = registerKey("experience_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> NETHER_MYSTIC_ORE_KEY = registerKey("nether_mystic_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> END_MYSTIC_ORE_KEY = registerKey("end_mystic_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> NETHER_EXPERIENCE_ORE_KEY = registerKey("nether_experience_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> END_EXPERIENCE_ORE_KEY = registerKey("end_experience_ore");



    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOODWOOD_KEY = registerKey("bloodwood");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOW_ELDER_KEY = registerKey("bow_elder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_HEART_KEY = registerKey("purple_heart");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ENCHANTED_MYSTIC_KEY = registerKey("enchanted_mystic");

    public static final ResourceKey<ConfiguredFeature<?, ?>> COFFEE_BUSH_KEY = registerKey("coffee_bush");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherrackReplaceables = new BlockMatchTest(Blocks.NETHERRACK);
        RuleTest endReplaceables = new BlockMatchTest(Blocks.END_STONE);

        List<OreConfiguration.TargetBlockState> overworldTinOres = List.of(
                OreConfiguration.target(stoneReplaceables, BlockRegister.TIN_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, BlockRegister.DEEPSLATE_TIN_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> overworldRedCoalOres = List.of(
                OreConfiguration.target(stoneReplaceables, BlockRegister.RED_COAL_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, BlockRegister.DEEPSLATE_RED_COAL_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> overworldExperienceOres = List.of(
                OreConfiguration.target(stoneReplaceables, BlockRegister.EXPERIENCE_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, BlockRegister.DEEPSLATE_EXPERIENCE_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_TIN_ORE_KEY, Feature.ORE, new OreConfiguration(overworldTinOres, 9));
        register(context, OVERWORLD_RED_COAL_ORE_KEY, Feature.ORE, new OreConfiguration(overworldRedCoalOres, 5));
        register(context, OVERWORLD_EXPERIENCE_ORE_KEY, Feature.ORE, new OreConfiguration(overworldExperienceOres, 3));
        register(context, NETHER_EXPERIENCE_ORE_KEY, Feature.ORE, new OreConfiguration(netherrackReplaceables,
                BlockRegister.NETHER_EXPERIENCE_ORE.get().defaultBlockState(), 3));
        register(context, END_EXPERIENCE_ORE_KEY, Feature.ORE, new OreConfiguration(endReplaceables,
                BlockRegister.END_EXPERIENCE_ORE.get().defaultBlockState(), 3));
        register(context, NETHER_MYSTIC_ORE_KEY, Feature.ORE, new OreConfiguration(netherrackReplaceables,
                BlockRegister.NETHER_MYSTIC_ORE.get().defaultBlockState(), 3));
        register(context, END_MYSTIC_ORE_KEY, Feature.ORE, new OreConfiguration(endReplaceables,
                BlockRegister.END_MYSTIC_ORE.get().defaultBlockState(), 3));

        register(context, BLOODWOOD_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(BlockRegister.BLOODWOOD_LOG.get()),
                new ForkingTrunkPlacer(4, 4, 3),
                BlockStateProvider.simple(BlockRegister.BLOODWOOD_LEAVES.get()),
                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(3),3),
                new TwoLayersFeatureSize(1,8,2)).build()
        );
        register(context, BOW_ELDER_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(BlockRegister.BOW_ELDER_LOG.get()),
                new ForkingTrunkPlacer(4, 4, 3),
                BlockStateProvider.simple(BlockRegister.BOW_ELDER_LEAVES.get()),
                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(3),3),
                new TwoLayersFeatureSize(1,8,2)).build()
        );
        register(context, PURPLE_HEART_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(BlockRegister.PURPLE_HEART_LOG.get()),
                new ForkingTrunkPlacer(4, 4, 3),
                BlockStateProvider.simple(BlockRegister.PURPLE_HEART_LEAVES.get()),
                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(3),3),
                new TwoLayersFeatureSize(1,8,2)).build()
        );
        register(context, ENCHANTED_MYSTIC_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(BlockRegister.ENCHANTED_MYSTIC_LOG.get()),
                new ForkingTrunkPlacer(4, 4, 3),
                BlockStateProvider.simple(BlockRegister.ENCHANTED_MYSTIC_LEAVES.get()),
                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(3),3),
                new TwoLayersFeatureSize(1,8,2)).build()
        );
        register(context, COFFEE_BUSH_KEY, Feature.RANDOM_PATCH,
                FeatureUtils.simplePatchConfiguration(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(
                                BlockStateProvider.simple(BlockRegister.COFFEE_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, Integer.valueOf(3)))),
                        List.of(Blocks.GRASS_BLOCK)
                )
        );
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, name));
    }
    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key,new ConfiguredFeature<>(feature, configuration));
    }
}
