package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class SmelterTextureGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");

    private static final Map<Character, Integer> PALETTE = Map.ofEntries(
            Map.entry('K', 0xFF181820), // Dark machine frame
            Map.entry('S', 0xFF94A3B8), // Steel casing
            Map.entry('s', 0xFF475569), // Shaded steel
            Map.entry('G', 0xFF27272A), // Dark hearth interior
            Map.entry('O', 0xFFF97316), // Lit orange plasma
            Map.entry('Y', 0xFFFACC15), // Bright yellow core
            Map.entry('R', 0xFFE62E3D), // Red Steel accent / lit crimson
            Map.entry('r', 0xFF991B1B), // Deep crimson
            Map.entry('C', 0xFF38BDF8)  // Cyan energy strip
    );

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);

        generateElectricSmelter();
        generateAlloySmelter();

        System.out.println("Generated Electric Smelter & Alloy Smelter textures, blockstates, and models!");
    }

    private static void generateElectricSmelter() throws Exception {
        String[] top = {
                "SSSSSSSSSSSSSSSS",
                "SssssssssssssssS",
                "SsKKKKKKKKKKKKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKKKKKKKKKKKKsS",
                "SssssssssssssssS",
                "SSSSSSSSSSSSSSSS"
        };
        String[] side = {
                "SSSSSSSSSSSSSSSS",
                "SssssssssssssssS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKssssssssssKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SssssssssssssssS",
                "SSSSSSSSSSSSSSSS"
        };
        String[] frontOff = {
                "SSSSSSSSSSSSSSSS",
                "SssssssssssssssS",
                "SsKKKKKKKKKKKKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKGGGGGGGGGGKsS",
                "SsKGGGGGGGGGGKsS",
                "SsKGGGGGGGGGGKsS",
                "SsKGGGGGGGGGGKsS",
                "SsKGGGGGGGGGGKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SssssssssssssssS",
                "SSSSSSSSSSSSSSSS"
        };
        String[] frontOn = {
                "SSSSSSSSSSSSSSSS",
                "SssssssssssssssS",
                "SsKKKKKKKKKKKKsS",
                "SsKCCCCCCCCCCKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SsKKKKKKKKKKKKsS",
                "SsKOOOOOOOOOOKsS",
                "SsKOOYYYYYYOOKsS",
                "SsKOYYYYYYYYOKsS",
                "SsKOOYYYYYYOOKsS",
                "SsKOOOOOOOOOOKsS",
                "SsKKKKKKKKKKKKsS",
                "SsSSSSSSSSSSSSsS",
                "SssssssssssssssS",
                "SSSSSSSSSSSSSSSS"
        };

        writeMachineFiles("electric_smelter", top, side, frontOff, frontOn);
    }

    private static void generateAlloySmelter() throws Exception {
        String[] top = {
                "RRRRRRRRRRRRRRRR",
                "RrrrrrrrrrrrrrrR",
                "RrKKKKKKKKKKKKrR",
                "RrKRRRRRRRRRRKrR",
                "RrKRRRRRRRRRRKrR",
                "RrKKKKKKKKKKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrSSSSSSSSSSSSrR",
                "RrSSSSSSSSSSSSrR",
                "RrSSSSSSSSSSSSrR",
                "RrKKKKKKKKKKKKrR",
                "RrKCCCCCCCCCCKrR",
                "RrKCCCCCCCCCCKrR",
                "RrKKKKKKKKKKKKrR",
                "RrrrrrrrrrrrrrrR",
                "RRRRRRRRRRRRRRRR"
        };
        String[] side = {
                "RRRRRRRRRRRRRRRR",
                "RrrrrrrrrrrrrrrR",
                "RrSSSSSSSSSSSSrR",
                "RrKKKKKKKKKKKKrR",
                "RrKRRRRRRRRRRKrR",
                "RrKKKKKKKKKKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrSSSSSSSSSSSSrR",
                "RrSSSSSSSSSSSSrR",
                "RrSSSSSSSSSSSSrR",
                "RrKKKKKKKKKKKKrR",
                "RrKCCCCCCCCCCKrR",
                "RrKKKKKKKKKKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrrrrrrrrrrrrrrR",
                "RRRRRRRRRRRRRRRR"
        };
        String[] frontOff = {
                "RRRRRRRRRRRRRRRR",
                "RrrrrrrrrrrrrrrR",
                "RrKKKKKKKKKKKKrR",
                "RrKRRRRRRRRRRKrR",
                "RrKKKKKKKKKKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrKKKSSKKSSKKKrR",
                "RrKGKSSKGKSSGKrR",
                "RrKKKSSKKSSKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrKKKKKKKKKKKKrR",
                "RrKGGGGGGGGGGKrR",
                "RrKKKKKKKKKKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrrrrrrrrrrrrrrR",
                "RRRRRRRRRRRRRRRR"
        };
        String[] frontOn = {
                "RRRRRRRRRRRRRRRR",
                "RrrrrrrrrrrrrrrR",
                "RrKKKKKKKKKKKKrR",
                "RrKRRRRRRRRRRKrR",
                "RrKKKKKKKKKKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrKKKSSKKSSKKKrR",
                "RrKOKSSKYKSSOKrR",
                "RrKKKSSKKSSKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrKKKKKKKKKKKKrR",
                "RrKRRYYYYYYRRKrR",
                "RrKKKKKKKKKKKKrR",
                "RrSSSSSSSSSSSSrR",
                "RrrrrrrrrrrrrrrR",
                "RRRRRRRRRRRRRRRR"
        };

        writeMachineFiles("alloy_smelter", top, side, frontOff, frontOn);
    }

    private static void writeMachineFiles(String id, String[] top, String[] side, String[] frontOff, String[] frontOn) throws Exception {
        writePng(TEX_BLOCK_DIR.resolve(id + "_top.png").toFile(), top);
        writePng(TEX_BLOCK_DIR.resolve(id + "_side.png").toFile(), side);
        writePng(TEX_BLOCK_DIR.resolve(id + "_front.png").toFile(), frontOff);
        writePng(TEX_BLOCK_DIR.resolve(id + "_front_on.png").toFile(), frontOn);

        String offModel = """
                {
                  "parent": "minecraft:block/orientable",
                  "textures": {
                    "top": "mystictools:block/%s_top",
                    "front": "mystictools:block/%s_front",
                    "side": "mystictools:block/%s_side"
                  }
                }
                """.formatted(id, id, id);
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + ".json"), offModel);

        String onModel = """
                {
                  "parent": "minecraft:block/orientable",
                  "textures": {
                    "top": "mystictools:block/%s_top",
                    "front": "mystictools:block/%s_front_on",
                    "side": "mystictools:block/%s_side"
                  }
                }
                """.formatted(id, id, id);
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + "_on.json"), onModel);

        String blockstate = """
                {
                  "variants": {
                    "facing=north,lit=false": { "model": "mystictools:block/%s" },
                    "facing=east,lit=false":  { "model": "mystictools:block/%s", "y": 90 },
                    "facing=south,lit=false": { "model": "mystictools:block/%s", "y": 180 },
                    "facing=west,lit=false":  { "model": "mystictools:block/%s", "y": 270 },
                    "facing=north,lit=true":  { "model": "mystictools:block/%s_on" },
                    "facing=east,lit=true":   { "model": "mystictools:block/%s_on", "y": 90 },
                    "facing=south,lit=true":  { "model": "mystictools:block/%s_on", "y": 180 },
                    "facing=west,lit=true":   { "model": "mystictools:block/%s_on", "y": 270 }
                  }
                }
                """.formatted(id, id, id, id, id, id, id, id);
        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), blockstate);

        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), """
                {
                  "parent": "mystictools:block/%s"
                }
                """.formatted(id));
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
