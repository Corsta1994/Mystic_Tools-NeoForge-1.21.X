package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class FluidTextureAndRecipeGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path TEX_ITEM_DIR = ASSETS_DIR.resolve("textures/item");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");
    private static final Path RECIPE_DIR = Path.of("src/main/resources/data/mystictools/recipe/fluid_melting");
    private static final Path COMMON_TAG_DIR = Path.of("src/main/resources/data/c/tags/fluid");
    private static final Path FORGE_TAG_DIR = Path.of("src/main/resources/data/forge/tags/fluid");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(TEX_ITEM_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);
        Files.createDirectories(RECIPE_DIR);
        Files.createDirectories(COMMON_TAG_DIR);
        Files.createDirectories(FORGE_TAG_DIR);

        generateAnimatedFluidSheets();
        generateAllBuckets();
        generateMachineAssets();
        generateFluidTags();
        generateMeltingRecipes();

        System.out.println("Generated all 6 Fluid textures, Buckets, Machine models, #c:experience tags, and Melting recipes!");
    }

    private static void generateAnimatedFluidSheets() throws Exception {
        int frames = 16;
        BufferedImage still = new BufferedImage(16, 16 * frames, BufferedImage.TYPE_INT_ARGB);
        BufferedImage flow = new BufferedImage(32, 32 * frames, BufferedImage.TYPE_INT_ARGB);

        for (int f = 0; f != frames; f++) {
            double phase = (2.0 * Math.PI * f) / frames;
            for (int y = 0; y != 16; y++) {
                for (int x = 0; x != 16; x++) {
                    double wave = 0.5 + 0.5 * Math.sin(phase + x * 0.45 + y * 0.35);
                    int v = (int) Math.round(185 + wave * 65);
                    still.setRGB(x, f * 16 + y, (0xFF << 24) | (v << 16) | (v << 8) | v);
                }
            }
            for (int y = 0; y != 32; y++) {
                for (int x = 0; x != 32; x++) {
                    double wave = 0.5 + 0.5 * Math.sin(phase - y * 0.4 + Math.sin(x * 0.5));
                    int v = (int) Math.round(180 + wave * 70);
                    flow.setRGB(x, f * 32 + y, (0xFF << 24) | (v << 16) | (v << 8) | v);
                }
            }
        }
        ImageIO.write(still, "PNG", TEX_BLOCK_DIR.resolve("fluid_still.png").toFile());
        ImageIO.write(flow, "PNG", TEX_BLOCK_DIR.resolve("fluid_flow.png").toFile());

        String mcmeta = """
                {
                  "animation": {
                    "frametime": 2,
                    "interpolate": true
                  }
                }
                """;
        Files.writeString(TEX_BLOCK_DIR.resolve("fluid_still.png.mcmeta"), mcmeta);
        Files.writeString(TEX_BLOCK_DIR.resolve("fluid_flow.png.mcmeta"), mcmeta);
    }

    private static void generateAllBuckets() throws Exception {
        Map<String, Integer> buckets = Map.of(
                "liquid_redstone_bucket", 0xFFDC2626,
                "liquid_glowstone_bucket", 0xFFFACC15,
                "liquid_ender_bucket", 0xFF0D9488,
                "liquid_mystic_bucket", 0xFFD946EF,
                "liquid_experience_bucket", 0xFF84CC16,
                "dragons_blood_bucket", 0xFF7E22CE
        );

        String[] shape = {
                "................",
                "................",
                "....KKKKKKKK....",
                "...KSSSSSSSSK...",
                "..KSFFFFFFFFSK..",
                "..KSFFFFFFFFSK..",
                "..KSSFFFFFFSSK..",
                "..KSSSSSSSSSSK..",
                "...KSSSSSSSSK...",
                "...KSSSSSSSSK...",
                "....KSSSSSSK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................"
        };

        for (var entry : buckets.entrySet()) {
            BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y != 16; y++) {
                for (int x = 0; x != 16; x++) {
                    char ch = shape[y].charAt(x);
                    int col = switch (ch) {
                        case 'K' -> 0xFF1E293B;
                        case 'S' -> 0xFF94A3B8;
                        case 'F' -> entry.getValue();
                        default -> 0x00000000;
                    };
                    img.setRGB(x, y, col);
                }
            }
            ImageIO.write(img, "PNG", TEX_ITEM_DIR.resolve(entry.getKey() + ".png").toFile());
            Files.writeString(MODEL_ITEM_DIR.resolve(entry.getKey() + ".json"), """
                    {
                      "parent": "minecraft:item/generated",
                      "textures": {
                        "layer0": "mystictools:item/%s"
                      }
                    }
                    """.formatted(entry.getKey()));
        }
    }

    private static void generateMachineAssets() throws Exception {
        writeSimpleMachine("fluid_melter", 0xFFF97316);
        writeSimpleMachine("fluid_bottler", 0xFF38BDF8);
    }

    private static void writeSimpleMachine(String id, int accent) throws Exception {
        BufferedImage front = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        BufferedImage side = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y != 16; y++) {
            for (int x = 0; x != 16; x++) {
                boolean border = (x == 0 || x == 15 || y == 0 || y == 15);
                side.setRGB(x, y, border ? 0xFF475569 : 0xFF94A3B8);
                boolean core = (x >= 4 && x <= 11 && y >= 4 && y <= 11);
                front.setRGB(x, y, border ? 0xFF475569 : (core ? accent : 0xFF1E293B));
            }
        }
        ImageIO.write(front, "PNG", TEX_BLOCK_DIR.resolve(id + "_front.png").toFile());
        ImageIO.write(side, "PNG", TEX_BLOCK_DIR.resolve(id + "_side.png").toFile());

        Files.writeString(MODEL_BLOCK_DIR.resolve(id + ".json"), """
                {
                  "parent": "minecraft:block/orientable",
                  "textures": {
                    "top": "mystictools:block/%s_side",
                    "front": "mystictools:block/%s_front",
                    "side": "mystictools:block/%s_side"
                  }
                }
                """.formatted(id, id, id));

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

        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), """
                {
                  "parent": "mystictools:block/%s"
                }
                """.formatted(id));
    }

    private static void generateFluidTags() throws Exception {
        String tagJson = """
                {
                  "replace": false,
                  "values": [
                    "mystictools:liquid_experience",
                    "mystictools:liquid_experience_flowing"
                  ]
                }
                """;
        Files.writeString(COMMON_TAG_DIR.resolve("experience.json"), tagJson);
        Files.writeString(FORGE_TAG_DIR.resolve("experience.json"), tagJson);
    }

    private static void generateMeltingRecipes() throws Exception {
        writeMeltingRecipe("liquid_redstone", "minecraft:redstone", "mystictools:liquid_redstone", 100, 60, 2400);
        writeMeltingRecipe("liquid_glowstone_dust", "minecraft:glowstone_dust", "mystictools:liquid_glowstone", 250, 80, 3200);
        writeMeltingRecipe("liquid_glowstone_block", "minecraft:glowstone", "mystictools:liquid_glowstone", 1000, 240, 9600);
        writeMeltingRecipe("liquid_ender", "minecraft:ender_pearl", "mystictools:liquid_ender", 250, 100, 4000);
        writeMeltingRecipe("liquid_mystic", "mystictools:mystic_dust", "mystictools:liquid_mystic", 50, 60, 3000);
        writeMeltingRecipe("liquid_experience", "mystictools:experience_item", "mystictools:liquid_experience", 250, 60, 2400);
        writeMeltingRecipe("dragons_blood", "mystictools:dragon_heart", "mystictools:dragons_blood", 1000, 300, 24000);
    }

    private static void writeMeltingRecipe(String fileName, String itemId, String fluidId, int amount, int time, long energy) throws Exception {
        Files.writeString(RECIPE_DIR.resolve(fileName + ".json"), """
                {
                  "type": "mystictools:fluid_melting",
                  "ingredient": {
                    "item": "%s"
                  },
                  "result": {
                    "id": "%s",
                    "amount": %d
                  },
                  "melt_time": %d,
                  "energy_cost": %d
                }
                """.formatted(itemId, fluidId, amount, time, energy));
    }
}
