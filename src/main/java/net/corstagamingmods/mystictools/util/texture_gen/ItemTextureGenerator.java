package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class ItemTextureGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_ITEM_DIR = ASSETS_DIR.resolve("textures/item");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");

    private static final Map<Character, Integer> PALETTE = Map.ofEntries(
            Map.entry('.', 0x00000000), // Transparent
            Map.entry('K', 0xFF181820), // Dark outline / obsidian black
            Map.entry('k', 0xFF2E2E3A), // Dark charcoal
            Map.entry('W', 0xFFF5F5F7), // Pure white / highlight
            Map.entry('S', 0xFFB0B8C4), // Silver / steel light
            Map.entry('s', 0xFF6B7280), // Shaded steel grey
            Map.entry('G', 0xFF3E444D), // Dark steel / weathered grey
            Map.entry('P', 0xFFB366FF), // Light arcane purple
            Map.entry('p', 0xFF7B38CC), // Deep purple
            Map.entry('D', 0xFF4A148C), // Very deep royal purple (Dragon Heart)
            Map.entry('M', 0xFFE03FD8), // Vibrant magenta
            Map.entry('m', 0xFF941B8E), // Deep magenta
            Map.entry('R', 0xFFE62E3D), // Bright red
            Map.entry('r', 0xFF8F111E), // Deep crimson red
            Map.entry('O', 0xFFFF8F00), // Orange (Capacity / Configure)
            Map.entry('o', 0xFFB85D00), // Deep orange
            Map.entry('C', 0xFF00E5FF), // Bright cyan
            Map.entry('c', 0xFF0088AA), // Deep cyan
            Map.entry('B', 0xFF3B82F6), // Light/medium blue (Speed / Belt / Wrench)
            Map.entry('b', 0xFF1D4ED8), // Deep blue
            Map.entry('E', 0xFF22C55E), // Green (Rotate / Seeds)
            Map.entry('e', 0xFF15803D), // Deep green
            Map.entry('Y', 0xFFFACC15), // Yellow (Corn / Pineapple)
            Map.entry('y', 0xFFCA8A04), // Golden ochre
            Map.entry('N', 0xFF9A6B43), // Warm wood / brown (Bowl / Coffee)
            Map.entry('n', 0xFF5C3A21), // Dark wood / roasted coffee bean
            Map.entry('T', 0xFFD9C3A3)  // Tan / rice grain
    );

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_ITEM_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);

        // 1. Dusts & Compounds (including Animated Mystic Dust & Animated Mythic Steel Compound)
        generateDusts();

        // 2. Dragon Heart & Unprocessed Mythic Diamond
        generateGemsAndHeart();

        // 3. Machine Expansion Cards & Pipe Memory Cards
        generateUpgrades();

        // 4. Mystic Wrench (4 Modes: Blue, Green, Orange, Red + item model overrides!)
        generateWrenchModes();

        // 5. Batteries (Red Steel, Mystic, Animated Mythic, Creative)
        generateBatteries();

        // 6. Curios Accessories, Cloak & Mixing Bowl
        generateEquipmentAndTools();

        // 7. All 8 Crop Seeds
        generateAllSeeds();
        generateEndgameCurios();

        System.out.println("All 33 item textures, .mcmeta animations, and mystic_wrench.json generated successfully!");
    }

    private static String[] makeDustShape(char light, char mid, char dark, char sparkle) {
        String l = String.valueOf(light);
        String m = String.valueOf(mid);
        String d = String.valueOf(dark);
        String sp = String.valueOf(sparkle);
        return new String[]{
                "................",
                "................",
                ".......KK.......",
                "......K" + sp + l + "K......",
                ".....K" + l + m + m + l + "K.....",
                "....K" + l + m + sp + m + m + d + "K....",
                "...K" + l + m + m + m + d + m + d + d + "K...",
                "..K" + l + m + sp + m + d + d + m + d + d + d + "K..",
                "..K" + m + m + m + d + d + d + d + sp + d + d + "K..",
                "...K" + m + d + d + d + d + d + d + d + d + "K...",
                "....KK" + d + d + d + d + d + d + "KK....",
                "......KKKKKKKK..",
                "................",
                "................",
                "................",
                "................"
        };
    }

    private static void generateDusts() throws Exception {
        // Steel Compound (dark dust)
        writePng(TEX_ITEM_DIR.resolve("steel_compound.png").toFile(), makeDustShape('S', 's', 'G', 'k'));

        // Red Steel Compound (deep red dust)
        writePng(TEX_ITEM_DIR.resolve("red_steel_compound.png").toFile(), makeDustShape('R', 'r', 'r', 'W'));

        // Mystic Dust (Animated light purple dust)
        writeAnimatedWithMcmeta("mystic_dust", new String[][]{
                makeDustShape('W', 'P', 'p', 'W'),
                makeDustShape('P', 'P', 'p', 'C'),
                makeDustShape('P', 'p', 'p', 'W')
        }, 4);

        // Mythic Steel Compound (Animated magenta dust)
        writeAnimatedWithMcmeta("mythic_steel_compound", new String[][]{
                makeDustShape('W', 'M', 'm', 'C'),
                makeDustShape('M', 'M', 'm', 'W'),
                makeDustShape('M', 'm', 'm', 'P')
        }, 4);
    }

    private static void generateGemsAndHeart() throws Exception {
        // Heart of the Ender Dragon (deep purple heart)
        String[] dragonHeart = {
                "................",
                "................",
                "...KKK....KKK...",
                "..KPPPK..KPPPK..",
                ".KPPWPPKKPPPPpK.",
                ".KPWPPPPPPPPppK.",
                ".KPPPPPPPPpDppK.",
                "..KPPPPppDDDppK.",
                "..KPPppDDDDDpK..",
                "...KpDDDDDDpK...",
                "....KDDDDDpK....",
                ".....KDDDpK.....",
                "......KDK.......",
                ".......K........",
                "................",
                "................"
        };
        writePng(TEX_ITEM_DIR.resolve("dragon_heart.png").toFile(), dragonHeart);

        // Mythic Diamond (rough, unprocessed crystalline purple gem)
        String[] mythicDiamond = {
                "................",
                ".......KK.......",
                "......KPpK......",
                "....KKPWPpKK....",
                "...KPWWPPpDpK...",
                "..KPWPPpDDpPpK..",
                "..KPPpDDpPPpDK..",
                "..KPpDDpPPpDDK..",
                "...KpDpPPpDDK...",
                "....KpPPpDDK....",
                ".....KpDDpK.....",
                "......KDK.......",
                ".......K........",
                "................",
                "................",
                "................"
        };
        writePng(TEX_ITEM_DIR.resolve("mythic_diamond.png").toFile(), mythicDiamond);
    }

    private static String[] makeExpansionCard(char topCol, char shadeCol) {
        String c = String.valueOf(topCol);
        String s = String.valueOf(shadeCol);
        return new String[]{
                "................",
                "................",
                "...KKKKKKKKKK...",
                "..K" + c.repeat(10) + "K..",
                "..K" + c + "W" + c.repeat(8) + "K..",
                "..K" + c + "KKKKKKKK" + s + "K..",
                "..K" + c + "KGGGGGGK" + s + "K..",
                "..K" + c + "KG" + c + c + s + s + "GK" + s + "K..",
                "..K" + c + "KGGGGGGK" + s + "K..",
                "..K" + c + "KKKKKKKK" + s + "K..",
                "..K" + s.repeat(10) + "K..",
                "...KKYKYKYKYK...",
                ".....K.K.K.K....",
                "................",
                "................",
                "................"
        };
    }

    private static String[] makeMemoryCard(char bodyLight, char bodyDark, char stripe) {
        String l = String.valueOf(bodyLight);
        String d = String.valueOf(bodyDark);
        String st = String.valueOf(stripe);
        return new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...K" + l.repeat(8) + "K...",
                "...K" + l + st.repeat(6) + d + "K...",
                "...K" + l + "GGGGGG" + d + "K...",
                "...K" + l + "G" + st.repeat(4) + "G" + d + "K...",
                "...K" + l + "GGGGGG" + d + "K...",
                "...K" + l + d.repeat(6) + d + "K...",
                "...K" + d.repeat(8) + "K...",
                "....KYKYKYK.....",
                ".....K.K.K......",
                "................",
                "................",
                "................",
                "................"
        };
    }

    private static void generateUpgrades() throws Exception {
        // Machine Expansion Cards
        writePng(TEX_ITEM_DIR.resolve("capacity_upgrade.png").toFile(), makeExpansionCard('O', 'o'));
        writePng(TEX_ITEM_DIR.resolve("efficiency_upgrade.png").toFile(), makeExpansionCard('B', 'b'));
        writePng(TEX_ITEM_DIR.resolve("speed_upgrade.png").toFile(), makeExpansionCard('R', 'r'));

        // Pipe Memory Cards
        writePng(TEX_ITEM_DIR.resolve("pipe_speed_upgrade.png").toFile(), makeMemoryCard('B', 'b', 'W'));
        writePng(TEX_ITEM_DIR.resolve("pipe_redstone_upgrade.png").toFile(), makeMemoryCard('R', 'r', 'Y'));
        writePng(TEX_ITEM_DIR.resolve("pipe_filter_upgrade.png").toFile(), makeMemoryCard('W', 'k', 'S'));
        writePng(TEX_ITEM_DIR.resolve("pipe_filter_expansion_upgrade.png").toFile(), makeMemoryCard('C', 'c', 'W'));
    }

    private static String[] makeWrench(char tipLight, char tipDark) {
        String l = String.valueOf(tipLight);
        String d = String.valueOf(tipDark);
        return new String[]{
                "................",
                ".........KK.KK..",
                "........K" + l + "KK" + l + "K.",
                "........K" + l + d + d + l + "K.",
                "........K" + d + d + d + d + "K.",
                ".........KSSSK..",
                "........KSSsK...",
                ".......KSSsK....",
                "......KSSsK.....",
                ".....KSSsK......",
                "....KSSsK.......",
                "...KSSsK........",
                "..KSSsK.........",
                "..KsSK..........",
                "...KK...........",
                "................"
        };
    }

    private static void generateWrenchModes() throws Exception {
// Wrench Mode = Blue (default), Rotate = Green, Configure = Orange, Bind = Red
        writePng(TEX_ITEM_DIR.resolve("mystic_wrench.png").toFile(), makeWrench('B', 'b'));
        writePng(TEX_ITEM_DIR.resolve("mystic_wrench_rotate.png").toFile(), makeWrench('E', 'e'));
        writePng(TEX_ITEM_DIR.resolve("mystic_wrench_configure.png").toFile(), makeWrench('O', 'o'));
        writePng(TEX_ITEM_DIR.resolve("mystic_wrench_bind.png").toFile(), makeWrench('R', 'r'));
// Sub-models for mode overrides
        writeItemModel("mystic_wrench_rotate", "mystictools:item/mystic_wrench_rotate");
        writeItemModel("mystic_wrench_configure", "mystictools:item/mystic_wrench_configure");
        writeItemModel("mystic_wrench_bind", "mystictools:item/mystic_wrench_bind");
        String wrenchMainJson = """
{
"parent": "minecraft:item/handheld",
"textures": {
"layer0": "mystictools:item/mystic_wrench"
},
"overrides": [
{ "predicate": { "mystictools:wrench_mode": 0.25 }, "model": "mystictools:item/mystic_wrench_rotate" },
{ "predicate": { "mystictools:wrench_mode": 0.50 }, "model": "mystictools:item/mystic_wrench_configure" },
{ "predicate": { "mystictools:wrench_mode": 0.75 }, "model": "mystictools:item/mystic_wrench_bind" }
]
}
""";
        Files.writeString(MODEL_ITEM_DIR.resolve("mystic_wrench.json"), wrenchMainJson);
    }
    private static String[] makeBattery(char bright, char dim, char accent) {
        String b = String.valueOf(bright);
        String d = String.valueOf(dim);
        String a = String.valueOf(accent);
        return new String[]{
                "................",
                "......KKKK......",
                ".....KSSSSK.....",
                "....KKKKKKKK....",
                "...K" + a + b.repeat(6) + a + "K...",
                "...K" + b + "W" + b.repeat(5) + d + "K...",
                "...K" + b + "W" + b.repeat(5) + d + "K...",
                "...K" + b.repeat(7) + d + "K...",
                "...K" + b.repeat(7) + d + "K...",
                "...K" + b.repeat(7) + d + "K...",
                "...K" + b.repeat(7) + d + "K...",
                "...K" + b.repeat(7) + d + "K...",
                "...K" + a + d.repeat(6) + a + "K...",
                "....KKKKKKKK....",
                "................",
                "................"
        };
    }

    private static void generateBatteries() throws Exception {
        writePng(TEX_ITEM_DIR.resolve("red_steel_battery.png").toFile(), makeBattery('R', 'r', 'S'));
        writePng(TEX_ITEM_DIR.resolve("mystic_battery.png").toFile(), makeBattery('M', 'm', 'S'));
        writePng(TEX_ITEM_DIR.resolve("creative_battery.png").toFile(), makeBattery('k', 'K', 'R'));
// Animated Mythic Battery (light purple pulse)
        writeAnimatedWithMcmeta("mythic_battery", new String[][]{
                makeBattery('P', 'p', 'C'),
                makeBattery('W', 'P', 'C'),
                makeBattery('P', 'p', 'c')
        }, 4);
    }
    private static void generateEquipmentAndTools() throws Exception {
// Mystic Belt of Swiftness (blueish leather belt + silver buckle)
        String[] belt = {
                "................",
                "................",
                "................",
                "................",
                "....KKKKKKKK....",
                "..KKBBBBBBBBKK..",
                ".KBBbSSSSSSbBBK.",
                ".KBBbSWWWWSbBBK.",
                ".KBBbSWkkWSbBBK.",
                ".KBBbSWWWWSbBBK.",
                "..KKbSSSSSSbKK..",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................"
        };
        writePng(TEX_ITEM_DIR.resolve("mystic_swiftness_belt.png").toFile(), belt);
// Mystic Necklace of Vitality (silver chain + red heart pendant)
        String[] necklace = {
                "................",
                ".....KKKKKK.....",
                "....KSSSSSSK....",
                "...KS......SK...",
                "...KS......SK...",
                "...KS......SK...",
                "....KS....SK....",
                ".....KS..SK.....",
                "....KKKSSKKK....",
                "...KRRWKKRRRK...",
                "...KRRRRRRRRK...",
                "....KRRRRrrK....",
                ".....KRRrrK.....",
                "......KrrK......",
                ".......KK.......",
                "................"
        };
        writePng(TEX_ITEM_DIR.resolve("mystic_vitality_necklace.png").toFile(), necklace);
// Mystic Cloak of Warding (weathered grey steel cloak)
        String[] cloak = {
                "................",
                ".....KKKKKK.....",
                "....KSSSSSSK....",
                "...KGsGGGGsGK...",
                "..KGssGGGGssGK..",
                "..KGsGGGGGGsGK..",
                "..KGssGGGGssGK..",
                "..KGsGGGGGGsGK..",
                "..KGssGGGGssGK..",
                ".KGGsGGGGGGsGGK.",
                ".KGssGGGGGGssGK.",
                ".KGsGGGGGGGGsGK.",
                ".KGssGGGGGGssGK.",
                "..KKKGGGGGGKKK..",
                ".....KKKKKK.....",
                "................"
        };
        writePng(TEX_ITEM_DIR.resolve("mystic_warding_cloak.png").toFile(), cloak);
// Mixing Bowl (wooden bowl with spoon)
        String[] bowl = {
                "................",
                "...........KK...",
                "..........KNNK..",
                ".........KNNK...",
                "........KNNK....",
                ".......KNNK.....",
                "..KKKKKKKKKKK...",
                ".KNNNNNNNNNNNK..",
                ".KNNnnnnnnnnNK..",
                "..KNNNNNNNNNK...",
                "..KNNnnnnnnNK...",
                "...KNNNNNNNK....",
                "....KKKKKKK.....",
                "................",
                "................",
                "................"
        };
        writePng(TEX_ITEM_DIR.resolve("mixing_bowl.png").toFile(), bowl);
    }
    private static String[] makeSeeds(char light, char dark) {
        String l = String.valueOf(light);
        String d = String.valueOf(dark);
        return new String[]{
                "................",
                "................",
                "................",
                "......KK........",
                ".....K" + l + d + "K.......",
                ".....K" + d + d + "K..KK...",
                "......KK..K" + l + d + "K..",
                "...KK.....K" + d + d + "K..",
                "..K" + l + d + "K.....KK...",
                "..K" + d + d + "K...KK.....",
                "...KK...K" + l + d + "K....",
                "........K" + d + d + "K....",
                ".........KK.....",
                "................",
                "................",
                "................"
        };
    }
    private static void generateEndgameCurios() throws Exception {
        // 1. Charm of Celestial Flight (Animated winged sky-cyan & gold charm)
        String[] charmFrame0 = {
                "................",
                "......KKKK......",
                ".....KYYYYK.....",
                ".KK..KYWWYK..KK.",
                "KWWK.KYYYYK.KWWK",
                "KCCWK.KKKK.KWCCK",
                "KCCCWKKKKKKWCCCK",
                ".KCCCKCCCCKCCCK.",
                "..KCCKCPPCKCCK..",
                "...KCKCPPCKCK...",
                "....KKCCCCKK....",
                ".....KYYYYK.....",
                "......KYYK......",
                ".......KK.......",
                "................",
                "................"
        };
        String[] charmFrame1 = {
                "................",
                "......KKKK......",
                ".....KYYYYK.....",
                ".KK..KYWWYK..KK.",
                "KCCK.KYYYYK.KCCK",
                "KWWCK.KKKK.KCWWK",
                "KCCCWKKKKKKWCCCK",
                ".KCCCKWWWWKCCCK.",
                "..KCCKWPPWKCCK..",
                "...KCKWPPWKCK...",
                "....KKWWWWKK....",
                ".....KYYYYK.....",
                "......KYYK......",
                ".......KK.......",
                "................",
                "................"
        };
        writeAnimatedWithMcmeta("celestial_flight_charm", new String[][]{charmFrame0, charmFrame1}, 5);

        // 2. Amulet of the Dragon's Wrath (Animated dragon-purple chain + pulsing crimson-violet heart gem)
        String[] amuletFrame0 = {
                ".....KKKKKK.....",
                "....KPPPPPPK....",
                "...KP......PK...",
                "...KP......PK...",
                "....KP....PK....",
                ".....KP..PK.....",
                "....KKKYYKKK....",
                "..KKRRKYYKRRKK..",
                ".KRRWRRRRRRRRrK.",
                ".KRRRRRPPPRRRrK.",
                "..KRRRRPPPRRrK..",
                "...KRRRRRRRRK...",
                "....KRRRRrrK....",
                ".....KRRrrK.....",
                "......KrrK......",
                ".......KK......."
        };
        String[] amuletFrame1 = {
                ".....KKKKKK.....",
                "....KPPPPPPK....",
                "...KP......PK...",
                "...KP......PK...",
                "....KP....PK....",
                ".....KP..PK.....",
                "....KKKYYKKK....",
                "..KKMMKYYKMMKK..",
                ".KMMWMMMMMMMmK..",
                ".KMMMMMWWWMMmK..",
                "..KMMMMWWWMMmK..",
                "...KMMMMMMMMK...",
                "....KMMMMmmK....",
                ".....KMMmmK.....",
                "......KmmK......",
                ".......KK......."
        };
        writeAnimatedWithMcmeta("dragons_wrath_amulet", new String[][]{amuletFrame0, amuletFrame1}, 5);
    }

    private static void generateAllSeeds() throws Exception {
        writePng(TEX_ITEM_DIR.resolve("chilli_seeds.png").toFile(), makeSeeds('R', 'r'));
        writePng(TEX_ITEM_DIR.resolve("lettuce_seeds.png").toFile(), makeSeeds('E', 'e'));
        writePng(TEX_ITEM_DIR.resolve("pineapple_seeds.png").toFile(), makeSeeds('Y', 'y'));
        writePng(TEX_ITEM_DIR.resolve("rice_seeds.png").toFile(), makeSeeds('W', 'T'));
        writePng(TEX_ITEM_DIR.resolve("tomato_seeds.png").toFile(), makeSeeds('R', 'y'));
        writePng(TEX_ITEM_DIR.resolve("pepper_seeds.png").toFile(), makeSeeds('k', 'G'));
        writePng(TEX_ITEM_DIR.resolve("corn_seeds.png").toFile(), makeSeeds('Y', 'O'));
        writePng(TEX_ITEM_DIR.resolve("coffee_bean_seeds.png").toFile(), makeSeeds('N', 'n'));
    }
    private static void writeItemModel(String name, String tex) throws Exception {
        String json = """
{
"parent": "minecraft:item/handheld",
"textures": {
"layer0": "%s"
}
}
""".formatted(tex);
        Files.writeString(MODEL_ITEM_DIR.resolve(name + ".json"), json);
    }
    private static void writeAnimatedWithMcmeta(String textureName, String[][] frames, int frametime) throws Exception {
        writeAnimatedPng(TEX_ITEM_DIR.resolve(textureName + ".png").toFile(), frames);
        String mcmeta = """
{
"animation": {
"frametime": %d,
"interpolate": false
}
}
""".formatted(frametime);
        Files.writeString(TEX_ITEM_DIR.resolve(textureName + ".png.mcmeta"), mcmeta);
    }
    private static void writePng(File file, String[] rows) throws Exception {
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
}