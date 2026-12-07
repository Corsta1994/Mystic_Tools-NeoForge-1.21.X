package net.corstagamingmods.mystictools.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import java.util.List;

public class ToolsConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.LongValue TOOL_T1_CAPACITY, TOOL_T1_TRANSFER;
    public static final ModConfigSpec.IntValue TOOL_T1_SLOTS;
    public static final ModConfigSpec.DoubleValue TOOL_T1_DAMAGE, TOOL_T1_SPEED;

    public static final ModConfigSpec.LongValue TOOL_T2_CAPACITY, TOOL_T2_TRANSFER;
    public static final ModConfigSpec.IntValue TOOL_T2_SLOTS;
    public static final ModConfigSpec.DoubleValue TOOL_T2_DAMAGE, TOOL_T2_SPEED;

    public static final ModConfigSpec.LongValue TOOL_T3_CAPACITY, TOOL_T3_TRANSFER;
    public static final ModConfigSpec.IntValue TOOL_T3_SLOTS;
    public static final ModConfigSpec.DoubleValue TOOL_T3_DAMAGE, TOOL_T3_SPEED;

    public static final ModConfigSpec.LongValue TOOL_T4_CAPACITY, TOOL_T4_TRANSFER;
    public static final ModConfigSpec.IntValue TOOL_T4_SLOTS;
    public static final ModConfigSpec.DoubleValue TOOL_T4_DAMAGE, TOOL_T4_SPEED;

    public static final ModConfigSpec.DoubleValue REINFORCED_BOW_DAMAGE, REINFORCED_BOW_GRAVITY, REINFORCED_BOW_ZOOM;
    public static final ModConfigSpec.IntValue REINFORCED_BOW_DRAW_TICKS;
    public static final ModConfigSpec.BooleanValue REINFORCED_BOW_INFINITE_AMMO, REINFORCED_BOW_CONSUME_SPECIAL_ARROWS;

    public static final ModConfigSpec.DoubleValue MYSTIC_BOW_DAMAGE, MYSTIC_BOW_GRAVITY, MYSTIC_BOW_ZOOM;
    public static final ModConfigSpec.IntValue MYSTIC_BOW_DRAW_TICKS;
    public static final ModConfigSpec.BooleanValue MYSTIC_BOW_INFINITE_AMMO, MYSTIC_BOW_CONSUME_SPECIAL_ARROWS;

    public static final ModConfigSpec.DoubleValue MYTHIC_BOW_DAMAGE, MYTHIC_BOW_GRAVITY, MYTHIC_BOW_ZOOM;
    public static final ModConfigSpec.IntValue MYTHIC_BOW_DRAW_TICKS;
    public static final ModConfigSpec.BooleanValue MYTHIC_BOW_INFINITE_AMMO, MYTHIC_BOW_CONSUME_SPECIAL_ARROWS;

    public static final ModConfigSpec.DoubleValue CELESTIAL_BOW_DAMAGE, CELESTIAL_BOW_GRAVITY, CELESTIAL_BOW_ZOOM;
    public static final ModConfigSpec.IntValue CELESTIAL_BOW_DRAW_TICKS;
    public static final ModConfigSpec.BooleanValue CELESTIAL_BOW_INFINITE_AMMO, CELESTIAL_BOW_CONSUME_SPECIAL_ARROWS;

    public static final ModConfigSpec.ConfigValue<List<? extends String>> INFINITE_ARROWS_WHITELIST;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> INFINITE_ARROWS_BLACKLIST;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> INFINITE_POTIONS_WHITELIST;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> INFINITE_POTIONS_BLACKLIST;

    public static final ModConfigSpec.BooleanValue ALLOW_RANGED_WEAPONS, USE_ACTUAL_DAMAGE, ALLOW_PASSIVE_MOBS, PLAY_EFFECTS;
    public static final ModConfigSpec.DoubleValue RANGED_XP_MULTIPLIER, BASE_CHANCE, CHANCE_PER_LEVEL, DAMAGE_TO_XP_MULTIPLIER;
    public static final ModConfigSpec.IntValue MIN_XP_AMOUNT, COOLDOWN_TICKS;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> ENTITY_WHITELIST;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> ENTITY_BLACKLIST;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("tools");
        TOOL_T1_CAPACITY = builder.defineInRange("toolRedSteelCapacity", 250_000L, 1_000L, Long.MAX_VALUE);
        TOOL_T1_TRANSFER = builder.defineInRange("toolRedSteelTransfer", 10_000L, 100L, Long.MAX_VALUE);
        TOOL_T1_SLOTS = builder.defineInRange("toolRedSteelSlots", 2, 0, 8);
        TOOL_T1_DAMAGE = builder.defineInRange("toolRedSteelBaseDamage", 10.0, 1.0, 10000.0);
        TOOL_T1_SPEED = builder.defineInRange("toolRedSteelMiningSpeed", 10.0, 1.0, 1000.0);

        TOOL_T2_CAPACITY = builder.defineInRange("toolMysticCapacity", 1_000_000L, 1_000L, Long.MAX_VALUE);
        TOOL_T2_TRANSFER = builder.defineInRange("toolMysticTransfer", 50_000L, 100L, Long.MAX_VALUE);
        TOOL_T2_SLOTS = builder.defineInRange("toolMysticSlots", 3, 0, 8);
        TOOL_T2_DAMAGE = builder.defineInRange("toolMysticBaseDamage", 16.0, 1.0, 10000.0);
        TOOL_T2_SPEED = builder.defineInRange("toolMysticMiningSpeed", 16.0, 1.0, 1000.0);

        TOOL_T3_CAPACITY = builder.defineInRange("toolMythicCapacity", 5_000_000L, 1_000L, Long.MAX_VALUE);
        TOOL_T3_TRANSFER = builder.defineInRange("toolMythicTransfer", 250_000L, 100L, Long.MAX_VALUE);
        TOOL_T3_SLOTS = builder.defineInRange("toolMythicSlots", 4, 0, 8);
        TOOL_T3_DAMAGE = builder.defineInRange("toolMythicBaseDamage", 26.0, 1.0, 10000.0);
        TOOL_T3_SPEED = builder.defineInRange("toolMythicMiningSpeed", 22.0, 1.0, 1000.0);

        TOOL_T4_CAPACITY = builder.defineInRange("toolCelestialCapacity", 25_000_000L, 1_000L, Long.MAX_VALUE);
        TOOL_T4_TRANSFER = builder.defineInRange("toolCelestialTransfer", 1_000_000L, 100L, Long.MAX_VALUE);
        TOOL_T4_SLOTS = builder.defineInRange("toolCelestialSlots", 6, 0, 8);
        TOOL_T4_DAMAGE = builder.defineInRange("toolCelestialBaseDamage", 45.0, 1.0, 10000.0);
        TOOL_T4_SPEED = builder.defineInRange("toolCelestialMiningSpeed", 32.0, 1.0, 1000.0);
        builder.pop();

        builder.push("bows");
        builder.push("reinforced_bow");
        REINFORCED_BOW_DAMAGE = builder.defineInRange("damageMultiplier", 1.25, 0.1, 100.0);
        REINFORCED_BOW_DRAW_TICKS = builder.defineInRange("drawTicks", 18, 1, 200);
        REINFORCED_BOW_GRAVITY = builder.defineInRange("arrowGravityMultiplier", 0.85, 0.0, 5.0);
        REINFORCED_BOW_ZOOM = builder.defineInRange("zoomFactor", 0.15, 0.0, 0.9);
        REINFORCED_BOW_INFINITE_AMMO = builder.define("infiniteAmmo", false);
        REINFORCED_BOW_CONSUME_SPECIAL_ARROWS = builder.define("consumeSpecialArrows", true);
        builder.pop();

        builder.push("mystic_bow");
        MYSTIC_BOW_DAMAGE = builder.defineInRange("damageMultiplier", 1.6, 0.1, 100.0);
        MYSTIC_BOW_DRAW_TICKS = builder.defineInRange("drawTicks", 14, 1, 200);
        MYSTIC_BOW_GRAVITY = builder.defineInRange("arrowGravityMultiplier", 0.65, 0.0, 5.0);
        MYSTIC_BOW_ZOOM = builder.defineInRange("zoomFactor", 0.22, 0.0, 0.9);
        MYSTIC_BOW_INFINITE_AMMO = builder.define("infiniteAmmo", true);
        MYSTIC_BOW_CONSUME_SPECIAL_ARROWS = builder.define("consumeSpecialArrows", true);
        builder.pop();

        builder.push("mythic_bow");
        MYTHIC_BOW_DAMAGE = builder.defineInRange("damageMultiplier", 2.2, 0.1, 100.0);
        MYTHIC_BOW_DRAW_TICKS = builder.defineInRange("drawTicks", 10, 1, 200);
        MYTHIC_BOW_GRAVITY = builder.defineInRange("arrowGravityMultiplier", 0.4, 0.0, 5.0);
        MYTHIC_BOW_ZOOM = builder.defineInRange("zoomFactor", 0.30, 0.0, 0.9);
        MYTHIC_BOW_INFINITE_AMMO = builder.define("infiniteAmmo", true);
        MYTHIC_BOW_CONSUME_SPECIAL_ARROWS = builder.define("consumeSpecialArrows", false);
        builder.pop();

        builder.push("celestial_bow");
        CELESTIAL_BOW_DAMAGE = builder.defineInRange("celestialBowDamage", 18.0, 1.0, 10000.0);
        CELESTIAL_BOW_DRAW_TICKS = builder.defineInRange("celestialBowDrawTicks", 8, 1, 100);
        CELESTIAL_BOW_GRAVITY = builder.defineInRange("celestialBowGravity", 0.01, 0.0, 1.0);
        CELESTIAL_BOW_ZOOM = builder.defineInRange("celestialBowZoom", 0.45, 0.0, 0.95);
        CELESTIAL_BOW_INFINITE_AMMO = builder.define("celestialBowInfiniteAmmo", true);
        CELESTIAL_BOW_CONSUME_SPECIAL_ARROWS = builder.define("celestialBowConsumeSpecialArrows", false);
        builder.pop();

        INFINITE_ARROWS_WHITELIST = builder.defineListAllowEmpty("infiniteArrowsWhitelist", List.of(), () -> "minecraft:item_id", o -> o instanceof String);
        INFINITE_ARROWS_BLACKLIST = builder.defineListAllowEmpty("infiniteArrowsBlacklist", List.of(), () -> "minecraft:item_id", o -> o instanceof String);
        INFINITE_POTIONS_WHITELIST = builder.defineListAllowEmpty("infinitePotionsWhitelist", List.of(), () -> "minecraft:potion_id", o -> o instanceof String);
        INFINITE_POTIONS_BLACKLIST = builder.defineListAllowEmpty("infinitePotionsBlacklist", List.of(), () -> "minecraft:potion_id", o -> o instanceof String);
        builder.pop();

        builder.push("experience_siphon");
        ALLOW_RANGED_WEAPONS = builder.define("allowRangedWeapons", true);
        RANGED_XP_MULTIPLIER = builder.defineInRange("rangedXpMultiplier", 0.75, 0.0, 100.0);
        ENTITY_WHITELIST = builder.defineListAllowEmpty("entityWhitelist", List.of(), () -> "minecraft:entity_id", o -> o instanceof String);
        BASE_CHANCE = builder.defineInRange("baseChance", 0.15, 0.0, 1.0);
        CHANCE_PER_LEVEL = builder.defineInRange("chancePerLevel", 0.10, 0.0, 1.0);
        DAMAGE_TO_XP_MULTIPLIER = builder.defineInRange("damageToXpMultiplier", 0.5, 0.0, 100.0);
        MIN_XP_AMOUNT = builder.defineInRange("minXpAmount", 1, 1, 1000);
        USE_ACTUAL_DAMAGE = builder.define("useActualDamage", true);
        COOLDOWN_TICKS = builder.defineInRange("cooldownTicks", 20, 0, 1200);
        ALLOW_PASSIVE_MOBS = builder.define("allowPassiveMobs", false);
        ENTITY_BLACKLIST = builder.defineListAllowEmpty("entityBlacklist", List.of("minecraft:armor_stand", "minecraft:marker"), () -> "minecraft:entity_id", o -> o instanceof String);
        PLAY_EFFECTS = builder.define("playEffects", true);
        builder.pop();

        SPEC = builder.build();
    }
}
