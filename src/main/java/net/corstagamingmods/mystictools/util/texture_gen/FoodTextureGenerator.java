package net.corstagamingmods.mystictools.util.texture_gen;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class FoodTextureGenerator {

    private static final Path TEX_ITEM_DIR = Path.of("src/main/resources/assets/mystictools/textures/item");

    private static final Map<Character, Integer> PALETTE = Map.ofEntries(
            Map.entry('.', 0x00000000), // Transparent
            Map.entry('K', 0xFF231F20), // Dark outline
            Map.entry('W', 0xFFFDFBF7), // Pure white / highlight
            Map.entry('T', 0xFFF3E5C2), // Cream / flour / tortilla / pasta / rice
            Map.entry('t', 0xFFD4BC8B), // Shaded dough / tortilla / bread
            Map.entry('B', 0xFFC68642), // Golden crust / bun / fried schnitzel
            Map.entry('b', 0xFF8D5524), // Deep baked brown / burger patty
            Map.entry('N', 0xFF6B3E26), // Chocolate / coffee bean / meatball brown
            Map.entry('n', 0xFF3E2214), // Dark roasted brown
            Map.entry('O', 0xFFFF8C1A), // Orange (Orange fruit / Cheddar / Chicken salt)
            Map.entry('o', 0xFFCC5500), // Deep orange
            Map.entry('Y', 0xFFFFD633), // Bright yellow (Cheese / Corn / Fries / Taco shell)
            Map.entry('y', 0xFFD9A300), // Shaded golden yellow
            Map.entry('R', 0xFFE62E3D), // Bright red (Tomato / Chilli / Sauce)
            Map.entry('r', 0xFF9E1420), // Deep red (Bacon / Chilli con carne)
            Map.entry('P', 0xFFFF9AA2), // Raw chicken / ham pink
            Map.entry('p', 0xFFD96B78), // Shaded ham / bacon pink
            Map.entry('E', 0xFF38B000), // Fresh leaf green (Lettuce / Stem)
            Map.entry('e', 0xFF1B6600), // Deep leaf green
            Map.entry('S', 0xFF9AA5B4), // Jar lid / bowl rim grey
            Map.entry('s', 0xFF5C6672), // Shaded bowl / pepper
            Map.entry('C', 0xFF7DD3FC)  // Glass jar / mayo sheen
    );

    public static void main(String[] args) throws Exception {
        Files.createDirectories(TEX_ITEM_DIR);

        // 1. Fresh Produce & Crops (8)
        generateProduce();

        // 2. Raw & Cooked Meats / Proteins (6)
        generateMeats();

        // 3. Dairy, Seasonings, Pantry & Snacks (9)
        generatePantryAndDairy();

        // 4. Sandwiches, Burgers, Tacos & Fries (8)
        generateHandheldMeals();

        // 5. Pasta & Rice Bowls (6)
        generateBowlsAndPasta();

        generateDrinks();

        System.out.println("Generated all 37 food textures in: " + TEX_ITEM_DIR.toAbsolutePath());
    }

    private static void generateProduce() throws Exception {
        // orange
        writePng("orange", new String[]{
                "................",
                ".......ee.......",
                "......eEEe......",
                ".....KOOOOO.....",
                "....KOWOOOOoK...",
                "...KOWOOOOOOoK..",
                "...KOOOOOOOOoK..",
                "...KOOOOOOOOoK..",
                "...KOOOOOOOOoK..",
                "....KOOOOOOoK...",
                ".....KooooKK....",
                "......KKKK......",
                "................",
                "................",
                "................",
                "................"
        });

        // coffee_bean
        writePng("coffee_bean", new String[]{
                "................",
                "................",
                "......KKKK......",
                ".....KNNnnK.....",
                "....KNNnKNNK....",
                "....KNnKNNnK....",
                "....KNNKNNnK....",
                "....KNnKNNnK....",
                "....KNNnKNNK....",
                ".....KnnNnK.....",
                "......KKKK......",
                "................",
                "................",
                "................",
                "................",
                "................"
        });

        // chilli
        writePng("chilli", new String[]{
                "................",
                "...........ee...",
                "..........eEE...",
                ".........KRRK...",
                "........KRWRK...",
                ".......KRRRRK...",
                "......KRRRRrK...",
                ".....KRRRRrK....",
                "....KRRRRrK.....",
                "...KRRRRrK......",
                "..KRRrrK........",
                "..KrrK..........",
                "...KK...........",
                "................",
                "................",
                "................"
        });

        // lettuce
        writePng("lettuce", new String[]{
                "................",
                "................",
                ".....KKKKKK.....",
                "...KKEEEEEEEK...",
                "..KEEWEEWEEEEK..",
                ".KEEEEEEEEEeEEK.",
                ".KEEWeEEEEeEEEK.",
                ".KEEEeEEEEeEEEK.",
                "..KEEeeEEeeEEK..",
                "...KKeeeeeeKK...",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });

        // pineapple
        writePng("pineapple", new String[]{
                "......e..e......",
                ".....eEeEeE.....",
                "......eEEe......",
                ".....KYYYYK.....",
                "....KYyYYyYK....",
                "...KYYyYYyYYK...",
                "...KyYYYYYYyK...",
                "...KYYyYYyYYK...",
                "...KyYYYYYYyK...",
                "....KYYyYYyK....",
                ".....KyyyyK.....",
                "......KKKK......",
                "................",
                "................",
                "................",
                "................"
        });

        // rice (pile of white rice grains)
        writePng("rice", new String[]{
                "................",
                "................",
                "................",
                ".......KK.......",
                "......KWWTK.....",
                ".....KWTWWTK....",
                "....KWWTWTWTK...",
                "...KWTWWTWTtTK..",
                "..KWWTWTtWTtTtK.",
                "..KWTtTtTtTtTtK.",
                "...KKKKKKKKKKK..",
                "................",
                "................",
                "................",
                "................",
                "................"
        });

        // tomato
        writePng("tomato", new String[]{
                "................",
                ".......ee.......",
                ".....eeEEee.....",
                "....KRRRRRRK....",
                "...KRWRRRRRrK...",
                "..KRWRRRRRRRrK..",
                "..KRRRRRRRRRrK..",
                "..KRRRRRRRRRrK..",
                "...KRRRRRRRrK...",
                "....KKrrrrKK....",
                "......KKKK......",
                "................",
                "................",
                "................",
                "................",
                "................"
        });

        // pepper (black pepper pile / peppercorns)
        writePng("pepper", new String[]{
                "................",
                "................",
                "................",
                ".......KK.......",
                "......KsSK......",
                ".....KnsnsK.....",
                "....KsnsnsnK....",
                "...KnsnsnsnnK...",
                "..KsnsnsnnnnnK..",
                "..KnnnnnnnnnnK..",
                "...KKKKKKKKKK...",
                "................",
                "................",
                "................",
                "................",
                "................"
        });

        // corn
        writePng("corn", new String[]{
                "................",
                ".......KK.......",
                "......KYYK......",
                ".....KYyYYK.....",
                ".....KYYyYK.....",
                "....eKYyYYKe....",
                "....eKYYyYKe....",
                "...eEKyYYyKEe...",
                "...eEKYYyYKEe...",
                "....eEKyyKEe....",
                ".....eEeeEe.....",
                "......eEEe......",
                ".......ee.......",
                "................",
                "................",
                "................"
        });
    }

    private static void generateMeats() throws Exception {
        // bacon
        writePng("bacon", new String[]{
                "................",
                "..........KKK...",
                ".........KrPPK..",
                "........KrPPpK..",
                ".......KrPPpK...",
                "......KrPPpK....",
                ".....KrPPpK.....",
                "....KrPPpK......",
                "...KrPPpK.......",
                "..KrPPpK........",
                "..KrrK..........",
                "...KK...........",
                "................",
                "................",
                "................",
                "................"
        });

        // ham
        writePng("ham", new String[]{
                "................",
                "................",
                ".....KKKKKK.....",
                "...KKPPPPPPKK...",
                "..KPPWPPPPpPPK..",
                ".KPPWPPPPpPPPPK.",
                ".KPPPPPPpPPPPpK.",
                ".KPPPPpPPPPppPK.",
                "..KPPpPPPPppPK..",
                "...KKppppppKK...",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });

        // raw_chicken_breast
        writePng("raw_chicken_breast", new String[]{
                "................",
                "................",
                "......KKKKK.....",
                "....KKPPWPPK....",
                "...KPPWPPPPpK...",
                "..KPPPPPPPPpK...",
                "..KPPPPPPPpK....",
                "...KPPPPPpK.....",
                "....KKppKK......",
                "......KK........",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// cooked_chicken_breast
        writePng("cooked_chicken_breast", new String[]{
                "................",
                "................",
                "......KKKKK.....",
                "....KKBBTBBK....",
                "...KBBTBBBBbK...",
                "..KBbBBBBbBbK...",
                "..KBBBBbBBbK....",
                "...KBBbBBbK.....",
                "....KKbbKK......",
                "......KK........",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// raw_chicken_schnitzel
        writePng("raw_chicken_schnitzel", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KPPPPPPPPK...",
                "..KPPtPPtPPPPK..",
                "..KPPPPtPPtPpK..",
                "..KPPtPPPPppPK..",
                "...KKppppppKK...",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// chicken_schnitzel
        writePng("chicken_schnitzel", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KBBBBBBBBK...",
                "..KBYBBYBBBBBK..",
                "..KBBBBYBBYbBK..",
                "..KBYBBBBbbBBK..",
                "...KKbbbbbbKK...",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
    }
    private static void generatePantryAndDairy() throws Exception {
// cheese (wedge)
        writePng("cheese", new String[]{
                "................",
                "................",
                "........KKK.....",
                "......KKYYYK....",
                "....KKYYYYyYK...",
                "..KKYYYYyYYYK...",
                ".KYYYYYYYYYYK...",
                ".KYYyYYYYyYYK...",
                ".KYYYYYYYYyYK...",
                ".KYYyYYYYYYK....",
                "..KKyyyyyKK.....",
                "....KKKKK.......",
                "................",
                "................",
                "................",
                "................"
        });
// shredded_cheese
        writePng("shredded_cheese", new String[]{
                "................",
                "................",
                "................",
                ".....KK..KK.....",
                "....KYYKKYYK....",
                "...KYyYYYYyYK...",
                "..KYYyYKKYyYYK..",
                "..KyYYK..KYYyK..",
                "...KK......KK...",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// chocolate_bar
        writePng("chocolate_bar", new String[]{
                "................",
                ".....KKKKKK.....",
                "....KNNnnNNK....",
                "....KNnNNnNK....",
                "....KNNnnNNK....",
                "....KNnNNnNK....",
                "....KRRRRRRK....",
                "....KRWWWWrK....",
                "....KRRRRRRK....",
                "....KRRRRRrK....",
                "....KrrrrrrK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................"
        });
// flour (bag of white flour)
        writePng("flour", new String[]{
                "................",
                ".....KKKKKK.....",
                "....KTtTTtTK....",
                ".....KKKKKK.....",
                "....KWWWWWWK....",
                "...KWWWWWWWWK...",
                "...KWWtTTtWWK...",
                "...KWWtTTtWWK...",
                "...KWWWWWWWWK...",
                "...KWWWWWWWtK...",
                "....KttttttK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................"
        });
// salt (white shaker)
        writePng("salt", new String[]{
                "................",
                "......KKKK......",
                ".....KSSSSK.....",
                ".....KKKKKK.....",
                "....KCWWWWCK....",
                "....KCWWWWCK....",
                "....KCWWWWCK....",
                "....KCWWWWCK....",
                "....KCWWWWCK....",
                "....KCCCCCCK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// chicken_salt (golden-orange shaker)
        writePng("chicken_salt", new String[]{
                "................",
                "......KKKK......",
                ".....KYYYYK.....",
                ".....KKKKKK.....",
                "....KCOOOOCK....",
                "....KCOOOOCK....",
                "....KCOOOOCK....",
                "....KCOOOOCK....",
                "....KCOooOCK....",
                "....KCCCCCCK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// mayo (cream jar)
        writePng("mayo", new String[]{
                "................",
                ".....KKKKKK.....",
                "....KRRRRRRK....",
                ".....KKKKKK.....",
                "....KTTTTTTK....",
                "...KTWWWWWWtK...",
                "...KTWYYYYWtK...",
                "...KTWWWWWWtK...",
                "...KTWWWWWWtK...",
                "....KttttttK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// pasta (dry penne / macaroni pile)
        writePng("pasta", new String[]{
                "................",
                "................",
                "................",
                ".....KK..KK.....",
                "....KYYKKYYK....",
                "...KYtYKKYtYK...",
                "..KYYtYYYYtYYK..",
                "..KtYYYYYYYYtK..",
                "...KKKKKKKKKK...",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// spaghetti (bundle of long golden noodles)
        writePng("spaghetti", new String[]{
                "................",
                "..........KK....",
                ".........KYYK...",
                "........KYyYK...",
                ".......KYyYK....",
                "......KYyYK.....",
                ".....KYyYK......",
                "....KYyYK.......",
                "...KYyYK........",
                "..KYyYK.........",
                "..KyyK..........",
                "...KK...........",
                "................",
                "................",
                "................",
                "................"
        });
    }
    private static void generateHandheldMeals() throws Exception {
// raw_fries
        writePng("raw_fries", new String[]{
                "................",
                "....KK.KK.KK....",
                "...KTTKTTKTTK...",
                "...KTtKTtKTtK...",
                "...KTtKTtKTtK...",
                "...KTtKTtKTtK...",
                "...KTtKTtKTtK...",
                "...KTtKTtKTtK...",
                "....KK.KK.KK....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// fries (crispy golden fries in red carton)
        writePng("fries", new String[]{
                "................",
                "....KK.KK.KK....",
                "...KYYKYYKYYK...",
                "...KYyKYyKYyK...",
                "...KRRRRRRRRK...",
                "...KRRYYYYrRK...",
                "...KRRRRRRrRK...",
                "....KRRRRrRK....",
                "....KrrrrrrK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// blt_sandwich
        writePng("blt_sandwich", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KBBBBBBBBK...",
                "..KTTTTTTTTTTK..",
                "..KEEEEEEEEEEK..",
                "..KRRRRRRRRRRK..",
                "..KrPPrPPrPPrK..",
                "..KTTTTTTTTTTK..",
                "...KbbbbbbbbK...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// chicken_sandwich
        writePng("chicken_sandwich", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KBBBBBBBBK...",
                "..KTTTTTTTTTTK..",
                "..KEEEEEEEEEEK..",
                "..KBBBBBBBBBBK..",
                "..KTTTTTTTTTTK..",
                "...KbbbbbbbbK...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// hamburger
        writePng("hamburger", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KBBBBBBBBK...",
                "..KBBTBBBBTBBK..",
                "..KEEEEEEEEEEK..",
                "..KRRRRRRRRRRK..",
                "..KbbbbbbbbbbK..",
                "..KBBBBBBBBBBK..",
                "...KbbbbbbbbK...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// hamburger_with_cheese
        writePng("hamburger_with_cheese", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KBBBBBBBBK...",
                "..KBBTBBBBTBBK..",
                "..KEEEEEEEEEEK..",
                "..KYYYYYYYYYYK..",
                "..KbbbbbbbbbbK..",
                "..KBBBBBBBBBBK..",
                "...KbbbbbbbbK...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// tortilla
        writePng("tortilla", new String[]{
                "................",
                "................",
                ".....KKKKKK.....",
                "...KKTTTTTTKK...",
                "..KTtTTTTTTtTK..",
                ".KTTTTTtTTTTTTK.",
                ".KTTtTTTTTTtTTK.",
                ".KTTTTTTtTTTTTK.",
                "..KTtTTTTTTtTK..",
                "...KKttttttKK...",
                ".....KKKKKK.....",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// taco_shell
        writePng("taco_shell", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KYYYYYYYYK...",
                "..KYyYYYYYYyYK..",
                "..KYYYYyYYYYYK..",
                "..KYYYYYYYYyYK..",
                "...KyyyyyyyyK...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// hard_taco
        writePng("hard_taco", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KEERRYYEEK...",
                "..KbbbbbbbbbbK..",
                "..KYYYYYYYYYYK..",
                "..KYyYYYYYYyYK..",
                "...KyyyyyyyyK...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// soft_taco
        writePng("soft_taco", new String[]{
                "................",
                "................",
                "....KKKKKKKK....",
                "...KEERRYYEEK...",
                "..KbbbbbbbbbbK..",
                "..KTTTTTTTTTTK..",
                "..KTtTTTTTTtTK..",
                "...KttttttttK...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
    }
    private static void generateBowlsAndPasta() throws Exception {
// chicken_pasta_bake
        writePng("chicken_pasta_bake", new String[]{
                "................",
                "................",
                "...KKKKKKKKKK...",
                "..KYYBYYYYBYYK..",
                ".KSYYYYBYYYYYSk.",
                ".KSSYYYYYYYYSSk.",
                "..KSSSSSSSSSSk..",
                "...Kssssssssk...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// spaghetti_and_meatballs
        writePng("spaghetti_and_meatballs", new String[]{
                "................",
                "................",
                "...KKKKKKKKKK...",
                "..KYYNNRRNNYYK..",
                ".KSYNNRRRRNNYSk.",
                ".KSSYYYYYYYYSSk.",
                "..KSSSSSSSSSSk..",
                "...Kssssssssk...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });
// chilli_con_carne_with_rice
        writePng("chilli_con_carne_with_rice", new String[]{
                "................",
                "................",
                "...KKKKKKKKKK...",
                "..KWWWWrrrrrrK..",
                ".KSWWWrrrrrRrSk.",
                ".KSSWWrrrrrrSSk.",
                "..KSSSSSSSSSSk..",
                "...Kssssssssk...",
                "....KKKKKKKK....",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................"
        });

    }
    private static void generateDrinks() throws Exception {
        // hot_coffee (ceramic mug with dark coffee + steam wisps)
        writePng("hot_coffee", new String[]{
                "......W..W......",
                ".....W....W.....",
                "......W..W......",
                "....KKKKKKKK....",
                "...KWNNNNNNWK...",
                "...KWNnNNnNWKK..",
                "...KWWWWWWWWKSK.",
                "...KWSWWWWWSKSK.",
                "...KWSWWWWWSKK..",
                "...KWSWWWWWSK...",
                "...KWSWWWWWSK...",
                "....KssssssK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // hot_chocolate (red/cream mug with rich cocoa + marshmallow/foam + steam)
        writePng("hot_chocolate", new String[]{
                "......W..W......",
                ".....W....W.....",
                "......W..W......",
                "....KKKKKKKK....",
                "...KRNNNNNNRK...",
                "...KRNWNNWNRKK..",
                "...KRRRRRRRRKSK.",
                "...KRrRRRRrRKSK.",
                "...KRrRRRRrRKK..",
                "...KRrRRRRrRK...",
                "...KRrRRRRrRK...",
                "....KrrrrrrK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // hot_mocha (mug with layered chocolate + espresso + creamy swirl)
        writePng("hot_mocha", new String[]{
                "......W..W......",
                ".....W....W.....",
                "......W..W......",
                "....KKKKKKKK....",
                "...KTNTTTTNTK...",
                "...KTNTNNTNTKK..",
                "...KTTTTTTTTKSK.",
                "...KtTTTTTTtKSK.",
                "...KtTTTTTTtKK..",
                "...KtTTTTTTtK...",
                "...KtTTTTTTtK...",
                "....KttttttK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // iced_coffee (tall clear cup with straw, ice cubes & golden-brown coffee)
        writePng("iced_coffee", new String[]{
                ".........KK.....",
                "........KRRK....",
                ".......KRRK.....",
                "....KKKKKKKK....",
                "...KCWWWWWWCK...",
                "...KCBWBBWBCK...",
                "...KCBBBBBBCK...",
                "...KCBWBBBBbK...",
                "...KCBBBBBBbK...",
                "....KCBBBBbK....",
                "....KCBBBBbK....",
                "....KCbbbbK.....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // iced_chocolate (tall clear cup with straw, ice cubes & deep cocoa)
        writePng("iced_chocolate", new String[]{
                ".........KK.....",
                "........KRRK....",
                ".......KRRK.....",
                "....KKKKKKKK....",
                "...KCWWWWWWCK...",
                "...KCNWNNWNCK...",
                "...KCNNNNNNCK...",
                "...KCNWNNNNnK...",
                "...KCNNNNNNnK...",
                "....KCNNNNnK....",
                "....KCNNNNnK....",
                "....KCnnnnK.....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // iced_mocha (tall clear cup with straw, cream swirl & layered mocha)
        writePng("iced_mocha", new String[]{
                ".........KK.....",
                "........KEEK....",
                ".......KEEK.....",
                "....KKKKKKKK....",
                "...KCWWWWWWCK...",
                "...KCTWNNWTCK...",
                "...KCTNNNNTCK...",
                "...KCBWNNNNbK...",
                "...KCBBBBNNbK...",
                "....KCBBBBbK....",
                "....KCBBBBbK....",
                "....KCbbbbK.....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // manta (vibrant orange soda can with blue & white Fanta-inspired label)
        writePng("manta", new String[]{
                "................",
                ".....KKKKKK.....",
                "....KSSSSSSK....",
                "....KOOOOOOK....",
                "...KOWOOOOOoK...",
                "...KOCCCCCCoK...",
                "...KOCWWWWCoK...",
                "...KOCCCCCCoK...",
                "...KOOOOOOOoK...",
                "...KOOOOOOOoK...",
                "...KoooooooK....",
                "....KSSSSSSK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });

        // minecraft_dew (neon lime-green soda can with red & white Mountain Dew-inspired label)
        writePng("minecraft_dew", new String[]{
                "................",
                ".....KKKKKK.....",
                "....KSSSSSSK....",
                "....KEEEEEEK....",
                "...KEWEEEEEeK...",
                "...KERRRRRReK...",
                "...KERWWWWReK...",
                "...KERRRRRReK...",
                "...KEEEEEEEeK...",
                "...KEEEEEEEeK...",
                "...KeeeeeeeK....",
                "....KSSSSSSK....",
                ".....KKKKKK.....",
                "................",
                "................",
                "................"
        });
    }

    private static void writePng(String name, String[] rows) throws Exception {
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
}