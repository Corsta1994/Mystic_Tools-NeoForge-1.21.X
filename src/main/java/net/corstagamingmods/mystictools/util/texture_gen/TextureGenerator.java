package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class TextureGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static void generateSingleFluidTank(String id, char brightCol, char dimCol, boolean magicAccents) throws Exception {
        String b8 = String.valueOf(brightCol).repeat(8);
        String d6 = String.valueOf(dimCol).repeat(6);

        var sideRows = new java.util.ArrayList<String>();
        sideRows.add("..LLLLLLLLLLLS..");
        sideRows.add("..LD" + b8 + "DS..");
        sideRows.add(magicAccents ? "..LWC" + d6 + "CWS.." : "..LWD" + d6 + "DWS..");

        for (int y = 3; y <= 12; y++) {
            if (magicAccents && (y == 5 || y == 10)) {
                sideRows.add("..LWC........CWS..");
            } else if (y == 5 || y == 8 || y == 11) {
                sideRows.add("..LWD" + brightCol + "......" + brightCol + "DWS..");
            } else {
                sideRows.add("..LWD........DWS..");
            }
        }

        sideRows.add(magicAccents ? "..LWC" + d6 + "CWS.." : "..LWD" + d6 + "DWS..");
        sideRows.add("..LD" + b8 + "DS..");
        sideRows.add("..LSSSSSSSSSSS..");

        String[] cap = {
                "................",
                "................",
                "..LLLLLLLLLLLS..",
                "..LD" + b8 + "DS..",
                "..L" + brightCol + "DDDDDDDD" + brightCol + "S..",
                "..L" + brightCol + "DGGGGGGD" + brightCol + "S..",
                "..L" + brightCol + "DG" + (magicAccents ? "CCCC" : String.valueOf(dimCol).repeat(4)) + "GD" + brightCol + "S..",
                "..L" + brightCol + "DG" + (magicAccents ? "C" + brightCol + brightCol + "C" : dimCol + "" + brightCol + "" + brightCol + "" + dimCol) + "GD" + brightCol + "S..",
                "..L" + brightCol + "DG" + (magicAccents ? "C" + brightCol + brightCol + "C" : dimCol + "" + brightCol + "" + brightCol + "" + dimCol) + "GD" + brightCol + "S..",
                "..L" + brightCol + "DG" + (magicAccents ? "CCCC" : String.valueOf(dimCol).repeat(4)) + "GD" + brightCol + "S..",
                "..L" + brightCol + "DGGGGGGD" + brightCol + "S..",
                "..L" + brightCol + "DDDDDDDD" + brightCol + "S..",
                "..LD" + b8 + "DS..",
                "..LSSSSSSSSSSS..",
                "................",
                "................"
        };

        writePng(TEX_BLOCK_DIR.resolve(id + "_side.png").toFile(), sideRows.toArray(String[]::new));
        writePng(TEX_BLOCK_DIR.resolve(id + "_cap.png").toFile(), cap);

        String fromArr = java.util.List.of(2, 0, 2).toString();
        String toArr = java.util.List.of(14, 16, 14).toString();
        String sideUv = java.util.List.of(2, 0, 14, 16).toString();
        String capUv = java.util.List.of(2, 2, 14, 14).toString();

        String modelJson = """
                {
                  "parent": "minecraft:block/block",
                  "render_type": "minecraft:cutout",
                  "textures": {
                    "side": "mystictools:block/%s_side",
                    "cap": "mystictools:block/%s_cap",
                    "particle": "mystictools:block/%s_side"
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
                        "up":    { "uv": %s, "texture": "#cap" },
                        "down":  { "uv": %s, "texture": "#cap" }
                      }
                    }
                  ]
                }
                """.formatted(id, id, id, fromArr, toArr, sideUv, sideUv, sideUv, sideUv, capUv, capUv);
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + ".json"), modelJson);

        String blockstateJson = """
                {
                  "variants": {
                    "": { "model": "mystictools:block/%s" }
                  }
                }
                """.formatted(id);
        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), blockstateJson);

        String itemModelJson = """
                {
                  "parent": "mystictools:block/%s"
                }
                """.formatted(id);
        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), itemModelJson);
    }


    private static final Map<Character, Integer> PALETTE = Map.ofEntries(
            Map.entry('.', 0x00000000), // Transparent
            // Off-White Laboratory Casing
            Map.entry('W', 0xFFEAE7DF), // Off-white main casing
            Map.entry('L', 0xFFF7F5F0), // Top/left highlight bevel
            Map.entry('S', 0xFFC8C4BA), // Bottom/right shadow bevel
            Map.entry('D', 0xFF3A3F47), // Dark slate frame/rivets
            Map.entry('G', 0xFF1A222D), // Dark glass/interior background
            Map.entry('I', 0xFF7B8494), // Steel piston/fan blades
            Map.entry('i', 0xFF535A66), // Shaded steel
            // Cyan / Magic Accents
            Map.entry('C', 0xFF00E5FF), // Bright cyan
            Map.entry('c', 0xFF0088AA), // Dim cyan
            Map.entry('B', 0xFF7AF8FF), // Light cyan (Mythic anvil bottom)
            Map.entry('b', 0xFF3EC6D8), // Shaded light cyan
            // Red Steel Palette
            Map.entry('R', 0xFFD92638), // Red steel main
            Map.entry('r', 0xFF8C1420), // Deeper red steel
            Map.entry('H', 0xFFFF5964), // Red steel highlight
            // Fire / Ember Palette
            Map.entry('O', 0xFFFF9E00), // Bright orange flame
            Map.entry('o', 0xFFC85200), // Dim ember orange
            Map.entry('Y', 0xFFFFE66D), // Yellow flame core
            // Energy Cell Tier Palettes
            Map.entry('E', 0xFF1E8E3E), // Deep green (Basic Cell)
            Map.entry('e', 0xFF115224), // Dim green
            Map.entry('V', 0xFFFF2A3C), // Vibrant red (Red Steel Cell)
            Map.entry('v', 0xFF99111E), // Dim vibrant red
            Map.entry('M', 0xFFE03FD8), // Magenta (Mystic Cell)
            Map.entry('m', 0xFF871B82), // Dim magenta
            Map.entry('P', 0xFF8A2BE2), // Vibrant purple (Mythic Cell & Anvil)
            Map.entry('p', 0xFF4F138A), // Deep magic purple
            Map.entry('K', 0xFF8B0018), // Dark red (Creative Cell)
            Map.entry('k', 0xFF4A000C),  // Deep dark red
            // Pipe Core & Tier Accent Colors
            Map.entry('U', 0xFF1565C0), // Deep blue (Fluid pipe core)
            Map.entry('u', 0xFF0D3B75), // Shaded deep blue
            Map.entry('A', 0xFF1E9E4A), // Green (Item pipe core)
            Map.entry('a', 0xFF136630), // Shaded green
            Map.entry('J', 0xFFA31621), // Deep red (Energy cable core)
            Map.entry('j', 0xFF660B12), // Shaded deep red
            Map.entry('T', 0xFF8C96A6), // Steel grey accent
            Map.entry('t', 0xFF5A6270), // Shaded steel grey
            Map.entry('Q', 0xFFB366FF), // Light purple (Mythic tier accent)
            Map.entry('q', 0xFF7B38CC), // Shaded light purple
            Map.entry('Z', 0xFF181820), // Void black (Creative tier accent)
            Map.entry('z', 0xFF2E2E3A), // Highlighted obsidian edge
            Map.entry('N', 0xFF1E88E5), // Insert collar blue
            Map.entry('F', 0xFFFF8F00)  // Extract collar orange

    );

    private static final String[] SHARED_OFF_WHITE_SIDE = {
            "LLLLLLLLLLLLLLLS",
            "LDWWWWWWWWWWWWDS",
            "LWWWWWWWWWWWWWWS",
            "LWWSSSSSSSSSSWWS",
            "LWWSWWWWWWWWLWWS",
            "LWWSWWWWWWWWLWWS",
            "LWWSWDDDDDDWLWWS",
            "LWWSWWWWWWWWLWWS",
            "LWWSWDDDDDDWLWWS",
            "LWWSWWWWWWWWLWWS",
            "LWWSWDDDDDDWLWWS",
            "LWWSWWWWWWWWLWWS",
            "LWWSLLLLLLLLLWWS",
            "LWWWWWWWWWWWWWWS",
            "LDWWWWWWWWWWWWDS",
            "LSSSSSSSSSSSSSSS"
    };

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);



        writePng(TEX_BLOCK_DIR.resolve("machine_casing_side.png").toFile(), SHARED_OFF_WHITE_SIDE);

        generateCatalystReplicator();
        generateRedSteelAnvil();
        generateMythicAnvil();
        generateRedSteelGenerator();
        generatePoweredMysticCrusher();
        generateAllEnergyCells();
        generateSingleFluidTank("mystic_fluid_tank", 'M', 'm', false);
        generateSingleFluidTank("creative_fluid_tank", 'K', 'k', false);

        System.out.println("Generated all textures, .mcmeta animations, blockstates, and models!");
    }

    // 1. Catalyst Replicator
    private static void generateCatalystReplicator() throws Exception {
        String id = "catalyst_replicator";
        String[] frontIdle = {
                "LLLLLLLLLLLLLLLS",
                "LDWWWWWWWWWWWWDS",
                "LWWDDDDDDDDDDWWS",
                "LWWDGGGGGGGGDWWS",
                "LWWDGcGGGGmGDWWS",
                "LWWDGGGGGGGGDWWS",
                "LWWDGGGGGGGGDWWS",
                "LWWDGGGGGGGGDWWS",
                "LWWDGmGGGGcGDWWS",
                "LWWDGGGGGGGGDWWS",
                "LWWDDDDDDDDDDWWS",
                "LWWWWWWWWWWWWWWS",
                "LWWDDDDWWccRRWWS",
                "LWWWWWWWWWWWWWWS",
                "LDWWWWWWWWWWWWDS",
                "LSSSSSSSSSSSSSSS"
        };

        String[][] frontOn = {
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWDGcCGGMmGDWWS", "LWWDGccGGGGGDWWS", "LWWDGGGGGGGGDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWDGGGGGGmmGDWWS", "LWWDGGGGGGGGDWWS", "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS",
                        "LWWDDDDWWCCEEWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                },
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWDGcCGGMmGDWWS", "LWWDGccMMmmGDWWS", "LWWDGGcCCcGGDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWDGmCGGMmGDWWS", "LWWDGGGGGGGGDWWS", "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS",
                        "LWWDDDDWWCCEEWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                },
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWDGcCGGMmGDWWS", "LWWDGccMMmmGDWWS", "LWWDGGmCCcGGDWWS", "LWWDGGcMMcGGDWWS",
                        "LWWDGmCGGMmGDWWS", "LWWDGGGGGGGGDWWS", "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS",
                        "LWWDDDDWWCCEEWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                }
        };

        String[] topIdle = {
                "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWWWDDDDDDWWWWS", "LWWWDDGGGGDDWWWS",
                "LWWDGGGGGGGGDWWS", "LWWDGGccccGGDWWS", "LWWDGcGGGGcGDWWS", "LWWDGcGGGGcGDWWS",
                "LWWDGcGGGGcGDWWS", "LWWDGcGGGGcGDWWS", "LWWDGGccccGGDWWS", "LWWDGGGGGGGGDWWS",
                "LWWWDDGGGGDDWWWS", "LWWWWDDDDDDWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
        };

        String[][] topOn = {
                topIdle,
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWWWDDDDDDWWWWS", "LWWWDDGGGGDDWWWS",
                        "LWWDGGGGGGGGDWWS", "LWWDGGCCCCGGDWWS", "LWWDGCGGGGCGDWWS", "LWWDGCGmmGCGDWWS",
                        "LWWDGCGmmGCGDWWS", "LWWDGCGGGGCGDWWS", "LWWDGGCCCCGGDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWWDDGGGGDDWWWS", "LWWWWDDDDDDWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                },
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWWWDDDDDDWWWWS", "LWWWDDGGGGDDWWWS",
                        "LWWDGGGGGGGGDWWS", "LWWDGGCCCCGGDWWS", "LWWDGCmmmmCGDWWS", "LWWDGCmMMmCGDWWS",
                        "LWWDGCmMMmCGDWWS", "LWWDGCmmmmCGDWWS", "LWWDGGCCCCGGDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWWDDGGGGDDWWWS", "LWWWWDDDDDDWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                }
        };

        writePng(TEX_BLOCK_DIR.resolve(id + "_front.png").toFile(), frontIdle);
        writeAnimatedWithMcmeta(id + "_front_on", frontOn, 3);
        writePng(TEX_BLOCK_DIR.resolve(id + "_top.png").toFile(), topIdle);
        writeAnimatedWithMcmeta(id + "_top_on", topOn, 3);
        writeOrientableMachineJsons(id, "mystictools:block/" + id + "_top", "mystictools:block/" + id + "_top_on",
                "mystictools:block/machine_casing_side", "mystictools:block/machine_casing_side");
    }

    // 2. Red Steel Anvil (Red top, deeper red bottom)
    private static void generateRedSteelAnvil() throws Exception {
        String[] top = {
                "HHHHHHHHHHHHHHHr",
                "HRRRRRRRRRRRRRRr",
                "HRHHHHHHHHHHHHrr",
                "HRHRRRRRRRRRRRrr",
                "HRHRRRRRRRRRRRrr",
                "HRHRRRHHHHHRRRrr",
                "HRHRRRHRRRrRRRrr",
                "HRHRRRHRRRrRRRrr",
                "HRHRRRHRRRrRRRrr",
                "HRHRRRHRRRrRRRrr",
                "HRHRRRrrrrrRRRrr",
                "HRHRRRRRRRRRRRrr",
                "HRHRRRRRRRRRRRrr",
                "HRrrrrrrrrrrrrrr",
                "HRRRRRRRRRRRRRRr",
                "Hrrrrrrrrrrrrrrr"
        };
        String[] bottom = {
                "RRRRRRRRRRRRRRrr",
                "Rrrrrrrrrrrrrrrr",
                "RrRRRRRRRRRRRRrr",
                "RrRrrrrrrrrrrrRr",
                "RrRrRRRRRRRRrRRr",
                "RrRrRrrrrrrrRRRr",
                "RrRrRrRRRRrRRRRr",
                "RrRrRrRRRRrRRRRr",
                "RrRrRrRRRRrRRRRr",
                "RrRrRrRRRRrRRRRr",
                "RrRrRrrrrrrrRRRr",
                "RrRrRRRRRRRRrRRr",
                "RrRrrrrrrrrrrrRr",
                "RrRRRRRRRRRRRRrr",
                "Rrrrrrrrrrrrrrrr",
                "rrrrrrrrrrrrrrrr"
        };
        writePng(TEX_BLOCK_DIR.resolve("red_steel_anvil_top.png").toFile(), top);
        writePng(TEX_BLOCK_DIR.resolve("red_steel_anvil_bottom.png").toFile(), bottom);
        writeAnvilJsons("red_steel_anvil", "mystictools:block/red_steel_anvil_top", "mystictools:block/red_steel_anvil_bottom");

    }

    // 3. Mythic Anvil (Animated magic purple top + light cyan bottom)
    private static void generateMythicAnvil() throws Exception {
        String[][] topFrames = {
                {
                        "PPPPPPPPPPPPPPpp", "PpPPPPPPPPPPPPpp", "PpPppppppppppPpp", "PpPpPPPPPPPPpPpp",
                        "PpPpPCCCCCCPpPpp", "PpPpPCpPPPPpCpPp", "PpPpPCPppppPCPpp", "PpPpPCPpPPpPCPpp",
                        "PpPpPCPpPPpPCPpp", "PpPpPCPppppPCPpp", "PpPpPCpPPPPpCpPp", "PpPpPCCCCCCPpPpp",
                        "PpPpPPPPPPPPpPpp", "PpPppppppppppPpp", "PpPPPPPPPPPPPPpp", "pppppppppppppppp"
                },
                {
                        "PPPPPPPPPPPPPPpp", "PpPPPPPPPPPPPPpp", "PpPppppppppppPpp", "PpPpPPPPPPPPpPpp",
                        "PpPpPcCCCCcPpPpp", "PpPpPcpMMMMpcPpp", "PpPpPcMppppMcPpp", "PpPpPcMpCCpMcPpp",
                        "PpPpPcMpCCpMcPpp", "PpPpPcMppppMcPpp", "PpPpPcpMMMMpcPpp", "PpPpPcCCCCcPpPpp",
                        "PpPpPPPPPPPPpPpp", "PpPppppppppppPpp", "PpPPPPPPPPPPPPpp", "pppppppppppppppp"
                },
                {
                        "PPPPPPPPPPPPPPpp", "PpPPPPPPPPPPPPpp", "PpPppppppppppPpp", "PpPpPPPPPPPPpPpp",
                        "PpPpPccccccPpPpp", "PpPpPcpPPPPpCpPp", "PpPpPcPppppPcPpp", "PpPpPcPpMMpPcPpp",
                        "PpPpPcPpMMpPcPpp", "PpPpPcPppppPcPpp", "PpPpPcpPPPPpCpPp", "PpPpPccccccPpPpp",
                        "PpPpPPPPPPPPpPpp", "PpPppppppppppPpp", "PpPPPPPPPPPPPPpp", "pppppppppppppppp"
                }
        };
        String[] bottom = {
                "BBBBBBBBBBBBBBbb", "BbBBBBBBBBBBBBbb", "BbBbbbbbbbbbbBbb", "BbBbBBBBBBBBbBbb",
                "BbBbBbbbbbbbBBBb", "BbBbBbBBBBbBBBBb", "BbBbBbBPPBbBBBBb", "BbBbBbBPPBbBBBBb",
                "BbBbBbBPPBbBBBBb", "BbBbBbBPPBbBBBBb", "BbBbBbBBBBbBBBBb", "BbBbBbbbbbbbBBBb",
                "BbBbBBBBBBBBbBbb", "BbBbbbbbbbbbbBbb", "BbBBBBBBBBBBBBbb", "bbbbbbbbbbbbbbbb"
        };
        writeAnimatedWithMcmeta("mythic_anvil_top", topFrames, 4);
        writePng(TEX_BLOCK_DIR.resolve("mythic_anvil_bottom.png").toFile(), bottom);
        writeAnvilJsons("mythic_anvil", "mystictools:block/mythic_anvil_top", "mystictools:block/mythic_anvil_bottom");

    }
    // 4. Red Steel Generator (Burning front + Animated spinning back fan when running)
    private static void generateRedSteelGenerator() throws Exception {
        String id = "red_steel_generator";
        String[] frontIdle = {
                "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                "LWWDGDDDDDDGDWWS", "LWWDGGGGGGGGDWWS", "LWWDGDDDDDDGDWWS", "LWWDGGGGGGGGDWWS",
                "LWWDGDDDDDDGDWWS", "LWWDGGoGGGGGDWWS", "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS",
                "LWWDDDDWWRRrrWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
        };
        String[][] frontOn = {
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWDGDDDDDDGDWWS", "LWWDGGoOOoGGDWWS", "LWWDGDDDDDDGDWWS", "LWWDGoOYYOoGDWWS",
                        "LWWDGDDDDDDGDWWS", "LWWDGOOYYOOGDWWS", "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS",
                        "LWWDDDDWWEEOOOWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                },
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWDGDDDDDDGDWWS", "LWWDGOOYYOOGDWWS", "LWWDGDDDDDDGDWWS", "LWWDGYYOOYYGDWWS",
                        "LWWDGDDDDDDGDWWS", "LWWDGoOYYOoGDWWS", "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS",
                        "LWWDDDDWWEEOOOWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                },
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                        "LWWDGDDDDDDGDWWS", "LWWDGoOYYOoGDWWS", "LWWDGDDDDDDGDWWS", "LWWDGOOYYOOGDWWS",
                        "LWWDGDDDDDDGDWWS", "LWWDGYYOOYYGDWWS", "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS",
                        "LWWDDDDWWEEOOOWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                }
        };
// Back Fan (Idle = + cross blades; Running = + -> X spinning blades!)
        String[] backIdle = {
                "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                "LWWDGGGIIIGGDWWS", "LWWDGGGIIIGGDWWS", "LWWDGIIIIIIIGDWS", "LWWDGIIIDIIIGDWS",
                "LWWDGIIIIIIIGDWS", "LWWDGGGIIIGGDWWS", "LWWDGGGIIIGGDWWS", "LWWDGGGGGGGGDWWS",
                "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
        };
        String[] backSpinDiag = {
                "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDGGGGGGGGDWWS",
                "LWWDGIIiiGIIiDWS", "LWWDGGIIiiIIGDWS", "LWWDGGGIIIIGGDWS", "LWWDGGGIDIGGGDWS",
                "LWWDGGGIIIIGGDWS", "LWWDGGIIiiIIGDWS", "LWWDGIIiiGIIiDWS", "LWWDGGGGGGGGDWWS",
                "LWWDDDDDDDDDDWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
        };
        writePng(TEX_BLOCK_DIR.resolve(id + "_front.png").toFile(), frontIdle);
        writeAnimatedWithMcmeta(id + "_front_on", frontOn, 2);
        writePng(TEX_BLOCK_DIR.resolve(id + "_back.png").toFile(), backIdle);
        writeAnimatedWithMcmeta(id + "_back_on", new String[][]{backIdle, backSpinDiag}, 2);
        writeOrientableMachineJsons(id, "mystictools:block/machine_casing_side", "mystictools:block/machine_casing_side",
                "mystictools:block/" + id + "_back", "mystictools:block/" + id + "_back_on");
    }
    // 5. Powered Mystic Crusher (Reciprocating piston jaws on front when running)
    private static void generatePoweredMysticCrusher() throws Exception {
        String id = "powered_mystic_crusher";
        String[] frontIdle = {
                "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDIIIIIIIIIDWS",
                "LWWDiiDDDDDiiDWS", "LWWDGGGGGGGGGDWS", "LWWDGGGGGGGGGDWS", "LWWDGGGGGGGGGDWS",
                "LWWDGGGGGGGGGDWS", "LWWDiiDDDDDiiDWS", "LWWDIIIIIIIIIDWS", "LWWDDDDDDDDDDWWS",
                "LWWDDDDWWccRRWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
        };
        String[][] frontOn = {
                frontIdle,
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDIIIIIIIIIDWS",
                        "LWWDIIIIIIIIIDWS", "LWWDiiDDDDDiiDWS", "LWWDGGGGGGGGGDWS", "LWWDGGGGGGGGGDWS",
                        "LWWDiiDDDDDiiDWS", "LWWDIIIIIIIIIDWS", "LWWDIIIIIIIIIDWS", "LWWDDDDDDDDDDWWS",
                        "LWWDDDDWWCCEEWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                },
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDIIIIIIIIIDWS",
                        "LWWDIIIIIIIIIDWS", "LWWDIIIIIIIIIDWS", "LWWDiiDDDDDiiDWS", "LWWDiiDDDDDiiDWS",
                        "LWWDIIIIIIIIIDWS", "LWWDIIIIIIIIIDWS", "LWWDIIIIIIIIIDWS", "LWWDDDDDDDDDDWWS",
                        "LWWDDDDWWCCEEWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                },
                {
                        "LLLLLLLLLLLLLLLS", "LDWWWWWWWWWWWWDS", "LWWDDDDDDDDDDWWS", "LWWDIIIIIIIIIDWS",
                        "LWWDIIIIIIIIIDWS", "LWWDiiDDDDDiiDWS", "LWWDGGGGGGGGGDWS", "LWWDGGGGGGGGGDWS",
                        "LWWDiiDDDDDiiDWS", "LWWDIIIIIIIIIDWS", "LWWDIIIIIIIIIDWS", "LWWDDDDDDDDDDWWS",
                        "LWWDDDDWWCCEEWWS", "LWWWWWWWWWWWWWWS", "LDWWWWWWWWWWWWDS", "LSSSSSSSSSSSSSSS"
                }
        };
        writePng(TEX_BLOCK_DIR.resolve(id + "_front.png").toFile(), frontIdle);
        writeAnimatedWithMcmeta(id + "_front_on", frontOn, 2);
        writeOrientableMachineJsons(id, "mystictools:block/machine_casing_side", "mystictools:block/machine_casing_side",
                "mystictools:block/machine_casing_side", "mystictools:block/machine_casing_side");
    }
    // 6. All 5 Energy Storage Cells (0..5 fill levels + tier colors & magic accents on Mythic)
    private static void generateAllEnergyCells() throws Exception {
        generateEnergyCellTier("energy_storage_cell", 'E', 'e', false);   // Deep green
        generateEnergyCellTier("red_steel_energy_cell", 'V', 'v', false); // Vibrant red
        generateEnergyCellTier("mystic_energy_cell", 'M', 'm', false);    // Magenta
        generateEnergyCellTier("mythic_energy_cell", 'P', 'p', true);     // Vibrant purple + cyan magic accents
        generateEnergyCellTier("creative_energy_cell", 'K', 'k', false);  // Dark red
    }
    private static void generateEnergyCellTier(String id, char brightCol, char dimCol, boolean magicAccents) throws Exception {
        for (int level = 0; level <= 5; level++) {
            var rows = new java.util.ArrayList<String>();
            rows.add("LLLLLLLLLLLLLLLS");
            rows.add("LDWWWWWWWWWWWWDS");
            rows.add(magicAccents ? "LWWcDDDDDDDDcWWS" : "LWWDDDDDDDDDDWWS");

            int litRows = level * 2;
            for (int r = 0; r < 10; r++) {
                int rowFromBottom = 9 - r;
                boolean filled = rowFromBottom < litRows;
                char core = filled ? brightCol : 'G';
                char edge = filled ? dimCol : 'G';

                if (magicAccents && (r == 2 || r == 7)) {
                    rows.add("LWWC" + edge + core + core + core + core + core + core + edge + "CWWS");
                } else {
                    rows.add("LWWD" + edge + core + core + core + core + core + core + edge + "DWWS");
                }
            }

            rows.add(magicAccents ? "LWWcDDDDDDDDcWWS" : "LWWDDDDDDDDDDWWS");
            rows.add("LDWWWWWWWWWWWWDS");
            rows.add("LSSSSSSSSSSSSSSS");

            writePng(TEX_BLOCK_DIR.resolve(id + "_" + level + ".png").toFile(), rows.toArray(String[]::new));

            String blockModel = """
                    {
                      "parent": "minecraft:block/cube_all",
                      "textures": {
                        "all": "mystictools:block/%s_%d"
                      }
                    }
                    """.formatted(id, level);
            Files.writeString(MODEL_BLOCK_DIR.resolve(id + "_" + level + ".json"), blockModel);
        }

        String blockstate = """
                {
                  "variants": {
                    "fill_level=0": { "model": "mystictools:block/%s_0" },
                    "fill_level=1": { "model": "mystictools:block/%s_1" },
                    "fill_level=2": { "model": "mystictools:block/%s_2" },
                    "fill_level=3": { "model": "mystictools:block/%s_3" },
                    "fill_level=4": { "model": "mystictools:block/%s_4" },
                    "fill_level=5": { "model": "mystictools:block/%s_5" }
                  }
                }
                """.formatted(id, id, id, id, id, id);
        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), blockstate);

        String itemModel = """
                {
                  "parent": "mystictools:block/%s_5"
                }
                """.formatted(id);
        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), itemModel);
    }

    private static void writeOrientableMachineJsons(String id, String topIdle, String topOn, String backIdle, String backOn) throws Exception {
        String blockstate = """
{
"variants": {
"facing=north,lit=false": { "model": "mystictools:block/%s" },
"facing=east,lit=false":  { "model": "mystictools:block/%s", "y": 90 },
"facing=south,lit=false": { "model": "mystictools:block/%s", "y": 180 },
"facing=west,lit=false":  { "model": "mystictools:block/%s", "y": 270 },
"facing=north,lit=true":  { "model": "mystictools:block/%s_on" },
"facing=east,lit=true":   { "model": "mystictools:block/%s_on", "y": 90 },
"facing=south,lit=true":  { "model": "mystictools:block/%s_on", "y": 180 },
"facing=west,lit=true":   { "model": "mystictools:block/%s_on", "y": 270 }
}
}
""".formatted(id, id, id, id, id, id, id, id);
        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), blockstate);
        String modelIdle = """
{
"parent": "minecraft:block/cube",
"textures": {
"particle": "mystictools:block/%s_front",
"north": "mystictools:block/%s_front",
"south": "%s",
"east": "mystictools:block/machine_casing_side",
"west": "mystictools:block/machine_casing_side",
"up": "%s",
"down": "mystictools:block/machine_casing_side"
}
}
""".formatted(id, id, backIdle, topIdle);
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + ".json"), modelIdle);
        String modelOn = """
{
"parent": "minecraft:block/cube",
"textures": {
"particle": "mystictools:block/%s_front_on",
"north": "mystictools:block/%s_front_on",
"south": "%s",
"east": "mystictools:block/machine_casing_side",
"west": "mystictools:block/machine_casing_side",
"up": "%s",
"down": "mystictools:block/machine_casing_side"
}
}
""".formatted(id, id, backOn, topOn);
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + "_on.json"), modelOn);
        String itemModel = """
{
"parent": "mystictools:block/%s"
}
""".formatted(id);
        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), itemModel);
    }
    private static void writeAnimatedWithMcmeta(String textureName, String[][] frames, int frametime) throws Exception {
        writeAnimatedPng(TEX_BLOCK_DIR.resolve(textureName + ".png").toFile(), frames);
        String mcmeta = """
{
"animation": {
"frametime": %d,
"interpolate": false
}
}
""".formatted(frametime);
        Files.writeString(TEX_BLOCK_DIR.resolve(textureName + ".png.mcmeta"), mcmeta);
    }
    private static void writePng(File file, String[] rows) throws Exception {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 16; x++) {
                img.setRGB(x, y, PALETTE.getOrDefault(rows[y].charAt(x), 0xFFFF00FF));
            }
        }
        ImageIO.write(img, "PNG", file);
    }
    private static void writeAnimatedPng(File file, String[][] frames) throws Exception {
        BufferedImage img = new BufferedImage(16, 16 * frames.length, BufferedImage.TYPE_INT_ARGB);
        for (int f = 0; f < frames.length; f++) {
            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {
                    img.setRGB(x, f * 16 + y, PALETTE.getOrDefault(frames[f][y].charAt(x), 0xFFFF00FF));
                }
            }
        }
        ImageIO.write(img, "PNG", file);
    }
    private static void writeAnvilJsons(String id, String topTex, String bodyTex) throws Exception {
        String blockstate = """
             {
               "variants": {
                 "facing=north": { "model": "mystictools:block/%s" },
                 "facing=east":  { "model": "mystictools:block/%s", "y": 90 },
                 "facing=south": { "model": "mystictools:block/%s", "y": 180 },
                 "facing=west":  { "model": "mystictools:block/%s", "y": 270 }
               }
             }
             """.formatted(id, id, id, id);
        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), blockstate);

        String blockModel = """
             {
               "parent": "minecraft:block/template_anvil",
               "textures": {
                 "particle": "%s",
                 "body": "%s",
                 "top": "%s"
               }
             }
             """.formatted(bodyTex, bodyTex, topTex);
        Files.writeString(MODEL_BLOCK_DIR.resolve(id + ".json"), blockModel);

        String itemModel = """
             {
               "parent": "mystictools:block/%s"
             }
             """.formatted(id);
        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), itemModel);
    }
}