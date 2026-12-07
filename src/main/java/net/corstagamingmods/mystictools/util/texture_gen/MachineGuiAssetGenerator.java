package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public class MachineGuiAssetGenerator {

    private static final Path MACHINE_GUI_DIR = Path.of("src/main/resources/assets/mystictools/textures/gui/machines");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(MACHINE_GUI_DIR);

        writePanel("machine_bg_176.png", 176, 166);
        writePanel("machine_bg_204.png", 204, 166);
        writePanel("machine_bg_216.png", 216, 184);
        writeSlotFrame("slot_frame.png");
        writeEnergyBarBg("energy_bar_bg.png");
        writeEnergyBarFill("energy_bar_fill.png");

        System.out.println("Generated customizable Machine GUI textures in textures/gui/machines/!");
    }

    private static void writePanel(String fileName, int w, int h) throws Exception {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != h; y++) {
            for (int x = 0; x != w; x++) {
                boolean outer = (x == 0 || x == w - 1 || y == 0 || y == h - 1);
                boolean inner = (x == 1 || x == w - 2 || y == 1 || y == h - 2);
                int col = outer ? 0xFF0B0E14 : (inner ? 0xFF334155 : 0xF2151822);
                img.setRGB(x, y, col);
            }
        }
        ImageIO.write(img, "PNG", MACHINE_GUI_DIR.resolve(fileName).toFile());
    }

    private static void writeSlotFrame(String fileName) throws Exception {
        BufferedImage img = new BufferedImage(18, 18, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 18; y++) {
            for (int x = 0; x != 18; x++) {
                boolean topLeft = (x == 0 || y == 0);
                boolean botRight = (x == 17 || y == 17);
                int col = topLeft ? 0xFF0F172A : (botRight ? 0xFF475569 : 0xFF232838);
                img.setRGB(x, y, col);
            }
        }
        ImageIO.write(img, "PNG", MACHINE_GUI_DIR.resolve(fileName).toFile());
    }

    private static void writeEnergyBarBg(String fileName) throws Exception {
        BufferedImage img = new BufferedImage(14, 54, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 54; y++) {
            for (int x = 0; x != 14; x++) {
                boolean rim = (x == 0 || x == 13 || y == 0 || y == 53);
                img.setRGB(x, y, rim ? 0xFF475569 : 0xFF090D16);
            }
        }
        ImageIO.write(img, "PNG", MACHINE_GUI_DIR.resolve(fileName).toFile());
    }

    private static void writeEnergyBarFill(String fileName) throws Exception {
        BufferedImage img = new BufferedImage(12, 52, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 52; y++) {
            for (int x = 0; x != 12; x++) {
                // Subtle horizontal energy cell segments every 4 pixels + bright core highlight
                boolean tickLine = (y % 4 == 0);
                boolean core = (x >= 4 && x <= 7);
                int col = tickLine ? 0xFF0284C7 : (core ? 0xFF7DD3FC : 0xFF38BDF8);
                img.setRGB(x, y, col);
            }
        }
        ImageIO.write(img, "PNG", MACHINE_GUI_DIR.resolve(fileName).toFile());
    }
}
