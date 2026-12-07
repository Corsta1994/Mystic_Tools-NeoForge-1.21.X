package net.corstagamingmods.mystictools.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class MachinesConfig {
    public static final ModConfigSpec SPEC;

    // Machine Upgrades
    public static final ModConfigSpec.IntValue MACHINE_MAX_UPGRADES_PER_SLOT;
    public static final ModConfigSpec.DoubleValue SPEED_UPGRADE_BONUS, EFFICIENCY_UPGRADE_BONUS, CAPACITY_UPGRADE_BONUS;

    // Generators, Crushers & Smelters
    public static final ModConfigSpec.IntValue GENERATOR_BASE_CAPACITY, GENERATOR_MAX_TRANSFER, GENERATOR_BASE_FE_PER_TICK;
    public static final ModConfigSpec.DoubleValue GENERATOR_RED_COAL_BONUS;
    public static final ModConfigSpec.IntValue CRUSHER_BASE_CAPACITY, CRUSHER_MAX_TRANSFER, CRUSHER_BASE_FE_PER_TICK, CRUSHER_BASE_PROCESS_TICKS;

    public static final ModConfigSpec.LongValue ELECTRIC_SMELTER_CAPACITY, ELECTRIC_SMELTER_MAX_TRANSFER, ELECTRIC_SMELTER_ENERGY_PER_TICK;
    public static final ModConfigSpec.IntValue ELECTRIC_SMELTER_BASE_TIME;
    public static final ModConfigSpec.LongValue ALLOY_SMELTER_CAPACITY, ALLOY_SMELTER_MAX_TRANSFER, ALLOY_SMELTER_ENERGY_PER_TICK;
    public static final ModConfigSpec.IntValue ALLOY_SMELTER_BASE_TIME;

    // Harvester & Planter
    public static final ModConfigSpec.LongValue HARVESTER_CAPACITY, HARVESTER_MAX_TRANSFER, HARVESTER_ENERGY_PER_BLOCK;
    public static final ModConfigSpec.IntValue HARVESTER_MAX_RADIUS;
    public static final ModConfigSpec.LongValue PLANTER_CAPACITY, PLANTER_MAX_TRANSFER, PLANTER_ENERGY_PER_PLANT;
    public static final ModConfigSpec.IntValue PLANTER_WATER_CAPACITY, PLANTER_WATER_PER_CYCLE, PLANTER_MAX_RADIUS;

    // Solar Panels
    public static final ModConfigSpec.LongValue BASIC_SOLAR_GEN, BASIC_SOLAR_CAPACITY;
    public static final ModConfigSpec.LongValue STEEL_SOLAR_GEN, STEEL_SOLAR_CAPACITY;
    public static final ModConfigSpec.LongValue RED_STEEL_SOLAR_GEN, RED_STEEL_CAPACITY;
    public static final ModConfigSpec.LongValue MYSTIC_SOLAR_GEN, MYSTIC_SOLAR_CAPACITY;
    public static final ModConfigSpec.LongValue MYTHIC_SOLAR_GEN, MYTHIC_SOLAR_CAPACITY;

    // Energy Cells
    public static final ModConfigSpec.IntValue ENERGY_CELL_BASE_CAPACITY, ENERGY_CELL_BASE_MAX_TRANSFER;
    public static final ModConfigSpec.DoubleValue ENERGY_CELL_CAPACITY_UPGRADE_MULTIPLIER, ENERGY_CELL_TRANSFER_UPGRADE_MULTIPLIER;
    public static final ModConfigSpec.LongValue RED_STEEL_CELL_CAPACITY, RED_STEEL_CELL_MAX_TRANSFER;
    public static final ModConfigSpec.LongValue MYSTIC_CELL_CAPACITY, MYSTIC_CELL_MAX_TRANSFER;
    public static final ModConfigSpec.LongValue MYTHIC_CELL_CAPACITY, MYTHIC_CELL_MAX_TRANSFER;
    public static final ModConfigSpec.LongValue CREATIVE_ENERGY_TRANSFER;

    // Fluid Tanks & Fluid Machines
    public static final ModConfigSpec.IntValue FLUID_TANK_BASE_CAPACITY, FLUID_TANK_TRANSFER_RATE;
    public static final ModConfigSpec.DoubleValue FLUID_TANK_CAPACITY_MULTIPLIER;
    public static final ModConfigSpec.LongValue FLUID_BOTTLER_CAPACITY, FLUID_BOTTLER_MAX_TRANSFER, FLUID_BOTTLER_ENERGY_PER_TICK;
    public static final ModConfigSpec.LongValue FLUID_MELTER_CAPACITY, FLUID_MELTER_MAX_TRANSFER, FLUID_MELTER_ENERGY_PER_TICK;
    public static final ModConfigSpec.BooleanValue LIQUID_ENDER_TELEPORT_ENABLED, LIQUID_ENDER_TELEPORT_ITEMS;
    public static final ModConfigSpec.DoubleValue LIQUID_ENDER_TELEPORT_RADIUS;
    public static final ModConfigSpec.BooleanValue LIQUID_XP_GRANT_LUCK, LIQUID_XP_GRANT_HERO_OF_VILLAGE;
    public static final ModConfigSpec.IntValue LIQUID_XP_EFFECT_DURATION_TICKS;

    // Pipes & Cables
    public static final ModConfigSpec.DoubleValue PIPE_SPEED_UPGRADE_RATE_BONUS;
    public static final ModConfigSpec.IntValue PIPE_SPEED_UPGRADE_TICK_REDUCTION, PIPE_MAX_SPEED_UPGRADES;
    public static final ModConfigSpec.IntValue ITEM_PIPE_BASIC_RATE, ITEM_PIPE_BASIC_TICKS, ITEM_PIPE_STEEL_RATE, ITEM_PIPE_STEEL_TICKS;
    public static final ModConfigSpec.IntValue ITEM_PIPE_RED_STEEL_RATE, ITEM_PIPE_RED_STEEL_TICKS, ITEM_PIPE_MYSTIC_RATE, ITEM_PIPE_MYSTIC_TICKS;
    public static final ModConfigSpec.IntValue ITEM_PIPE_MYTHIC_RATE, ITEM_PIPE_MYTHIC_TICKS;
    public static final ModConfigSpec.IntValue FLUID_PIPE_BASIC_RATE, FLUID_PIPE_BASIC_TICKS, FLUID_PIPE_STEEL_RATE, FLUID_PIPE_STEEL_TICKS;
    public static final ModConfigSpec.IntValue FLUID_PIPE_RED_STEEL_RATE, FLUID_PIPE_RED_STEEL_TICKS, FLUID_PIPE_MYSTIC_RATE, FLUID_PIPE_MYSTIC_TICKS;
    public static final ModConfigSpec.IntValue FLUID_PIPE_MYTHIC_RATE, FLUID_PIPE_MYTHIC_TICKS;
    public static final ModConfigSpec.LongValue ENERGY_PIPE_BASIC_RATE, ENERGY_PIPE_STEEL_RATE, ENERGY_PIPE_RED_STEEL_RATE;
    public static final ModConfigSpec.LongValue ENERGY_PIPE_MYSTIC_RATE, ENERGY_PIPE_MYTHIC_RATE;

    // Altar, Replicator, Crystals, Audio & Anvils
    public static final ModConfigSpec.LongValue ALTAR_BASE_CAPACITY, ALTAR_MAX_TRANSFER;
    public static final ModConfigSpec.IntValue ALTAR_SCAN_RADIUS;
    public static final ModConfigSpec.LongValue REPLICATOR_BASE_CAPACITY, REPLICATOR_MAX_TRANSFER;
    public static final ModConfigSpec.IntValue REPLICATOR_FLUID_CAPACITY;

    public static final ModConfigSpec.LongValue MYSTIC_CRYSTAL_BUFFER, MYSTIC_CRYSTAL_TRANSFER;
    public static final ModConfigSpec.IntValue MYSTIC_CRYSTAL_RANGE, MYSTIC_CRYSTAL_MAX_MACHINES, MYSTIC_CRYSTAL_MAX_CRYSTALS;
    public static final ModConfigSpec.LongValue MYTHIC_CRYSTAL_BUFFER;
    public static final ModConfigSpec.IntValue MYTHIC_CRYSTAL_RANGE, MYTHIC_CRYSTAL_MAX_MACHINES, MYTHIC_CRYSTAL_MAX_CRYSTALS;

    public static final ModConfigSpec.LongValue SYNTHESIZER_CAPACITY, SYNTHESIZER_MAX_TRANSFER, SYNTHESIZER_ENERGY_PER_TICK;
    public static final ModConfigSpec.IntValue SYNTHESIZER_CRAFT_TICKS;
    public static final ModConfigSpec.LongValue AUTO_JUKEBOX_CAPACITY, AUTO_JUKEBOX_MAX_TRANSFER, AUTO_JUKEBOX_BASE_FE_PER_TICK, SPEAKER_FE_PER_TICK;
    public static final ModConfigSpec.IntValue AUTO_JUKEBOX_RANGE;

    public static final ModConfigSpec.BooleanValue RED_STEEL_ANVIL_UNBREAKABLE, RED_STEEL_ANVIL_PRESERVE_REPAIR_COST;
    public static final ModConfigSpec.DoubleValue RED_STEEL_ANVIL_XP_MULTIPLIER;
    public static final ModConfigSpec.IntValue RED_STEEL_ANVIL_MAX_LEVEL_CAP;
    public static final ModConfigSpec.BooleanValue MYTHIC_ANVIL_UNBREAKABLE, MYTHIC_ANVIL_PRESERVE_REPAIR_COST;
    public static final ModConfigSpec.DoubleValue MYTHIC_ANVIL_XP_MULTIPLIER;
    public static final ModConfigSpec.IntValue MYTHIC_ANVIL_MAX_LEVEL_CAP;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("upgrades");
        MACHINE_MAX_UPGRADES_PER_SLOT = builder.defineInRange("maxUpgradesPerSlot", 8, 1, 64);
        SPEED_UPGRADE_BONUS = builder.defineInRange("speedUpgradeBonus", 0.25, 0.01, 5.0);
        EFFICIENCY_UPGRADE_BONUS = builder.defineInRange("efficiencyUpgradeBonus", 0.15, 0.01, 0.95);
        CAPACITY_UPGRADE_BONUS = builder.defineInRange("capacityUpgradeBonus", 0.50, 0.01, 10.0);
        builder.pop();

        builder.push("generators_and_processing");
        GENERATOR_BASE_CAPACITY = builder.defineInRange("generatorBaseCapacity", 100000, 1000, 100000000);
        GENERATOR_MAX_TRANSFER = builder.defineInRange("generatorMaxTransferRate", 1000, 1, 10000000);
        GENERATOR_BASE_FE_PER_TICK = builder.defineInRange("generatorBaseFePerTick", 20, 1, 1000000);
        GENERATOR_RED_COAL_BONUS = builder.defineInRange("redCoalBurnBonus", 1.25, 1.0, 10.0);

        CRUSHER_BASE_CAPACITY = builder.defineInRange("crusherBaseCapacity", 100000, 1000, 100000000);
        CRUSHER_MAX_TRANSFER = builder.defineInRange("crusherMaxTransferRate", 1000, 1, 10000000);
        CRUSHER_BASE_FE_PER_TICK = builder.defineInRange("crusherBaseFePerTick", 40, 1, 1000000);
        CRUSHER_BASE_PROCESS_TICKS = builder.defineInRange("crusherBaseProcessTicks", 100, 1, 12000);

        ELECTRIC_SMELTER_CAPACITY = builder.defineInRange("electricSmelterCapacity", 50_000L, 1_000L, Long.MAX_VALUE);
        ELECTRIC_SMELTER_MAX_TRANSFER = builder.defineInRange("electricSmelterMaxTransfer", 1_000L, 100L, Long.MAX_VALUE);
        ELECTRIC_SMELTER_BASE_TIME = builder.defineInRange("electricSmelterBaseTime", 100, 10, 1200);
        ELECTRIC_SMELTER_ENERGY_PER_TICK = builder.defineInRange("electricSmelterEnergyPerTick", 20L, 1L, 100_000L);

        ALLOY_SMELTER_CAPACITY = builder.defineInRange("alloySmelterCapacity", 100_000L, 1_000L, Long.MAX_VALUE);
        ALLOY_SMELTER_MAX_TRANSFER = builder.defineInRange("alloySmelterMaxTransfer", 2_500L, 100L, Long.MAX_VALUE);
        ALLOY_SMELTER_BASE_TIME = builder.defineInRange("alloySmelterBaseTime", 140, 10, 1200);
        ALLOY_SMELTER_ENERGY_PER_TICK = builder.defineInRange("alloySmelterEnergyPerTick", 40L, 1L, 100_000L);
        builder.pop();

        builder.push("farming_and_solar");
        HARVESTER_CAPACITY = builder.defineInRange("harvesterCapacity", 100_000L, 1_000L, Long.MAX_VALUE);
        HARVESTER_MAX_TRANSFER = builder.defineInRange("harvesterMaxTransfer", 2_500L, 100L, Long.MAX_VALUE);
        HARVESTER_ENERGY_PER_BLOCK = builder.defineInRange("harvesterEnergyPerBlock", 60L, 1L, 100_000L);
        HARVESTER_MAX_RADIUS = builder.defineInRange("harvesterMaxRadius", 4, 1, 8);

        PLANTER_CAPACITY = builder.defineInRange("planterCapacity", 100_000L, 1_000L, Long.MAX_VALUE);
        PLANTER_MAX_TRANSFER = builder.defineInRange("planterMaxTransfer", 2_500L, 100L, Long.MAX_VALUE);
        PLANTER_ENERGY_PER_PLANT = builder.defineInRange("planterEnergyPerPlant", 40L, 1L, 100_000L);
        PLANTER_WATER_CAPACITY = builder.defineInRange("planterWaterCapacity", 16_000, 1_000, 1_000_000);
        PLANTER_WATER_PER_CYCLE = builder.defineInRange("planterWaterPerCycle", 10, 0, 1_000);
        PLANTER_MAX_RADIUS = builder.defineInRange("planterMaxRadius", 4, 1, 8);
        BASIC_SOLAR_GEN = builder.defineInRange("basicSolarGenPerTick", 20L, 1L, 1_000_000L);
        BASIC_SOLAR_CAPACITY = builder.defineInRange("basicSolarCapacity", 10_000L, 1_000L, Long.MAX_VALUE);
        STEEL_SOLAR_GEN = builder.defineInRange("steelSolarGenPerTick", 80L, 1L, 1_000_000L);
        STEEL_SOLAR_CAPACITY = builder.defineInRange("steelSolarCapacity", 50_000L, 1_000L, Long.MAX_VALUE);
        RED_STEEL_SOLAR_GEN = builder.defineInRange("redSteelSolarGenPerTick", 320L, 1L, 1_000_000L);
        RED_STEEL_CAPACITY = builder.defineInRange("redSteelSolarCapacity", 250_000L, 1_000L, Long.MAX_VALUE);
        MYSTIC_SOLAR_GEN = builder.defineInRange("mysticSolarGenPerTick", 1_280L, 1L, 1_000_000L);
        MYSTIC_SOLAR_CAPACITY = builder.defineInRange("mysticSolarCapacity", 1_000_000L, 1_000L, Long.MAX_VALUE);
        MYTHIC_SOLAR_GEN = builder.defineInRange("mythicSolarGenPerTick", 5_120L, 1L, 10_000_000L);
        MYTHIC_SOLAR_CAPACITY = builder.defineInRange("mythicSolarCapacity", 5_000_000L, 1_000L, Long.MAX_VALUE);
        builder.pop();
        builder.push("energy_cells");
        ENERGY_CELL_BASE_CAPACITY = builder.defineInRange("baseCapacity", 1000000, 1000, 1000000000);
        ENERGY_CELL_BASE_MAX_TRANSFER = builder.defineInRange("baseMaxTransfer", 5000, 1, 10000000);
        ENERGY_CELL_CAPACITY_UPGRADE_MULTIPLIER = builder.defineInRange("capacityUpgradeMultiplier", 1.50, 0.01, 20.0);
        ENERGY_CELL_TRANSFER_UPGRADE_MULTIPLIER = builder.defineInRange("transferUpgradeMultiplier", 1.00, 0.01, 20.0);
        RED_STEEL_CELL_CAPACITY = builder.defineInRange("redSteelBaseCapacity", 5_000_000L, 1_000L, 1_000_000_000_000L);
        RED_STEEL_CELL_MAX_TRANSFER = builder.defineInRange("redSteelBaseMaxTransfer", 20_000L, 1L, 100_000_000L);
        MYSTIC_CELL_CAPACITY = builder.defineInRange("mysticBaseCapacity", 25_000_000L, 1_000L, 1_000_000_000_000L);
        MYSTIC_CELL_MAX_TRANSFER = builder.defineInRange("mysticBaseMaxTransfer", 100_000L, 1L, 100_000_000L);
        MYTHIC_CELL_CAPACITY = builder.defineInRange("mythicBaseCapacity", 100_000_000L, 1_000L, 1_000_000_000_000L);
        MYTHIC_CELL_MAX_TRANSFER = builder.defineInRange("mythicBaseMaxTransfer", 500_000L, 1L, 100_000_000L);
        CREATIVE_ENERGY_TRANSFER = builder.defineInRange("creativeMaxTransfer", 100_000_000L, 1L, 1_000_000_000L);
        builder.pop();
        builder.push("fluids");
        FLUID_TANK_BASE_CAPACITY = builder.defineInRange("baseCapacityMb", 32000, 1000, 1000000000);
        FLUID_TANK_TRANSFER_RATE = builder.defineInRange("transferRateMb", 1000, 100, 10000000);
        FLUID_TANK_CAPACITY_MULTIPLIER = builder.defineInRange("capacityUpgradeMultiplier", 0.50, 0.01, 20.0);
        FLUID_MELTER_CAPACITY = builder.defineInRange("fluidMelterCapacity", 100_000L, 1_000L, Long.MAX_VALUE);
        FLUID_MELTER_MAX_TRANSFER = builder.defineInRange("fluidMelterMaxTransfer", 2_500L, 100L, Long.MAX_VALUE);
        FLUID_MELTER_ENERGY_PER_TICK = builder.defineInRange("fluidMelterEnergyPerTick", 40L, 1L, 100_000L);
        FLUID_BOTTLER_CAPACITY = builder.defineInRange("fluidBottlerCapacity", 50_000L, 1_000L, Long.MAX_VALUE);
        FLUID_BOTTLER_MAX_TRANSFER = builder.defineInRange("fluidBottlerMaxTransfer", 1_000L, 100L, Long.MAX_VALUE);
        FLUID_BOTTLER_ENERGY_PER_TICK = builder.defineInRange("fluidBottlerEnergyPerTick", 20L, 1L, 100_000L);
        LIQUID_ENDER_TELEPORT_ENABLED = builder.define("liquidEnderTeleportEnabled", true);
        LIQUID_ENDER_TELEPORT_ITEMS = builder.define("liquidEnderTeleportItems", false);
        LIQUID_ENDER_TELEPORT_RADIUS = builder.defineInRange("liquidEnderTeleportRadius", 16.0, 2.0, 64.0);
        LIQUID_XP_GRANT_LUCK = builder.define("liquidXpGrantLuck", true);
        LIQUID_XP_GRANT_HERO_OF_VILLAGE = builder.define("liquidXpGrantHeroOfVillage", true);
        LIQUID_XP_EFFECT_DURATION_TICKS = builder.defineInRange("liquidXpEffectDurationTicks", 600, 100, 12_000);
        builder.pop();
        builder.push("pipes_and_cables");
        PIPE_SPEED_UPGRADE_RATE_BONUS = builder.defineInRange("speedUpgradeRateBonus", 0.50, 0.05, 10.0);
        PIPE_SPEED_UPGRADE_TICK_REDUCTION = builder.defineInRange("speedUpgradeTickReduction", 2, 0, 20);
        PIPE_MAX_SPEED_UPGRADES = builder.defineInRange("maxSpeedUpgrades", 8, 1, 64);
        ITEM_PIPE_BASIC_RATE = builder.defineInRange("basicItemsPerPulse", 4, 1, 64);
        ITEM_PIPE_BASIC_TICKS = builder.defineInRange("basicItemTickInterval", 20, 1, 200);
        ITEM_PIPE_STEEL_RATE = builder.defineInRange("steelItemsPerPulse", 8, 1, 64);
        ITEM_PIPE_STEEL_TICKS = builder.defineInRange("steelItemTickInterval", 15, 1, 200);
        ITEM_PIPE_RED_STEEL_RATE = builder.defineInRange("redSteelItemsPerPulse", 16, 1, 64);
        ITEM_PIPE_RED_STEEL_TICKS = builder.defineInRange("redSteelItemTickInterval", 10, 1, 200);
        ITEM_PIPE_MYSTIC_RATE = builder.defineInRange("mysticItemsPerPulse", 32, 1, 64);
        ITEM_PIPE_MYSTIC_TICKS = builder.defineInRange("mysticItemTickInterval", 5, 1, 200);
        ITEM_PIPE_MYTHIC_RATE = builder.defineInRange("mythicItemsPerPulse", 64, 1, 64);
        ITEM_PIPE_MYTHIC_TICKS = builder.defineInRange("mythicItemTickInterval", 1, 1, 200);
        FLUID_PIPE_BASIC_RATE = builder.defineInRange("basicMbPerPulse", 250, 1, 10000000);
        FLUID_PIPE_BASIC_TICKS = builder.defineInRange("basicFluidTickInterval", 20, 1, 200);
        FLUID_PIPE_STEEL_RATE = builder.defineInRange("steelMbPerPulse", 1000, 1, 10000000);
        FLUID_PIPE_STEEL_TICKS = builder.defineInRange("steelFluidTickInterval", 15, 1, 200);
        FLUID_PIPE_RED_STEEL_RATE = builder.defineInRange("redSteelMbPerPulse", 4000, 1, 10000000);
        FLUID_PIPE_RED_STEEL_TICKS = builder.defineInRange("redSteelFluidTickInterval", 10, 1, 200);
        FLUID_PIPE_MYSTIC_RATE = builder.defineInRange("mysticMbPerPulse", 16000, 1, 10000000);
        FLUID_PIPE_MYSTIC_TICKS = builder.defineInRange("mysticFluidTickInterval", 5, 1, 200);
        FLUID_PIPE_MYTHIC_RATE = builder.defineInRange("mythicMbPerPulse", 64000, 1, 10000000);
        FLUID_PIPE_MYTHIC_TICKS = builder.defineInRange("mythicFluidTickInterval", 1, 1, 200);
        ENERGY_PIPE_BASIC_RATE = builder.defineInRange("basicFePerTick", 512L, 1L, 1_000_000_000L);
        ENERGY_PIPE_STEEL_RATE = builder.defineInRange("steelFePerTick", 2_048L, 1L, 1_000_000_000L);
        ENERGY_PIPE_RED_STEEL_RATE = builder.defineInRange("redSteelFePerTick", 16_384L, 1L, 1_000_000_000L);
        ENERGY_PIPE_MYSTIC_RATE = builder.defineInRange("mysticFePerTick", 131_072L, 1L, 1_000_000_000L);
        ENERGY_PIPE_MYTHIC_RATE = builder.defineInRange("mythicFePerTick", 1_048_576L, 1L, 1_000_000_000L);
        builder.pop();
        builder.push("altar_crystals_audio_anvils");
        ALTAR_BASE_CAPACITY = builder.defineInRange("altarEnergyCapacity", 10_000_000L, 10_000L, 1_000_000_000_000L);
        ALTAR_MAX_TRANSFER = builder.defineInRange("altarMaxTransfer", 1_000_000L, 100L, 1_000_000_000L);
        ALTAR_SCAN_RADIUS = builder.defineInRange("altarScanRadius", 5, 2, 12);
        REPLICATOR_BASE_CAPACITY = builder.defineInRange("replicatorEnergyCapacity", 200_000L, 1_000L, 1_000_000_000_000L);
        REPLICATOR_MAX_TRANSFER = builder.defineInRange("replicatorMaxTransfer", 4_000L, 1L, 100_000_000L);
        REPLICATOR_FLUID_CAPACITY = builder.defineInRange("replicatorFluidCapacityMb", 16_000, 1_000, 10_000_000);
        MYSTIC_CRYSTAL_BUFFER = builder.defineInRange("mysticCrystalBufferFe", 25_000_000L, 10_000L, 1_000_000_000_000L);
        MYSTIC_CRYSTAL_TRANSFER = builder.defineInRange("mysticCrystalTransferFePerTick", 250_000L, 100L, 100_000_000L);
        MYSTIC_CRYSTAL_RANGE = builder.defineInRange("mysticCrystalRangeBlocks", 32, 4, 256);
        MYSTIC_CRYSTAL_MAX_MACHINES = builder.defineInRange("mysticCrystalMaxMachineLinks", 16, 1, 256);
        MYSTIC_CRYSTAL_MAX_CRYSTALS = builder.defineInRange("mysticCrystalMaxCrystalLinks", 4, 1, 64);
        MYTHIC_CRYSTAL_BUFFER = builder.defineInRange("mythicCrystalBufferFe", 2_500_000_000L, 100_000L, 1_000_000_000_000_000L);
        MYTHIC_CRYSTAL_RANGE = builder.defineInRange("mythicCrystalRangeBlocks", 128, 8, 512);
        MYTHIC_CRYSTAL_MAX_MACHINES = builder.defineInRange("mythicCrystalMaxMachineLinks", 64, 1, 512);
        MYTHIC_CRYSTAL_MAX_CRYSTALS = builder.defineInRange("mythicCrystalMaxCrystalLinks", 16, 1, 128);
        SYNTHESIZER_CAPACITY = builder.defineInRange("synthesizerCapacity", 100_000L, 1_000L, Long.MAX_VALUE);
        SYNTHESIZER_MAX_TRANSFER = builder.defineInRange("synthesizerMaxTransfer", 2_500L, 100L, Long.MAX_VALUE);
        SYNTHESIZER_ENERGY_PER_TICK = builder.defineInRange("synthesizerEnergyPerTick", 50L, 1L, 100_000L);
        SYNTHESIZER_CRAFT_TICKS = builder.defineInRange("synthesizerCraftTicks", 100, 10, 2400);
        AUTO_JUKEBOX_CAPACITY = builder.defineInRange("autoJukeboxCapacity", 100_000L, 1_000L, Long.MAX_VALUE);
        AUTO_JUKEBOX_MAX_TRANSFER = builder.defineInRange("autoJukeboxMaxTransfer", 2_500L, 100L, Long.MAX_VALUE);
        AUTO_JUKEBOX_BASE_FE_PER_TICK = builder.defineInRange("autoJukeboxBaseFePerTick", 20L, 0L, 100_000L);
        SPEAKER_FE_PER_TICK = builder.defineInRange("speakerFePerTick", 15L, 0L, 100_000L);
        AUTO_JUKEBOX_RANGE = builder.defineInRange("autoJukeboxRange", 64, 8, 256);
        RED_STEEL_ANVIL_UNBREAKABLE = builder.define("redSteelAnvilUnbreakable", true);
        RED_STEEL_ANVIL_XP_MULTIPLIER = builder.defineInRange("redSteelAnvilXpMultiplier", 1.0, 0.0, 10.0);
        RED_STEEL_ANVIL_MAX_LEVEL_CAP = builder.defineInRange("redSteelAnvilMaxLevelCap", 40, 0, 10000);
        RED_STEEL_ANVIL_PRESERVE_REPAIR_COST = builder.define("redSteelAnvilPreserveRepairCost", false);
        MYTHIC_ANVIL_UNBREAKABLE = builder.define("mythicAnvilUnbreakable", true);
        MYTHIC_ANVIL_XP_MULTIPLIER = builder.defineInRange("mythicAnvilXpMultiplier", 0.0, 0.0, 10.0);
        MYTHIC_ANVIL_MAX_LEVEL_CAP = builder.defineInRange("mythicAnvilMaxLevelCap", 0, 0, 10000);
        MYTHIC_ANVIL_PRESERVE_REPAIR_COST = builder.define("mythicAnvilPreserveRepairCost", true);
        builder.pop();
        SPEC = builder.build();
    }
}