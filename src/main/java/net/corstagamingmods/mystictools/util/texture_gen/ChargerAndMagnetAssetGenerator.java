package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ChargerAndMagnetAssetGenerator {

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

        generateChargingCrystal();
        generateMagnetInhibitor();
        generateUpgradeChip("cross_dimension_upgrade", 0xFF7E22CE, 0xFFE879F9);
        generateUpgradeChip("chunk_loader_upgrade", 0xFF0369A1, 0xFF38BDF8);

        System.out.println("Generated Player Charging Crystal, Upgrades, and Arcane Magnet Inhibitor assets!");
    }

    private static void generateChargingCrystal() throws Exception {
        BufferedImage crystalTex = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        BufferedImage baseTex = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                boolean rim = (x == 0 || x == 15 || y == 0 || y == 15);
                baseTex.setRGB(x, y, rim ? 0xFF1E293B : 0xFF475569);
                crystalTex.setRGB(x, y, rim ? 0xFF0284C7 : 0xFF7DD3FC);
            }
        }
        ImageIO.write(crystalTex, "PNG", TEX_BLOCK_DIR.resolve("player_charging_crystal.png").toFile());
        ImageIO.write(baseTex, "PNG", TEX_BLOCK_DIR.resolve("player_charging_crystal_base.png").toFile());

        Files.writeString(MODEL_BLOCK_DIR.resolve("player_charging_crystal.json"), """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "base": "mystictools:block/player_charging_crystal_base",
                    "crystal": "mystictools:block/player_charging_crystal",
                    "particle": "mystictools:block/player_charging_crystal"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#base" },
                        "south": { "uv": %s, "texture": "#base" },
                        "east":  { "uv": %s, "texture": "#base" },
                        "west":  { "uv": %s, "texture": "#base" },
                        "up":    { "uv": %s, "texture": "#base" },
                        "down":  { "uv": %s, "texture": "#base" }
                      }
                    },
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#crystal" },
                        "south": { "uv": %s, "texture": "#crystal" },
                        "east":  { "uv": %s, "texture": "#crystal" },
                        "west":  { "uv": %s, "texture": "#crystal" },
                        "up":    { "uv": %s, "texture": "#crystal" },
                        "down":  { "uv": %s, "texture": "#crystal" }
                      }
                    }
                  ]
                }
                """.formatted(
                List.of(4, 0, 4), List.of(12, 3, 12),
                List.of(4, 13, 12, 16), List.of(4, 13, 12, 16),
                List.of(4, 13, 12, 16), List.of(4, 13, 12, 16),
                List.of(4, 4, 12, 12), List.of(4, 4, 12, 12),
                List.of(5, 3, 5), List.of(11, 14, 11),
                List.of(5, 2, 11, 13), List.of(5, 2, 11, 13),
                List.of(5, 2, 11, 13), List.of(5, 2, 11, 13),
                List.of(5, 5, 11, 11), List.of(5, 5, 11, 11)
        ));

        Files.writeString(BLOCKSTATE_DIR.resolve("player_charging_crystal.json"), """
                {
                  "variants": {
                    "": { "model": "mystictools:block/player_charging_crystal" }
                  }
                }
                """);
        Files.writeString(MODEL_ITEM_DIR.resolve("player_charging_crystal.json"), "{\"parent\": \"mystictools:block/player_charging_crystal\"}");
    }

    private static void generateMagnetInhibitor() throws Exception {
        BufferedImage top = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        BufferedImage side = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                boolean rim = (x < 2 || x > 13 || y < 2 || y > 13);
                side.setRGB(x, y, rim ? 0xFF334155 : 0xFFEF4444);
                boolean ring = (x >= 4 && x <= 11 && y >= 4 && y <= 11);
                top.setRGB(x, y, rim ? 0xFF1E293B : (ring ? 0xFF38BDF8 : 0xFF94A3B8));
            }
        }
        ImageIO.write(top, "PNG", TEX_BLOCK_DIR.resolve("magnet_inhibitor_top.png").toFile());
        ImageIO.write(side, "PNG", TEX_BLOCK_DIR.resolve("magnet_inhibitor_side.png").toFile());

        Files.writeString(MODEL_BLOCK_DIR.resolve("magnet_inhibitor.json"), """
                {
                  "parent": "minecraft:block/cube_bottom_top",
                  "textures": {
                    "top": "mystictools:block/magnet_inhibitor_top",
                    "bottom": "mystictools:block/magnet_inhibitor_side",
                    "side": "mystictools:block/magnet_inhibitor_side"
                  }
                }
                """);
        Files.writeString(BLOCKSTATE_DIR.resolve("magnet_inhibitor.json"), """
                {
                  "variants": {
                    "": { "model": "mystictools:block/magnet_inhibitor" }
                  }
                }
                """);
        Files.writeString(MODEL_ITEM_DIR.resolve("magnet_inhibitor.json"), "{\"parent\": \"mystictools:block/magnet_inhibitor\"}");
    }

    private static void generateUpgradeChip(String id, int borderColor, int coreColor) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 2; y != 14; y++) {
            for (int x = 3; x != 13; x++) {
                boolean border = (x == 3 || x == 12 || y == 2 || y == 13);
                boolean pin = (x == 5 || x == 10) && (y == 3 || y == 12);
                img.setRGB(x, y, border ? borderColor : (pin ? 0xFFFACC15 : coreColor));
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
