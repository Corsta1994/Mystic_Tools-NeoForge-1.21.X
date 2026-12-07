package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.event.ModEnchantmentEvents;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EnchantmentTagsProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = "mystictools")
public class ModDataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        // 1. Register the Enchantment JSON generator
        RegistrySetBuilder builder = new RegistrySetBuilder()
                .add(Registries.ENCHANTMENT, ModDataGenerators::bootstrapEnchantments);

        DatapackBuiltinEntriesProvider datapackProvider = new DatapackBuiltinEntriesProvider(
                output, lookupProvider, builder, Set.of("mystictools")
        );
        generator.addProvider(event.includeServer(), datapackProvider);

        // 2. Register the Enchantment Tag generator (adds to enchanting table/loot)
        generator.addProvider(event.includeServer(), new EnchantmentTagsProvider(
                output, datapackProvider.getRegistryProvider(), "mystictools", existingFileHelper
        ) {
            @Override
            protected void addTags(HolderLookup.Provider provider) {
                this.tag(EnchantmentTags.IN_ENCHANTING_TABLE)
                        .add(ModEnchantmentEvents.XP_ENCHANTMENT);
            }
        });
    }

    private static void bootstrapEnchantments(BootstrapContext<Enchantment> context) {
        var items = context.lookup(Registries.ITEM);

        context.register(
                ModEnchantmentEvents.XP_ENCHANTMENT,
                Enchantment.enchantment(
                        Enchantment.definition(
                                items.getOrThrow(ItemTags.WEAPON_ENCHANTABLE),
                                5,  // Weight (rarity)
                                3,  // Max level
                                Enchantment.dynamicCost(15, 9), // Min anvil/table cost
                                Enchantment.dynamicCost(65, 9), // Max anvil/table cost
                                4,  // Anvil repair/combine cost
                                EquipmentSlotGroup.MAINHAND
                        )
                ).build(ModEnchantmentEvents.XP_ENCHANTMENT.location())
        );
    }
}

