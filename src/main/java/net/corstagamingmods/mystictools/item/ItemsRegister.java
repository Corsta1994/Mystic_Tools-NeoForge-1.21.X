package net.corstagamingmods.mystictools.item;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.corstagamingmods.mystictools.config.ArmorConfig;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.config.ToolsConfig;
import net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem;
import net.corstagamingmods.mystictools.item.armors.mystic_steel.*;
import net.corstagamingmods.mystictools.item.armors.red_steel.*;
import net.corstagamingmods.mystictools.item.armors.bronze.BronzeBootsItem;
import net.corstagamingmods.mystictools.item.armors.bronze.BronzeChestplateItem;
import net.corstagamingmods.mystictools.item.armors.bronze.BronzeHelmetItem;
import net.corstagamingmods.mystictools.item.armors.bronze.BronzeLeggingsItem;
import net.corstagamingmods.mystictools.item.armors.steel.SteelBootsItem;
import net.corstagamingmods.mystictools.item.armors.steel.SteelChestplateItem;
import net.corstagamingmods.mystictools.item.armors.steel.SteelHelmetItem;
import net.corstagamingmods.mystictools.item.armors.steel.SteelLeggingsItem;
import net.corstagamingmods.mystictools.item.armors.tin.TinBootsItem;
import net.corstagamingmods.mystictools.item.armors.tin.TinChestplateItem;
import net.corstagamingmods.mystictools.item.armors.tin.TinHelmetItem;
import net.corstagamingmods.mystictools.item.armors.tin.TinLeggingsItem;
import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.corstagamingmods.mystictools.item.custom.*;
import net.corstagamingmods.mystictools.item.foods.*;
import net.corstagamingmods.mystictools.item.foods.kitchenware.MixingBowlItem;
import net.corstagamingmods.mystictools.item.materials.*;
import net.corstagamingmods.mystictools.item.materials.dusts.*;
import net.corstagamingmods.mystictools.item.materials.ingots.*;
import net.corstagamingmods.mystictools.item.materials.nuggets.*;
import net.corstagamingmods.mystictools.item.materials.rare.MysticDiamondItem;
import net.corstagamingmods.mystictools.item.materials.rare.MysticDustItem;
import net.corstagamingmods.mystictools.item.materials.rare.MysticGemItem;
import net.corstagamingmods.mystictools.item.materials.rare.RedCoalItem;
import net.corstagamingmods.mystictools.item.materials.raw.*;
import net.corstagamingmods.mystictools.item.music_discs.BlankDisc;
import net.corstagamingmods.mystictools.item.music_discs.FragmentDisc;
import net.corstagamingmods.mystictools.item.music_discs.ThePartyNextDoorDisc;
import net.corstagamingmods.mystictools.item.tools.bronze.BronzeAxeItem;
import net.corstagamingmods.mystictools.item.tools.bronze.BronzeHoeItem;
import net.corstagamingmods.mystictools.item.tools.bronze.BronzePickaxeItem;
import net.corstagamingmods.mystictools.item.tools.bronze.BronzeShovelItem;
import net.corstagamingmods.mystictools.item.tools.steel.SteelAxeItem;
import net.corstagamingmods.mystictools.item.tools.steel.SteelHoeItem;
import net.corstagamingmods.mystictools.item.tools.steel.SteelPickaxeItem;
import net.corstagamingmods.mystictools.item.tools.steel.SteelShovelItem;
import net.corstagamingmods.mystictools.item.tools.tin.TinAxeItem;
import net.corstagamingmods.mystictools.item.tools.tin.TinHoeItem;
import net.corstagamingmods.mystictools.item.tools.tin.TinPickaxeItem;
import net.corstagamingmods.mystictools.item.tools.tin.TinShovelItem;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.item.upgrades.PipeUpgradeItem;
import net.corstagamingmods.mystictools.item.weapons.bronze.BronzeSwordItem;
import net.corstagamingmods.mystictools.item.weapons.ranged.CustomBowItem;
import net.corstagamingmods.mystictools.item.weapons.steel.SteelSwordItem;
import net.corstagamingmods.mystictools.item.weapons.tin.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Unbreakable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

import static net.corstagamingmods.mystictools.MysticTools.MOD_ID;

public class ItemsRegister {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister.Items BOWS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister.Items CROSSBOWS = DeferredRegister.createItems(MOD_ID);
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
    public static final DeferredItem<Item> RED_COAL_NUGGET = ITEMS.register("red_coal_nugget", RedCoalNuggetItem::new);
    public static final DeferredItem<Item> RED_COAL_CHUNK = ITEMS.register("red_coal_chunk", RedCoalChunkItem::new);
    public static final DeferredItem<Item> COAL_NUGGET = ITEMS.register("coal_nugget", CoalNuggetItem::new);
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
    public static final DeferredItem<Item> RED_STEEL_TEMPLATE = ITEMS.register("red_steel_template", RedSteelTemplate::new);
    public static final DeferredItem<Item> MYSTIC_STEEL_TEMPLATE = ITEMS.register("mystic_steel_template", MysticSteelTemplate::new);
    public static final DeferredItem<Item> MYTHIC_MYSTIC_TEMPLATE = ITEMS.register("mythic_mystic_template", MysticSteelTemplate::new);
    public static final DeferredItem<Item> MYTHIC_MYSTIC_ARMOR_ITEM = ITEMS.register("mythic_mystic_armor_item", MythicMysticArmorItem::new);
    public static final DeferredItem<Item> MYTHIC_MYSTIC_TOOL_ITEM = ITEMS.register("mythic_mystic_tool_item", MythicMysticToolItem::new);
    public static final DeferredItem<Item> EXPERIENCE_ITEM = ITEMS.register("experience_item", RawExperienceItem::new);
    public static final DeferredItem<Item> CARBON_BLOB = ITEMS.register("carbon_blob", CarbonBlobItem::new);
    //Music
    public static final DeferredItem<Item> THE_PARTY_NEXT_DOOR_MUSIC_DISC = ITEMS.register("the_party_next_door_music_disc", ThePartyNextDoorDisc::new);
    public static final DeferredItem<Item> BLANK_DISC = ITEMS.register("blank_disc", BlankDisc::new);
    public static final DeferredItem<Item> DISC_FRAGMENT = ITEMS.register("disc_fragment", FragmentDisc::new);
    public static final DeferredItem<Item> SOUND_LINKER = ITEMS.register("sound_linker",
            () -> new net.corstagamingmods.mystictools.item.custom.SoundLinkerItem(new Item.Properties()));

    public static final DeferredItem<Item> KIT_CHARM = ITEMS.register("kit_charm",
            () -> new net.corstagamingmods.mystictools.item.custom.KitCharmItem(new Item.Properties()));

    //Tools and Weapons
    public static final DeferredItem<Item> REINFORCED_BOW = BOWS.register("bow_reinforced",
            () -> new CustomBowItem(
                    new Item.Properties().durability(650).fireResistant().rarity(Rarity.UNCOMMON),
                    ToolsConfig.REINFORCED_BOW_DAMAGE::get,
                    ToolsConfig.REINFORCED_BOW_DRAW_TICKS::get,
                    ToolsConfig.REINFORCED_BOW_GRAVITY::get,
                    ToolsConfig.REINFORCED_BOW_ZOOM::get,
                    ToolsConfig.REINFORCED_BOW_INFINITE_AMMO::get,
                    ToolsConfig.REINFORCED_BOW_CONSUME_SPECIAL_ARROWS::get,
                    3.15F // Slightly faster arrow speed than vanilla 3.0F
            ));
    public static final DeferredItem<Item> MYSTIC_BOW = BOWS.register("bow_mystic",
            () -> new CustomBowItem(
                    new Item.Properties().durability(1250).fireResistant().rarity(Rarity.RARE),
                    ToolsConfig.MYSTIC_BOW_DAMAGE::get,
                    ToolsConfig.MYSTIC_BOW_DRAW_TICKS::get,
                    ToolsConfig.MYSTIC_BOW_GRAVITY::get,
                    ToolsConfig.MYSTIC_BOW_ZOOM::get,
                    ToolsConfig.MYSTIC_BOW_INFINITE_AMMO::get,
                    ToolsConfig.MYSTIC_BOW_CONSUME_SPECIAL_ARROWS::get,
                    3.4F
            ));
    public static final DeferredItem<Item> MYTHIC_BOW = BOWS.register("bow_mythic",
            () -> new CustomBowItem(
                    new Item.Properties().durability(2500).fireResistant().rarity(Rarity.EPIC).component(DataComponents.UNBREAKABLE, new Unbreakable(false)),
                    ToolsConfig.MYTHIC_BOW_DAMAGE::get,
                    ToolsConfig.MYTHIC_BOW_DRAW_TICKS::get,
                    ToolsConfig.MYTHIC_BOW_GRAVITY::get,
                    ToolsConfig.MYTHIC_BOW_ZOOM::get,
                    ToolsConfig.MYTHIC_BOW_INFINITE_AMMO::get,
                    ToolsConfig.MYTHIC_BOW_CONSUME_SPECIAL_ARROWS::get,
                    3.8F
            ));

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
    //Other Tools
public static final DeferredItem<Item> MYSTIC_WRENCH = ITEMS.registerItem("mystic_wrench", MysticWrenchItem::new);
    public static final DeferredItem<Item> BASIC_WARP_LINKER = ITEMS.register("basic_warp_linker",
            () -> new WarpLinkerItem(1, () -> 50_000L, () -> 1_000L, CuriosAndUtilityConfig.WARP_LINKER_T1_MAX_PADS::get, new Item.Properties()));
    public static final DeferredItem<Item> MYSTIC_WARP_LINKER = ITEMS.register("mystic_warp_linker",
            () -> new WarpLinkerItem(2, () -> 250_000L, () -> 5_000L, CuriosAndUtilityConfig.WARP_LINKER_T2_MAX_PADS::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> MYTHIC_WARP_LINKER = ITEMS.register("mythic_warp_linker",
            () -> new WarpLinkerItem(3, () -> 2_000_000L, () -> 25_000L, CuriosAndUtilityConfig.WARP_LINKER_T3_MAX_PADS::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem<Item> WIRELESS_REDSTONE_CONTROLLER = ITEMS.register("wireless_redstone_controller",
            () -> new WirelessRedstoneControllerItem(new Item.Properties()));
    public static final DeferredItem<Item> JUKEBOX_REMOTE = ITEMS.register("jukebox_remote",
            () -> new JukeboxRemoteItem(new Item.Properties()));
    public static final DeferredItem<Item> MYSTIC_TOME = ITEMS.register("mystic_tome",
            () -> new MysticTomeItem(1, () -> 250_000L, () -> 2_500L, CuriosAndUtilityConfig.MYSTIC_TOME_RANGE::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYTHIC_TOME = ITEMS.register("mythic_tome",
            () -> new MysticTomeItem(2, () -> 1_000_000L, () -> 10_000L, CuriosAndUtilityConfig.MYTHIC_TOME_RANGE::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> CELESTIAL_TOME = ITEMS.register("celestial_tome",
            () -> new MysticTomeItem(3, () -> 5_000_000L, () -> 50_000L, CuriosAndUtilityConfig.CELESTIAL_TOME_RANGE::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem<Item> CELESTIAL_PAGE = ITEMS.register("celestial_page",
            () -> new Item(new Item.Properties().stacksTo(10).rarity(Rarity.EPIC)));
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
    // --- Modular FE-Powered Armor Sets (4 Tiers x 4 Pieces) ---
    public static final DeferredItem<ArmorItem> RED_STEEL_HELMET = ITEMS.register("red_steel_helmet",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.RED_STEEL, ArmorItem.Type.HELMET, 1,
                    ArmorConfig.RED_STEEL_ARMOR_CAPACITY::get, ArmorConfig.RED_STEEL_ARMOR_TRANSFER::get, ArmorConfig.RED_STEEL_ARMOR_SLOTS::get,
                    new Item.Properties()));
    public static final DeferredItem<ArmorItem> RED_STEEL_CHESTPLATE = ITEMS.register("red_steel_chestplate",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.RED_STEEL, ArmorItem.Type.CHESTPLATE, 1,
                    ArmorConfig.RED_STEEL_ARMOR_CAPACITY::get, ArmorConfig.RED_STEEL_ARMOR_TRANSFER::get, ArmorConfig.RED_STEEL_ARMOR_SLOTS::get,
                    new Item.Properties()));
    public static final DeferredItem<ArmorItem> RED_STEEL_LEGGINGS = ITEMS.register("red_steel_leggings",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.RED_STEEL, ArmorItem.Type.LEGGINGS, 1,
                    ArmorConfig.RED_STEEL_ARMOR_CAPACITY::get, ArmorConfig.RED_STEEL_ARMOR_TRANSFER::get, ArmorConfig.RED_STEEL_ARMOR_SLOTS::get,
                    new Item.Properties()));
    public static final DeferredItem<ArmorItem> RED_STEEL_BOOTS = ITEMS.register("red_steel_boots",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.RED_STEEL, ArmorItem.Type.BOOTS, 1,
                    ArmorConfig.RED_STEEL_ARMOR_CAPACITY::get, ArmorConfig.RED_STEEL_ARMOR_TRANSFER::get, ArmorConfig.RED_STEEL_ARMOR_SLOTS::get,
                    new Item.Properties()));

    public static final DeferredItem<ArmorItem> MYSTIC_STEEL_HELMET = ITEMS.register("mystic_steel_helmet",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.MYSTIC_STEEL, ArmorItem.Type.HELMET, 2,
                    ArmorConfig.MYSTIC_ARMOR_CAPACITY::get, ArmorConfig.MYSTIC_ARMOR_TRANSFER::get, ArmorConfig.MYSTIC_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<ArmorItem> MYSTIC_STEEL_CHESTPLATE = ITEMS.register("mystic_steel_chestplate",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.MYSTIC_STEEL, ArmorItem.Type.CHESTPLATE, 2,
                    ArmorConfig.MYSTIC_ARMOR_CAPACITY::get, ArmorConfig.MYSTIC_ARMOR_TRANSFER::get, ArmorConfig.MYSTIC_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<ArmorItem> MYSTIC_STEEL_LEGGINGS = ITEMS.register("mystic_steel_leggings",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.MYSTIC_STEEL, ArmorItem.Type.LEGGINGS, 2,
                    ArmorConfig.MYSTIC_ARMOR_CAPACITY::get, ArmorConfig.MYSTIC_ARMOR_TRANSFER::get, ArmorConfig.MYSTIC_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<ArmorItem> MYSTIC_STEEL_BOOTS = ITEMS.register("mystic_steel_boots",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.MYSTIC_STEEL, ArmorItem.Type.BOOTS, 2,
                    ArmorConfig.MYSTIC_ARMOR_CAPACITY::get, ArmorConfig.MYSTIC_ARMOR_TRANSFER::get, ArmorConfig.MYSTIC_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<ArmorItem> MYTHIC_MYSTIC_HELMET = ITEMS.register("mythic_mystic_helmet",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.MYTHIC_MYSTIC, ArmorItem.Type.HELMET, 3,
                    ArmorConfig.MYTHIC_ARMOR_CAPACITY::get, ArmorConfig.MYTHIC_ARMOR_TRANSFER::get, ArmorConfig.MYTHIC_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<ArmorItem> MYTHIC_MYSTIC_CHESTPLATE = ITEMS.register("mythic_mystic_chestplate",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.MYTHIC_MYSTIC, ArmorItem.Type.CHESTPLATE, 3,
                    ArmorConfig.MYTHIC_ARMOR_CAPACITY::get, ArmorConfig.MYTHIC_ARMOR_TRANSFER::get, ArmorConfig.MYTHIC_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<ArmorItem> MYTHIC_MYSTIC_LEGGINGS = ITEMS.register("mythic_mystic_leggings",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.MYTHIC_MYSTIC, ArmorItem.Type.LEGGINGS, 3,
                    ArmorConfig.MYTHIC_ARMOR_CAPACITY::get, ArmorConfig.MYTHIC_ARMOR_TRANSFER::get, ArmorConfig.MYTHIC_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<ArmorItem> MYTHIC_MYSTIC_BOOTS = ITEMS.register("mythic_mystic_boots",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.MYTHIC_MYSTIC, ArmorItem.Type.BOOTS, 3,
                    ArmorConfig.MYTHIC_ARMOR_CAPACITY::get, ArmorConfig.MYTHIC_ARMOR_TRANSFER::get, ArmorConfig.MYTHIC_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.RARE)));

    public static final DeferredItem<ArmorItem> CELESTIAL_HELMET = ITEMS.register("celestial_helmet",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.CELESTIAL, ArmorItem.Type.HELMET, 4,
                    ArmorConfig.CELESTIAL_ARMOR_CAPACITY::get, ArmorConfig.CELESTIAL_ARMOR_TRANSFER::get, ArmorConfig.CELESTIAL_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem<ArmorItem> CELESTIAL_CHESTPLATE = ITEMS.register("celestial_chestplate",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.CELESTIAL, ArmorItem.Type.CHESTPLATE, 4,
                    ArmorConfig.CELESTIAL_ARMOR_CAPACITY::get, ArmorConfig.CELESTIAL_ARMOR_TRANSFER::get, ArmorConfig.CELESTIAL_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem<ArmorItem> CELESTIAL_LEGGINGS = ITEMS.register("celestial_leggings",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.CELESTIAL, ArmorItem.Type.LEGGINGS, 4,
                    ArmorConfig.CELESTIAL_ARMOR_CAPACITY::get, ArmorConfig.CELESTIAL_ARMOR_TRANSFER::get, ArmorConfig.CELESTIAL_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem<ArmorItem> CELESTIAL_BOOTS = ITEMS.register("celestial_boots",
            () -> new net.corstagamingmods.mystictools.item.armor.MysticArmorItem(
                    net.corstagamingmods.mystictools.item.armor.ModArmorMaterials.CELESTIAL, ArmorItem.Type.BOOTS, 4,
                    ArmorConfig.CELESTIAL_ARMOR_CAPACITY::get, ArmorConfig.CELESTIAL_ARMOR_TRANSFER::get, ArmorConfig.CELESTIAL_ARMOR_SLOTS::get,
                    new Item.Properties().rarity(Rarity.EPIC)));

    // --- 15 Modular Armor Upgrade Items ---
    public static final DeferredItem<ArmorUpgradeItem> MODULE_ENERGY_CAPACITY = ITEMS.register("module_energy_capacity",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.ENERGY_CAPACITY, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_SHIELD_CAPACITY = ITEMS.register("module_shield_capacity",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.SHIELD_CAPACITY, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_SHIELD_RECHARGE = ITEMS.register("module_shield_recharge",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.SHIELD_RECHARGE, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_SOLAR_KINETIC = ITEMS.register("module_solar_kinetic",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.SOLAR_KINETIC, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_OPTICS_ABYSSAL = ITEMS.register("module_optics_abyssal",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.OPTICS_ABYSSAL, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_PURIFICATION_VITALITY = ITEMS.register("module_purification_vitality",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.PURIFICATION_VITALITY, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_AUTO_FEED = ITEMS.register("module_auto_feed",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.AUTO_FEED, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_ELYTRA_JET_BOOST = ITEMS.register("module_elytra_jet_boost",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.ELYTRA_JET_BOOST, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_CREATIVE_FLIGHT = ITEMS.register("module_creative_flight",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.CREATIVE_FLIGHT, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_THERMAL_WITHER_CORE = ITEMS.register("module_thermal_wither_core",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.THERMAL_WITHER_CORE, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_MAGNETISM_FORTUNE = ITEMS.register("module_magnetism_fortune",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.MAGNETISM_FORTUNE, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_KINETIC_STRIDE = ITEMS.register("module_kinetic_stride",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.KINETIC_STRIDE, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_COMBAT_POWER = ITEMS.register("module_combat_power",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.COMBAT_POWER, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_SHOCK_ABSORBER = ITEMS.register("module_shock_absorber",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.SHOCK_ABSORBER, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_ELEMENTAL_STRIDER = ITEMS.register("module_elemental_strider",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.ELEMENTAL_STRIDER, new Item.Properties()));
    public static final DeferredItem<ArmorUpgradeItem> MODULE_CELESTIAL_PHASE = ITEMS.register("module_celestial_phase",
            () -> new net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem(
                    ArmorUpgradeItem.ModuleType.CELESTIAL_PHASE, new Item.Properties()));

    //Seeds
    public static final DeferredItem<Item> CHILLI_SEEDS = ITEMS.register("chilli_seeds", () -> new ItemNameBlockItem(BlocksRegister.CHILLI_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> LETTUCE_SEEDS = ITEMS.register("lettuce_seeds", () -> new ItemNameBlockItem(BlocksRegister.LETTUCE_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> PINEAPPLE_SEEDS = ITEMS.register("pineapple_seeds", () -> new ItemNameBlockItem(BlocksRegister.PINEAPPLE_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> RICE_SEEDS = ITEMS.register("rice_seeds", () -> new ItemNameBlockItem(BlocksRegister.RICE_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> TOMATO_SEEDS = ITEMS.register("tomato_seeds",() -> new ItemNameBlockItem(BlocksRegister.TOMATO_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> PEPPER_SEEDS = ITEMS.register("pepper_seeds", () -> new ItemNameBlockItem(BlocksRegister.PEPPER_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> CORN_SEEDS = ITEMS.register("corn_seeds", () -> new ItemNameBlockItem(BlocksRegister.CORN_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> COFFEE_BEAN_SEEDS = ITEMS.register("coffee_bean_seeds", () -> new ItemNameBlockItem(BlocksRegister.COFFEE_BUSH.get(), new Item.Properties()){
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
    //KitchenWare
    public static final DeferredItem<Item> MIXING_BOWL = ITEMS.register("mixing_bowl", MixingBowlItem::new);
    //Trims
    public static final DeferredItem<Item> MYSTIC_SMITHING_TEMPLATE = ITEMS.register("mystic_armor_trim_smithing_template",
            () -> SmithingTemplateItem.createArmorTrimTemplate(ResourceLocation.fromNamespaceAndPath(MOD_ID, "mystic")));
    //Upgrades
    public static final DeferredItem<Item> SPEED_UPGRADE = ITEMS.register("speed_upgrade",
            () -> new MachineUpgradeItem(
                    MachineUpgradeItem.Type.SPEED,
                    0.25, // +25% generation/processing speed per item (up to +200% with 8)
                    "+25% Machine Speed / FE Generation"
            ));

    public static final DeferredItem<Item> EFFICIENCY_UPGRADE = ITEMS.register("efficiency_upgrade",
            () -> new MachineUpgradeItem(
                    MachineUpgradeItem.Type.EFFICIENCY,
                    0.15, // +15% fuel burn time (or -15% FE usage) per item
                    "+15% Fuel Efficiency"
            ));

    public static final DeferredItem<Item> CAPACITY_UPGRADE = ITEMS.register("capacity_upgrade",
            () -> new MachineUpgradeItem(
                    MachineUpgradeItem.Type.CAPACITY,
                    0.50, // +50% internal FE storage capacity per item
                    "+50% Internal Energy Capacity"
            ));
    // Player Charging Crystal Upgrades
    public static final DeferredItem<Item> CROSS_DIMENSION_UPGRADE = ITEMS.register("cross_dimension_upgrade",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final DeferredItem<Item> CHUNK_LOADER_UPGRADE = ITEMS.register("chunk_loader_upgrade",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> RED_STEEL_BATTERY = ITEMS.register("red_steel_battery",
            () -> new BatteryItem(1, CuriosAndUtilityConfig.BATTERY_T1_CAPACITY::get, CuriosAndUtilityConfig.BATTERY_T1_TRANSFER::get, CuriosAndUtilityConfig.BATTERY_T1_UPGRADE_SLOTS::get));

    public static final DeferredItem<Item> MYSTIC_BATTERY = ITEMS.register("mystic_battery",
            () -> new BatteryItem(2, CuriosAndUtilityConfig.BATTERY_T2_CAPACITY::get, CuriosAndUtilityConfig.BATTERY_T2_TRANSFER::get, CuriosAndUtilityConfig.BATTERY_T2_UPGRADE_SLOTS::get));

    public static final DeferredItem<Item> MYTHIC_BATTERY = ITEMS.register("mythic_battery",
            () -> new BatteryItem(3, CuriosAndUtilityConfig.BATTERY_T3_CAPACITY::get, CuriosAndUtilityConfig.BATTERY_T3_TRANSFER::get, CuriosAndUtilityConfig.BATTERY_T3_UPGRADE_SLOTS::get));
    public static final DeferredItem<Item> CREATIVE_BATTERY = ITEMS.register("creative_battery", BatteryItem::creative);

    public static final DeferredItem<Item> PIPE_SPEED_UPGRADE = ITEMS.register("pipe_speed_upgrade",
            () -> new PipeUpgradeItem(PipeUpgradeItem.Type.SPEED));
    public static final DeferredItem<Item> PIPE_REDSTONE_UPGRADE = ITEMS.register("pipe_redstone_upgrade",
            () -> new PipeUpgradeItem(PipeUpgradeItem.Type.REDSTONE));
    public static final DeferredItem<Item> PIPE_FILTER_UPGRADE = ITEMS.register("pipe_filter_upgrade",
            () -> new PipeUpgradeItem(PipeUpgradeItem.Type.FILTER));
    public static final DeferredItem<Item> PIPE_FILTER_EXPANSION_UPGRADE = ITEMS.register("pipe_filter_expansion_upgrade",
            () -> new PipeUpgradeItem(PipeUpgradeItem.Type.FILTER_EXPANSION));
    // Crafting Ingredients & Progression Components
    public static final DeferredItem<Item> BLANK_UPGRADE = ITEMS.register("blank_upgrade",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RESONANCE_COIL = ITEMS.register("resonance_coil",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARCANE_CORE = ITEMS.register("arcane_core",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> BASIC_CAPACITOR = ITEMS.register("basic_capacitor",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_CAPACITOR = ITEMS.register("steel_capacitor",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_CAPACITOR = ITEMS.register("red_steel_capacitor",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_CAPACITOR = ITEMS.register("mystic_capacitor",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> MYTHIC_CAPACITOR = ITEMS.register("mythic_capacitor",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    // Tech & Computer Crafting Components
    public static final DeferredItem<Item> SILICON_WAFER = ITEMS.register("silicon_wafer",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PRINTED_CIRCUIT_BOARD = ITEMS.register("printed_circuit_board",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAM_MODULE = ITEMS.register("ram_module",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SOLID_STATE_DRIVE = ITEMS.register("solid_state_drive",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BASIC_CPU = ITEMS.register("basic_cpu",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ADVANCED_CPU = ITEMS.register("advanced_cpu",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> QUANTUM_CPU = ITEMS.register("quantum_cpu",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    // --- Celestial Starweaver Bow (Tier 4) ---
    public static final DeferredItem<Item> CELESTIAL_BOW = BOWS.register("celestial_bow",
            () -> new CustomBowItem.CelestialBowItem(
                    new Item.Properties().durability(99999).fireResistant().rarity(Rarity.EPIC).component(DataComponents.UNBREAKABLE, new Unbreakable(false))));

    // --- Tier 1: Red-Steel Tools, Weapons & Utility ---
    public static final DeferredItem<Item> RED_STEEL_SWORD = TOOLS.register("red_steel_sword",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticSwordItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.RED_STEEL, 1,
                    ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, ToolsConfig.TOOL_T1_DAMAGE::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_PICKAXE = TOOLS.register("red_steel_pickaxe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticPickaxeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.RED_STEEL, 1,
                    ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, ToolsConfig.TOOL_T1_DAMAGE::get, ToolsConfig.TOOL_T1_SPEED::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_AXE = TOOLS.register("red_steel_axe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticAxeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.RED_STEEL, 1,
                    ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, ToolsConfig.TOOL_T1_DAMAGE::get, ToolsConfig.TOOL_T1_SPEED::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_SHOVEL = TOOLS.register("red_steel_shovel",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticShovelItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.RED_STEEL, 1,
                    ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, ToolsConfig.TOOL_T1_DAMAGE::get, ToolsConfig.TOOL_T1_SPEED::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_HOE = TOOLS.register("red_steel_hoe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticHoeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.RED_STEEL, 1,
                    ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, ToolsConfig.TOOL_T1_SPEED::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_MACE = TOOLS.register("red_steel_mace",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticMaceItem(
                    1, ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, ToolsConfig.TOOL_T1_DAMAGE::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_TRIDENT = TOOLS.register("red_steel_trident",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticTridentItem(
                    1, ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_CROSSBOW = CROSSBOWS.register("red_steel_crossbow",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticCrossbowItem(
                    1, ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_PLASMA_IGNITER = TOOLS.register("red_steel_plasma_igniter",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.PlasmaIgniterItem(
                    1, ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_SHEARS = TOOLS.register("red_steel_shears",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ChromaticShearsItem(
                    1, ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, new Item.Properties()));
    public static final DeferredItem<Item> RED_STEEL_FISHING_ROD = TOOLS.register("red_steel_fishing_rod",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ArcaneAnglerItem(
                    1, ToolsConfig.TOOL_T1_CAPACITY::get, ToolsConfig.TOOL_T1_TRANSFER::get, ToolsConfig.TOOL_T1_SLOTS::get, new Item.Properties()));

    // --- Tier 2: Mystic Steel Tools, Weapons & Utility ---
    public static final DeferredItem<Item> MYSTIC_STEEL_SWORD = TOOLS.register("mystic_steel_sword",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticSwordItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYSTIC_STEEL, 2,
                    ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, ToolsConfig.TOOL_T2_DAMAGE::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_PICKAXE = TOOLS.register("mystic_steel_pickaxe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticPickaxeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYSTIC_STEEL, 2,
                    ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, ToolsConfig.TOOL_T2_DAMAGE::get, ToolsConfig.TOOL_T2_SPEED::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_AXE = TOOLS.register("mystic_steel_axe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticAxeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYSTIC_STEEL, 2,
                    ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, ToolsConfig.TOOL_T2_DAMAGE::get, ToolsConfig.TOOL_T2_SPEED::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_SHOVEL = TOOLS.register("mystic_steel_shovel",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticShovelItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYSTIC_STEEL, 2,
                    ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, ToolsConfig.TOOL_T2_DAMAGE::get, ToolsConfig.TOOL_T2_SPEED::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_HOE = TOOLS.register("mystic_steel_hoe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticHoeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYSTIC_STEEL, 2,
                    ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, ToolsConfig.TOOL_T2_SPEED::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_MACE = TOOLS.register("mystic_steel_mace",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticMaceItem(
                    2, ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, ToolsConfig.TOOL_T2_DAMAGE::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_TRIDENT = TOOLS.register("mystic_steel_trident",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticTridentItem(
                    2, ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_CROSSBOW = CROSSBOWS.register("mystic_steel_crossbow",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticCrossbowItem(
                    2, ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_PLASMA_IGNITER = TOOLS.register("mystic_steel_plasma_igniter",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.PlasmaIgniterItem(
                    2, ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_SHEARS = TOOLS.register("mystic_steel_shears",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ChromaticShearsItem(
                    2, ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> MYSTIC_STEEL_FISHING_ROD = TOOLS.register("mystic_steel_fishing_rod",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ArcaneAnglerItem(
                    2, ToolsConfig.TOOL_T2_CAPACITY::get, ToolsConfig.TOOL_T2_TRANSFER::get, ToolsConfig.TOOL_T2_SLOTS::get, new Item.Properties().rarity(Rarity.UNCOMMON)));
    // --- Tier 3: Mythic Tools, Weapons, Utility & Omni-Breaker Paxel ---
    public static final DeferredItem MYTHIC_SWORD = TOOLS.register("mythic_sword",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticSwordItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYTHIC, 3,
                    ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, ToolsConfig.TOOL_T3_DAMAGE::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_PICKAXE = TOOLS.register("mythic_pickaxe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticPickaxeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYTHIC, 3,
                    ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, ToolsConfig.TOOL_T3_DAMAGE::get, ToolsConfig.TOOL_T3_SPEED::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_AXE = TOOLS.register("mythic_axe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticAxeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYTHIC, 3,
                    ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, ToolsConfig.TOOL_T3_DAMAGE::get, ToolsConfig.TOOL_T3_SPEED::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_SHOVEL = TOOLS.register("mythic_shovel",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticShovelItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYTHIC, 3,
                    ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, ToolsConfig.TOOL_T3_DAMAGE::get, ToolsConfig.TOOL_T3_SPEED::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_HOE = TOOLS.register("mythic_hoe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticHoeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYTHIC, 3,
                    ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, ToolsConfig.TOOL_T3_SPEED::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_PAXEL = TOOLS.register("mythic_paxel",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticOmniBreakerItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.MYTHIC, 3,
                    ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, ToolsConfig.TOOL_T3_DAMAGE::get, ToolsConfig.TOOL_T3_SPEED::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_MACE = TOOLS.register("mythic_mace",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticMaceItem(
                    3, ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, ToolsConfig.TOOL_T3_DAMAGE::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_TRIDENT = TOOLS.register("mythic_trident",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticTridentItem(
                    3, ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_CROSSBOW = CROSSBOWS.register("mythic_crossbow",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticCrossbowItem(
                    3, ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_PLASMA_IGNITER = TOOLS.register("mythic_plasma_igniter",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.PlasmaIgniterItem(
                    3, ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_SHEARS = TOOLS.register("mythic_shears",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ChromaticShearsItem(
                    3, ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MYTHIC_FISHING_ROD = TOOLS.register("mythic_fishing_rod",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ArcaneAnglerItem(
                    3, ToolsConfig.TOOL_T3_CAPACITY::get, ToolsConfig.TOOL_T3_TRANSFER::get, ToolsConfig.TOOL_T3_SLOTS::get, new Item.Properties().rarity(Rarity.RARE)));
    // --- Tier 4: Celestial End-Game Weapons, Tools & Utility ---
    public static final DeferredItem CELESTIAL_SWORD = TOOLS.register("celestial_sword",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticSwordItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.CELESTIAL, 4,
                    ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, ToolsConfig.TOOL_T4_DAMAGE::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_PICKAXE = TOOLS.register("celestial_pickaxe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticPickaxeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.CELESTIAL, 4,
                    ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, ToolsConfig.TOOL_T4_DAMAGE::get, ToolsConfig.TOOL_T4_SPEED::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_AXE = TOOLS.register("celestial_axe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticAxeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.CELESTIAL, 4,
                    ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, ToolsConfig.TOOL_T4_DAMAGE::get, ToolsConfig.TOOL_T4_SPEED::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_SHOVEL = TOOLS.register("celestial_shovel",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticShovelItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.CELESTIAL, 4,
                    ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, ToolsConfig.TOOL_T4_DAMAGE::get, ToolsConfig.TOOL_T4_SPEED::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_HOE = TOOLS.register("celestial_hoe",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticHoeItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.CELESTIAL, 4,
                    ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, ToolsConfig.TOOL_T4_SPEED::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_PAXEL = TOOLS.register("celestial_paxel",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticHarvestTools.MysticOmniBreakerItem(
                    net.corstagamingmods.mystictools.util.MysticMythicToolTiers.CELESTIAL, 4,
                    ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, ToolsConfig.TOOL_T4_DAMAGE::get, ToolsConfig.TOOL_T4_SPEED::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_MACE = TOOLS.register("celestial_mace",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticMaceItem(
                    4, ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, ToolsConfig.TOOL_T4_DAMAGE::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_TRIDENT = TOOLS.register("celestial_trident",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticTridentItem(
                    4, ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_CROSSBOW = CROSSBOWS.register("celestial_crossbow",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticCombatWeapons.MysticCrossbowItem(
                    4, ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_PLASMA_IGNITER = TOOLS.register("celestial_plasma_igniter",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.PlasmaIgniterItem(
                    4, ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_SHEARS = TOOLS.register("celestial_shears",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ChromaticShearsItem(
                    4, ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem CELESTIAL_FISHING_ROD = TOOLS.register("celestial_fishing_rod",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ArcaneAnglerItem(
                    4, ToolsConfig.TOOL_T4_CAPACITY::get, ToolsConfig.TOOL_T4_TRANSFER::get, ToolsConfig.TOOL_T4_SLOTS::get, new Item.Properties().rarity(Rarity.EPIC)));
    // --- Spatial Builder's Wand & Transmutation Exchange Wand ---
    public static final DeferredItem BUILDERS_WAND = TOOLS.register("builders_wand",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticBuildersWandItem(false, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem EXCHANGE_WAND = TOOLS.register("exchange_wand",
            () -> new net.corstagamingmods.mystictools.item.tool.MysticBuildersWandItem(true, new Item.Properties().rarity(Rarity.RARE)));
    // --- 9 Modular Tool & Weapon Upgrade Items ---
    public static final DeferredItem MODULE_OVERCLOCK_EFFICIENCY = ITEMS.register("module_overclock_efficiency",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.OVERCLOCK_EFFICIENCY, new Item.Properties()));
    public static final DeferredItem MODULE_SHARPNESS_POWER = ITEMS.register("module_sharpness_power",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.SHARPNESS_POWER, new Item.Properties()));
    public static final DeferredItem MODULE_AREA_EXCAVATION = ITEMS.register("module_area_excavation",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.AREA_EXCAVATION, new Item.Properties()));
    public static final DeferredItem MODULE_VEIN_TIMBER = ITEMS.register("module_vein_timber",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.VEIN_TIMBER, new Item.Properties()));
    public static final DeferredItem MODULE_SMELT_FORTUNE = ITEMS.register("module_smelt_fortune",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.SMELT_FORTUNE, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem MODULE_MAGNET_VOID = ITEMS.register("module_magnet_void",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.MAGNET_VOID, new Item.Properties()));
    public static final DeferredItem MODULE_CLEAVE_LOOTING = ITEMS.register("module_cleave_looting",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.CLEAVE_LOOTING, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem MODULE_THUNDER_RIPTIDE = ITEMS.register("module_thunder_riptide",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.THUNDER_RIPTIDE, new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem MODULE_INFINITY_VOLLEY = ITEMS.register("module_infinity_volley",
            () -> new net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem(
                    net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType.INFINITY_VOLLEY, new Item.Properties().rarity(Rarity.RARE)));

    static {
        CuriosCompat.init();
    }
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        BOWS.register(eventBus);
        CROSSBOWS.register(eventBus);
        ARMORS.register(eventBus);
        TOOLS.register(eventBus);
    }
}
