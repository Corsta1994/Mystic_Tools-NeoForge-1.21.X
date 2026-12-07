package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;

public class ModTags {
    public static class Entities {
        public static final TagKey<EntityType<?>> EXPERIENCE_SIPHON_BLACKLIST = TagKey.create(
                Registries.ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "experience_siphon_blacklist")
        );
        public static final TagKey<EntityType<?>> EXPERIENCE_SIPHON_WHITELIST = TagKey.create(
                Registries.ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "experience_siphon_whitelist")
        );
    }
    public static class Items {
        public static final TagKey<Item> EXPERIENCE_SIPHON_ENCHANTABLE = TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "enchantable/experience_siphon")
        );
        public static final TagKey<Item> FLIGHT_RING_FUEL_LOW = TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "flight_ring_fuel/low")
        );
        public static final TagKey<Item> FLIGHT_RING_FUEL_MEDIUM = TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "flight_ring_fuel/medium")
        );
        public static final TagKey<Item> FLIGHT_RING_FUEL_HIGH = TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "flight_ring_fuel/high")
        );
        public static final TagKey<Item> INFINITE_ARROWS_WHITELIST = TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "infinite_arrows_whitelist")
        );

        public static final TagKey<Item> INFINITE_ARROWS_BLACKLIST = TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "infinite_arrows_blacklist")
        );

    }
        public static class Potions {
            public static final TagKey<Potion> INFINITE_POTIONS_WHITELIST = TagKey.create(
                    Registries.POTION,
                    ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "infinite_potions_whitelist")
            );
            public static final TagKey<Potion> INFINITE_POTIONS_BLACKLIST = TagKey.create(
                    Registries.POTION,
                    ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "infinite_potions_blacklist")
        );
    }
}
