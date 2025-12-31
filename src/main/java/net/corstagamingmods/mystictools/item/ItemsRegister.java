package net.corstagamingmods.mystictools.item;

import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.curios.rings.MysticFlightRing;
import net.corstagamingmods.mystictools.item.armors.bronze.BronzeBootsItem;
import net.corstagamingmods.mystictools.item.armors.bronze.BronzeChestplateItem;
import net.corstagamingmods.mystictools.item.armors.bronze.BronzeHelmetItem;
import net.corstagamingmods.mystictools.item.armors.bronze.BronzeLeggingsItem;
import net.corstagamingmods.mystictools.item.armors.mystic_steel.MysticSteelBootsItem;
import net.corstagamingmods.mystictools.item.armors.mystic_steel.MysticSteelChestplateItem;
import net.corstagamingmods.mystictools.item.armors.mystic_steel.MysticSteelHelmetItem;
import net.corstagamingmods.mystictools.item.armors.mystic_steel.MysticSteelLeggingsItem;
import net.corstagamingmods.mystictools.item.armors.mythic_mystic.MythicMysticBootsItem;
import net.corstagamingmods.mystictools.item.armors.mythic_mystic.MythicMysticChestplateItem;
import net.corstagamingmods.mystictools.item.armors.mythic_mystic.MythicMysticHelmetItem;
import net.corstagamingmods.mystictools.item.armors.mythic_mystic.MythicMysticLeggingsItem;
import net.corstagamingmods.mystictools.item.armors.red_steel.RedSteelBootsItem;
import net.corstagamingmods.mystictools.item.armors.red_steel.RedSteelChestplateItem;
import net.corstagamingmods.mystictools.item.armors.red_steel.RedSteelHelmetItem;
import net.corstagamingmods.mystictools.item.armors.red_steel.RedSteelLeggingsItem;
import net.corstagamingmods.mystictools.item.armors.steel.SteelBootsItem;
import net.corstagamingmods.mystictools.item.armors.steel.SteelChestplateItem;
import net.corstagamingmods.mystictools.item.armors.steel.SteelHelmetItem;
import net.corstagamingmods.mystictools.item.armors.steel.SteelLeggingsItem;
import net.corstagamingmods.mystictools.item.armors.tin.TinBootsItem;
import net.corstagamingmods.mystictools.item.armors.tin.TinChestplateItem;
import net.corstagamingmods.mystictools.item.armors.tin.TinHelmetItem;
import net.corstagamingmods.mystictools.item.armors.tin.TinLeggingsItem;
import net.corstagamingmods.mystictools.item.foods.*;
import net.corstagamingmods.mystictools.item.foods.kitchenware.MixingBowlItem;
import net.corstagamingmods.mystictools.item.materials.CarbonFiberStringItem;
import net.corstagamingmods.mystictools.item.materials.DragonHeartItem;
import net.corstagamingmods.mystictools.item.materials.DummyItem;
import net.corstagamingmods.mystictools.item.materials.MysticRodItem;
import net.corstagamingmods.mystictools.item.materials.dusts.*;
import net.corstagamingmods.mystictools.item.materials.ingots.*;
import net.corstagamingmods.mystictools.item.materials.nuggets.*;
import net.corstagamingmods.mystictools.item.materials.rare.MysticDiamondItem;
import net.corstagamingmods.mystictools.item.materials.rare.MysticDustItem;
import net.corstagamingmods.mystictools.item.materials.rare.MysticGemItem;
import net.corstagamingmods.mystictools.item.materials.rare.RedCoalItem;
import net.corstagamingmods.mystictools.item.materials.raw.*;
import net.corstagamingmods.mystictools.item.music_discs.ThePartyNextDoorDisc;
import net.corstagamingmods.mystictools.item.tools.bronze.BronzeAxeItem;
import net.corstagamingmods.mystictools.item.tools.bronze.BronzeHoeItem;
import net.corstagamingmods.mystictools.item.tools.bronze.BronzePickaxeItem;
import net.corstagamingmods.mystictools.item.tools.bronze.BronzeShovelItem;
import net.corstagamingmods.mystictools.item.tools.mystic_steel.MysticSteelAxeItem;
import net.corstagamingmods.mystictools.item.tools.mystic_steel.MysticSteelHoeItem;
import net.corstagamingmods.mystictools.item.tools.mystic_steel.MysticSteelPickaxeItem;
import net.corstagamingmods.mystictools.item.tools.mystic_steel.MysticSteelShovelItem;
import net.corstagamingmods.mystictools.item.tools.mythic.MythicAxeItem;
import net.corstagamingmods.mystictools.item.tools.mythic.MythicHoeItem;
import net.corstagamingmods.mystictools.item.tools.mythic.MythicPickaxeItem;
import net.corstagamingmods.mystictools.item.tools.mythic.MythicShovelItem;
import net.corstagamingmods.mystictools.item.tools.red_steel.RedSteelAxeItem;
import net.corstagamingmods.mystictools.item.tools.red_steel.RedSteelHoeItem;
import net.corstagamingmods.mystictools.item.tools.red_steel.RedSteelPickaxeItem;
import net.corstagamingmods.mystictools.item.tools.red_steel.RedSteelShovelItem;
import net.corstagamingmods.mystictools.item.tools.steel.SteelAxeItem;
import net.corstagamingmods.mystictools.item.tools.steel.SteelHoeItem;
import net.corstagamingmods.mystictools.item.tools.steel.SteelPickaxeItem;
import net.corstagamingmods.mystictools.item.tools.steel.SteelShovelItem;
import net.corstagamingmods.mystictools.item.tools.tin.TinAxeItem;
import net.corstagamingmods.mystictools.item.tools.tin.TinHoeItem;
import net.corstagamingmods.mystictools.item.tools.tin.TinPickaxeItem;
import net.corstagamingmods.mystictools.item.tools.tin.TinShovelItem;
import net.corstagamingmods.mystictools.item.weapons.bronze.BronzeSwordItem;
import net.corstagamingmods.mystictools.item.weapons.mystic_steel.MysticSteelSwordItem;
import net.corstagamingmods.mystictools.item.weapons.mythic.MythicSwordItem;
import net.corstagamingmods.mystictools.item.weapons.ranged.MysticBowItem;
import net.corstagamingmods.mystictools.item.weapons.ranged.MythicBowItem;
import net.corstagamingmods.mystictools.item.weapons.ranged.ReinforcedBowItem;
import net.corstagamingmods.mystictools.item.weapons.ranged.TestBowItem;
import net.corstagamingmods.mystictools.item.weapons.red_steel.RedSteelSwordItem;
import net.corstagamingmods.mystictools.item.weapons.steel.SteelSwordItem;
import net.corstagamingmods.mystictools.item.weapons.tin.*;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

import static net.corstagamingmods.mystictools.MysticTools.MOD_ID;

public class ItemsRegister {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister.Items BOWS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister.Items ARMORS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister.Items TOOLS = DeferredRegister.createItems(MOD_ID);
    //Items
    public static final DeferredItem<Item> TIN_INGOT = ITEMS.register("tin_ingot", TinIngotItem::new);
    public static final DeferredItem<Item> MYSTIC_DUST = ITEMS.register("mystic_dust", MysticDustItem::new);
    public static final DeferredItem<Item> MYSTIC_GEM = ITEMS.register("mystic_gem", MysticGemItem::new);
    public static final DeferredItem<Item> MYSTIC_DIAMOND = ITEMS.register("mystic_diamond", MysticDiamondItem::new);
    public static final DeferredItem<Item> BRONZE_INGOT = ITEMS.register("bronze_ingot", BronzeIngotItem::new);
    public static final DeferredItem<Item> RAW_TIN = ITEMS.register("raw_tin", RawTinItem::new);
    public static final DeferredItem<Item> TIN_DUST = ITEMS.register("tin_dust", TinDustItem::new);
    public static final DeferredItem<Item> BRONZE_DUST = ITEMS.register("bronze_dust", BronzeDustItem::new);
    public static final DeferredItem<Item> GOLD_DUST = ITEMS.register("gold_dust", GoldDustItem::new);
    public static final DeferredItem<Item> IRON_DUST = ITEMS.register("iron_dust", IronDustItem::new);
    public static final DeferredItem<Item> COPPER_DUST = ITEMS.register("copper_dust", CopperDustItem::new);
    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.register("tin_nugget", TinNuggetItem::new);
    public static final DeferredItem<Item> BRONZE_NUGGET = ITEMS.register("bronze_nugget", BronzeNuggetItem::new);
    public static final DeferredItem<Item> RED_COAL = ITEMS.register("red_coal", RedCoalItem::new);
    public static final DeferredItem<Item> CARBON_FIBER_INFUSED_STRING = ITEMS.register("carbon_fiber_infused_string", CarbonFiberStringItem::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_INGOT = ITEMS.register("mystic_steel_ingot", MysticSteelIngotItem::new);
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.register("steel_ingot", SteelIngotItem::new);
    public static final DeferredItem<Item> RED_STEEL_INGOT = ITEMS.register("red_steel_ingot", RedSteelIngotItem::new);
    public static final DeferredItem<Item> COAL_DUST = ITEMS.register("coal_dust", CoalDustItem::new);
    public static final DeferredItem<Item> RED_COAL_DUST = ITEMS.register("red_coal_dust", RedCoalDustItem::new);
    public static final DeferredItem<Item> STEEL_COMPOUND = ITEMS.register("steel_compound", SteelCompoundItem::new);
    public static final DeferredItem<Item> RED_STEEL_COMPOUND = ITEMS.register("red_steel_compound", RedSteelCompoundItem::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_COMPOUND = ITEMS.register("mystic_steel_compound", MysticSteelCompoundItem::new);
    public static final DeferredItem<Item> DUMMY_ITEM = ITEMS.register("dummy_item", DummyItem::new);
    public static final DeferredItem<Item> STEEL_NUGGET = ITEMS.register("steel_nugget", SteelNuggetItem::new);
    public static final DeferredItem<Item> RED_STEEL_NUGGET = ITEMS.register("red_steel_nugget", RedSteelNuggetItem::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_NUGGET = ITEMS.register("mystic_steel_nugget", MysticSteelNuggetItem::new);
    public static final DeferredItem<Item> STEEL_DUST = ITEMS.register("steel_dust", SteelDustItem::new);
    public static final DeferredItem<Item> RED_STEEL_DUST = ITEMS.register("red_steel_dust", RedSteelDustItem::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_DUST = ITEMS.register("mystic_steel_dust", MysticSteelDustItem::new);
    public static final DeferredItem<Item> DRAGON_HEART = ITEMS.register("dragon_heart", DragonHeartItem::new);
    public static final DeferredItem<Item> MYSTIC_ROD = ITEMS.register("mystic_rod", MysticRodItem::new);
    //Music
    public static final DeferredItem<Item> THE_PARTY_NEXT_DOOR_MUSIC_DISC = ITEMS.register("the_party_next_door_music_disc", ThePartyNextDoorDisc::new);

    //Tools and Weapons
    public static final DeferredItem<Item> REINFORCED_BOW = ITEMS.register("bow_reinforced", ReinforcedBowItem::new);
    public static final DeferredItem<Item> MYSTIC_BOW = ITEMS.register("bow_mystic", MysticBowItem::new);
    public static final DeferredItem<Item> MYTHIC_BOW = ITEMS.register("bow_mythic", MythicBowItem::new);
    public static final DeferredItem<Item> TEST_BOW = ITEMS.register("bow_test", TestBowItem::new);

    public static final DeferredItem<Item> TIN_SWORD = TOOLS.register("tin_sword", TinSwordItem::new);
    public static final DeferredItem<Item> TIN_PICKAXE = TOOLS.register("tin_pickaxe", TinPickaxeItem::new);
    public static final DeferredItem<Item> TIN_SHOVEL = TOOLS.register("tin_shovel", TinShovelItem::new);
    public static final DeferredItem<Item> TIN_AXE = TOOLS.register("tin_axe", TinAxeItem::new);
    public static final DeferredItem<Item> TIN_HOE = TOOLS.register("tin_hoe", TinHoeItem::new);

    public static final DeferredItem<Item> BRONZE_SWORD = TOOLS.register("bronze_sword", BronzeSwordItem::new);
    public static final DeferredItem<Item> BRONZE_PICKAXE = TOOLS.register("bronze_pickaxe", BronzePickaxeItem::new);
    public static final DeferredItem<Item> BRONZE_SHOVEL = TOOLS.register("bronze_shovel", BronzeShovelItem::new);
    public static final DeferredItem<Item> BRONZE_AXE = TOOLS.register("bronze_axe", BronzeAxeItem::new);
    public static final DeferredItem<Item> BRONZE_HOE = TOOLS.register("bronze_hoe", BronzeHoeItem::new);

    public static final DeferredItem<Item> STEEL_SWORD = TOOLS.register("steel_sword", SteelSwordItem::new);
    public static final DeferredItem<Item> STEEL_PICKAXE = TOOLS.register("steel_pickaxe", SteelPickaxeItem::new);
    public static final DeferredItem<Item> STEEL_SHOVEL = TOOLS.register("steel_shovel", SteelShovelItem::new);
    public static final DeferredItem<Item> STEEL_AXE = TOOLS.register("steel_axe", SteelAxeItem::new);
    public static final DeferredItem<Item> STEEL_HOE = TOOLS.register("steel_hoe", SteelHoeItem::new);

    public static final DeferredItem<Item> RED_STEEL_SWORD = TOOLS.register("red_steel_sword", RedSteelSwordItem::new);
    public static final DeferredItem<Item> RED_STEEL_PICKAXE = TOOLS.register("red_steel_pickaxe", RedSteelPickaxeItem::new);
    public static final DeferredItem<Item> RED_STEEL_SHOVEL = TOOLS.register("red_steel_shovel", RedSteelShovelItem::new);
    public static final DeferredItem<Item> RED_STEEL_AXE = TOOLS.register("red_steel_axe", RedSteelAxeItem::new);
    public static final DeferredItem<Item> RED_STEEL_HOE = TOOLS.register("red_steel_hoe", RedSteelHoeItem::new);

    public static final DeferredItem<Item> MYSTIC_STEEL_SWORD = TOOLS.register("mystic_steel_sword", MysticSteelSwordItem::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_PICKAXE = TOOLS.register("mystic_steel_pickaxe", MysticSteelPickaxeItem::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_SHOVEL = TOOLS.register("mystic_steel_shovel", MysticSteelShovelItem::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_AXE = TOOLS.register("mystic_steel_axe", MysticSteelAxeItem::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_HOE = TOOLS.register("mystic_steel_hoe", MysticSteelHoeItem::new);

    public static final DeferredItem<Item> MYTHIC_SWORD = TOOLS.register("mythic_sword", MythicSwordItem::new);
    public static final DeferredItem<Item> MYTHIC_PICKAXE = TOOLS.register("mythic_pickaxe", MythicPickaxeItem::new);
    public static final DeferredItem<Item> MYTHIC_SHOVEL = TOOLS.register("mythic_shovel", MythicShovelItem::new);
    public static final DeferredItem<Item> MYTHIC_AXE = TOOLS.register("mythic_axe", MythicAxeItem::new);
    public static final DeferredItem<Item> MYTHIC_HOE = TOOLS.register("mythic_hoe", MythicHoeItem::new);
    //Armor
    public static final DeferredItem<ArmorItem> TIN_HELMET =ITEMS.register("tin_helmet", TinHelmetItem::new);
    public static final DeferredItem<ArmorItem> TIN_CHESTPLATE =ITEMS.register("tin_chestplate", TinChestplateItem::new);
    public static final DeferredItem<ArmorItem> TIN_LEGGINGS =ITEMS.register("tin_leggings", TinLeggingsItem::new);
    public static final DeferredItem<ArmorItem> TIN_BOOTS =ITEMS.register("tin_boots", TinBootsItem::new);
    public static final DeferredItem<ArmorItem> BRONZE_HELMET =ITEMS.register("bronze_helmet", BronzeHelmetItem::new);
    public static final DeferredItem<ArmorItem> BRONZE_CHESTPLATE =ITEMS.register("bronze_chestplate", BronzeChestplateItem::new);
    public static final DeferredItem<ArmorItem> BRONZE_LEGGINGS =ITEMS.register("bronze_leggings", BronzeLeggingsItem::new);
    public static final DeferredItem<ArmorItem> BRONZE_BOOTS =ITEMS.register("bronze_boots", BronzeBootsItem::new);
    public static final DeferredItem<ArmorItem> STEEL_HELMET =ITEMS.register("steel_helmet", SteelHelmetItem::new);
    public static final DeferredItem<ArmorItem> STEEL_CHESTPLATE =ITEMS.register("steel_chestplate", SteelChestplateItem::new);
    public static final DeferredItem<ArmorItem> STEEL_LEGGINGS =ITEMS.register("steel_leggings", SteelLeggingsItem::new);
    public static final DeferredItem<ArmorItem> STEEL_BOOTS =ITEMS.register("steel_boots", SteelBootsItem::new);
    public static final DeferredItem<ArmorItem> RED_STEEL_HELMET =ITEMS.register("red_steel_helmet", RedSteelHelmetItem::new);
    public static final DeferredItem<ArmorItem> RED_STEEL_CHESTPLATE =ITEMS.register("red_steel_chestplate", RedSteelChestplateItem::new);
    public static final DeferredItem<ArmorItem> RED_STEEL_LEGGINGS =ITEMS.register("red_steel_leggings", RedSteelLeggingsItem::new);
    public static final DeferredItem<ArmorItem> RED_STEEL_BOOTS =ITEMS.register("red_steel_boots", RedSteelBootsItem::new);
    public static final DeferredItem<ArmorItem> MYSTIC_STEEL_HELMET =ITEMS.register("mystic_steel_helmet", MysticSteelHelmetItem::new);
    public static final DeferredItem<ArmorItem> MYSTIC_STEEL_CHESTPLATE =ITEMS.register("mystic_steel_chestplate", MysticSteelChestplateItem::new);
    public static final DeferredItem<ArmorItem> MYSTIC_STEEL_LEGGINGS =ITEMS.register("mystic_steel_leggings", MysticSteelLeggingsItem::new);
    public static final DeferredItem<ArmorItem> MYSTIC_STEEL_BOOTS =ITEMS.register("mystic_steel_boots", MysticSteelBootsItem::new);
    public static final DeferredItem<ArmorItem> MYTHIC_MYSTIC_HELMET =ITEMS.register("mythic_mystic_helmet", MythicMysticHelmetItem::new);
    public static final DeferredItem<ArmorItem> MYTHIC_MYSTIC_CHESTPLATE =ITEMS.register("mythic_mystic_chestplate", MythicMysticChestplateItem::new);
    public static final DeferredItem<ArmorItem> MYTHIC_MYSTIC_LEGGINGS =ITEMS.register("mythic_mystic_leggings", MythicMysticLeggingsItem::new);
    public static final DeferredItem<ArmorItem> MYTHIC_MYSTIC_BOOTS =ITEMS.register("mythic_mystic_boots", MythicMysticBootsItem::new);

    //Seeds
    public static final DeferredItem<Item> CHILLI_SEEDS = ITEMS.register("chilli_seeds", () -> new ItemNameBlockItem(BlockRegister.CHILLI_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> LETTUCE_SEEDS = ITEMS.register("lettuce_seeds", () -> new ItemNameBlockItem(BlockRegister.LETTUCE_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> PINEAPPLE_SEEDS = ITEMS.register("pineapple_seeds", () -> new ItemNameBlockItem(BlockRegister.PINEAPPLE_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> RICE_SEEDS = ITEMS.register("rice_seeds", () -> new ItemNameBlockItem(BlockRegister.RICE_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> TOMATO_SEEDS = ITEMS.register("tomato_seeds",() -> new ItemNameBlockItem(BlockRegister.TOMATO_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> PEPPER_SEEDS = ITEMS.register("pepper_seeds", () -> new ItemNameBlockItem(BlockRegister.PEPPER_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> CORN_SEEDS = ITEMS.register("corn_seeds", () -> new ItemNameBlockItem(BlockRegister.CORN_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> COFFEE_BEAN_SEEDS = ITEMS.register("coffee_bean_seeds", () -> new ItemNameBlockItem(BlockRegister.COFFEE_BUSH.get(), new Item.Properties()){
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.coffee_bean_seeds.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    });
    //Foods
    public static final DeferredItem<Item> ORANGE = ITEMS.register("orange", OrangeiItem::new);
    public static final DeferredItem<Item> COFFEE_BEAN = ITEMS.register("coffee_bean", CoffeeBeanItem::new);
    public static final DeferredItem<Item> CHILLI = ITEMS.register("chilli", ChilliItem::new);
    public static final DeferredItem<Item> LETTUCE = ITEMS.register("lettuce", LettuceItem::new);
    public static final DeferredItem<Item> PINEAPPLE = ITEMS.register("pineapple", PineappleItem::new);
    public static final DeferredItem<Item> RICE = ITEMS.register("rice", RiceItem::new);
    public static final DeferredItem<Item> TOMATO = ITEMS.register("tomato", TomatoItem::new);
    public static final DeferredItem<Item> PEPPER = ITEMS.register("pepper", PepperItem::new);
    public static final DeferredItem<Item> BACON = ITEMS.register("bacon", BaconItem::new);
    public static final DeferredItem<Item> BLT_SANDWICH = ITEMS.register("blt_sandwich", BltSandwichItem::new);
    public static final DeferredItem<Item> CHEESE = ITEMS.register("cheese", CheeseItem::new);
    public static final DeferredItem<Item> CHICKEN_PASTA_BAKE = ITEMS.register("chicken_pasta_bake", ChickenPastaBakeItem::new);
    public static final DeferredItem<Item> CHICKEN_SALT = ITEMS.register("chicken_salt", ChickenSaltItem::new);
    public static final DeferredItem<Item> COOKED_CHICKEN_BREAST = ITEMS.register("cooked_chicken_breast", CookedChickenBreastItem::new);
    public static final DeferredItem<Item> RAW_CHICKEN_BREAST = ITEMS.register("raw_chicken_breast", RawChickenBreastItem::new);
    public static final DeferredItem<Item> CHICKEN_SANDWICH = ITEMS.register("chicken_sandwich", ChickenSandwichItem::new);
    public static final DeferredItem<Item> CHICKEN_SCHNITZEL = ITEMS.register("chicken_schnitzel", ChickenSchnitzelItem::new);
    public static final DeferredItem<Item> CHOCOLATE_BAR = ITEMS.register("chocolate_bar", ChocolateBarItem::new);
    public static final DeferredItem<Item> FLOUR = ITEMS.register("flour", FlourItem::new);
    public static final DeferredItem<Item> FRIES = ITEMS.register("fries", FriesItem::new);
    public static final DeferredItem<Item> HAM = ITEMS.register("ham", HamItem::new);
    public static final DeferredItem<Item> HAMBURGER = ITEMS.register("hamburger", HamburgerItem::new);
    public static final DeferredItem<Item> HAMBURGER_WITH_CHEESE = ITEMS.register("hamburger_with_cheese", HamburgerWithCheeseItem::new);
    public static final DeferredItem<Item> HARD_TACO = ITEMS.register("hard_taco", HardTacoItem::new);
    public static final DeferredItem<Item> MAYO = ITEMS.register("mayo", MayoItem::new);
    public static final DeferredItem<Item> PASTA = ITEMS.register("pasta", PastaItem::new);
    public static final DeferredItem<Item> CORN = ITEMS.register("corn", CornItem::new);
    public static final DeferredItem<Item> RAW_CHICKEN_SCHNITZEL = ITEMS.register("raw_chicken_schnitzel", RawChickenSchnitzelItem::new);
    public static final DeferredItem<Item> RAW_FRIES = ITEMS.register("raw_fries", RawFriesItem::new);
    public static final DeferredItem<Item> SALT = ITEMS.register("salt", SaltItem::new);
    public static final DeferredItem<Item> SHREDDED_CHEESE = ITEMS.register("shredded_cheese", ShreddedCheeseItem::new);
    public static final DeferredItem<Item> SOFT_TACO = ITEMS.register("soft_taco", SoftTacoItem::new);
    public static final DeferredItem<Item> SPAGHETTI = ITEMS.register("spaghetti", SpaghettiItem::new);
    public static final DeferredItem<Item> TORTILLA = ITEMS.register("tortilla", TortillaItem::new);
    public static final DeferredItem<Item> TACO_SHELL = ITEMS.register("taco_shell", TacoShellItem::new);
    public static final DeferredItem<Item> SPAGHETTI_AND_MEATBALLS = ITEMS.register("spaghetti_and_meatballs", SpaghettiAndMeatballsItem::new);
    public static final DeferredItem<Item> CHILLI_CON_CARNE_WITH_RICE = ITEMS.register("chilli_con_carne_with_rice", ChilliConCarneWithRiceItem::new);
    public static final DeferredItem<Item> MYSTIC_APPLE = ITEMS.register("mystic_apple", MysticAppleItem::new);
    public static final DeferredItem<Item> ENCHANTED_MYSTIC_APPLE = ITEMS.register("enchanted_mystic_apple", EnchantedMysticAppleItem::new);
    public static final DeferredItem<Item> MYSTIC_CARROT = ITEMS.register("mystic_carrot", MysticCarrotItem::new);
    //Drinks
    public static final DeferredItem<Item> MINECRAFT_DEW = ITEMS.register("minecraft_dew", MinecraftDewItem::new);
    public static final DeferredItem<Item> MANTA = ITEMS.register("manta", MantaItem::new);
    public static final DeferredItem<Item> HOT_CHOCOLATE = ITEMS.register("hot_chocolate", HotChocolateItem::new);
    public static final DeferredItem<Item> ICED_CHOCOLATE = ITEMS.register("iced_chocolate", IcedChocolateItem::new);
    public static final DeferredItem<Item> HOT_MOCHA = ITEMS.register("hot_mocha", HotMochaItem::new);
    public static final DeferredItem<Item> ICED_MOCHA = ITEMS.register("iced_mocha", IcedMochaItem::new);
    public static final DeferredItem<Item> HOT_COFFEE = ITEMS.register("hot_coffee", HotCoffeeItem::new);
    public static final DeferredItem<Item> ICED_COFFEE = ITEMS.register("iced_coffee", IcedCoffeeItem::new);
    //Curios
    public static final DeferredItem<Item> MYSTIC_FLIGHT_RING = ITEMS.register("mystic_flight_ring", MysticFlightRing::new);

    //KitchenWare
    public static final DeferredItem<Item> MIXING_BOWL = ITEMS.register("mixing_bowl", MixingBowlItem::new);
    //Trims
    public static final DeferredItem<Item> MYSTIC_SMITHING_TEMPLATE = ITEMS.register("mystic_armor_trim_smithing_template",
            () -> SmithingTemplateItem.createArmorTrimTemplate(ResourceLocation.fromNamespaceAndPath(MOD_ID, "mystic")));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        BOWS.register(eventBus);
        ARMORS.register(eventBus);
        TOOLS.register(eventBus);
    }
}
