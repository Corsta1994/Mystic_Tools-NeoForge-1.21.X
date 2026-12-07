package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class AudioAssetGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);

        generateMusicSynthesizer();
        generateAutoJukebox();
        generateWirelessSpeaker();
        generateDiscRack();

        System.out.println("Generated all Music Synthesizer, Auto Jukebox, Wireless Speaker, and Disc Rack assets!");
    }

    private static void generateMusicSynthesizer() throws Exception {
        writeFramedTex("music_synthesizer_top.png", 0xFF6B21A8, 0xFFE879F9);
        writeFramedTex("music_synthesizer_side.png", 0xFF334155, 0xFF6B21A8);

        Files.writeString(MODEL_BLOCK_DIR.resolve("music_synthesizer.json"), """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "top": "mystictools:block/music_synthesizer_top",
                    "side": "mystictools:block/music_synthesizer_side",
                    "particle": "mystictools:block/music_synthesizer_side"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#side" },
                        "south": { "uv": %s, "texture": "#side" },
                        "east":  { "uv": %s, "texture": "#side" },
                        "west":  { "uv": %s, "texture": "#side" },
                        "up":    { "uv": %s, "texture": "#top" },
                        "down":  { "uv": %s, "texture": "#side" }
                      }
                    }
                  ]
                }
                """.formatted(
                List.of(0, 0, 0), List.of(16, 12, 16),
                List.of(0, 4, 16, 16), List.of(0, 4, 16, 16),
                List.of(0, 4, 16, 16), List.of(0, 4, 16, 16),
                List.of(0, 0, 16, 16), List.of(0, 0, 16, 16)));

        Files.writeString(BLOCKSTATE_DIR.resolve("music_synthesizer.json"), """
                {
                  "variants": {
                    "": { "model": "mystictools:block/music_synthesizer" }
                  }
                }
                """);
        Files.writeString(MODEL_ITEM_DIR.resolve("music_synthesizer.json"), "{\"parent\": \"mystictools:block/music_synthesizer\"}");
    }

    private static void generateAutoJukebox() throws Exception {
        writeFramedTex("auto_jukebox_front.png", 0xFF475569, 0xFFA855F7);
        writeFramedTex("auto_jukebox_side.png", 0xFF334155, 0xFF78350F);

        Files.writeString(MODEL_BLOCK_DIR.resolve("auto_jukebox.json"), """
                {
                  "parent": "minecraft:block/orientable",
                  "textures": {
                    "top": "mystictools:block/auto_jukebox_side",
                    "front": "mystictools:block/auto_jukebox_front",
                    "side": "mystictools:block/auto_jukebox_side"
                  }
                }
                """);
        writeHorizontalBlockstate("auto_jukebox");
        Files.writeString(MODEL_ITEM_DIR.resolve("auto_jukebox.json"), "{\"parent\": \"mystictools:block/auto_jukebox\"}");
    }

    private static void generateWirelessSpeaker() throws Exception {
        writeFramedTex("wireless_speaker_front.png", 0xFF1E293B, 0xFF38BDF8);
        writeFramedTex("wireless_speaker_side.png", 0xFF1E293B, 0xFF334155);

        Files.writeString(MODEL_BLOCK_DIR.resolve("wireless_speaker.json"), """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "front": "mystictools:block/wireless_speaker_front",
                    "side": "mystictools:block/wireless_speaker_side",
                    "particle": "mystictools:block/wireless_speaker_side"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#front" },
                        "south": { "uv": %s, "texture": "#side" },
                        "east":  { "uv": %s, "texture": "#side" },
                        "west":  { "uv": %s, "texture": "#side" },
                        "up":    { "uv": %s, "texture": "#side" },
                        "down":  { "uv": %s, "texture": "#side" }
                      }
                    }
                  ]
                }
                """.formatted(
                List.of(3, 0, 3), List.of(13, 13, 13),
                List.of(3, 3, 13, 16), List.of(3, 3, 13, 16),
                List.of(3, 3, 13, 16), List.of(3, 3, 13, 16),
                List.of(3, 3, 13, 13), List.of(3, 3, 13, 13)));
        writeHorizontalBlockstate("wireless_speaker");
        Files.writeString(MODEL_ITEM_DIR.resolve("wireless_speaker.json"), "{\"parent\": \"mystictools:block/wireless_speaker\"}");
    }

    private static void generateDiscRack() throws Exception {
        writeFramedTex("disc_rack.png", 0xFF451A03, 0xFF78350F);

        Files.writeString(MODEL_BLOCK_DIR.resolve("disc_rack.json"), """
                {
                  "parent": "minecraft:block/block",
                  "textures": {
                    "wood": "mystictools:block/disc_rack",
                    "particle": "mystictools:block/disc_rack"
                  },
                  "elements": [
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#wood" },
                        "south": { "uv": %s, "texture": "#wood" },
                        "east":  { "uv": %s, "texture": "#wood" },
                        "west":  { "uv": %s, "texture": "#wood" },
                        "up":    { "uv": %s, "texture": "#wood" },
                        "down":  { "uv": %s, "texture": "#wood" }
                      }
                    },
                    {
                      "from": %s,
                      "to": %s,
                      "faces": {
                        "north": { "uv": %s, "texture": "#wood" },
                        "south": { "uv": %s, "texture": "#wood" },
                        "east":  { "uv": %s, "texture": "#wood" },
                        "west":  { "uv": %s, "texture": "#wood" },
                        "up":    { "uv": %s, "texture": "#wood" },
                        "down":  { "uv": %s, "texture": "#wood" }
                      }
                    }
                  ]
                }
                """.formatted(
                List.of(0, 0, 2), List.of(16, 2, 14),
                List.of(0, 14, 16, 16), List.of(0, 14, 16, 16),
                List.of(2, 14, 14, 16), List.of(2, 14, 14, 16),
                List.of(0, 2, 16, 14), List.of(0, 2, 16, 14),
                List.of(0, 6, 2), List.of(16, 7, 14),
                List.of(0, 9, 16, 10), List.of(0, 9, 16, 10),
                List.of(2, 9, 14, 10), List.of(2, 9, 14, 10),
                List.of(0, 2, 16, 14), List.of(0, 2, 16, 14)));
        writeHorizontalBlockstate("disc_rack");
        Files.writeString(MODEL_ITEM_DIR.resolve("disc_rack.json"), "{\"parent\": \"mystictools:block/disc_rack\"}");
    }

    private static void writeHorizontalBlockstate(String id) throws Exception {
        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), """
                {
                  "variants": {
                    "facing=north": { "model": "mystictools:block/%s" },
                    "facing=east":  { "model": "mystictools:block/%s", "y": 90 },
                    "facing=south": { "model": "mystictools:block/%s", "y": 180 },
                    "facing=west":  { "model": "mystictools:block/%s", "y": 270 }
                  }
                }
                """.formatted(id, id, id, id));
    }

    private static void writeFramedTex(String name, int frame, int core) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                boolean border = (x < 2 || x > 13 || y < 2 || y > 13);
                img.setRGB(x, y, border ? frame : core);
            }
        }
        ImageIO.write(img, "PNG", TEX_BLOCK_DIR.resolve(name).toFile());
    }
}
