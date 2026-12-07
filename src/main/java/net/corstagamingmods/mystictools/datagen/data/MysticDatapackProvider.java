package net.corstagamingmods.mystictools.datagen.data;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.event.ModEnchantmentEvents;
import net.corstagamingmods.mystictools.trim.TrimMaterials;
import net.corstagamingmods.mystictools.trim.TrimPatterns;
import net.corstagamingmods.mystictools.util.ModTags;
import net.corstagamingmods.mystictools.worldgen.ModBiomeModifiers;
import net.corstagamingmods.mystictools.worldgen.ModConfiguredFeatures;
import net.corstagamingmods.mystictools.worldgen.ModPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class MysticDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.TRIM_MATERIAL, TrimMaterials::bootstrap)
            .add(Registries.TRIM_PATTERN, TrimPatterns::bootstrap)

            .add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap)

            .add(Registries.ENCHANTMENT, MysticDatapackProvider::bootstrapEnchantments);

    public MysticDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(MysticTools.MOD_ID));
    }

    public static void bootstrapEnchantments(BootstrapContext<Enchantment> context) {
        var items = context.lookup(Registries.ITEM);

        context.register(
                ModEnchantmentEvents.XP_ENCHANTMENT,
                Enchantment.enchantment(
                        Enchantment.definition(
                                items.getOrThrow(ModTags.Items.EXPERIENCE_SIPHON_ENCHANTABLE),
                                5,  // Weight
                                3,  // Max level
                                Enchantment.dynamicCost(15, 9),
                                Enchantment.dynamicCost(65, 9),
                                4,  // Anvil cost
                                EquipmentSlotGroup.HAND // Supports both Mainhand & Offhand
                        )
                ).build(ModEnchantmentEvents.XP_ENCHANTMENT.location())
        );

    }
}
