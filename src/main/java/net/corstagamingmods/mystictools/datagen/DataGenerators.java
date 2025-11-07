package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.MysticTools;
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
//        @SubscribeEvent
//        public static void gatherData(GatherDataEvent event) {
//            DataGenerator generator = event.getGenerator();
//            PackOutput packOutput = generator.getPackOutput();
//            ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
//            CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
//
//            generator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
//                    List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
//            generator.addProvider(event.includeServer(), new ModRecipeProvider(packOutput, lookupProvider));
//
//            BlockTagsProvider blockTagsProvider = new ModBlockTagProvider(packOutput, lookupProvider, existingFileHelper);
//            generator.addProvider(event.includeServer(), blockTagsProvider);
//            generator.addProvider(event.includeServer(), new ModItemTagProvider(packOutput, lookupProvider, blockTagsProvider, existingFileHelper));
//
//            generator.addProvider(event.includeServer(), new ModDataMapProvider(packOutput, lookupProvider));
//
//            generator.addProvider(event.includeClient(), new ModItemModelProvider(packOutput, existingFileHelper));
//            generator.addProvider(event.includeClient(), new CustomItemModelProvider(packOutput, existingFileHelper));
//            generator.addProvider(event.includeClient(), new ModBlockStateProvider(packOutput, existingFileHelper));
//
//            generator.addProvider(event.includeServer(), new ModDatapackProvider(packOutput, lookupProvider));
//    }
    @SubscribeEvent
    public static void gatherData2(GatherDataEvent event) {
        if (!event.getModContainer().getModId().equals(MysticTools.MOD_ID)) return;

        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        ExistingFileHelper fileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = CompletableFuture.supplyAsync(VanillaRegistries::createLookup, Util.backgroundExecutor());

        MysticDataProvider mysticgenerator = new MysticDataProvider();
        //Data Generator
        mysticgenerator.addSubProvider(event.includeServer(), new ModDataMapProvider(packOutput, lookupProvider));


        // Asset Generator
        mysticgenerator.addSubProvider(event.includeClient(), new ModBlockStateProvider(generator, fileHelper));
        mysticgenerator.addSubProvider(event.includeClient(), new CustomItemModelProvider(generator, fileHelper));
        mysticgenerator.addSubProvider(event.includeClient(), new ModItemModelProvider(generator, fileHelper));

        // Language Generator
//        mysticgenerator.addSubProvider(event.includeClient(), new EnglishLanguageProvider(packOutput));

        // Tag Generator
        ModBlockTagProvider blockTags = new ModBlockTagProvider(packOutput, lookupProvider, fileHelper);
        mysticgenerator.addSubProvider(event.includeServer(), blockTags);

        ModItemTagProvider itemTags = new ModItemTagProvider(packOutput, lookupProvider, blockTags, fileHelper);
        mysticgenerator.addSubProvider(event.includeServer(), itemTags);
        mysticgenerator.addSubProvider(event.includeServer(), new ModItemTagProvider(packOutput, lookupProvider, blockTags, fileHelper));

         // Recipe Generator
        mysticgenerator.addSubProvider(event.includeServer(), new ModRecipeProvider(packOutput, lookupProvider));

         // Loot Table Generator
        mysticgenerator.addSubProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)), event.getLookupProvider()));
         // Datapack Generator
        mysticgenerator.addSubProvider(event.includeServer(), new ModDatapackProvider(packOutput, lookupProvider));

        generator.addProvider(true, mysticgenerator);
    }
}
