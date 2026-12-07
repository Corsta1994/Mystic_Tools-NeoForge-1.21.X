package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public class CurioTextureGenerator {

    private static final Path TEX_ITEM_DIR = Path.of("src/main/resources/assets/mystictools/textures/item");
    private static final Path MODEL_ITEM_DIR = Path.of("src/main/resources/assets/mystictools/models/item");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_ITEM_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);

        generateCuteKitCharm();
        generateSoundLinker();

        System.out.println("Generated cute Kit Charm & Sound Linker textures and item models!");
    }

    private static void generateCuteKitCharm() throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        // Cute Baby Snow Fox Charm with golden ring at top, white/ice-blue fur, pink inner ears & rosy cheeks
        String[] art = {
                ".......GG.......",
                "......G..G......",
                "...EE..GG..EE...",
                "..EPPE....EPPE..",
                "..EPPEWWWWEPPE..",
                "..EWWWWWWWWWWE..",
                "...WWWWWWWWWW...",
                "..WWWWWWWWWWWW..",
                "..WWBWWWWWWBWW..",
                "..WRRWWWWWWWRW..",
                "...WWWWNNWWWW...",
                "....WWWWWWWW....",
                ".....WWWWWW.....",
                "......WWWW......",
                "................",
                "................"
        };
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                char c = art[y].charAt(x);
                int col = switch (c) {
                    case 'G' -> 0xFFFACC15; // Gold charm ring
                    case 'E' -> 0xFFCBD5E1; // Ear outline
                    case 'P' -> 0xFFF9A8D4; // Cute pastel pink inner ear
                    case 'W' -> 0xFFF8FAFC; // Fluffy snow-fox fur
                    case 'B' -> 0xFF0284C7; // Bright expressive sky-blue eyes
                    case 'R' -> 0xFFF472B6; // Rosy blush cheeks
                    case 'N' -> 0xFF1E293B; // Tiny button nose
                    default -> 0x00000000;
                };
                img.setRGB(x, y, col);
            }
        }
        ImageIO.write(img, "PNG", TEX_ITEM_DIR.resolve("kit_charm.png").toFile());
        Files.writeString(MODEL_ITEM_DIR.resolve("kit_charm.json"), """
                {
                  "parent": "minecraft:item/generated",
                  "textures": {
                    "layer0": "mystictools:item/kit_charm"
                  }
                }
                """);
    }

    private static void generateSoundLinker() throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        String[] art = {
                "...........CC...",
                "..........C..C..",
                "....BBBB..C.....",
                "...BPPPPB.A.....",
                "...BPCCPB.A.....",
                "...BPCCPB.A.....",
                "...BPPPPB.......",
                "...BBBBBB.......",
                "...BWWWWB.......",
                "...BGGGGB.......",
                "...BWWWWB.......",
                "...BBBBBB.......",
                "....BBBB........",
                "................",
                "................",
                "................"
        };
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                char c = art[y].charAt(x);
                int col = switch (c) {
                    case 'B' -> 0xFF334155; // Sleek dark slate casing
                    case 'P' -> 0xFFA855F7; // Mystic purple screen
                    case 'C' -> 0xFF38BDF8; // Cyan sound waves
                    case 'A' -> 0xFFE879F9; // Crystal antenna
                    case 'W' -> 0xFF94A3B8; // Metallic trim
                    case 'G' -> 0xFF4ADE80; // Glowing play button
                    default -> 0x00000000;
                };
                img.setRGB(x, y, col);
            }
        }
        ImageIO.write(img, "PNG", TEX_ITEM_DIR.resolve("sound_linker.png").toFile());
        Files.writeString(MODEL_ITEM_DIR.resolve("sound_linker.json"), """
                {
                  "parent": "minecraft:item/generated",
                  "textures": {
                    "layer0": "mystictools:item/sound_linker"
                  }
                }
                """);
    }
}
