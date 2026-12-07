package net.corstagamingmods.mystictools.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import java.util.List;

public class WorldAndCommandsConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue MYSTIC_TREES_GROWTH_CHANCE;

    public static final ModConfigSpec.BooleanValue ENABLE_MINING_DIMENSION;
    public static final ModConfigSpec.BooleanValue MINING_DIM_ALWAYS_DAY;
    public static final ModConfigSpec.ConfigValue<String> MINING_DIM_TERRAIN_STYLE;
    public static final ModConfigSpec.BooleanValue MINING_DIM_ALLOW_HOSTILE_MOBS;
    public static final ModConfigSpec.BooleanValue MINING_DIM_ALLOW_PASSIVE_MOBS;
    public static final ModConfigSpec.ConfigValue<String> MINING_DIM_ORE_MODE;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> MINING_DIM_ORE_LIST;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> MINING_DIM_CUSTOM_ORE_RULES;
    public static final ModConfigSpec.DoubleValue MINING_DIM_ORE_DENSITY_MULTIPLIER;

    public static final ModConfigSpec.BooleanValue ENABLE_HOMES_COMMAND;
    public static final ModConfigSpec.IntValue MAX_HOMES_PER_PLAYER;
    public static final ModConfigSpec.BooleanValue ENABLE_RTP_COMMAND;
    public static final ModConfigSpec.IntValue RTP_MAX_RADIUS;
    public static final ModConfigSpec.IntValue RTP_COOLDOWN_SECONDS;
    public static final ModConfigSpec.BooleanValue ENABLE_TPS_COMMAND;
    public static final ModConfigSpec.BooleanValue ENABLE_ADMIN_COMMANDS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("world_gen");
        MYSTIC_TREES_GROWTH_CHANCE = builder
                .comment("1-in-N chance per random tick for Mystic Tools Saplings to advance growth (lower = faster, vanilla = 7)")
                .defineInRange("MysticTreesGrowthChance", 3, 1, 100);
        builder.pop();

        builder.push("mining_dimension");
        ENABLE_MINING_DIMENSION = builder.define("enableMiningDimension", true);
        MINING_DIM_ALWAYS_DAY = builder.define("miningDimAlwaysDay", true);
        MINING_DIM_TERRAIN_STYLE = builder.define("miningDimTerrainStyle", "OVERWORLD_CLONE");
        MINING_DIM_ALLOW_HOSTILE_MOBS = builder.define("miningDimAllowHostileMobs", false);
        MINING_DIM_ALLOW_PASSIVE_MOBS = builder.define("miningDimAllowPassiveMobs", true);
        MINING_DIM_ORE_MODE = builder.define("miningDimOreMode", "ALL_ORES");
        MINING_DIM_ORE_LIST = builder.defineListAllowEmpty("miningDimOreList", List.of(), obj -> obj instanceof String);
        MINING_DIM_CUSTOM_ORE_RULES = builder.defineListAllowEmpty("miningDimCustomOreRules", List.of(
                "mystictools:nether_mystic_ore|-64|16|5|4",
                "mystictools:end_mystic_ore|-64|0|4|3",
                "mystictools:experience_ore|-32|48|6|5"
        ), obj -> obj instanceof String);
        MINING_DIM_ORE_DENSITY_MULTIPLIER = builder.defineInRange("miningDimOreDensityMultiplier", 1.5, 0.1, 10.0);
        builder.pop();

        builder.push("commands");
        ENABLE_HOMES_COMMAND = builder.define("enableHomesCommand", true);
        MAX_HOMES_PER_PLAYER = builder.defineInRange("maxHomesPerPlayer", 5, 1, 50);
        ENABLE_RTP_COMMAND = builder.define("enableRtpCommand", true);
        RTP_MAX_RADIUS = builder.defineInRange("rtpMaxRadius", 5000, 100, 100_000);
        RTP_COOLDOWN_SECONDS = builder.defineInRange("rtpCooldownSeconds", 30, 0, 3600);
        ENABLE_TPS_COMMAND = builder.define("enableTpsCommand", true);
        ENABLE_ADMIN_COMMANDS = builder.define("enableAdminCommands", true);
        builder.pop();

        SPEC = builder.build();
    }
}
