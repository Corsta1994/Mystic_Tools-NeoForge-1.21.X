package net.corstagamingmods.mystictools.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CuriosAndUtilityConfig {
    public static final ModConfigSpec SPEC;

    public enum FlightRingMode {
        INFINITE,
        DURABILITY,
        ENERGY
    }

    // Tomes
    public static final ModConfigSpec.IntValue MYSTIC_TOME_RANGE, MYTHIC_TOME_RANGE, CELESTIAL_TOME_RANGE;
    public static final ModConfigSpec.LongValue TOME_FE_PER_ACTIVE_BLOCK, TOME_FE_PER_ACTIVE_POTION;
    public static final ModConfigSpec.IntValue CELESTIAL_BASE_FORTUNE, CELESTIAL_FORTUNE_PER_PAGE, CELESTIAL_MAX_PAGES;
    public static final ModConfigSpec.IntValue CELESTIAL_VEIN_MINE_MAX_BLOCKS;
    public static final ModConfigSpec.LongValue CELESTIAL_VEIN_MINE_FE_PER_BLOCK;
    public static final ModConfigSpec.DoubleValue CELESTIAL_XP_MULTIPLIER;

    // Batteries
    public static final ModConfigSpec.IntValue BATTERY_MAX_UPGRADES_PER_SLOT;
    public static final ModConfigSpec.LongValue BATTERY_T1_CAPACITY, BATTERY_T1_TRANSFER;
    public static final ModConfigSpec.IntValue BATTERY_T1_UPGRADE_SLOTS;
    public static final ModConfigSpec.LongValue BATTERY_T2_CAPACITY, BATTERY_T2_TRANSFER;
    public static final ModConfigSpec.IntValue BATTERY_T2_UPGRADE_SLOTS;
    public static final ModConfigSpec.LongValue BATTERY_T3_CAPACITY, BATTERY_T3_TRANSFER;
    public static final ModConfigSpec.IntValue BATTERY_T3_UPGRADE_SLOTS;

    // Flight Ring
    public static final ModConfigSpec.EnumValue<FlightRingMode> FLIGHT_RING_MODE;
    public static final ModConfigSpec.IntValue FLIGHT_RING_MAX_DURABILITY, FLIGHT_RING_DURABILITY_TICK_INTERVAL;
    public static final ModConfigSpec.IntValue FLIGHT_RING_ENERGY_CAPACITY, FLIGHT_RING_ENERGY_PER_TICK, FLIGHT_RING_ENERGY_TRANSFER;
    public static final ModConfigSpec.IntValue FLIGHT_RING_FUEL_LOW_FE, FLIGHT_RING_FUEL_MEDIUM_FE, FLIGHT_RING_FUEL_HIGH_FE;

    // Curio Accessories & Set Bonus
    public static final ModConfigSpec.DoubleValue NECKLACE_MAX_HEALTH;
    public static final ModConfigSpec.IntValue NECKLACE_REGEN_INTERVAL;
    public static final ModConfigSpec.DoubleValue BELT_MOVEMENT_SPEED, BELT_STEP_HEIGHT;
    public static final ModConfigSpec.DoubleValue CLOAK_ARMOR, CLOAK_KNOCKBACK_RESIST, CLOAK_FALL_REDUCTION;
    public static final ModConfigSpec.BooleanValue ENABLE_CURIO_SET_BONUS;
    public static final ModConfigSpec.DoubleValue SET_BONUS_ATTACK_DAMAGE, SET_BONUS_FLIGHT_COST_MULTIPLIER;

    // Endgame & Midgame Curios
    public static final ModConfigSpec.LongValue CELESTIAL_CHARM_CAPACITY, CELESTIAL_CHARM_MAX_TRANSFER;
    public static final ModConfigSpec.IntValue CELESTIAL_CHARM_FLIGHT_FE_PER_TICK;

    public static final ModConfigSpec.LongValue DRAGONS_WRATH_CAPACITY, DRAGONS_WRATH_MAX_TRANSFER;
    public static final ModConfigSpec.DoubleValue DRAGONS_WRATH_MAX_BONUS_HEALTH;
    public static final ModConfigSpec.IntValue DRAGONS_WRATH_SHOCKWAVE_FE_COST, DRAGONS_WRATH_SHOCKWAVE_COOLDOWN_TICKS;

    public static final ModConfigSpec.IntValue RING_SPEED_AMPLIFIER, RING_HASTE_AMPLIFIER, RING_STRENGTH_AMPLIFIER;
    public static final ModConfigSpec.IntValue RING_RESISTANCE_AMPLIFIER, RING_REGEN_AMPLIFIER;
    public static final ModConfigSpec.IntValue RING_ABSORPTION_AMPLIFIER, RING_ABSORPTION_REFRESH_TICKS;

    public static final ModConfigSpec.IntValue CHRONO_RING_RADIUS, CHRONO_RING_EXTRA_TICKS;
    public static final ModConfigSpec.DoubleValue MAGNET_RING_RADIUS;
    public static final ModConfigSpec.IntValue MAGNET_INHIBITOR_DEFAULT_RADIUS, MAGNET_INHIBITOR_MAX_RADIUS;
    public static final ModConfigSpec.IntValue SOUL_TOTEM_MAX_ABSORPTION;

    public static final ModConfigSpec.LongValue VOID_ANCHOR_CAPACITY, VOID_ANCHOR_MAX_TRANSFER;
    public static final ModConfigSpec.IntValue VOID_ANCHOR_RESCUE_FE_COST, VOID_ANCHOR_COOLDOWN_TICKS;

    // Kit's Fox Charm
    public static final ModConfigSpec.IntValue KIT_KEEN_INSTINCTS_RANGE, KIT_LUCKY_POUNCE_COOLDOWN_TICKS;
    public static final ModConfigSpec.DoubleValue KIT_LUCKY_POUNCE_CHANCE;

    // Charging Crystal, Warp Linkers & Wireless Redstone
    public static final ModConfigSpec.LongValue CHARGING_CRYSTAL_BASE_CAPACITY, CHARGING_CRYSTAL_BASE_TRANSFER;
    public static final ModConfigSpec.LongValue CHARGING_CRYSTAL_CHUNK_LOAD_FE_PER_TICK;

    public static final ModConfigSpec.IntValue WARP_LINKER_T1_MAX_PADS, WARP_LINKER_T2_MAX_PADS, WARP_LINKER_T3_MAX_PADS;
    public static final ModConfigSpec.LongValue WARP_FE_SAME_DIM, WARP_FE_CROSS_DIM;
    public static final ModConfigSpec.IntValue WIRELESS_REDSTONE_RANGE;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("curio_tomes");
        MYSTIC_TOME_RANGE = builder.defineInRange("mysticTomeRange", 16, 4, 64);
        MYTHIC_TOME_RANGE = builder.defineInRange("mythicTomeRange", 24, 8, 96);
        CELESTIAL_TOME_RANGE = builder.defineInRange("celestialTomeRange", 32, 8, 128);
        TOME_FE_PER_ACTIVE_BLOCK = builder.defineInRange("tomeFePerActiveBlockSlot", 5L, 0L, 10_000L);
        TOME_FE_PER_ACTIVE_POTION = builder.defineInRange("tomeFePerActivePotionSlot", 15L, 0L, 10_000L);
        CELESTIAL_BASE_FORTUNE = builder.defineInRange("celestialTomeBaseFortune", 5, 1, 50);
        CELESTIAL_FORTUNE_PER_PAGE = builder.defineInRange("celestialTomeFortunePerPage", 2, 1, 20);
        CELESTIAL_MAX_PAGES = builder.defineInRange("celestialTomeMaxPages", 10, 1, 20);
        CELESTIAL_VEIN_MINE_MAX_BLOCKS = builder.defineInRange("celestialVeinMineMaxBlocks", 16, 1, 64);
        CELESTIAL_VEIN_MINE_FE_PER_BLOCK = builder.defineInRange("celestialVeinMineFePerBlock", 250L, 0L, 100_000L);
        CELESTIAL_XP_MULTIPLIER = builder.defineInRange("celestialTomeXpMultiplier", 1.5, 1.0, 10.0);
        builder.pop();

        builder.push("batteries");
        BATTERY_MAX_UPGRADES_PER_SLOT = builder.defineInRange("maxUpgradesPerSlot", 8, 1, 64);
        BATTERY_T1_CAPACITY = builder.defineInRange("t1BaseCapacity", 500_000L, 1_000L, 1_000_000_000_000L);
        BATTERY_T1_TRANSFER = builder.defineInRange("t1MaxTransfer", 2500L, 1L, 10_000_000L);
        BATTERY_T1_UPGRADE_SLOTS = builder.defineInRange("t1UpgradeSlots", 1, 1, 16);

        BATTERY_T2_CAPACITY = builder.defineInRange("t2BaseCapacity", 2_500_000L, 1_000L, 1_000_000_000_000L);
        BATTERY_T2_TRANSFER = builder.defineInRange("t2MaxTransfer", 10000L, 1L, 10_000_000L);
        BATTERY_T2_UPGRADE_SLOTS = builder.defineInRange("t2UpgradeSlots", 2, 1, 16);

        BATTERY_T3_CAPACITY = builder.defineInRange("t3BaseCapacity", 10_000_000L, 1_000L, 1_000_000_000_000L);
        BATTERY_T3_TRANSFER = builder.defineInRange("t3MaxTransfer", 50000L, 1L, 10_000_000L);
        BATTERY_T3_UPGRADE_SLOTS = builder.defineInRange("t3UpgradeSlots", 4, 1, 16);
        builder.pop();

        builder.push("flight_ring");
        FLIGHT_RING_MODE = builder.defineEnum("mode", FlightRingMode.ENERGY);
        FLIGHT_RING_MAX_DURABILITY = builder.defineInRange("maxDurability", 1200, 1, 1000000);
        FLIGHT_RING_DURABILITY_TICK_INTERVAL = builder.defineInRange("durabilityTickInterval", 20, 1, 12000);
        FLIGHT_RING_ENERGY_CAPACITY = builder.defineInRange("energyCapacity", 100000, 100, 100000000);
        FLIGHT_RING_ENERGY_PER_TICK = builder.defineInRange("energyPerTick", 40, 1, 100000);
        FLIGHT_RING_ENERGY_TRANSFER = builder.defineInRange("energyTransferRate", 1000, 1, 1000000);
        FLIGHT_RING_FUEL_LOW_FE = builder.defineInRange("fuelLowEnergyValue", 2500, 1, 10000000);
        FLIGHT_RING_FUEL_MEDIUM_FE = builder.defineInRange("fuelMediumEnergyValue", 10000, 1, 10000000);
        FLIGHT_RING_FUEL_HIGH_FE = builder.defineInRange("fuelHighEnergyValue", 40000, 1, 10000000);
        builder.pop();

        builder.push("curio_accessories");
        NECKLACE_MAX_HEALTH = builder.defineInRange("necklaceMaxHealth", 8.0, 0.0, 100.0);
        NECKLACE_REGEN_INTERVAL = builder.defineInRange("necklaceRegenInterval", 80, 0, 12000);
        BELT_MOVEMENT_SPEED = builder.defineInRange("beltMovementSpeed", 0.20, 0.0, 5.0);
        BELT_STEP_HEIGHT = builder.defineInRange("beltStepHeight", 0.5, 0.0, 5.0);
        CLOAK_ARMOR = builder.defineInRange("cloakArmor", 4.0, 0.0, 100.0);
        CLOAK_KNOCKBACK_RESIST = builder.defineInRange("cloakKnockbackResist", 0.25, 0.0, 1.0);
        CLOAK_FALL_REDUCTION = builder.defineInRange("cloakFallDamageReduction", 0.50, 0.0, 1.0);
        ENABLE_CURIO_SET_BONUS = builder.define("enableSetBonus", true);
        SET_BONUS_ATTACK_DAMAGE = builder.defineInRange("setBonusAttackDamage", 0.15, 0.0, 5.0);
        SET_BONUS_FLIGHT_COST_MULTIPLIER = builder.defineInRange("setBonusFlightCostMultiplier", 0.5, 0.0, 1.0);
        builder.pop();

        builder.push("endgame_and_midgame_curios");
        CELESTIAL_CHARM_CAPACITY = builder.defineInRange("celestialCharmCapacity", 25_000_000L, 100_000L, Long.MAX_VALUE);
        CELESTIAL_CHARM_MAX_TRANSFER = builder.defineInRange("celestialCharmMaxTransfer", 250_000L, 1_000L, Long.MAX_VALUE);
        CELESTIAL_CHARM_FLIGHT_FE_PER_TICK = builder.defineInRange("celestialCharmFlightFePerTick", 40, 0, 100_000);

        DRAGONS_WRATH_CAPACITY = builder.defineInRange("dragonsWrathCapacity", 50_000_000L, 100_000L, Long.MAX_VALUE);
        DRAGONS_WRATH_MAX_TRANSFER = builder.defineInRange("dragonsWrathMaxTransfer", 500_000L, 1_000L, Long.MAX_VALUE);
        DRAGONS_WRATH_MAX_BONUS_HEALTH = builder.defineInRange("dragonsWrathMaxBonusHealth", 40.0D, 2.0D, 200.0D);
        DRAGONS_WRATH_SHOCKWAVE_FE_COST = builder.defineInRange("dragonsWrathShockwaveFeCost", 50_000, 0, 10_000_000);
        DRAGONS_WRATH_SHOCKWAVE_COOLDOWN_TICKS = builder.defineInRange("dragonsWrathShockwaveCooldownTicks", 200, 20, 6000);
        RING_SPEED_AMPLIFIER = builder.defineInRange("speedRingAmplifier", 1, 0, 9);
        RING_HASTE_AMPLIFIER = builder.defineInRange("hasteRingAmplifier", 1, 0, 9);
        RING_STRENGTH_AMPLIFIER = builder.defineInRange("strengthRingAmplifier", 1, 0, 9);
        RING_RESISTANCE_AMPLIFIER = builder.defineInRange("resistanceRingAmplifier", 0, 0, 4);
        RING_REGEN_AMPLIFIER = builder.defineInRange("regenRingAmplifier", 0, 0, 4);
        RING_ABSORPTION_AMPLIFIER = builder.defineInRange("absorptionRingAmplifier", 1, 0, 9);
        RING_ABSORPTION_REFRESH_TICKS = builder.defineInRange("absorptionRingRefreshTicks", 200, 20, 2400);
        CHRONO_RING_RADIUS = builder.defineInRange("chronoRingRadius", 4, 1, 10);
        CHRONO_RING_EXTRA_TICKS = builder.defineInRange("chronoRingExtraTicks", 3, 1, 20);
        MAGNET_RING_RADIUS = builder.defineInRange("magnetRingRadius", 10.0D, 2.0D, 32.0D);
        MAGNET_INHIBITOR_DEFAULT_RADIUS = builder.defineInRange("magnetInhibitorDefaultRadius", 8, 1, 32);
        MAGNET_INHIBITOR_MAX_RADIUS = builder.defineInRange("magnetInhibitorMaxRadius", 16, 4, 64);
        SOUL_TOTEM_MAX_ABSORPTION = builder.defineInRange("soulTotemMaxAbsorption", 20, 2, 60);
        VOID_ANCHOR_CAPACITY = builder.defineInRange("voidAnchorCapacity", 20_000_000L, 100_000L, Long.MAX_VALUE);
        VOID_ANCHOR_MAX_TRANSFER = builder.defineInRange("voidAnchorMaxTransfer", 200_000L, 1_000L, Long.MAX_VALUE);
        VOID_ANCHOR_RESCUE_FE_COST = builder.defineInRange("voidAnchorRescueFeCost", 100_000, 0, 10_000_000);
        VOID_ANCHOR_COOLDOWN_TICKS = builder.defineInRange("voidAnchorCooldownTicks", 100, 20, 6000);
        KIT_KEEN_INSTINCTS_RANGE = builder.defineInRange("kitKeenInstinctsRange", 12, 4, 32);
        KIT_LUCKY_POUNCE_CHANCE = builder.defineInRange("kitLuckyPounceChance", 0.10, 0.0, 1.0);
        KIT_LUCKY_POUNCE_COOLDOWN_TICKS = builder.defineInRange("kitLuckyPounceCooldownTicks", 6000, 40, 72000);
        builder.pop();
        builder.push("warp_and_charging");
        CHARGING_CRYSTAL_BASE_CAPACITY = builder.defineInRange("chargingCrystalBaseCapacity", 5_000_000L, 10_000L, Long.MAX_VALUE);
        CHARGING_CRYSTAL_BASE_TRANSFER = builder.defineInRange("chargingCrystalBaseTransfer", 500_000L, 100L, Long.MAX_VALUE);
        CHARGING_CRYSTAL_CHUNK_LOAD_FE_PER_TICK = builder.defineInRange("chargingCrystalChunkLoadFePerTick", 5000L, 0L, 100_000L);
        WARP_LINKER_T1_MAX_PADS = builder.defineInRange("warpLinkerTier1MaxPads", 4, 1, 32);
        WARP_LINKER_T2_MAX_PADS = builder.defineInRange("warpLinkerTier2MaxPads", 12, 1, 64);
        WARP_LINKER_T3_MAX_PADS = builder.defineInRange("warpLinkerTier3MaxPads", 32, 1, 128);
        WARP_FE_SAME_DIM = builder.defineInRange("warpFeSameDimension", 2_500L, 0L, 10_000_000L);
        WARP_FE_CROSS_DIM = builder.defineInRange("warpFeCrossDimension", 10_000L, 0L, 50_000_000L);
        WIRELESS_REDSTONE_RANGE = builder.defineInRange("wirelessRedstoneTier1Range", 64, 8, 512);
        builder.pop();
        SPEC = builder.build();
    }
}