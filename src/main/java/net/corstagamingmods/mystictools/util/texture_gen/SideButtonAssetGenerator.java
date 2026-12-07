package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public class SideButtonAssetGenerator {

    private static final Path SIDE_BTN_DIR = Path.of("src/main/resources/assets/mystictools/textures/gui/side_buttons");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(SIDE_BTN_DIR);

        // 1. Side Config Face Buttons (12x12)
        writeFramedSquare("side_none.png", 12, 12, 0xFF475569, 0xFF1E293B);
        writeFramedSquare("side_input.png", 12, 12, 0xFF38BDF8, 0xFF0284C7);
        writeFramedSquare("side_output.png", 12, 12, 0xFFFB923C, 0xFFEA580C);
        writeFramedSquare("side_both.png", 12, 12, 0xFFC084FC, 0xFF7E22CE);

        // 2. Redstone Mode Torch Icons (16x16)
        writeRedstoneTorch("redstone_ignored.png", true, true);  // Crossed-out torch
        writeRedstoneTorch("redstone_high.png", true, false);    // Lit torch
        writeRedstoneTorch("redstone_low.png", false, false);    // Unlit torch

        // 3. Auto IN / OUT Buttons (22x16)
        writeInOutButton("auto_in_off.png", true, false);
        writeInOutButton("auto_in_on.png", true, true);
        writeInOutButton("auto_out_off.png", false, false);
        writeInOutButton("auto_out_on.png", false, true);

        System.out.println("Generated all Stage 1 Side Button textures in textures/gui/side_buttons/!");
    }

    private static void writeFramedSquare(String fileName, int w, int h, int border, int fill) throws Exception {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != h; y++) {
            for (int x = 0; x != w; x++) {
                boolean rim = (x == 0 || x == w - 1 || y == 0 || y == h - 1);
                img.setRGB(x, y, rim ? border : fill);
            }
        }
        ImageIO.write(img, "PNG", SIDE_BTN_DIR.resolve(fileName).toFile());
    }

    private static void writeRedstoneTorch(String fileName, boolean lit, boolean crossed) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        // Dark button background
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                boolean rim = (x == 0 || x == 15 || y == 0 || y == 15);
                img.setRGB(x, y, rim ? 0xFF475569 : 0xFF1E293B);
            }
        }
        // Wooden stick (x=7..8, y=7..13)
        for (int y = 7; y <= 13; y++) {
            img.setRGB(7, y, 0xFF78350F);
            img.setRGB(8, y, 0xFF92400E);
        }
        // Torch head (x=6..9, y=4..6)
        int outerHead = lit ? 0xFFEF4444 : 0xFF450A0A;
        int innerHead = lit ? 0xFFFDE047 : 0xFF7F1D1D;
        for (int y = 4; y <= 6; y++) {
            for (int x = 6; x <= 9; x++) {
                boolean center = (x >= 7 && x <= 8 && y == 5);
                img.setRGB(x, y, center ? innerHead : outerHead);
            }
        }
        // Red diagonal slash for IGNORED
        if (crossed) {
            for (int i = 2; i <= 13; i++) {
                img.setRGB(i, i, 0xFFEF4444);
                if (i + 1 <= 13) img.setRGB(i + 1, i, 0xFFB91C1C);
            }
        }
        ImageIO.write(img, "PNG", SIDE_BTN_DIR.resolve(fileName).toFile());
    }

    private static void writeInOutButton(String fileName, boolean isIn, boolean active) throws Exception {
        int w = 22, h = 16;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        int border = active ? (isIn ? 0xFF38BDF8 : 0xFFFB923C) : 0xFF475569;
        int bg = active ? (isIn ? 0xFF0369A1 : 0xFFC2410C) : 0xFF1E293B;
        int text = active ? 0xFFFFFFFF : 0xFF94A3B8;

        for (int y = 0; y != h; y++) {
            for (int x = 0; x != w; x++) {
                boolean rim = (x == 0 || x == w - 1 || y == 0 || y == h - 1);
                img.setRGB(x, y, rim ? border : bg);
            }
        }

        // Crisp 5px-tall pixel lettering ("IN" or "OUT")
        String[] glyph = isIn ? new String[]{
                "III.N...N",
                ".I..NN..N",
                ".I..N.N.N",
                ".I..N..NN",
                "III.N...N"
        } : new String[]{
                ".OO..U..U.TTT",
                "O..O.U..U..T.",
                "O..O.U..U..T.",
                "O..O.U..U..T.",
                ".OO...UU...T."
        };

        int startX = (w - glyph[0].length()) / 2;
        int startY = (h - glyph.length) / 2;
        for (int gy = 0; gy != glyph.length; gy++) {
            for (int gx = 0; gx != glyph[gy].length(); gx++) {
                if (glyph[gy].charAt(gx) != '.') {
                    img.setRGB(startX + gx, startY + gy, text);
                }
            }
        }
        ImageIO.write(img, "PNG", SIDE_BTN_DIR.resolve(fileName).toFile());
    }
}
