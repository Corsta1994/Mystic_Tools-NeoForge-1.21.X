package net.corstagamingmods.mystictools.trim;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.armortrim.TrimPattern;
import net.neoforged.neoforge.registries.DeferredItem;

public class TrimPatterns {
    public static final ResourceKey<TrimPattern> MYSTIC = ResourceKey.create(Registries.TRIM_PATTERN,
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic"));

    public static void bootstrap(BootstrapContext<TrimPattern> context) {
        register(context, ItemsRegister.MYSTIC_SMITHING_TEMPLATE, MYSTIC);
    }

    private static void register(BootstrapContext<TrimPattern> context, DeferredItem<Item> item, ResourceKey<TrimPattern> key) {
        TrimPattern trimPattern = new TrimPattern(key.location(), item.getDelegate(),
                Component.translatable(Util.makeDescriptionId("trim_pattern", key.location())), false);
        context.register(key, trimPattern);
    }
}
