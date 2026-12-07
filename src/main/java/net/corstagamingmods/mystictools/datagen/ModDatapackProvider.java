package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.datagen.data.MysticDatapackProvider;
import net.corstagamingmods.mystictools.event.ModEnchantmentEvents;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModDatapackProvider extends DatapackBuiltinEntriesProvider {

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            // ... keep your existing .add(Registries.CONFIGURED_FEATURE, ...), BIOME, TRIM_MATERIAL, etc. ...
            .add(Registries.ENCHANTMENT, MysticDatapackProvider::bootstrapEnchantments);

    public ModDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(MysticTools.MOD_ID));
    }

    private static void bootstrapEnchantments(BootstrapContext<Enchantment> context) {
        var items = context.lookup(Registries.ITEM);

        context.register(
                ModEnchantmentEvents.XP_ENCHANTMENT,
                Enchantment.enchantment(
                        Enchantment.definition(
                                items.getOrThrow(ItemTags.WEAPON_ENCHANTABLE),
                                5,  // Weight
                                3,  // Max level
                                Enchantment.dynamicCost(15, 9),
                                Enchantment.dynamicCost(65, 9),
                                4,  // Anvil cost
                                EquipmentSlotGroup.MAINHAND
                        )
                ).build(ModEnchantmentEvents.XP_ENCHANTMENT.location())
        );
    }
}
