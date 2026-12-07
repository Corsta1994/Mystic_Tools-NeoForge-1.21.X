package net.corstagamingmods.mystictools.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ArmorConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.LongValue RED_STEEL_ARMOR_CAPACITY;
    public static final ModConfigSpec.LongValue RED_STEEL_ARMOR_TRANSFER;
    public static final ModConfigSpec.IntValue RED_STEEL_ARMOR_SLOTS;

    public static final ModConfigSpec.LongValue MYSTIC_ARMOR_CAPACITY;
    public static final ModConfigSpec.LongValue MYSTIC_ARMOR_TRANSFER;
    public static final ModConfigSpec.IntValue MYSTIC_ARMOR_SLOTS;

    public static final ModConfigSpec.LongValue MYTHIC_ARMOR_CAPACITY;
    public static final ModConfigSpec.LongValue MYTHIC_ARMOR_TRANSFER;
    public static final ModConfigSpec.IntValue MYTHIC_ARMOR_SLOTS;

    public static final ModConfigSpec.LongValue CELESTIAL_ARMOR_CAPACITY;
    public static final ModConfigSpec.LongValue CELESTIAL_ARMOR_TRANSFER;
    public static final ModConfigSpec.IntValue CELESTIAL_ARMOR_SLOTS;

    // Energy Shield & Celestial Phase Controls
    public static final ModConfigSpec.DoubleValue SHIELD_BASE_MYSTIC;
    public static final ModConfigSpec.DoubleValue SHIELD_BASE_MYTHIC;
    public static final ModConfigSpec.DoubleValue SHIELD_BASE_CELESTIAL;
    public static final ModConfigSpec.DoubleValue SHIELD_PER_CAPACITY_MODULE;
    public static final ModConfigSpec.DoubleValue SHIELD_BASE_RECHARGE_PER_SEC;
    public static final ModConfigSpec.DoubleValue SHIELD_RECHARGE_PER_MODULE;
    public static final ModConfigSpec.LongValue SHIELD_FE_PER_POINT;
    public static final ModConfigSpec.LongValue CELESTIAL_FE_PER_DAMAGE;
    public static final ModConfigSpec.BooleanValue ENABLE_CELESTIAL_PHASE_MODULE;
    public static final ModConfigSpec.LongValue CELESTIAL_PHASE_FE_PER_TICK;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("armor_tiers");
        RED_STEEL_ARMOR_CAPACITY = builder.defineInRange("red_steel_capacity", 250_000L, 10_000L, 100_000_000L);
        RED_STEEL_ARMOR_TRANSFER = builder.defineInRange("red_steel_transfer_rate", 10_000L, 1_000L, 2_500_000L);
        RED_STEEL_ARMOR_SLOTS = builder.defineInRange("red_steel_upgrade_slots", 2, 1, 16);

        MYSTIC_ARMOR_CAPACITY = builder.defineInRange("mystic_capacity", 1_000_000L, 10_000L, 100_000_000L);
        MYSTIC_ARMOR_TRANSFER = builder.defineInRange("mystic_transfer_rate", 50_000L, 1_000L, 2_500_000L);
        MYSTIC_ARMOR_SLOTS = builder.defineInRange("mystic_upgrade_slots", 3, 1, 16);

        MYTHIC_ARMOR_CAPACITY = builder.defineInRange("mythic_capacity", 5_000_000L, 10_000L, 100_000_000L);
        MYTHIC_ARMOR_TRANSFER = builder.defineInRange("mythic_transfer_rate", 250_000L, 1_000L, 2_500_000L);
        MYTHIC_ARMOR_SLOTS = builder.defineInRange("mythic_upgrade_slots", 4, 1, 16);

        CELESTIAL_ARMOR_CAPACITY = builder.defineInRange("celestial_capacity", 25_000_000L, 10_000L, 100_000_000L);
        CELESTIAL_ARMOR_TRANSFER = builder.defineInRange("celestial_transfer_rate", 1_000_000L, 1_000L, 2_500_000L);
        CELESTIAL_ARMOR_SLOTS = builder.defineInRange("celestial_upgrade_slots", 6, 1, 16);
        builder.pop();

        builder.push("energy_shield_and_phase");
        SHIELD_BASE_MYSTIC = builder.defineInRange("baseShieldMysticPerPiece", 10.0, 0.0, 10000.0);
        SHIELD_BASE_MYTHIC = builder.defineInRange("baseShieldMythicPerPiece", 25.0, 0.0, 10000.0);
        SHIELD_BASE_CELESTIAL = builder.defineInRange("baseShieldCelestialPerPiece", 60.0, 0.0, 10000.0);
        SHIELD_PER_CAPACITY_MODULE = builder.defineInRange("shieldBonusPerCapacityModule", 15.0, 0.0, 10000.0);
        SHIELD_BASE_RECHARGE_PER_SEC = builder.defineInRange("baseRechargePerSecond", 2.0, 0.0, 1000.0);
        SHIELD_RECHARGE_PER_MODULE = builder.defineInRange("rechargeBonusPerModule", 2.5, 0.0, 1000.0);
        SHIELD_FE_PER_POINT = builder.defineInRange("feCostPerShieldPoint", 250L, 0L, 1_000_000L);
        CELESTIAL_FE_PER_DAMAGE = builder.defineInRange("celestialFePerDamageAbsorbed", 5_000L, 0L, 10_000_000L);
        ENABLE_CELESTIAL_PHASE_MODULE = builder.comment("Allows the Celestial Phase (No-Clip & See-Through) armor module to function")
                .define("enableCelestialPhaseModule", true);
        CELESTIAL_PHASE_FE_PER_TICK = builder.comment("FE drained per tick while actively phasing through solid blocks")
                .defineInRange("celestialPhaseFePerTick", 500L, 0L, 1_000_000L);
        builder.pop();

        SPEC = builder.build();
    }
}
