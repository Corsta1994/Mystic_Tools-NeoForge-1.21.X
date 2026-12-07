package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

public class AnimatedOreTextureGenerator {

    private static final Path TEX_BLOCK_DIR = Path.of("src/main/resources/assets/mystictools/textures/block");
    private static final int FRAMES = 24; // Smooth 24-frame pulsing loop

    // 16x16 Ore Vein Mask: '.' = background rock, '1' = outer crystal, '2' = mid crystal, '3' = bright core
    private static final String[] XP_VEIN_MASK = {
            "................",
            "..12............",
            ".12321......12..",
            "..121......1231.",
            "............12..",
            "......121.......",
            ".....12321......",
            "......121...12..",
            "..12.......12321",
            ".1232.......121.",
            "..121...........",
            ".......121......",
            "......12321.....",
            "..12...121...12.",
            ".1231.......1231",
            "..12.........12."
    };

    private static final String[] MYSTIC_VEIN_MASK = {
            "................",
            ".121........121.",
            "12321......1232.",
            ".1232......121..",
            "..121...12......",
            ".......12321....",
            "...12..12321..1.",
            "..1232..121..123",
            "..12321......121",
            "...121...12.....",
            "........12321...",
            ".121....12321...",
            "12321....121..12",
            ".121.........123",
            "......121.....12",
            ".....12321......"
    };

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);

        // Experience Ores (Stone, Deepslate, Nether, End)
        generateAnimatedOre("experience_ore", 101L,
                new int[]{0xFF6E6E6E, 0xFF7A7A7A, 0xFF858585, 0xFF636363},
                XP_VEIN_MASK, true);

        generateAnimatedOre("deepslate_experience_ore", 202L,
                new int[]{0xFF3A3A3D, 0xFF454549, 0xFF505055, 0xFF2F2F33},
                XP_VEIN_MASK, true);

        generateAnimatedOre("nether_experience_ore", 303L,
                new int[]{0xFF5A2222, 0xFF6B2A2A, 0xFF4A1B1B, 0xFF783131},
                XP_VEIN_MASK, true);

        generateAnimatedOre("end_experience_ore", 404L,
                new int[]{0xFFD9DE9E, 0xFFCED48F, 0xFFE3E7AD, 0xFFC2C882},
                XP_VEIN_MASK, true);

        // Mystic Ores (Nether & End)
        generateAnimatedOre("nether_mystic_ore", 505L,
                new int[]{0xFF5A2222, 0xFF6B2A2A, 0xFF4A1B1B, 0xFF783131},
                MYSTIC_VEIN_MASK, false);

        generateAnimatedOre("end_mystic_ore", 606L,
                new int[]{0xFFD9DE9E, 0xFFCED48F, 0xFFE3E7AD, 0xFFC2C882},
                MYSTIC_VEIN_MASK, false);

        // Transparent Overlay Sheets (so you can paste the animated crystals onto ANY custom rock texture!)
        generateAnimatedOre("experience_ore_overlay", 707L,
                new int[]{0x00000000, 0x00000000, 0x00000000, 0x00000000},
                XP_VEIN_MASK, true);

        generateAnimatedOre("mystic_ore_overlay", 808L,
                new int[]{0x00000000, 0x00000000, 0x00000000, 0x00000000},
                MYSTIC_VEIN_MASK, false);

        System.out.println("Generated all 6 animated ore textures + 2 transparent overlays with .mcmeta!");
    }

    private static void generateAnimatedOre(String name, long seed, int[] rockPalette, String[] veinMask, boolean isXp) throws Exception {
        BufferedImage sheet = new BufferedImage(16, 16 * FRAMES, BufferedImage.TYPE_INT_ARGB);

        // Precompute static rock background so the rock stays rock-solid while the crystals pulse!
        int[][] rockGrid = new int[16][16];
        Random rng = new Random(seed);
        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 16; x++) {
                rockGrid[y][x] = rockPalette[rng.nextInt(rockPalette.length)];
            }
        }

        for (int f = 0; f < FRAMES; f++) {
            double phase = (2.0 * Math.PI * f) / FRAMES;
            double pulse = 0.5 + 0.5 * Math.sin(phase); // Smooth 0.0 -> 1.0 -> 0.0 wave

            for (int y = 0; y < 16; y++) {
                String row = veinMask[y];
                for (int x = 0; x < 16; x++) {
                    char mask = row.charAt(x);
                    int color;
                    if (mask == '.') {
                        color = rockGrid[y][x];
                    } else {
                        // Local spatial shimmer offset per crystal cluster
                        double localWave = 0.5 + 0.5 * Math.sin(phase + (x + y) * 0.35);
                        double intensity = (pulse * 0.65) + (localWave * 0.35);
                        color = isXp ? getXpCrystalColor(mask, intensity) : getMysticCrystalColor(mask, intensity);
                    }
                    sheet.setRGB(x, f * 16 + y, color);
                }
            }
        }

        ImageIO.write(sheet, "PNG", TEX_BLOCK_DIR.resolve(name + ".png").toFile());
        String mcmeta = """
                {
                  "animation": {
                    "frametime": 2,
                    "interpolate": true
                  }
                }
                """;
        Files.writeString(TEX_BLOCK_DIR.resolve(name + ".png.mcmeta"), mcmeta);
    }

    private static int getXpCrystalColor(char tier, double t) {
        return switch (tier) {
            case '1' -> lerpColor(0xFF15803D, 0xFF4ADE80, t); // Deep emerald -> bright lime
            case '2' -> lerpColor(0xFF4ADE80, 0xFFFACC15, t); // Bright lime -> XP orb gold
            default  -> lerpColor(0xFFFEF08A, 0xFFFFFFFF, t); // Shimmering yellow-white sparkle core
        };
    }

    private static int getMysticCrystalColor(char tier, double t) {
        return switch (tier) {
            case '1' -> lerpColor(0xFF6B21A8, 0xFFC084FC, t); // Deep arcane violet -> bright orchid
            case '2' -> lerpColor(0xFFD946EF, 0xFF38BDF8, t); // Mystic magenta -> arcane cyan
            default  -> lerpColor(0xFFE0F2FE, 0xFFFFFFFF, t); // Radiant cyan-white core
        };
    }

    private static int lerpColor(int c1, int c2, double t) {
        int a1 = (c1 >>> 24) & 0xFF, r1 = (c1 >>> 16) & 0xFF, g1 = (c1 >>> 8) & 0xFF, b1 = c1 & 0xFF;
        int a2 = (c2 >>> 24) & 0xFF, r2 = (c2 >>> 16) & 0xFF, g2 = (c2 >>> 8) & 0xFF, b2 = c2 & 0xFF;
        int a = (int) Math.round(a1 + (a2 - a1) * t);
        int r = (int) Math.round(r1 + (r2 - r1) * t);
        int g = (int) Math.round(g1 + (g2 - g1) * t);
        int b = (int) Math.round(b1 + (b2 - b1) * t);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
