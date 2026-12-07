package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class FarmingTextureGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path DATA_DIR = Path.of("src/main/resources/data/mystictools/mystic_fertilizers");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");

    private static final Map<Character, Integer> PALETTE = Map.ofEntries(
            Map.entry('K', 0xFF181820), // Dark machine frame
            Map.entry('S', 0xFF94A3B8), // Steel frame
            Map.entry('s', 0xFF475569), // Shaded steel
            Map.entry('E', 0xFF22C55E), // Emerald leaf green
            Map.entry('e', 0xFF15803D), // Deep leaf green
            Map.entry('C', 0xFF38BDF8), // Cyan energy / water trim
            Map.entry('c', 0xFF0284C7), // Deep water blue
            Map.entry('D', 0xFF78350F), // Rich farmland soil
            Map.entry('d', 0xFF451A03), // Deep soil
            Map.entry('Y', 0xFFFACC15)  // Golden sawtooth / sensor
    );

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);
        Files.createDirectories(DATA_DIR);

        generateHarvester();
        generatePlanter();
        generateSampleFertilizerDatapacks();

        System.out.println("Generated Arcane Harvester & Planter textures, models, blockstates, and sample fertilizer JSONs!");
    }

    private static void generateHarvester() throws Exception {
        String[] top = {
                "SSSSSSSSSSSSSSSS",
                "SssssssssssssssS",
                "SsKKKKKKKKKKKKsS",
                "SsKEEEEEEEEEEKsS",
                "SsKEeEEEEEEeEKsS",
                "SsKEEeEEEEeEEKsS",
                "SsKEEEeEEeEEEKsS",
                "SsKEEEECCEEEEKsS",
                "SsKEEEECCEEEEKsS",
                "SsKEEEeEEeEEEKsS",
                "SsKEEeEEEEeEEKsS",
                "SsKEeEEEEEEeEKsS",
                "SsKEEEEEEEEEEKsS",
                "SsKKKKKKKKKKKKsS",
                "SssssssssssssssS",
                "SSSSSSSSSSSSSSSS"
        };

        String[] side = {
                "SSSSSSSSSSSSSSSS",
                "SssssssssssssssS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKEEEEEEEEEEKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SssssssssssssssS",
                "SSSSSSSSSSSSSSSS"
        };

        // Front face has glowing green sensor + golden rotary harvester blade slot
        String[] front = {
                "SSSSSSSSSSSSSSSS",
                "SssssssssssssssS",
                "SsKKKKKKKKKKKKsS",
                "SsKEEEEEEEEEEKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKYKYKYKYKYKKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SssssssssssssssS",
                "SSSSSSSSSSSSSSSS"
        };

        writePng(TEX_BLOCK_DIR.resolve("arcane_harvester_top.png").toFile(), top);
        writePng(TEX_BLOCK_DIR.resolve("arcane_harvester_side.png").toFile(), side);
        writePng(TEX_BLOCK_DIR.resolve("arcane_harvester_front.png").toFile(), front);

        Files.writeString(MODEL_BLOCK_DIR.resolve("arcane_harvester.json"), """
                {
                  "parent": "minecraft:block/orientable",
                  "textures": {
                    "top": "mystictools:block/arcane_harvester_top",
                    "front": "mystictools:block/arcane_harvester_front",
                    "side": "mystictools:block/arcane_harvester_side"
                  }
                }
                """);

        Files.writeString(BLOCKSTATE_DIR.resolve("arcane_harvester.json"), """
                {
                  "variants": {
                    "facing=north": { "model": "mystictools:block/arcane_harvester" },
                    "facing=east":  { "model": "mystictools:block/arcane_harvester", "y": 90 },
                    "facing=south": { "model": "mystictools:block/arcane_harvester", "y": 180 },
                    "facing=west":  { "model": "mystictools:block/arcane_harvester", "y": 270 }
                  }
                }
                """);

        Files.writeString(MODEL_ITEM_DIR.resolve("arcane_harvester.json"), """
                {
                  "parent": "mystictools:block/arcane_harvester"
                }
                """);
    }

    private static void generatePlanter() throws Exception {
        // Sits flush with farmland: rich tilled soil top with water channels & emerald core
        String[] top = {
                "SSSSSSSSSSSSSSSS",
                "SDDDDDDDDDDDDDDS",
                "SDdDDDDccDDDDdDS",
                "SDDDdDDccDDdDDDS",
                "SDDDDDDccDDDDDDS",
                "SDDDDDKKKKKKKKDS",
                "SDDDDDKCCCCCCKDS",
                "SDccccKCEEEECKDS",
                "SDccccKCEEEECKDS",
                "SDDDDDKCCCCCCKDS",
                "SDDDDDKKKKKKKKDS",
                "SDDDDDDccDDDDDDS",
                "SDDDdDDccDDdDDDS",
                "SDdDDDDccDDDDdDS",
                "SDDDDDDDDDDDDDDS",
                "SSSSSSSSSSSSSSSS"
        };

        String[] side = {
                "SSSSSSSSSSSSSSSS",
                "SssssssssssssssS",
                "SsKKKKKKKKKKKKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKEEEEEEEEEEKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKDDDDDDDDDDKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SssssssssssssssS",
                "SSSSSSSSSSSSSSSS"
        };

        writePng(TEX_BLOCK_DIR.resolve("arcane_planter_top.png").toFile(), top);
        writePng(TEX_BLOCK_DIR.resolve("arcane_planter_side.png").toFile(), side);

        Files.writeString(MODEL_BLOCK_DIR.resolve("arcane_planter.json"), """
                {
                  "parent": "minecraft:block/cube_bottom_top",
                  "textures": {
                    "top": "mystictools:block/arcane_planter_top",
                    "bottom": "mystictools:block/arcane_planter_side",
                    "side": "mystictools:block/arcane_planter_side"
                  }
                }
                """);

        Files.writeString(BLOCKSTATE_DIR.resolve("arcane_planter.json"), """
                {
                  "variants": {
                    "": { "model": "mystictools:block/arcane_planter" }
                  }
                }
                """);

        Files.writeString(MODEL_ITEM_DIR.resolve("arcane_planter.json"), """
                {
                  "parent": "mystictools:block/arcane_planter"
                }
                """);
    }

    private static void generateSampleFertilizerDatapacks() throws Exception {
        // Example 1: Bone Meal (3 extra growth ticks per pulse, 8 pulses per Bone Meal)
        Files.writeString(DATA_DIR.resolve("bone_meal.json"), """
                {
                  "item": "minecraft:bone_meal",
                  "growth_ticks": 3,
                  "uses": 8
                }
                """);

        // Example 2: Mystic Dust (8 extra growth ticks per pulse, 16 pulses per Mystic Dust)
        Files.writeString(DATA_DIR.resolve("mystic_dust.json"), """
                {
                  "item": "mystictools:mystic_dust",
                  "growth_ticks": 8,
                  "uses": 16
                }
                """);
    }

    private static void writePng(File file, String[] rows) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++) {
            String row = rows[y];
            for (int x = 0; x < 16; x++) {
                img.setRGB(x, y, PALETTE.getOrDefault(row.charAt(x), 0xFFFF00FF));
            }
        }
        ImageIO.write(img, "PNG", file);
    }
}
