package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.datagen.curios.MysticCuriosProvider;
import net.corstagamingmods.mystictools.datagen.data.MysticDatapackProvider;
import net.corstagamingmods.mystictools.datagen.data.MysticDataProvider;
import net.corstagamingmods.mystictools.datagen.loottable.MysticGlobalLootTableModifierProvider;
import net.corstagamingmods.mystictools.datagen.models.MysticItemModelProvider;
import net.corstagamingmods.mystictools.datagen.models.MysticBlockStateProvider;
import net.corstagamingmods.mystictools.datagen.recipes.*;
import net.corstagamingmods.mystictools.datagen.recipes.builders.AlloySmeltingRecipeProvider;
import net.corstagamingmods.mystictools.datagen.tags.*;
import net.minecraft.Util;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        if (!event.getModContainer().getModId().equals(MysticTools.MOD_ID)) return;

        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        ExistingFileHelper fileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = CompletableFuture.supplyAsync(VanillaRegistries::createLookup, Util.backgroundExecutor());

        MysticDataProvider mysticgenerator = new MysticDataProvider();

        // Asset Generator
        mysticgenerator.addSubProvider(event.includeClient(), new MysticBlockStateProvider(generator, fileHelper));
        mysticgenerator.addSubProvider(event.includeClient(), new MysticItemModelProvider(generator, fileHelper));

        // Language Generator
        generator.addProvider(event.includeClient(), new ModLanguageProvider(packOutput, "en_us"));

        // Datapack Generator (created before Enchantment Tags so we can share its registry provider)
        MysticDatapackProvider datapackProvider = new MysticDatapackProvider(packOutput, lookupProvider);
        mysticgenerator.addSubProvider(event.includeServer(), datapackProvider);
        //Curios
        mysticgenerator.addSubProvider(event.includeServer(), new ModCuriosRecipeProvider(packOutput, lookupProvider));
        // Tag Generator
        MysticBlockTagProvider blockTags = new MysticBlockTagProvider(packOutput, lookupProvider, fileHelper);
        mysticgenerator.addSubProvider(event.includeServer(), blockTags);
        mysticgenerator.addSubProvider(event.includeServer(),
                new ModEntityTypeTagsProvider(packOutput, lookupProvider, fileHelper));
        mysticgenerator.addSubProvider(event.includeServer(),
                new ModPotionTagsProvider(packOutput, lookupProvider, fileHelper));

        generator.addProvider(
                event.includeServer(),
                new net.corstagamingmods.mystictools.datagen.recipes.CatalystReplicatorRecipeProvider(packOutput, lookupProvider)
        );

        MysticItemTagProvider itemTags = new MysticItemTagProvider(packOutput, lookupProvider, blockTags, fileHelper);
        mysticgenerator.addSubProvider(event.includeServer(), itemTags);

        // Enchantment Tag Generator (uses datapackProvider.getRegistryProvider())
        mysticgenerator.addSubProvider(event.includeServer(),
                new ModEnchantmentTagsProvider(packOutput, datapackProvider.getRegistryProvider(), fileHelper));

        // Recipe Generator
        mysticgenerator.addSubProvider(event.includeServer(), new MysticTrimRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new MysticShapedRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new MysticShapelessRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new MysticFurnaceRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new MysticInBuiltBuilderRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new TinGearRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new BronzeGearRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new SteelGearRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new RedSteelGearRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new MysticSteelGearRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new MythicMysticGearRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new ModDataMapProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new MysticAltarRecipeProvider(packOutput, lookupProvider));
        mysticgenerator.addSubProvider(event.includeServer(), new AlloySmeltingRecipeProvider(packOutput, lookupProvider));

        // Loot Table Generator
        mysticgenerator.addSubProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(MysticBlockLootTableProvider::new, LootContextParamSets.BLOCK)), event.getLookupProvider()));

        mysticgenerator.addSubProvider(event.includeServer(),
                new MysticCrusherRecipeProvider(packOutput, lookupProvider));


        // Global Loot Modifier Generator
        mysticgenerator.addSubProvider(event.includeServer(), new MysticGlobalLootTableModifierProvider(packOutput, lookupProvider));

        event.getGenerator().addProvider(
                event.includeServer(),
                new MysticCuriosProvider(
                        event.getGenerator().getPackOutput(),
                        event.getExistingFileHelper(),
                        event.getLookupProvider()
                ));

        generator.addProvider(true, mysticgenerator);
    }
}
