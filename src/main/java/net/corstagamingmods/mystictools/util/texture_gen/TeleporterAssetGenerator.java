package net.corstagamingmods.mystictools.util;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class TeleporterAssetGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path TEX_ITEM_DIR = ASSETS_DIR.resolve("textures/item");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(TEX_ITEM_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);

        generatePad("teleporter_pad", 0xFF0284C7, 0xFF38BDF8, 0xFFE0F2FE, true);
        generatePad("mining_teleporter", 0xFF6B21A8, 0xFFD946EF, 0xFFF5D0FE, false);

        generateWarpLinker("basic_warp_linker", 0xFF94A3B8, 0xFF38BDF8);
        generateWarpLinker("mystic_warp_linker", 0xFFC084FC, 0xFFE879F9);
        generateWarpLinker("mythic_warp_linker", 0xFFFACC15, 0xFFA855F7);
        generateWarpLinker("wireless_redstone_controller", 0xFF475569, 0xFFEF4444);
        generateWarpLinker("jukebox_remote", 0xFF334155, 0xFFE879F9);

        System.out.println("Generated all Teleporter Pad & Warp Linker textures, blockstates, and models!");

    }

    private static void generatePad(String id, int rimColor, int ringColor, int coreColor, boolean hasGeneratedState) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                int dx = Math.min(x, 15 - x);
                int dz = Math.min(y, 15 - y);
                int edgeDist = Math.min(dx, dz);
                if (edgeDist == 0) img.setRGB(x, y, 0xFF1E293B);
                else if (edgeDist == 1) img.setRGB(x, y, rimColor);
                else if (edgeDist <= 3) img.setRGB(x, y, ringColor);
                else img.setRGB(x, y, coreColor);
            }
        }
        ImageIO.write(img, "PNG", TEX_BLOCK_DIR.resolve(id + ".png").toFile());

        String modelJson = """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "pad": "mystictools:block/%s",
                    "particle": "mystictools:block/%s"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#pad" },
                        "south": { "uv": %s, "texture": "#pad" },
                        "east":  { "uv": %s, "texture": "#pad" },
                        "west":  { "uv": %s, "texture": "#pad" },
                        "up":    { "uv": %s, "texture": "#pad" },
                        "down":  { "uv": %s, "texture": "#pad" }
                      }
                    }
                  ]
                }
                """.formatted(id, id,
                List.of(1, 0, 1), List.of(15, 3, 15),
                List.of(1, 13, 15, 16), List.of(1, 13, 15, 16),
                List.of(1, 13, 15, 16), List.of(1, 13, 15, 16),
                List.of(1, 1, 15, 15), List.of(1, 1, 15, 15));

        Files.writeString(MODEL_BLOCK_DIR.resolve(id + ".json"), modelJson);

        if (hasGeneratedState) {
            Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), """
                    {
                      "variants": {
                        "generated=false": { "model": "mystictools:block/%s" },
                        "generated=true":  { "model": "mystictools:block/%s" }
                      }
                    }
                    """.formatted(id, id));
        } else {
            Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), """
                    {
                      "variants": {
                        "": { "model": "mystictools:block/%s" }
                      }
                    }
                    """.formatted(id));
        }

        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), """
                {
                  "parent": "mystictools:block/%s"
                }
                """.formatted(id));
    }

    private static void generateWarpLinker(String id, int casingColor, int gemColor) throws Exception {
        String[] shape = {
                "................",
                ".......KK.......",
                "......KGGK......",
                ".......KK.......",
                ".....KKKKKK.....",
                "....KCCCCCCK....",
                "....KCGGGGCK....",
                "....KCGGGGCK....",
                "....KCCCCCCK....",
                "....KCKKKKCK....",
                "....KCGGGGCK....",
                "....KCCCCCCK....",
                "....KCCCCCCK....",
                ".....KKKKKK.....",
                "................",
                "................"
        };

        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                char ch = shape[y].charAt(x);
                int col = switch (ch) {
                    case 'K' -> 0xFF1E293B;
                    case 'C' -> casingColor;
                    case 'G' -> gemColor;
                    default -> 0x00000000;
                };
                img.setRGB(x, y, col);
            }
        }
        ImageIO.write(img, "PNG", TEX_ITEM_DIR.resolve(id + ".png").toFile());
        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), """
                {
                  "parent": "minecraft:item/generated",
                  "textures": {
                    "layer0": "mystictools:item/%s"
                  }
                }
                """.formatted(id));
    }
}
