package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class ComponentTextureGenerator {

    private static final Path ASSETS_DIR = Path.of("src/main/resources/assets/mystictools");
    private static final Path TEX_ITEM_DIR = ASSETS_DIR.resolve("textures/item");
    private static final Path TEX_BLOCK_DIR = ASSETS_DIR.resolve("textures/block");
    private static final Path MODEL_BLOCK_DIR = ASSETS_DIR.resolve("models/block");
    private static final Path MODEL_ITEM_DIR = ASSETS_DIR.resolve("models/item");
    private static final Path BLOCKSTATE_DIR = ASSETS_DIR.resolve("blockstates");

    private static final Map<Character, Integer> PALETTE = Map.ofEntries(
            Map.entry('.', 0x00000000),
            Map.entry('K', 0xFF181820), // Dark outline / chip body
            Map.entry('W', 0xFFF8FAFC), // White highlight
            Map.entry('S', 0xFF94A3B8), // Steel / silver
            Map.entry('s', 0xFF475569), // Shaded steel
            Map.entry('Y', 0xFFFACC15), // Gold pins / traces
            Map.entry('y', 0xFFCA8A04), // Shaded gold
            Map.entry('O', 0xFFEA580C), // Bronze / copper
            Map.entry('o', 0xFF9A3412), // Deep bronze
            Map.entry('R', 0xFFE62E3D), // Red Steel
            Map.entry('r', 0xFF991B1B), // Deep crimson
            Map.entry('E', 0xFF16A34A), // PCB green
            Map.entry('e', 0xFF14532D), // Dark PCB green
            Map.entry('C', 0xFF38BDF8), // Cyan silicon / core
            Map.entry('c', 0xFF0284C7), // Deep cyan
            Map.entry('M', 0xFFE879F9), // Mystic magenta
            Map.entry('m', 0xFFA21CAF), // Deep magenta
            Map.entry('P', 0xFFA855F7), // Mythic purple
            Map.entry('p', 0xFF6B21A8)  // Deep purple
    );

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_ITEM_DIR);
        Files.createDirectories(TEX_BLOCK_DIR);
        Files.createDirectories(MODEL_BLOCK_DIR);
        Files.createDirectories(MODEL_ITEM_DIR);
        Files.createDirectories(BLOCKSTATE_DIR);

        // 1. 5 Tiered Machine Frames (hollow steel/alloy frames with translucent interior)
        generateMachineFrame("basic_machine_frame", 'O', 'o');
        generateMachineFrame("steel_machine_frame", 'S', 's');
        generateMachineFrame("red_steel_machine_frame", 'R', 'r');
        generateMachineFrame("mystic_machine_frame", 'M', 'm');
        generateMachineFrame("mythic_machine_frame", 'P', 'p');

        // 2. 5 Tiered Capacitors
        generateCapacitor("basic_capacitor", 'O', 'o');
        generateCapacitor("steel_capacitor", 'S', 's');
        generateCapacitor("red_steel_capacitor", 'R', 'r');
        generateCapacitor("mystic_capacitor", 'M', 'm');
        generateCapacitor("mythic_capacitor", 'P', 'p');

        // 3. Blank Upgrade, Resonance Coil & Arcane Core
        generateGeneralParts();

        // 4. 7 Computer / Circuit Components
        generateComputerParts();

        System.out.println("Generated all 5 Machine Frames & 15 Crafting Component textures and models!");
    }

    private static void generateMachineFrame(String id, char light, char dark) throws Exception {
        String l = String.valueOf(light);
        String d = String.valueOf(dark);
        String[] frame = {
                "KKKKKKKKKKKKKKKK",
                "K" + l.repeat(14) + "K",
                "K" + l + d.repeat(12) + l + "K",
                "K" + l + d + "KKKKKKKKKK" + d + l + "K",
                "K" + l + d + "K........K" + d + l + "K",
                "K" + l + d + "K........K" + d + l + "K",
                "K" + l + d + "K........K" + d + l + "K",
                "K" + l + d + "K........K" + d + l + "K",
                "K" + l + d + "K........K" + d + l + "K",
                "K" + l + d + "K........K" + d + l + "K",
                "K" + l + d + "K........K" + d + l + "K",
                "K" + l + d + "K........K" + d + l + "K",
                "K" + l + d + "KKKKKKKKKK" + d + l + "K",
                "K" + l + d.repeat(12) + l + "K",
                "K" + l.repeat(14) + "K",
                "KKKKKKKKKKKKKKKK"
        };
        writePng(TEX_BLOCK_DIR.resolve(id + ".png").toFile(), frame);

        Files.writeString(MODEL_BLOCK_DIR.resolve(id + ".json"), """
                {
                  "parent": "minecraft:block/cube_all",
                  "render_type": "minecraft:cutout",
                  "textures": {
                    "all": "mystictools:block/%s"
                  }
                }
                """.formatted(id));

        Files.writeString(BLOCKSTATE_DIR.resolve(id + ".json"), """
                {
                  "variants": {
                    "": { "model": "mystictools:block/%s" }
                  }
                }
                """.formatted(id));

        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), """
                {
                  "parent": "mystictools:block/%s"
                }
                """.formatted(id));
    }

    private static void generateCapacitor(String id, char light, char dark) throws Exception {
        String l = String.valueOf(light);
        String d = String.valueOf(dark);
        writeItem(id, new String[]{
                "................",
                ".....KK..KK.....",
                ".....KY..YK.....",
                ".....KY..YK.....",
                "....KKKKKKKK....",
                "...K" + l.repeat(8) + "K...",
                "...K" + l + "WWWWWW" + d + "K...",
                "...K" + l + l + d + d + d + d + d + "K...",
                "...K" + l + l + "CCCCCC" + d + "K...",
                "...K" + l + l + d + d + d + d + d + "K...",
                "...K" + l + l + "CCCCCC" + d + "K...",
                "...K" + d.repeat(8) + "K...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................"
        });
    }

    private static void generateGeneralParts() throws Exception {
        // blank_upgrade
        writeItem("blank_upgrade", new String[]{
                "................",
                "...KKKKKKKKKK...",
                "..KSSSSSSSSSSK..",
                ".KSsWWWWWWWWsSK.",
                ".KSsWssssssWsSK.",
                ".KSsWsKKKKsWsSK.",
                ".KSsWsKssKsWsSK.",
                ".KSsWsKssKsWsSK.",
                ".KSsWsKssKsWsSK.",
                ".KSsWsKKKKsWsSK.",
                ".KSsWssssssWsSK.",
                ".KSsWWWWWWWWsSK.",
                "..KssssssssssK..",
                "...KKKKKKKKKK...",
                "................",
                "................"
        });

        // resonance_coil
        writeItem("resonance_coil", new String[]{
                "................",
                "......KKKK......",
                ".....KSSSSK.....",
                "....KOOOOOOK....",
                "....KooooooK....",
                "....KOOOOOOK....",
                "....KooooooK....",
                "....KOOOOOOK....",
                "....KooooooK....",
                "....KOOOOOOK....",
                ".....KSSSSK.....",
                "......KYYK......",
                "......KYYK......",
                ".......KK.......",
                "................",
                "................"
        });

        // arcane_core
        writeItem("arcane_core", new String[]{
                "................",
                "......KKKK......",
                ".....KYYYYK.....",
                "....KYMMMMYK....",
                "...KYMPWWPMYK...",
                "..KYMPWCCWPMYK..",
                ".KYMPWCWWCWPMYK.",
                ".KYMPWCWWCWPMYK.",
                "..KYMPWCCWPMYK..",
                "...KYMPWWPMYK...",
                "....KYMMMMYK....",
                ".....KYYYYK.....",
                "......KKKK......",
                "................",
                "................",
                "................"
        });
    }

    private static void generateComputerParts() throws Exception {
        // silicon_wafer
        writeItem("silicon_wafer", new String[]{
                "................",
                ".....KKKKKK.....",
                "...KKCCCCCCKK...",
                "..KCcCcCcCcCCK..",
                ".KCcCcCcCcCcCCK.",
                ".KCcCcCcCcCcCCK.",
                ".KCcCcCcCcCcCCK.",
                ".KCcCcCcCcCcCCK.",
                ".KCcCcCcCcCcCCK.",
                ".KCcCcCcCcCcCCK.",
                "..KCcCcCcCcCCK..",
                "...KKCCCCCCKK...",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // printed_circuit_board
        writeItem("printed_circuit_board", new String[]{
                "................",
                "..KKKKKKKKKKKK..",
                ".KEEEEEEEEEEEEK.",
                ".KEyYEEEEEyYEEK.",
                ".KEYEEKKKKEEYEK.",
                ".KEYEKYYYYKEYEK.",
                ".KEEEKYeeYKEEEK.",
                ".KEEEKYeeYKEEEK.",
                ".KEYEKYYYYKEYEK.",
                ".KEYEEKKKKEEYEK.",
                ".KEyYEEEEEyYEEK.",
                ".KEEEEEEEEEEEEK.",
                "..KKYYYYYYYYKK..",
                "................",
                "................",
                "................"
        });

        // ram_module
        writeItem("ram_module", new String[]{
                "................",
                "................",
                "................",
                ".KKKKKKKKKKKKKK.",
                "KEEEEEEEEEEEEEEK",
                "KEKKKKEKKKKEKKKe",
                "KEKssKEKssKEKssK",
                "KEKKKKEKKKKEKKKe",
                "KEEEEEEEEEEEEEEK",
                ".KYYYYYKKYYYYYK.",
                "..KKKKK..KKKKK..",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// solid_state_drive
        writeItem("solid_state_drive", new String[]{
                "................",
                "...KKKKKKKKKK...",
                "..KSSSSSSSSSSK..",
                "..KSsCCCCCCsSK..",
                "..KSsCCCCCCsSK..",
                "..KSSSSSSSSSSK..",
                "..KSsKKKKKKsSK..",
                "..KSsKssssKsSK..",
                "..KSsKssssKsSK..",
                "..KSsKKKKKKsSK..",
                "..KSSSSSSSSSSK..",
                "...KKYYYYYYKK...",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });
// basic_cpu, advanced_cpu, quantum_cpu
        generateCpu("basic_cpu", 'Y', 'y');
        generateCpu("advanced_cpu", 'R', 'r');
        generateCpu("quantum_cpu", 'C', 'M');
    }
    private static void generateCpu(String id, char pinLight, char coreAccent) throws Exception {
        String p = String.valueOf(pinLight);
        String c = String.valueOf(coreAccent);
        writeItem(id, new String[]{
                "................",
                "....K" + p + "K" + p + "K" + p + "K.....",
                "...KKKKKKKKKK...",
                "..K" + p + "KSSSSSSK" + p + "K..",
                "...KSKKKKKKsK...",
                "..K" + p + "KSK" + c + c + c + c + "KsK" + p + "K..",
                "...KSK" + c + "WW" + c + "KsK...",
                "..K" + p + "KSK" + c + "WW" + c + "KsK" + p + "K..",
                "...KSK" + c + c + c + c + "KsK...",
                "..K" + p + "KSKKKKKKsK" + p + "K..",
                "...KssssssssK...",
                "....KKKKKKKK....",
                "....K" + p + "K" + p + "K" + p + "K.....",
                "................",
                "................",
                "................"
        });
    }
    private static void writeItem(String id, String[] rows) throws Exception {
        writePng(TEX_ITEM_DIR.resolve(id + ".png").toFile(), rows);
        Files.writeString(MODEL_ITEM_DIR.resolve(id + ".json"), """
{
"parent": "minecraft:item/generated",
"textures": {
"layer0": "mystictools:item/%s"
}
}
""".formatted(id));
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
}