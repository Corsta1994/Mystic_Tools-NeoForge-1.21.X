package net.corstagamingmods.mystictools.util;

import java.nio.file.Files;
import java.nio.file.Path;

public class MiningDimensionJsonGenerator {

    private static final Path DATA_DIR = Path.of("src/main/resources/data/mystictools");
    private static final Path MC_TAG_DIR = Path.of("src/main/resources/data/minecraft/tags/worldgen/biome");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(DATA_DIR.resolve("dimension_type"));
        Files.createDirectories(DATA_DIR.resolve("dimension"));
        Files.createDirectories(DATA_DIR.resolve("worldgen/biome"));
        Files.createDirectories(DATA_DIR.resolve("mystic_mining_ores"));
        Files.createDirectories(MC_TAG_DIR);

        // 1. Dimension Type (Permanent Noon for 100% Solar Panel efficiency, Y=-64..320)
        Files.writeString(DATA_DIR.resolve("dimension_type/mining_dimension.json"), """
                {
                  "ultrawarm": false,
                  "natural": true,
                  "piglin_safe": false,
                  "respawn_anchor_works": false,
                  "bed_works": true,
                  "has_raids": false,
                  "has_skylight": true,
                  "has_ceiling": false,
                  "coordinate_scale": 1.0,
                  "ambient_light": 0.15,
                  "logical_height": 384,
                  "effects": "minecraft:overworld",
                  "infiniburn": "#minecraft:infiniburn_overworld",
                  "min_y": -64,
                  "height": 384,
                  "monster_spawn_light_level": {
                    "type": "minecraft:uniform",
                    "min_inclusive": 0,
                    "max_inclusive": 7
                  },
                  "monster_spawn_block_light_limit": 0
                }
                """);

        // 2. Dimension Definition
        Files.writeString(DATA_DIR.resolve("dimension/mining_dimension.json"), """
                {
                  "type": "mystictools:mining_dimension",
                  "generator": {
                    "type": "mystictools:mining_chunk_generator",
                    "biome": "mystictools:mining_plains"
                  }
                }
                """);

        // 3. Biome Definition & Overworld Biome Tag
        Files.writeString(DATA_DIR.resolve("worldgen/biome/mining_plains.json"), """
                {
                  "has_precipitation": false,
                  "temperature": 0.8,
                  "downfall": 0.0,
                  "effects": {
                    "fog_color": 12638463,
                    "sky_color": 7907327,
                    "water_color": 4159204,
                    "water_fog_color": 329011
                  },
                  "spawners": {},
                  "spawn_costs": {},
                  "carvers": {},
                  "features": []
                }
                """);

        Files.writeString(MC_TAG_DIR.resolve("is_overworld.json"), """
                {
                  "replace": false,
                  "values": [
                    "mystictools:mining_plains"
                  ]
                }
                """);

        // 4. Sample Datapack Custom Ore Y-Level Files
        Files.writeString(DATA_DIR.resolve("mystic_mining_ores/nether_mystic_ore.json"), """
                {
                  "block": "mystictools:nether_mystic_ore",
                  "min_y": -64,
                  "max_y": 16,
                  "vein_size": 5,
                  "veins_per_chunk": 4
                }
                """);

        Files.writeString(DATA_DIR.resolve("mystic_mining_ores/experience_ore.json"), """
                {
                  "block": "mystictools:experience_ore",
                  "min_y": -32,
                  "max_y": 48,
                  "vein_size": 6,
                  "veins_per_chunk": 5
                }
                """);

        System.out.println("Generated Mining Dimension JSONs & sample Datapack Ore Y-level overrides!");
    }
}
