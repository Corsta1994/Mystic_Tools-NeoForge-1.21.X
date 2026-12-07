package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class CurioAndInhibitorTextureGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_ITEM_DIR = ASSETS_DIR.resolve("textures/item");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");

    private static final Map<Character, Integer> PALETTE = Map.ofEntries(
            Map.entry('.', 0x00000000),
            Map.entry('K', 0xFF181820), // Dark outline
            Map.entry('W', 0xFFF8FAFC), // White highlight
            Map.entry('S', 0xFFB0B8C4), // Silver / steel
            Map.entry('s', 0xFF64748B), // Shaded steel
            Map.entry('Y', 0xFFFACC15), // Gold band
            Map.entry('y', 0xFFCA8A04), // Shaded gold
            Map.entry('C', 0xFF00E5FF), // Cyan
            Map.entry('c', 0xFF0088AA), // Deep cyan
            Map.entry('B', 0xFF3B82F6), // Blue
            Map.entry('b', 0xFF1D4ED8), // Deep blue
            Map.entry('R', 0xFFE62E3D), // Red
            Map.entry('r', 0xFF991B1B), // Deep red
            Map.entry('E', 0xFF22C55E), // Emerald green
            Map.entry('e', 0xFF15803D), // Deep green
            Map.entry('P', 0xFFA855F7), // Purple
            Map.entry('p', 0xFF6B21A8), // Deep purple
            Map.entry('M', 0xFFE879F9), // Magenta / pink
            Map.entry('m', 0xFFA21CAF), // Deep magenta
            Map.entry('O', 0xFFFF8F00), // Orange / Amber
            Map.entry('o', 0xFFB45309)  // Deep orange
    );

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_ITEM_DIR);
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);

        // 1. Arcane Magnet Inhibitor 32x32 Block Texture + Blockstate + Item Model
        generateMagnetInhibitorBlock();

        // 2. All 15 New Curio Textures
        generatePotionRings();
        generateMidAndLateGameCurios();

        System.out.println("Generated Arcane Magnet Inhibitor 32x32 texture + all 15 new Curio textures!");
    }

    private static void generateMagnetInhibitorBlock() throws Exception {
        // Blockbench texture_size [32, 32] uses UVs in 0..16 units (1 UV unit = 2x2 pixels on 32x32)
        // UV [0..3, 0..6] = Base plate (steel + purple core)
        // UV [3..5, 0..8] = Central emitter spire (glowing cyan/purple energy rod)
        // UV [5..12.5, 0..12.5] = Corner feet & 3 magnetic field rings (dark steel + magenta/cyan coils)
        BufferedImage img = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < 32; y++) {
            for (int x = 0; x < 32; x++) {
                int color;
                if (x < 6 && y < 12) {
                    // Base plate (x: 0..5, y: 0..11)
                    boolean border = (x == 0 || x == 5 || y == 0 || y == 5 || y == 6 || y == 11);
                    color = border ? 0xFF334155 : 0xFF7E22CE;
                } else if (x >= 6 && x < 10 && y < 16) {
                    // Central emitter spire (x: 6..9, y: 0..15)
                    boolean edge = (x == 6 || x == 9);
                    color = edge ? 0xFF6B21A8 : ((y % 4 < 2) ? 0xFF38BDF8 : 0xFFE879F9);
                } else if (x < 26 && y < 26) {
                    // Magnetic rings & corner stabilizer feet
                    boolean stripe = ((x + y) % 4 == 0);
                    color = stripe ? 0xFFA855F7 : 0xFF475569;
                } else {
                    color = 0xFF1E293B;
                }
                img.setRGB(x, y, color);
            }
        }
        ImageIO.write(img, "PNG", TEX_BLOCK_DIR.resolve("arcane_magnet_inhibitor.png").toFile());

        String blockstate = """
                {
                  "variants": {
                    "": { "model": "mystictools:block/arcane_magnet_inhibitor" }
                  }
                }
                """;
        Files.writeString(BLOCKSTATE_DIR.resolve("arcane_magnet_inhibitor.json"), blockstate);

        String itemModel = """
                {
                  "parent": "mystictools:block/arcane_magnet_inhibitor"
                }
                """;
        Files.writeString(MODEL_ITEM_DIR.resolve("arcane_magnet_inhibitor.json"), itemModel);
    }

    private static String[] makeRing(char gemLight, char gemDark, char bandLight, char bandDark) {
        String gl = String.valueOf(gemLight);
        String gd = String.valueOf(gemDark);
        String bl = String.valueOf(bandLight);
        String bd = String.valueOf(bandDark);
        return new String[]{
                "................",
                "......KKKK......",
                ".....K" + gl + "WW" + gl + "K.....",
                "....K" + gl + "W" + gl + gd + gl + "K....",
                ".....K" + gd + gd + gd + gd + "K.....",
                "....KK" + bl + bl + bl + bl + "KK....",
                "...K" + bl + bl + "KKKK" + bd + bd + "K...",
                "..K" + bl + "KK....KK" + bd + "K..",
                "..K" + bl + "K......K" + bd + "K..",
                "..K" + bl + "K......K" + bd + "K..",
                "..K" + bd + "KK....KK" + bd + "K..",
                "...K" + bd + bd + "KKKK" + bd + bd + "K...",
                "....KK" + bd + bd + bd + bd + "KK....",
                "......KKKK......",
                "................",
                "................"
        };
    }

    private static void generatePotionRings() throws Exception {
        writeItemPng("night_vision_ring", makeRing('C', 'c', 'Y', 'y'));
        writeItemPng("water_breathing_ring", makeRing('B', 'b', 'S', 's'));
        writeItemPng("fire_ward_ring", makeRing('O', 'o', 'Y', 'y'));
        writeItemPng("speed_ring", makeRing('C', 'B', 'S', 's'));
        writeItemPng("haste_ring", makeRing('Y', 'O', 'Y', 'y'));
        writeItemPng("strength_ring", makeRing('R', 'r', 'Y', 'y'));
        writeItemPng("resistance_ring", makeRing('S', 's', 'S', 's'));
        writeItemPng("regeneration_ring", makeRing('M', 'm', 'Y', 'y'));
        writeItemPng("absorption_ring", makeRing('Y', 'y', 'O', 'o'));
    }

    private static void generateMidAndLateGameCurios() throws Exception {
        // chrono_acceleration_ring
        writeItemPng("chrono_acceleration_ring", makeRing('E', 'e', 'Y', 'y'));

        // magnetic_attraction_ring (Red/Blue horseshoe magnet ring)
        writeItemPng("magnetic_attraction_ring", new String[]{
                "................",
                ".....KKKKKK.....",
                "....KSSSSSSK....",
                "...KSSKKKKSSK...",
                "..KRRK....KBBK..",
                "..KRRK....KBBK..",
                "..KrrK....KbbK..",
                "....KK....KK....",
                "....KYKKKKYK....",
                "...KYK....KYK...",
                "...KyK....KyK...",
                "....KyKKKKyK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // abyssal_clarity_charm (Sculk-cyan eye charm)
        writeItemPng("abyssal_clarity_charm", new String[]{
                "................",
                "......KKKK......",
                ".....KYYYYK.....",
                "....KKCCCCKK....",
                "..KKCCWWWWCCKK..",
                ".KCCWCPPPPCWCCK.",
                ".KCCCPPKKPPCCCK.",
                ".KCCCPPKKPPCCCK.",
                ".KCCWCPPPPCWCCK.",
                "..KKCCWWWWCCKK..",
                "....KKCCCCKK....",
                ".....KYYYYK.....",
                "......KKKK......",
                "................",
                "................",
                "................"
        });

        // wither_ward_charm (Purifying white/gold star charm)
        writeItemPng("wither_ward_charm", new String[]{
                "................",
                "......KKKK......",
                ".....KYYYYK.....",
                "....KWWWWWWK....",
                "..KKWWYYYYWWKK..",
                ".KWWYYWWWWYYWWK.",
                ".KWYWPPPPPPWYWK.",
                ".KWYWPPPPPPWYWK.",
                ".KWWYYWWWWYYWWK.",
                "..KKWWYYYYWWKK..",
                "....KWWWWWWK....",
                ".....KYYYYK.....",
                "......KKKK......",
                "................",
                "................",
                "................"
        });

        // soul_leech_totem (Golden & purple soul-orb totem)
        writeItemPng("soul_leech_totem", new String[]{
                "................",
                ".....KKKKKK.....",
                "....KYYYYYYK....",
                "...KYEEYYEEYK...",
                "..KYYYYYYYYYYK..",
                ".KYYKYYYYYYKYYK.",
                ".KyYKYPWWPYKYyK.",
                "..KKKPPPPPPKKK..",
                "....KPPPPPPK....",
                "....KyPPPPyK....",
                ".....KyyyyK.....",
                "......KyyK......",
                ".......KK.......",
                "................",
                "................",
                "................"
        });

        // void_anchor_charm (Animated purple/cyan dimensional anchor)
        String[] anchor0 = {
                ".......KK.......",
                "......KYYK......",
                "......KCCK......",
                "....KKKKKKKK....",
                "....KPPPPPPK....",
                "......KPPK......",
                "..KK..KPPK..KK..",
                ".KCCK.KPPK.KCCK.",
                ".KCPPKKPPKKPPCK.",
                "..KPPPPPPPPPPK..",
                "...KPPPPPPPPK...",
                "....KKPPPPKK....",
                "......KPPK......",
                ".......KK.......",
                "................",
                "................"
        };
        String[] anchor1 = {
                ".......KK.......",
                "......KYYK......",
                "......KWWK......",
                "....KKKKKKKK....",
                "....KMMMMMMK....",
                "......KMMK......",
                "..KK..KMMK..KK..",
                ".KWWK.KMMK.KWWK.",
                ".KWMMKKMMKKMMWK.",
                "..KMMMMMMMMMMK..",
                "...KMMMMMMMMK...",
                "....KKMMMMKK....",
                "......KMMK......",
                ".......KK.......",
                "................",
                "................"
        };
        writeAnimatedItem("void_anchor_charm", new String[][]{anchor0, anchor1}, 5);
    }
    private static void writeItemPng(String name, String[] rows) throws Exception {
        File file = TEX_ITEM_DIR.resolve(name + ".png").toFile();
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++) {
            String row = rows[y];
            for (int x = 0; x < 16; x++) {
                char ch = x < row.length() ? row.charAt(x) : '.';
                img.setRGB(x, y, PALETTE.getOrDefault(ch, 0xFFFF00FF));
            }
        }
        ImageIO.write(img, "PNG", file);
    }
    private static void writeAnimatedItem(String name, String[][] frames, int frametime) throws Exception {
        BufferedImage img = new BufferedImage(16, 16 * frames.length, BufferedImage.TYPE_INT_ARGB);
        for (int f = 0; f < frames.length; f++) {
            for (int y = 0; y < 16; y++) {
                String row = frames[f][y];
                for (int x = 0; x < 16; x++) {
                    char ch = x < row.length() ? row.charAt(x) : '.';
                    img.setRGB(x, f * 16 + y, PALETTE.getOrDefault(ch, 0xFFFF00FF));
                }
            }
        }
        ImageIO.write(img, "PNG", TEX_ITEM_DIR.resolve(name + ".png").toFile());
        String mcmeta = """
{
"animation": {
"frametime": %d,
"interpolate": false
}
}
""".formatted(frametime);
        Files.writeString(TEX_ITEM_DIR.resolve(name + ".png.mcmeta"), mcmeta);
    }
}