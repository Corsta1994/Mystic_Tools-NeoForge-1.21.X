package net.corstagamingmods.mystictools.compat.curios;

import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.curios.CelestialFlightCharmItem;
import net.corstagamingmods.mystictools.item.curios.ConfigurableCurioItem;
import net.corstagamingmods.mystictools.item.curios.DragonsWrathAmuletItem;
import net.corstagamingmods.mystictools.item.custom.MagneticAttractionRingItem;
import net.corstagamingmods.mystictools.item.curios.VoidAnchorCharmItem;
import net.corstagamingmods.mystictools.item.curios.rings.MysticFlightRing;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

public class CuriosCompat {
    public static final String CURIOS_MOD_ID = "curios";

    public static boolean isLoaded() {
        return ModList.get().isLoaded(CURIOS_MOD_ID);
    }

    public static void init() {
        if (isLoaded()) {
            CuriosItems.register();
        }
    }

    public static class CuriosItems {
        // Core & Ascended Set Curios
        public static DeferredItem<Item> MYSTIC_FLIGHT_RING;
        public static DeferredItem<Item> CELESTIAL_FLIGHT_CHARM;
        public static DeferredItem<Item> MYSTIC_VITALITY_NECKLACE;
        public static DeferredItem<Item> DRAGONS_WRATH_AMULET;
        public static DeferredItem<Item> MYSTIC_SWIFTNESS_BELT;
        public static DeferredItem<Item> MYSTIC_WARDING_CLOAK;

        // Basic Utility Rings (mystic_ring_slot)
        public static DeferredItem<Item> NIGHT_VISION_RING;
        public static DeferredItem<Item> WATER_BREATHING_RING;
        public static DeferredItem<Item> FIRE_WARD_RING;

        // Potency-Configurable Rings (mystic_ring_slot)
        public static DeferredItem<Item> SPEED_RING;
        public static DeferredItem<Item> HASTE_RING;
        public static DeferredItem<Item> STRENGTH_RING;
        public static DeferredItem<Item> RESISTANCE_RING;
        public static DeferredItem<Item> REGENERATION_RING;
        public static DeferredItem<Item> ABSORPTION_RING;

        // Mid-Game Utility & Protection Curios (mystic_ring_slot & mystic_charm_slot)
        public static DeferredItem<Item> ABYSSAL_CLARITY_CHARM;
        public static DeferredItem<Item> WITHER_WARD_CHARM;
        public static DeferredItem<Item> CHRONO_ACCELERATION_RING;
        public static DeferredItem<Item> MAGNETIC_ATTRACTION_RING;
        public static DeferredItem<Item> SOUL_LEECH_TOTEM;

        // Late-Game Void Salvation Curio (mystic_charm_slot)
        public static DeferredItem<Item> VOID_ANCHOR_CHARM;

        public static void register() {
            // Core & Ascended Set
            MYSTIC_FLIGHT_RING = ItemsRegister.ITEMS.register("mystic_flight_ring", MysticFlightRing::new);
            CELESTIAL_FLIGHT_CHARM = ItemsRegister.ITEMS.register("celestial_flight_charm",
                    () -> new CelestialFlightCharmItem(new Item.Properties()));

            MYSTIC_VITALITY_NECKLACE = ItemsRegister.ITEMS.register("mystic_vitality_necklace",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("+" + (int) (CuriosAndUtilityConfig.NECKLACE_MAX_HEALTH.get() / 2.0) + " Max Hearts")
                                    .withStyle(ChatFormatting.RED),
                            Component.literal("Passively regenerates health while worn")
                                    .withStyle(ChatFormatting.GRAY)
                    ), true));
            DRAGONS_WRATH_AMULET = ItemsRegister.ITEMS.register("dragons_wrath_amulet",
                    () -> new DragonsWrathAmuletItem(new Item.Properties()));

            MYSTIC_SWIFTNESS_BELT = ItemsRegister.ITEMS.register("mystic_swiftness_belt",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("+" + (int) Math.round(CuriosAndUtilityConfig.BELT_MOVEMENT_SPEED.get() * 100) + "% Movement Speed")
                                    .withStyle(ChatFormatting.AQUA),
                            Component.literal("+" + CuriosAndUtilityConfig.BELT_STEP_HEIGHT.get() + " Step Height")
                                    .withStyle(ChatFormatting.GRAY)
                    ), true));

            MYSTIC_WARDING_CLOAK = ItemsRegister.ITEMS.register("mystic_warding_cloak",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("+" + CuriosAndUtilityConfig.CLOAK_ARMOR.get().intValue() + " Armor & +"
                                            + (int) Math.round(CuriosAndUtilityConfig.CLOAK_KNOCKBACK_RESIST.get() * 100) + "% Knockback Resist")
                                    .withStyle(ChatFormatting.GOLD),
                            Component.literal("-" + (int) Math.round(CuriosAndUtilityConfig.CLOAK_FALL_REDUCTION.get() * 100) + "% Fall Damage")
                                    .withStyle(ChatFormatting.GRAY)
                    ), true));

            // Basic Utility Rings
            NIGHT_VISION_RING = ItemsRegister.ITEMS.register("night_vision_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Grants permanent Night Vision").withStyle(ChatFormatting.AQUA)
                    )));
            WATER_BREATHING_RING = ItemsRegister.ITEMS.register("water_breathing_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Grants permanent Water Breathing").withStyle(ChatFormatting.BLUE)
                    )));
            FIRE_WARD_RING = ItemsRegister.ITEMS.register("fire_ward_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Grants permanent Fire Resistance").withStyle(ChatFormatting.GOLD)
                    )));

            // Potency-Configurable Rings
            SPEED_RING = ItemsRegister.ITEMS.register("speed_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Grants Speed " + toRoman(CuriosAndUtilityConfig.RING_SPEED_AMPLIFIER.get() + 1))
                                    .withStyle(ChatFormatting.AQUA)
                    )));
            HASTE_RING = ItemsRegister.ITEMS.register("haste_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Grants Haste " + toRoman(CuriosAndUtilityConfig.RING_HASTE_AMPLIFIER.get() + 1))
                                    .withStyle(ChatFormatting.YELLOW)
                    )));
            STRENGTH_RING = ItemsRegister.ITEMS.register("strength_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Grants Strength " + toRoman(CuriosAndUtilityConfig.RING_STRENGTH_AMPLIFIER.get() + 1))
                                    .withStyle(ChatFormatting.RED)
                    )));
            RESISTANCE_RING = ItemsRegister.ITEMS.register("resistance_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Grants Resistance " + toRoman(CuriosAndUtilityConfig.RING_RESISTANCE_AMPLIFIER.get() + 1))
                                    .withStyle(ChatFormatting.GRAY)
                    )));
            REGENERATION_RING = ItemsRegister.ITEMS.register("regeneration_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Grants Regeneration " + toRoman(CuriosAndUtilityConfig.RING_REGEN_AMPLIFIER.get() + 1))
                                    .withStyle(ChatFormatting.LIGHT_PURPLE)
                    )));
            ABSORPTION_RING = ItemsRegister.ITEMS.register("absorption_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Periodically grants Absorption " + toRoman(CuriosAndUtilityConfig.RING_ABSORPTION_AMPLIFIER.get() + 1))
                                    .withStyle(ChatFormatting.GOLD)
                    )));

            // Mid-Game Protection & Utility Curios
            ABYSSAL_CLARITY_CHARM = ItemsRegister.ITEMS.register("abyssal_clarity_charm",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Immunity to Warden Darkness & Blindness").withStyle(ChatFormatting.DARK_AQUA)
                    )));
            WITHER_WARD_CHARM = ItemsRegister.ITEMS.register("wither_ward_charm",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Immunity to Wither & Poison effects").withStyle(ChatFormatting.DARK_PURPLE)
                    )));
            CHRONO_ACCELERATION_RING = ItemsRegister.ITEMS.register("chrono_acceleration_ring",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Accelerates crops & machines within " + CuriosAndUtilityConfig.CHRONO_RING_RADIUS.get() + " blocks")
                                    .withStyle(ChatFormatting.GREEN)
                    )));
            MAGNETIC_ATTRACTION_RING = ItemsRegister.ITEMS.register("magnetic_attraction_ring",
                    () -> new MagneticAttractionRingItem(new Item.Properties()));
            SOUL_LEECH_TOTEM = ItemsRegister.ITEMS.register("soul_leech_totem",
                    () -> new ConfigurableCurioItem(() -> List.of(
                            Component.literal("Converts mob kills into Absorption hearts & bonus XP")
                                    .withStyle(ChatFormatting.LIGHT_PURPLE)
                    )));

            // Late-Game Void Anchor Charm
            VOID_ANCHOR_CHARM = ItemsRegister.ITEMS.register("void_anchor_charm",
                    () -> new VoidAnchorCharmItem(new Item.Properties()));
        }
        private static String toRoman(int level) {
            return switch (level) {
                case 1 -> "I";
                case 2 -> "II";
                case 3 -> "III";
                case 4 -> "IV";
                case 5 -> "V";
                default -> String.valueOf(level);
            };
        }
    }
}
