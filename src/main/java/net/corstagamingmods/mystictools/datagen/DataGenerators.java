package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.datagen.curios.MysticCuriosProvider;
import net.corstagamingmods.mystictools.datagen.data.MysticDatapackProvider;
import net.corstagamingmods.mystictools.datagen.data.MysticDataProvider;
import net.corstagamingmods.mystictools.datagen.loottable.MysticGlobalLootTableModifierProvider;
import net.corstagamingmods.mystictools.datagen.models.MysticItemModelProvider;
import net.corstagamingmods.mystictools.datagen.models.MysticBlockStateProvider;
import net.corstagamingmods.mystictools.datagen.recipe.*;
import net.corstagamingmods.mystictools.datagen.tags.MysticBlockTagProvider;
import net.corstagamingmods.mystictools.datagen.tags.MysticItemTagProvider;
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
        //Data Generator
        mysticgenerator.addSubProvider(event.includeServer(), new ModDataMapProvider(packOutput, lookupProvider));


        // Asset Generator
        mysticgenerator.addSubProvider(event.includeClient(), new MysticBlockStateProvider(generator, fileHelper));
        mysticgenerator.addSubProvider(event.includeClient(), new MysticItemModelProvider(generator, fileHelper));

        // Language Generator
//        mysticgenerator.addSubProvider(event.includeClient(), new EnglishLanguageProvider(packOutput));

        // Tag Generator
        MysticBlockTagProvider blockTags = new MysticBlockTagProvider(packOutput, lookupProvider, fileHelper);
        mysticgenerator.addSubProvider(event.includeServer(), blockTags);

        MysticItemTagProvider itemTags = new MysticItemTagProvider(packOutput, lookupProvider, blockTags, fileHelper);
        mysticgenerator.addSubProvider(event.includeServer(), itemTags);
        mysticgenerator.addSubProvider(event.includeServer(), new MysticItemTagProvider(packOutput, lookupProvider, blockTags, fileHelper));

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

         // Loot Table Generator
        mysticgenerator.addSubProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(MysticBlockLootTableProvider::new, LootContextParamSets.BLOCK)), event.getLookupProvider()));
         // Datapack Generator
        mysticgenerator.addSubProvider(event.includeServer(), new MysticDatapackProvider(packOutput, lookupProvider));
         // Loot Table Generator
        mysticgenerator.addSubProvider(event.includeServer(), new MysticGlobalLootTableModifierProvider(packOutput, lookupProvider));
        //Curios Generator
//        mysticgenerator.addSubProvider(event.includeServer(), new MysticCuriosProvider(packOutput, fileHelper, lookupProvider));

        event.getGenerator().addProvider(
                // Tell generator to run only when server data are generating
                event.includeServer(),
                new MysticCuriosProvider(
                        event.getGenerator().getPackOutput(),
                        event.getExistingFileHelper(),
                        event.getLookupProvider()
                ));

        generator.addProvider(true, mysticgenerator);
    }

}
