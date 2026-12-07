package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class SolarTextureGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");

    private static final Map<Character, Integer> PALETTE = Map.ofEntries(
            Map.entry('K', 0xFF181820), // Dark frame
            Map.entry('C', 0xFF1D4ED8), // Deep photovoltaic blue cell
            Map.entry('c', 0xFF3B82F6), // Highlighted solar grid line
            Map.entry('E', 0xFF22C55E), // Basic green trim
            Map.entry('e', 0xFF15803D),
            Map.entry('S', 0xFF94A3B8), // Steel trim
            Map.entry('s', 0xFF475569),
            Map.entry('R', 0xFFE62E3D), // Red Steel trim
            Map.entry('r', 0xFF991B1B),
            Map.entry('M', 0xFFE879F9), // Mystic magenta trim
            Map.entry('m', 0xFFA21CAF),
            Map.entry('P', 0xFFA855F7), // Mythic purple trim
            Map.entry('p', 0xFF6B21A8)
    );

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);

        generateSolar("basic_solar_panel", 'E', 'e');
        generateSolar("steel_solar_panel", 'S', 's');
        generateSolar("red_steel_solar_panel", 'R', 'r');
        generateSolar("mystic_solar_panel", 'M', 'm');
        generateSolar("mythic_solar_panel", 'P', 'p');

        System.out.println("Generated all 5 slab solar panel textures, blockstates, and models!");
    }

    private static void generateSolar(String id, char trimLight, char trimDark) throws Exception {
        String tl = String.valueOf(trimLight);
        String td = String.valueOf(trimDark);

        String[] top = {
                tl.repeat(16),
                tl + td.repeat(14) + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "ccccccccccccc" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td + "CCCCCCcCCCCCC" + td + tl,
                tl + td.repeat(14) + tl,
                tl.repeat(16)
        };
        writePng(TEX_BLOCK_DIR.resolve(id + "_top.png").toFile(), top);

        String[] side = new String[16];
        for (int y = 0; y < 16; y++) {
            if (y == 8 || y == 15) side[y] = tl.repeat(16);
            else if (y > 8) side[y] = tl + td + "KKKKKKKKKKKK" + td + tl;
            else side[y] = "KKKKKKKKKKKKKKKK";
        }
        writePng(TEX_BLOCK_DIR.resolve(id + "_side.png").toFile(), side);

        String blockModel = """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "top": "mystictools:block/%s_top",
                    "side": "mystictools:block/%s_side",
                    "particle": "mystictools:block/%s_top"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#side" },
                        "south": { "uv": %s, "texture": "#side" },
                        "east":  { "uv": %s, "texture": "#side" },
                        "west":  { "uv": %s, "texture": "#side" },
                        "up":    { "uv": %s, "texture": "#top" },
                        "down":  { "uv": %s, "texture": "#top" }
                      }
                    }
                  ]
                }
                """.formatted(id, id, id,
                List.of(0, 0, 0), List.of(16, 8, 16),
                List.of(0, 8, 16, 16), List.of(0, 8, 16, 16),
                List.of(0, 8, 16, 16), List.of(0, 8, 16, 16),
                List.of(0, 0, 16, 16), List.of(0, 0, 16, 16));
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + ".json"), blockModel);

        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), """
                {
                  "variants": {
                    "": { "model": "mystictools:block/%s" }
                  }
                }
                """.formatted(id));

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
                char ch = x < row.length() ? row.charAt(x) : 'K';
                img.setRGB(x, y, PALETTE.getOrDefault(ch, 0xFFFF00FF));
            }
        }
        ImageIO.write(img, "PNG", file);
    }
}
