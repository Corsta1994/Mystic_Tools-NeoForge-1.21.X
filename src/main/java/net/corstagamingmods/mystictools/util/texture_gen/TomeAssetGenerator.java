package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public class TomeAssetGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_ITEM_DIR = ASSETS_DIR.resolve("textures/item");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path CURIOS_TAG_DIR = Path.of("src/main/resources/data/curios/tags/item");
    private static final Path CURIOS_SLOT_DIR = Path.of("src/main/resources/data/mystictools/curios/slots");
    private static final Path CURIOS_ENTITY_DIR = Path.of("src/main/resources/data/mystictools/curios/entities");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_ITEM_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(CURIOS_TAG_DIR);
        Files.createDirectories(CURIOS_SLOT_DIR);
        Files.createDirectories(CURIOS_ENTITY_DIR);

        generateTome("mystic_tome", 0xFF1E3A8A, 0xFF38BDF8);
        generateTome("mythic_tome", 0xFF581C87, 0xFFE879F9);
        generateTome("celestial_tome", 0xFF78350F, 0xFFFACC15);
        generatePage("celestial_page", 0xFFFEF08A, 0xFFE879F9);

        // Curios "tome" slot & item tag registration
        Files.writeString(CURIOS_SLOT_DIR.resolve("tome.json"), """
                {
                  "size": 1,
                  "icon": "curios:slot/empty_curio_slot"
                }
                """);
        Files.writeString(CURIOS_ENTITY_DIR.resolve("tome_slot.json"), """
                {
                  "entities": ["player"],
                  "slots": ["tome"]
                }
                """);
        Files.writeString(CURIOS_TAG_DIR.resolve("tome.json"), """
                {
                  "replace": false,
                  "values": [
                    "mystictools:mystic_tome",
                    "mystictools:mythic_tome",
                    "mystictools:celestial_tome"
                  ]
                }
                """);

        System.out.println("Generated Mystic/Mythic/Celestial Tome textures, Celestial Page, and Curios 'tome' slot!");
    }

    private static void generateTome(String id, int coverColor, int trimColor) throws Exception {
        String[] shape = {
                "................",
                "................",
                "...KKKKKKKKKK...",
                "..KTTTTTTTTTTK..",
                "..KTCCCCCCCCCK..",
                "..KTCCGGGGCCCK..",
                "..KTCGGGGGGCCK..",
                "..KTCCGGGGCCCK..",
                "..KTCCCCCCCCCK..",
                "..KTCCCCCCCCCK..",
                "..KTCCCCCCCCCK..",
                "..KTTTTTTTTTTK..",
                "...KKKKKKKKKK...",
                "................",
                "................",
                "................"
        };

        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                char ch = shape[y].charAt(x);
                int col = switch (ch) {
                    case 'K' -> 0xFF0F172A;
                    case 'C' -> coverColor;
                    case 'T', 'G' -> trimColor;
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

    private static void generatePage(String id, int paperColor, int runeColor) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 2; y != 14; y++) {
            for (int x = 3; x != 13; x++) {
                boolean border = (x == 3 || x == 12 || y == 2 || y == 13);
                boolean rune = (x >= 6 && x <= 9 && (y == 5 || y == 8 || y == 10));
                img.setRGB(x, y, border ? 0xFF78350F : (rune ? runeColor : paperColor));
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
