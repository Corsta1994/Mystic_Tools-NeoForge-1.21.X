package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public class ArmorTextureGenerator {

    private static final Path TEX_ITEM_DIR = Path.of("src/main/resources/assets/mystictools/textures/item");
    private static final Path TEX_ARMOR_DIR = Path.of("src/main/resources/assets/mystictools/textures/models/armor");
    private static final Path MODEL_ITEM_DIR = Path.of("src/main/resources/assets/mystictools/models/item");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_ITEM_DIR);
        Files.createDirectories(TEX_ARMOR_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);

        generateCelestialArmorLayers();
        generateAllModuleIcons();

        System.out.println("Generated Celestial Armor textures/models & all 15 Armor Module textures/models!");
    }

    private static void generateCelestialArmorLayers() throws Exception {
        for (int layer = 1; layer <= 2; layer++) {
            Path templatePath = TEX_ARMOR_DIR.resolve("mythic_mystic_layer_" + layer + ".png");
            if (!Files.exists(templatePath)) {
                templatePath = TEX_ARMOR_DIR.resolve("mystic_steel_layer_" + layer + ".png");
            }

            if (Files.exists(templatePath)) {
                BufferedImage src = ImageIO.read(templatePath.toFile());
                int w = src.getWidth();
                int h = src.getHeight();
                BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);

                for (int y = 0; y < h; y++) {
                    for (int x = 0; x < w; x++) {
                        int argb = src.getRGB(x, y);
                        int alpha = (argb >>> 24) & 0xFF;
                        if (alpha < 16) {
                            out.setRGB(x, y, 0x00000000); // Keep exact helmet visor & limb cutouts!
                            continue;
                        }

                        // Detect outer armor edges (adjacent to transparent pixels) -> Vibrant Magenta Border!
                        boolean isEdge = false;
                        for (int dy = -1; dy <= 1 && !isEdge; dy++) {
                            for (int dx = -1; dx <= 1; dx++) {
                                int nx = x + dx, ny = y + dy;
                                if (nx < 0 || ny < 0 || nx >= w || ny >= h || ((src.getRGB(nx, ny) >>> 24) & 0xFF) < 16) {
                                    isEdge = true;
                                    break;
                                }
                            }
                        }

                        int r = (argb >> 16) & 0xFF;
                        int g = (argb >> 8) & 0xFF;
                        int b = argb & 0xFF;
                        int lum = (r * 3 + g * 6 + b) / 10;

                        if (isEdge || lum > 175) {
                            // Crisp Vibrant Magenta Armor Border & Highlight Trim
                            out.setRGB(x, y, 0xFFE830FF);
                        } else if (lum > 115) {
                            // Deep Shaded Magenta Bevel
                            out.setRGB(x, y, 0xD886198F);
                        } else {
                            // Translucent Cosmic Core so the Rainbow End-Portal layer glows inside the armor plates!
                            out.setRGB(x, y, 0x681A0B36);
                        }
                    }
                }
                ImageIO.write(out, "PNG", TEX_ARMOR_DIR.resolve("celestial_layer_" + layer + ".png").toFile());
            }
        }
    }


    private static void generateAllModuleIcons() throws Exception {
        Object[][] modules = {
                {"module_energy_capacity", 0xFF38BDF8},
                {"module_shield_capacity", 0xFFC084FC},
                {"module_shield_recharge", 0xFFE879F9},
                {"module_solar_kinetic", 0xFFFACC15},
                {"module_optics_abyssal", 0xFF22D3EE},
                {"module_purification_vitality", 0xFF4ADE80},
                {"module_auto_feed", 0xFFFB923C},
                {"module_elytra_jet_boost", 0xFFF472B6},
                {"module_creative_flight", 0xFFE830FF},
                {"module_thermal_wither_core", 0xFFEF4444},
                {"module_magnetism_fortune", 0xFF34D399},
                {"module_kinetic_stride", 0xFF60A5FA},
                {"module_combat_power", 0xFFDC2626},
                {"module_shock_absorber", 0xFFA78BFA},
                {"module_elemental_strider", 0xFFF97316}
        };
        String[] chipArt = {
                "................",
                "....BBBBBBBB....",
                "...BTTTTTTTTB...",
                "..BTCCCCCCCCB...",
                "..BTCCCCCCCCB...",
                "..BTCCGGGGCCB...",
                "..BTCCGGGGCCB...",
                "..BTCCCCCCCCB...",
                "..BTCCCCCCCCB...",
                "...BTTTTTTTTB...",
                "....BBBBBBBB....",
                ".....G.G.G......",
                "................",
                "................",
                "................",
                "................"
        };
        for (Object[] mod : modules) {
            String name = (String) mod[0];
            int accent = (int) mod[1];
            BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {
                    char c = chipArt[y].charAt(x);
                    int col = switch (c) {
                        case 'B' -> 0xFF1E293B;
                        case 'T' -> 0xFF475569;
                        case 'C' -> 0xFF0F172A;
                        case 'G' -> accent;
                        default -> 0x00000000;
                    };
                    img.setRGB(x, y, col);
                }
            }
            ImageIO.write(img, "PNG", TEX_ITEM_DIR.resolve(name + ".png").toFile());
            writeSimpleItemModel(name);
        }
    }

    private static void writeSimpleItemModel(String itemName) throws Exception {
        Files.writeString(MODEL_ITEM_DIR.resolve(itemName + ".json"), """
                {
                  "parent": "minecraft:item/generated",
                  "textures": {
                    "layer0": "mystictools:item/%s"
                  }
                }
                """.formatted(itemName));
    }
}