package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class RedstoneTextureGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");

    // 3x5 pixel font bitmaps for digits 0..9
    private static final String[][] DIGITS = {
            {"111", "101", "101", "101", "111"}, // 0
            {"010", "110", "010", "010", "111"}, // 1
            {"111", "001", "111", "100", "111"}, // 2
            {"111", "001", "111", "001", "111"}, // 3
            {"101", "101", "111", "001", "001"}, // 4
            {"111", "100", "111", "001", "111"}, // 5
            {"111", "100", "111", "101", "111"}, // 6
            {"111", "001", "001", "010", "010"}, // 7
            {"111", "101", "111", "101", "111"}, // 8
            {"111", "101", "111", "001", "111"}  // 9
    };

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);

        generateSignalDial();
        generateSilentLatch();
        generatePulseClock();
        generateWirelessTransceiver("wireless_redstone_transceiver", 0xFFEF4444, 0xFF991B1B);
        generateWirelessTransceiver("dimensional_redstone_transceiver", 0xFFA855F7, 0xFF6B21A8);

        System.out.println("Generated all Redstone Utility textures, blockstates, and models!");
    }

    private static void generateSignalDial() throws Exception {
        StringBuilder variants = new StringBuilder();
        for (int p = 0; p <= 15; p++) {
            BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {
                    boolean border = (x == 0 || x == 15 || y == 0 || y == 15);
                    img.setRGB(x, y, border ? 0xFF475569 : 0xFF1E293B);
                }
            }
            int glow = (p == 0) ? 0xFF64748B : 0xFFEF4444;
            if (p < 10) {
                drawDigit(img, p, 6, 5, glow);
            } else {
                drawDigit(img, 1, 4, 5, glow);
                drawDigit(img, p - 10, 9, 5, glow);
            }
            ImageIO.write(img, "PNG", TEX_BLOCK_DIR.resolve("redstone_signal_dial_" + p + ".png").toFile());

            String modelJson = """
                    {
                      "parent": "minecraft:block/block",
                      "textures": {
                        "top": "mystictools:block/redstone_signal_dial_%d",
                        "particle": "mystictools:block/redstone_signal_dial_%d"
                      },
                      "elements": [
                        {
                          "from": %s,
                          "to": %s,
                          "faces": {
                            "north": { "uv": %s, "texture": "#top" },
                            "south": { "uv": %s, "texture": "#top" },
                            "east":  { "uv": %s, "texture": "#top" },
                            "west":  { "uv": %s, "texture": "#top" },
                            "up":    { "uv": %s, "texture": "#top" },
                            "down":  { "uv": %s, "texture": "#top" }
                          }
                        }
                      ]
                    }
                    """.formatted(p, p,
                    List.of(0, 0, 0), List.of(16, 1, 16),
                    List.of(0, 15, 16, 16), List.of(0, 15, 16, 16),
                    List.of(0, 15, 16, 16), List.of(0, 15, 16, 16),
                    List.of(0, 0, 16, 16), List.of(0, 0, 16, 16));
            Files.writeString(MODEL_BLOCK_DIR.resolve("redstone_signal_dial_" + p + ".json"), modelJson);

            variants.append("    \"power=").append(p).append("\": { \"model\": \"mystictools:block/redstone_signal_dial_").append(p).append("\" }");
            if (p < 15) variants.append(",\n");
        }

        Files.writeString(BLOCKSTATE_DIR.resolve("redstone_signal_dial.json"), "{\n  \"variants\": {\n" + variants + "\n  }\n}\n");
        Files.writeString(MODEL_ITEM_DIR.resolve("redstone_signal_dial.json"), """
                {
                  "parent": "mystictools:block/redstone_signal_dial_15"
                }
                """);
    }


    private static void drawDigit(BufferedImage img, int digit, int startX, int startY, int color) {
        String[] rows = DIGITS[digit];
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 3; c++) {
                if (rows[r].charAt(c) == '1') {
                    img.setRGB(startX + c, startY + r, color);
                }
            }
        }
    }

    private static void generateSilentLatch() throws Exception {
        writeSolidFramed("silent_redstone_latch_off.png", 0xFF7C2D12, 0xFF27272A);
        writeSolidFramed("silent_redstone_latch_on.png", 0xFFB45309, 0xFFEF4444);

        Files.writeString(MODEL_BLOCK_DIR.resolve("silent_redstone_latch_off.json"),
                "{\"parent\": \"minecraft:block/cube_all\", \"textures\": {\"all\": \"mystictools:block/silent_redstone_latch_off\"}}");
        Files.writeString(MODEL_BLOCK_DIR.resolve("silent_redstone_latch_on.json"),
                "{\"parent\": \"minecraft:block/cube_all\", \"textures\": {\"all\": \"mystictools:block/silent_redstone_latch_on\"}}");

        Files.writeString(BLOCKSTATE_DIR.resolve("silent_redstone_latch.json"), """
                {
                  "variants": {
                    "lit=false": { "model": "mystictools:block/silent_redstone_latch_off" },
                    "lit=true":  { "model": "mystictools:block/silent_redstone_latch_on" }
                  }
                }
                """);
        Files.writeString(MODEL_ITEM_DIR.resolve("silent_redstone_latch.json"), "{\"parent\": \"mystictools:block/silent_redstone_latch_off\"}");
    }

    private static void generatePulseClock() throws Exception {
        writeSolidFramed("redstone_pulse_clock_off.png", 0xFF475569, 0xFF0F172A);
        writeSolidFramed("redstone_pulse_clock_on.png", 0xFF38BDF8, 0xFFEF4444);

        String plateModel = """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "top": "mystictools:block/%s",
                    "particle": "mystictools:block/%s"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#top" },
                        "south": { "uv": %s, "texture": "#top" },
                        "east":  { "uv": %s, "texture": "#top" },
                        "west":  { "uv": %s, "texture": "#top" },
                        "up":    { "uv": %s, "texture": "#top" },
                        "down":  { "uv": %s, "texture": "#top" }
                      }
                    }
                  ]
                }
                """;
        Files.writeString(MODEL_BLOCK_DIR.resolve("redstone_pulse_clock_off.json"), plateModel.formatted(
                "redstone_pulse_clock_off", "redstone_pulse_clock_off",
                List.of(0, 0, 0), List.of(16, 2, 16),
                List.of(0, 14, 16, 16), List.of(0, 14, 16, 16),
                List.of(0, 14, 16, 16), List.of(0, 14, 16, 16),
                List.of(0, 0, 16, 16), List.of(0, 0, 16, 16)));
        Files.writeString(MODEL_BLOCK_DIR.resolve("redstone_pulse_clock_on.json"), plateModel.formatted(
                "redstone_pulse_clock_on", "redstone_pulse_clock_on",
                List.of(0, 0, 0), List.of(16, 2, 16),
                List.of(0, 14, 16, 16), List.of(0, 14, 16, 16),
                List.of(0, 14, 16, 16), List.of(0, 14, 16, 16),
                List.of(0, 0, 16, 16), List.of(0, 0, 16, 16)));

        Files.writeString(BLOCKSTATE_DIR.resolve("redstone_pulse_clock.json"), """
                {
                  "variants": {
                    "powered=false": { "model": "mystictools:block/redstone_pulse_clock_off" },
                    "powered=true":  { "model": "mystictools:block/redstone_pulse_clock_on" }
                  }
                }
                """);
        Files.writeString(MODEL_ITEM_DIR.resolve("redstone_pulse_clock.json"), """
                {
                  "parent": "mystictools:block/redstone_pulse_clock_off"
                }
                """);
    }

    private static void generateWirelessTransceiver(String id, int lightCore, int darkCore) throws Exception {
        writeSolidFramed(id + "_tx.png", 0xFF475569, lightCore);
        writeSolidFramed(id + "_rx.png", 0xFF38BDF8, darkCore);

        String antennaModel = """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "tex": "mystictools:block/%s",
                    "particle": "mystictools:block/%s"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#tex" },
                        "south": { "uv": %s, "texture": "#tex" },
                        "east":  { "uv": %s, "texture": "#tex" },
                        "west":  { "uv": %s, "texture": "#tex" },
                        "up":    { "uv": %s, "texture": "#tex" },
                        "down":  { "uv": %s, "texture": "#tex" }
                      }
                    },
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#tex" },
                        "south": { "uv": %s, "texture": "#tex" },
                        "east":  { "uv": %s, "texture": "#tex" },
                        "west":  { "uv": %s, "texture": "#tex" },
                        "up":    { "uv": %s, "texture": "#tex" },
                        "down":  { "uv": %s, "texture": "#tex" }
                      }
                    }
                  ]
                }
                """;
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + "_tx.json"), antennaModel.formatted(
                id + "_tx", id + "_tx",
                List.of(3, 0, 3), List.of(13, 3, 13),
                List.of(3, 13, 13, 16), List.of(3, 13, 13, 16),
                List.of(3, 13, 13, 16), List.of(3, 13, 13, 16),
                List.of(3, 3, 13, 13), List.of(3, 3, 13, 13),
                List.of(6, 3, 6), List.of(10, 10, 10),
                List.of(6, 6, 10, 13), List.of(6, 6, 10, 13),
                List.of(6, 6, 10, 13), List.of(6, 6, 10, 13),
                List.of(6, 6, 10, 10), List.of(6, 6, 10, 10)));
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + "_rx.json"), antennaModel.formatted(
                id + "_rx", id + "_rx",
                List.of(3, 0, 3), List.of(13, 3, 13),
                List.of(3, 13, 13, 16), List.of(3, 13, 13, 16),
                List.of(3, 13, 13, 16), List.of(3, 13, 13, 16),
                List.of(3, 3, 13, 13), List.of(3, 3, 13, 13),
                List.of(6, 3, 6), List.of(10, 10, 10),
                List.of(6, 6, 10, 13), List.of(6, 6, 10, 13),
                List.of(6, 6, 10, 13), List.of(6, 6, 10, 13),
                List.of(6, 6, 10, 10), List.of(6, 6, 10, 10)));

        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), """
                {
                  "variants": {
                    "receiver=false": { "model": "mystictools:block/%s_tx" },
                    "receiver=true":  { "model": "mystictools:block/%s_rx" }
                  }
                }
                """.formatted(id, id));
        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), """
                {
                  "parent": "mystictools:block/%s_tx"
                }
                """.formatted(id));
    }

    private static void writeSolidFramed(String fileName, int frameColor, int coreColor) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 16; x++) {
                boolean border = (x < 2 || x > 13 || y < 2 || y > 13);
                img.setRGB(x, y, border ? frameColor : coreColor);
            }
        }
        ImageIO.write(img, "PNG", TEX_BLOCK_DIR.resolve(fileName).toFile());
    }
}