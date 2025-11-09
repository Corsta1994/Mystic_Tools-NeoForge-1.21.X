package net.corstagamingmods.mystictools.trim;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.armortrim.TrimMaterial;

import java.util.Map;

public class TrimMaterials {
    public static final ResourceKey<TrimMaterial> TIN =
            ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "tin"));
    public static final ResourceKey<TrimMaterial> BRONZE =
            ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "bronze"));
    public static final ResourceKey<TrimMaterial> STEEL =
            ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "steel"));
    public static final ResourceKey<TrimMaterial> RED_STEEL =
            ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "red_steel"));
    public static final ResourceKey<TrimMaterial> MYSTIC_STEEL =
            ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_steel"));
    public static final ResourceKey<TrimMaterial> MYTHIC_MYSTIC =
            ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mythic_mystic"));
    public static void bootstrap(BootstrapContext<TrimMaterial> context) {
        register(context, TIN, ItemsRegister.TIN_INGOT.get(), Style.EMPTY.withColor(TextColor.parseColor("#031cfc").getOrThrow()),0.8F);
        register(context, BRONZE, ItemsRegister.BRONZE_INGOT.get(), Style.EMPTY.withColor(TextColor.parseColor("#f5ae25").getOrThrow()),0.8F);
        register(context, STEEL, ItemsRegister.STEEL_INGOT.get(), Style.EMPTY.withColor(TextColor.parseColor("#636363").getOrThrow()),0.8F);
        register(context, RED_STEEL, ItemsRegister.RED_STEEL_INGOT.get(), Style.EMPTY.withColor(TextColor.parseColor("#5c0000").getOrThrow()),0.8F);
        register(context, MYSTIC_STEEL, ItemsRegister.MYSTIC_STEEL_INGOT.get(), Style.EMPTY.withColor(TextColor.parseColor("#bd009d").getOrThrow()),0.8F);
        register(context, MYTHIC_MYSTIC, ItemsRegister.MYSTIC_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#ff00de").getOrThrow()),0.8F);
    }
    private static void register(BootstrapContext<TrimMaterial> context, ResourceKey<TrimMaterial>trimKey, Item item,
                                 Style style,float itemModelIndex) {
        TrimMaterial trimmaterial = TrimMaterial.create(trimKey.location().getPath(),item,itemModelIndex,
                Component.translatable(Util.makeDescriptionId("trim_material", trimKey.location())).withStyle(style), Map.of());
        context.register(trimKey, trimmaterial);
    }
}
