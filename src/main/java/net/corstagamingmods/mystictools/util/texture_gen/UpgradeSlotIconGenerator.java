package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public class UpgradeSlotIconGenerator {

    private static final Path SLOT_ICON_DIR = Path.of("src/main/resources/assets/mystictools/textures/gui/upgrade_slots");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(SLOT_ICON_DIR);

        writeGlyph("speed_slot.png", 0x9038BDF8, new String[]{
                "................",
                "................",
                "....XX....XX....",
                ".....XX....XX...",
                "......XX....XX..",
                ".......XX....XX.",
                "......XX....XX..",
                ".....XX....XX...",
                "....XX....XX....",
                "................",
                "................"
        });

        writeGlyph("efficiency_slot.png", 0x904ADE80, new String[]{
                "................",
                ".......XX.......",
                "......XXXX......",
                ".....XXXXXX.....",
                "....XXXX........",
                ".....XXXXXX.....",
                ".......XXXX.....",
                "......XXXX......",
                ".....XXXX.......",
                "....XX..........",
                "................"
        });

        writeGlyph("capacity_slot.png", 0x90FACC15, new String[]{
                "................",
                ".....XXXXXX.....",
                "....XXXXXXXX....",
                "....XX....XX....",
                "....XX....XX....",
                "....XX....XX....",
                "....XX....XX....",
                "....XXXXXXXX....",
                "....XXXXXXXX....",
                "................",
                "................"
        });

        // Battery-shaped silhouette for Player Charging Crystal & Auto Jukebox
        writeGlyph("battery_bind_slot.png", 0xA038BDF8, new String[]{
                "......XXXX......",
                "....XXXXXXXX....",
                "....XX....XX....",
                "....XXXXXXXX....",
                "....XX....XX....",
                "....XXXXXXXX....",
                "....XX....XX....",
                "....XXXXXXXX....",
                "....XXXXXXXX....",
                "....XXXXXXXX....",
                "................"
        });

        writeGlyph("battery_power_slot.png", 0xA0E879F9, new String[]{
                "......XXXX......",
                "....XXXXXXXX....",
                "....XX.XX.XX....",
                "....XXXXXXXX....",
                "....XX.XX.XX....",
                "....XXXXXXXX....",
                "....XX....XX....",
                "....XXXXXXXX....",
                "....XXXXXXXX....",
                "....XXXXXXXX....",
                "................"
        });

        writeGlyph("cross_dim_slot.png", 0x90E879F9, new String[]{
                "................",
                ".....XXXXXX.....",
                "....XX....XX....",
                "...XX..XX..XX...",
                "...XX.XXXX.XX...",
                "...XX..XX..XX...",
                "....XX....XX....",
                ".....XXXXXX.....",
                "................",
                "................",
                "................"
        });

        writeGlyph("chunk_loader_slot.png", 0x90FB923C, new String[]{
                "................",
                "...XXXXXXXXXX...",
                "...XX..XX..XX...",
                "...XX..XX..XX...",
                "...XXXXXXXXXX...",
                "...XX..XX..XX...",
                "...XX..XX..XX...",
                "...XXXXXXXXXX...",
                "................",
                "................",
                "................"
        });

        System.out.println("Generated all Upgrade & Battery Slot silhouette icons in textures/gui/upgrade_slots/!");
    }

    private static void writeGlyph(String fileName, int argb, String[] rows) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        int startY = (16 - rows.length) / 2;
        for (int y = 0; y != rows.length; y++) {
            String row = rows[y];
            for (int x = 0; x != Math.min(16, row.length()); x++) {
                if (row.charAt(x) == 'X') {
                    img.setRGB(x, startY + y, argb);
                }
            }
        }
        ImageIO.write(img, "PNG", SLOT_ICON_DIR.resolve(fileName).toFile());
    }
}
