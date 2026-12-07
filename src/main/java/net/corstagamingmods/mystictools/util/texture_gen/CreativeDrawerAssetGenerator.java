package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CreativeDrawerAssetGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);

        BufferedImage front = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        BufferedImage side = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                boolean rim = (x == 0 || x == 15 || y == 0 || y == 15);
                side.setRGB(x, y, rim ? 0xFF4C1D95 : 0xFF1E1B4B);
                front.setRGB(x, y, rim ? 0xFFA855F7 : 0xFF0F172A);
            }
        }
        ImageIO.write(front, "PNG", TEX_BLOCK_DIR.resolve("creative_drawer_front.png").toFile());
        ImageIO.write(side, "PNG", TEX_BLOCK_DIR.resolve("creative_drawer_side.png").toFile());

        // Recessed 1px front face with 1px outer border (Functional Storage style)
        Files.writeString(MODEL_BLOCK_DIR.resolve("creative_drawer.json"), """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "front": "mystictools:block/creative_drawer_front",
                    "side": "mystictools:block/creative_drawer_side",
                    "particle": "mystictools:block/creative_drawer_front"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#front" },
                        "south": { "uv": %s, "texture": "#side" },
                        "east":  { "uv": %s, "texture": "#side" },
                        "west":  { "uv": %s, "texture": "#side" },
                        "up":    { "uv": %s, "texture": "#side" },
                        "down":  { "uv": %s, "texture": "#side" }
                      }
                    },
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#side" },
                        "south": { "uv": %s, "texture": "#side" },
                        "east":  { "uv": %s, "texture": "#side" },
                        "west":  { "uv": %s, "texture": "#side" },
                        "up":    { "uv": %s, "texture": "#side" },
                        "down":  { "uv": %s, "texture": "#side" }
                      }
                    },
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#side" },
                        "south": { "uv": %s, "texture": "#side" },
                        "east":  { "uv": %s, "texture": "#side" },
                        "west":  { "uv": %s, "texture": "#side" },
                        "up":    { "uv": %s, "texture": "#side" },
                        "down":  { "uv": %s, "texture": "#side" }
                      }
                    },
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#side" },
                        "south": { "uv": %s, "texture": "#side" },
                        "east":  { "uv": %s, "texture": "#side" },
                        "west":  { "uv": %s, "texture": "#side" },
                        "up":    { "uv": %s, "texture": "#side" },
                        "down":  { "uv": %s, "texture": "#side" }
                      }
                    },
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#side" },
                        "south": { "uv": %s, "texture": "#side" },
                        "east":  { "uv": %s, "texture": "#side" },
                        "west":  { "uv": %s, "texture": "#side" },
                        "up":    { "uv": %s, "texture": "#side" },
                        "down":  { "uv": %s, "texture": "#side" }
                      }
                    }
                  ]
                }
                """.formatted(
                // Main body recessed 1px at north (Z=1..16)
                List.of(0, 0, 1), List.of(16, 16, 16),
                List.of(0, 0, 16, 16), List.of(0, 0, 16, 16),
                List.of(1, 0, 16, 16), List.of(1, 0, 16, 16),
                List.of(0, 1, 16, 16), List.of(0, 1, 16, 16),
                // Top 1px border (Y=15..16, Z=0..1)
                List.of(0, 15, 0), List.of(16, 16, 1),
                List.of(0, 0, 16, 1), List.of(0, 0, 16, 1),
                List.of(0, 0, 1, 1), List.of(0, 0, 1, 1),
                List.of(0, 0, 16, 1), List.of(0, 0, 16, 1),
                // Bottom 1px border (Y=0..1, Z=0..1)
                List.of(0, 0, 0), List.of(16, 1, 1),
                List.of(0, 15, 16, 16), List.of(0, 15, 16, 16),
                List.of(0, 15, 1, 16), List.of(0, 15, 1, 16),
                List.of(0, 15, 16, 16), List.of(0, 15, 16, 16),
                // Left 1px border (X=0..1, Y=1..15, Z=0..1)
                List.of(0, 1, 0), List.of(1, 15, 1),
                List.of(0, 1, 1, 15), List.of(0, 1, 1, 15),
                List.of(0, 1, 1, 15), List.of(0, 1, 1, 15),
                List.of(0, 0, 1, 1), List.of(0, 0, 1, 1),
                // Right 1px border (X=15..16, Y=1..15, Z=0..1)
                List.of(15, 1, 0), List.of(16, 15, 1),
                List.of(15, 1, 16, 15), List.of(15, 1, 16, 15),
                List.of(0, 1, 1, 15), List.of(0, 1, 1, 15),
                List.of(0, 0, 1, 1), List.of(0, 0, 1, 1)
        ));

        Files.writeString(BLOCKSTATE_DIR.resolve("creative_drawer.json"), """
                {
                  "variants": {
                    "facing=north": { "model": "mystictools:block/creative_drawer" },
                    "facing=east":  { "model": "mystictools:block/creative_drawer", "y": 90 },
                    "facing=south": { "model": "mystictools:block/creative_drawer", "y": 180 },
                    "facing=west":  { "model": "mystictools:block/creative_drawer", "y": 270 }
                  }
                }
                """);
        Files.writeString(MODEL_ITEM_DIR.resolve("creative_drawer.json"), "{\"parent\": \"mystictools:block/creative_drawer\"}");

        System.out.println("Generated Creative Drawer 1px-recessed model & textures!");
    }
}
