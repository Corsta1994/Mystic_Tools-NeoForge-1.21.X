package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.util.ModTags;
import net.corstagamingmods.mystictools.util.MysticTagRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class MysticItemTagProvider extends ItemTagsProvider {
    public MysticItemTagProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider, BlockTagsProvider blockTags, ExistingFileHelper helper) {
        super(packOutput, lookupProvider, blockTags.contentsGetter(), MysticTools.MOD_ID, helper);
    }
    // Tin
    public static final TagKey<Item> RAW_TIN = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "raw_materials/tin"));
    public static final TagKey<Item> TIN_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/tin"));
    public static final TagKey<Item> TIN_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nuggets/tin"));
    public static final TagKey<Item> TIN_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/tin"));
    public static final TagKey<Item> TIN_ORE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ores/tin"));

    // Vanilla & Gem Dusts
    public static final TagKey<Item> IRON_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/iron"));
    public static final TagKey<Item> GOLD_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/gold"));
    public static final TagKey<Item> COPPER_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/copper"));
    public static final TagKey<Item> DIAMOND_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/diamond"));
    public static final TagKey<Item> EMERALD_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/emerald"));
    public static final TagKey<Item> NETHERRITE__DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/netherrite"));

    // Coal & Red Coal
    public static final TagKey<Item> COAL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/coal"));
    public static final TagKey<Item> COAL_NUGGET_FUELS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fuels/coal_nugget"));
    public static final TagKey<Item> COAL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tiny_coal"));
    public static final TagKey<Item> COAL_NUGGET_2 = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tiny_coal/coal"));
    public static final TagKey<Item> COAL_NUGGET_3 = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("actuallyadditions", "tiny_coals"));

    public static final TagKey<Item> RED_COAL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tiny_red_coal"));
    public static final TagKey<Item> RED_COAL_NUGGET_2 = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tiny_red_coal/red_coal"));
    public static final TagKey<Item> RED_COAL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/red_coal"));
    public static final TagKey<Item> RED_COAL_ORE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ores/red_coal"));
    public static final TagKey<Item> RED_COAL = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "raw_materials/red_coal"));
    public static final TagKey<Item> RED_COAL_CHUNK = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "chunks/red_coal"));
    public static final TagKey<Item> RED_COAL_FUELS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fuels/red_coal"));
    public static final TagKey<Item> RED_COAL_CHUNK_FUELS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fuels/red_coal_chunk"));
    public static final TagKey<Item> RED_COAL_NUGGET_FUELS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fuels/red_coal_nugget"));

    // Bronze, Steel, Red Steel & Mystic Steel
    public static final TagKey<Item> BRONZE_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/bronze"));
    public static final TagKey<Item> BRONZE_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nuggets/bronze"));
    public static final TagKey<Item> BRONZE_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/bronze"));

    public static final TagKey<Item> STEEL_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/steel"));
    public static final TagKey<Item> STEEL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nuggets/steel"));
    public static final TagKey<Item> STEEL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/steel"));

    public static final TagKey<Item> RED_STEEL_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/red_steel"));
    public static final TagKey<Item> RED_STEEL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nuggets/red_steel"));
    public static final TagKey<Item> RED_STEEL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/red_steel"));

    public static final TagKey<Item> MYSTIC_STEEL_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/mystic_steel"));
    public static final TagKey<Item> MYSTIC_STEEL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nuggets/mystic_steel"));
    public static final TagKey<Item> MYSTIC_STEEL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/mystic_steel"));
    public static final TagKey<Item> MYSTIC_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/mystic"));
    public static final TagKey<Item> MYSTIC_ORE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ores/mystic"));
    public static final TagKey<Item> MYSTIC_GEM = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "gems/mythic_crystal"));

    // Tools & Weapons
    public static final TagKey<Item> TOOLS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools"));
    public static final TagKey<Item> TOOLS_MINING = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/mining_tool"));
    public static final TagKey<Item> BOW = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/bow"));
    public static final TagKey<Item> CROSSBOW = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/crossbow"));
    public static final TagKey<Item> SHEARS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/shear"));
    public static final TagKey<Item> RANGED_WEAPON = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/ranged_weapon"));
    public static final TagKey<Item> MELEE_WEAPON = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/melee_weapon"));
    public static final TagKey<Item> WRENCH = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/wrench"));

    // Misc & Armor Sets
    public static final TagKey<Item> PLUSHIES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "plushie"));
    public static final TagKey<Item> MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "music_discs"));
    public static final TagKey<Item> MYSTIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "music_discs"));
    public static final TagKey<Item> MYSTIC_SAPLINGS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "mystic_saplings"));
    public static final TagKey<Item> PIGLIN = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("minecraft", "piglin_loved"));

    public static final TagKey<Item> TIN_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "tin_armor"));
    public static final TagKey<Item> BRONZE_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "bronze_armor"));
    public static final TagKey<Item> STEEL_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "steel_armor"));
    public static final TagKey<Item> RED_STEEL_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "red_steel_armor"));
    public static final TagKey<Item> MYSTIC_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "mystic_armor"));
    public static final TagKey MYTHIC_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "mythic_armor"));
    public static final TagKey CELESTIAL_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "celestial_armor"));
    @Override
    protected void addTags(HolderLookup.Provider provider) {
// --- 1. Materials, Ingots, Dusts, Nuggets, Gems & Ores ---
        tag(WRENCH).add(ItemsRegister.MYSTIC_WRENCH.get());
        tag(RAW_TIN).add(ItemsRegister.RAW_TIN.get());
        tag(TIN_INGOT).add(ItemsRegister.TIN_INGOT.get());
        tag(TIN_NUGGET).add(ItemsRegister.TIN_NUGGET.get());
        tag(TIN_DUST).add(ItemsRegister.TIN_DUST.get());
        tag(TIN_ORE).add(BlocksRegister.TIN_ORE.asItem(), BlocksRegister.DEEPSLATE_TIN_ORE.asItem());
        tag(IRON_DUST).add(ItemsRegister.IRON_DUST.get());
        tag(GOLD_DUST).add(ItemsRegister.GOLD_DUST.get());
        tag(COPPER_DUST).add(ItemsRegister.COPPER_DUST.get());
        tag(COAL_DUST).add(ItemsRegister.COAL_DUST.get());
        tag(COAL_NUGGET).add(ItemsRegister.COAL_NUGGET.get());
        tag(COAL_NUGGET_2).add(ItemsRegister.COAL_NUGGET.get());
        tag(COAL_NUGGET_3).add(ItemsRegister.COAL_NUGGET.get());
        tag(COAL_NUGGET_FUELS).add(ItemsRegister.COAL_NUGGET.get());
        tag(RED_COAL).add(ItemsRegister.RED_COAL.get());
        tag(RED_COAL_DUST).add(ItemsRegister.RED_COAL_DUST.get());
        tag(RED_COAL_NUGGET).add(ItemsRegister.RED_COAL_NUGGET.get());
        tag(RED_COAL_NUGGET_2).add(ItemsRegister.RED_COAL_NUGGET.get());
        tag(RED_COAL_CHUNK).add(ItemsRegister.RED_COAL_CHUNK.get());
        tag(RED_COAL_ORE).add(BlocksRegister.RED_COAL_ORE.asItem(), BlocksRegister.DEEPSLATE_RED_COAL_ORE.asItem());
        tag(RED_COAL_FUELS).add(ItemsRegister.RED_COAL.get(), BlocksRegister.RED_COAL_BLOCK.asItem());
        tag(RED_COAL_CHUNK_FUELS).add(ItemsRegister.RED_COAL_CHUNK.get());
        tag(RED_COAL_NUGGET_FUELS).add(ItemsRegister.RED_COAL_NUGGET.get());
        tag(BRONZE_INGOT).add(ItemsRegister.BRONZE_INGOT.get());
        tag(BRONZE_NUGGET).add(ItemsRegister.BRONZE_NUGGET.get());
        tag(BRONZE_DUST).add(ItemsRegister.BRONZE_DUST.get());
        tag(STEEL_INGOT).add(ItemsRegister.STEEL_INGOT.get());
        tag(STEEL_NUGGET).add(ItemsRegister.STEEL_NUGGET.get());
        tag(STEEL_DUST).add(ItemsRegister.STEEL_DUST.get());
        tag(RED_STEEL_INGOT).add(ItemsRegister.RED_STEEL_INGOT.get());
        tag(RED_STEEL_NUGGET).add(ItemsRegister.RED_STEEL_NUGGET.get());
        tag(RED_STEEL_DUST).add(ItemsRegister.RED_STEEL_DUST.get());
        tag(MYSTIC_STEEL_INGOT).add(ItemsRegister.MYSTIC_STEEL_INGOT.get());
        tag(MYSTIC_STEEL_NUGGET).add(ItemsRegister.MYSTIC_STEEL_NUGGET.get());
        tag(MYSTIC_STEEL_DUST).add(ItemsRegister.MYSTIC_STEEL_DUST.get());
        tag(MYSTIC_DUST).add(ItemsRegister.MYSTIC_DUST.get());
        tag(MYSTIC_ORE).add(BlocksRegister.NETHER_MYSTIC_ORE.asItem(), BlocksRegister.END_MYSTIC_ORE.asItem());
        tag(MYSTIC_GEM).add(ItemsRegister.MYSTIC_GEM.get());
        tag(Tags.Items.RAW_MATERIALS).add(ItemsRegister.RAW_TIN.get(), ItemsRegister.RED_COAL.get());
        tag(Tags.Items.DUSTS).add(
                ItemsRegister.TIN_DUST.get(), ItemsRegister.BRONZE_DUST.get(),
                ItemsRegister.STEEL_DUST.get(), ItemsRegister.RED_STEEL_DUST.get(), ItemsRegister.MYSTIC_STEEL_DUST.get(),
                ItemsRegister.RED_COAL_DUST.get(), ItemsRegister.MYSTIC_DUST.get(),
                ItemsRegister.COAL_DUST.get(), ItemsRegister.COPPER_DUST.get(),
                ItemsRegister.IRON_DUST.get(), ItemsRegister.GOLD_DUST.get()
        );
        tag(Tags.Items.INGOTS).add(
                ItemsRegister.TIN_INGOT.get(), ItemsRegister.BRONZE_INGOT.get(),
                ItemsRegister.STEEL_INGOT.get(), ItemsRegister.RED_STEEL_INGOT.get(), ItemsRegister.MYSTIC_STEEL_INGOT.get()
        );
        tag(Tags.Items.NUGGETS).add(
                ItemsRegister.TIN_NUGGET.get(), ItemsRegister.BRONZE_NUGGET.get(),
                ItemsRegister.STEEL_NUGGET.get(), ItemsRegister.RED_STEEL_NUGGET.get(), ItemsRegister.MYSTIC_STEEL_NUGGET.get(),
                ItemsRegister.COAL_NUGGET.get(), ItemsRegister.RED_COAL_NUGGET.get()
        );
        tag(Tags.Items.GEMS).add(ItemsRegister.MYSTIC_GEM.get(), ItemsRegister.MYSTIC_DIAMOND.get());
        tag(Tags.Items.ORES).add(
                BlocksRegister.TIN_ORE.asItem(), BlocksRegister.DEEPSLATE_TIN_ORE.asItem(),
                BlocksRegister.RED_COAL_ORE.asItem(), BlocksRegister.DEEPSLATE_RED_COAL_ORE.asItem(),
                BlocksRegister.NETHER_MYSTIC_ORE.asItem(), BlocksRegister.END_MYSTIC_ORE.asItem(),
                BlocksRegister.EXPERIENCE_ORE.asItem(), BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.asItem(),
                BlocksRegister.NETHER_EXPERIENCE_ORE.asItem(), BlocksRegister.END_EXPERIENCE_ORE.asItem()
        );
        tag(Tags.Items.STORAGE_BLOCKS).add(
                BlocksRegister.RAW_TIN_BLOCK.asItem(), BlocksRegister.TIN_BLOCK.asItem(),
                BlocksRegister.BRONZE_BLOCK.asItem(), BlocksRegister.RED_COAL_BLOCK.asItem(),
                BlocksRegister.STEEL_BLOCK.asItem(), BlocksRegister.RED_STEEL_BLOCK.asItem(), BlocksRegister.MYSTIC_STEEL_BLOCK.asItem()
        );
// --- 2. Tools, Weapons & Enchantable Tags ---
        Item[] allSwords = {
                ItemsRegister.TIN_SWORD.get(), ItemsRegister.BRONZE_SWORD.get(), ItemsRegister.STEEL_SWORD.get(),
                ItemsRegister.RED_STEEL_SWORD.get(), ItemsRegister.MYSTIC_STEEL_SWORD.get(),
                (Item) ItemsRegister.MYTHIC_SWORD.get(), (Item) ItemsRegister.CELESTIAL_SWORD.get()
        };
        Item[] allPickaxes = {
                ItemsRegister.TIN_PICKAXE.get(), ItemsRegister.BRONZE_PICKAXE.get(), ItemsRegister.STEEL_PICKAXE.get(),
                ItemsRegister.RED_STEEL_PICKAXE.get(), ItemsRegister.MYSTIC_STEEL_PICKAXE.get(),
                (Item) ItemsRegister.MYTHIC_PICKAXE.get(), (Item) ItemsRegister.CELESTIAL_PICKAXE.get(),
                (Item) ItemsRegister.MYTHIC_PAXEL.get(), (Item) ItemsRegister.CELESTIAL_PAXEL.get()
        };
        Item[] allAxes = {
                ItemsRegister.TIN_AXE.get(), ItemsRegister.BRONZE_AXE.get(), ItemsRegister.STEEL_AXE.get(),
                ItemsRegister.RED_STEEL_AXE.get(), ItemsRegister.MYSTIC_STEEL_AXE.get(),
                (Item) ItemsRegister.MYTHIC_AXE.get(), (Item) ItemsRegister.CELESTIAL_AXE.get(),
                (Item) ItemsRegister.MYTHIC_PAXEL.get(), (Item) ItemsRegister.CELESTIAL_PAXEL.get()
        };
        Item[] allShovels = {
                ItemsRegister.TIN_SHOVEL.get(), ItemsRegister.BRONZE_SHOVEL.get(), ItemsRegister.STEEL_SHOVEL.get(),
                ItemsRegister.RED_STEEL_SHOVEL.get(), ItemsRegister.MYSTIC_STEEL_SHOVEL.get(),
                (Item) ItemsRegister.MYTHIC_SHOVEL.get(), (Item) ItemsRegister.CELESTIAL_SHOVEL.get(),
                (Item) ItemsRegister.MYTHIC_PAXEL.get(), (Item) ItemsRegister.CELESTIAL_PAXEL.get()
        };
        Item[] allHoes = {
                ItemsRegister.TIN_HOE.get(), ItemsRegister.BRONZE_HOE.get(), ItemsRegister.STEEL_HOE.get(),
                ItemsRegister.RED_STEEL_HOE.get(), ItemsRegister.MYSTIC_STEEL_HOE.get(),
                (Item) ItemsRegister.MYTHIC_HOE.get(), (Item) ItemsRegister.CELESTIAL_HOE.get(),
                (Item) ItemsRegister.MYTHIC_PAXEL.get(), (Item) ItemsRegister.CELESTIAL_PAXEL.get()
        };
        Item[] allBows = {
                ItemsRegister.REINFORCED_BOW.get(), ItemsRegister.MYSTIC_BOW.get(),
                ItemsRegister.MYTHIC_BOW.get(), ItemsRegister.CELESTIAL_BOW.get()
        };
        Item[] allCrossbows = {
                ItemsRegister.RED_STEEL_CROSSBOW.get(), ItemsRegister.MYSTIC_STEEL_CROSSBOW.get(),
                (Item) ItemsRegister.MYTHIC_CROSSBOW.get(), (Item) ItemsRegister.CELESTIAL_CROSSBOW.get()
        };
        Item[] allTridents = {
                ItemsRegister.RED_STEEL_TRIDENT.get(), ItemsRegister.MYSTIC_STEEL_TRIDENT.get(),
                (Item) ItemsRegister.MYTHIC_TRIDENT.get(), (Item) ItemsRegister.CELESTIAL_TRIDENT.get()
        };
        Item[] allMaces = {
                ItemsRegister.RED_STEEL_MACE.get(), ItemsRegister.MYSTIC_STEEL_MACE.get(),
                (Item) ItemsRegister.MYTHIC_MACE.get(), (Item) ItemsRegister.CELESTIAL_MACE.get()
        };
        Item[] allShears = {
                ItemsRegister.RED_STEEL_SHEARS.get(), ItemsRegister.MYSTIC_STEEL_SHEARS.get(),
                (Item) ItemsRegister.MYTHIC_SHEARS.get(), (Item) ItemsRegister.CELESTIAL_SHEARS.get()
        };
        Item[] allFishingRods = {
                ItemsRegister.RED_STEEL_FISHING_ROD.get(), ItemsRegister.MYSTIC_STEEL_FISHING_ROD.get(),
                (Item) ItemsRegister.MYTHIC_FISHING_ROD.get(), (Item) ItemsRegister.CELESTIAL_FISHING_ROD.get()
        };
        tag(ItemTags.SWORDS).add(allSwords);
        tag(ItemTags.SWORD_ENCHANTABLE).add(allSwords);
        tag(ItemTags.PICKAXES).add(allPickaxes);
        tag(ItemTags.AXES).add(allAxes);
        tag(ItemTags.SHOVELS).add(allShovels);
        tag(ItemTags.HOES).add(allHoes);
        tag(ItemTags.BOW_ENCHANTABLE).add(allBows);
        tag(ItemTags.CROSSBOW_ENCHANTABLE).add(allCrossbows);
        tag(ItemTags.TRIDENT_ENCHANTABLE).add(allTridents);
        tag(ItemTags.MACE_ENCHANTABLE).add(allMaces);
        tag(ItemTags.FISHING_ENCHANTABLE).add(allFishingRods);
        tag(BOW).add(allBows);
        tag(CROSSBOW).add(allCrossbows);
        tag(SHEARS).add(allShears);
        tag(RANGED_WEAPON).add(allBows).add(allCrossbows).add(allTridents);
        tag(MELEE_WEAPON).add(allSwords).add(allAxes).add(allMaces).add(allTridents);
        tag(TOOLS_MINING).add(allPickaxes);
        tag(ItemTags.MINING_ENCHANTABLE).add(allPickaxes).add(allAxes).add(allShovels).add(allHoes);
        tag(ItemTags.MINING_LOOT_ENCHANTABLE).add(allPickaxes).add(allAxes).add(allShovels).add(allHoes);
        tag(Tags.Items.TOOLS)
                .add(allSwords).add(allPickaxes).add(allAxes).add(allShovels).add(allHoes)
                .add(allBows).add(allCrossbows).add(allTridents).add(allMaces)
                .add(allShears).add(allFishingRods)
                .add(ItemsRegister.RED_STEEL_PLASMA_IGNITER.get(), ItemsRegister.MYSTIC_STEEL_PLASMA_IGNITER.get(),
                        (Item) ItemsRegister.MYTHIC_PLASMA_IGNITER.get(), (Item) ItemsRegister.CELESTIAL_PLASMA_IGNITER.get(),
                        (Item) ItemsRegister.BUILDERS_WAND.get(), (Item) ItemsRegister.EXCHANGE_WAND.get(),
                        ItemsRegister.MYSTIC_WRENCH.get());
        tag(ModTags.Items.EXPERIENCE_SIPHON_ENCHANTABLE)
                .addTag(ItemTags.WEAPON_ENCHANTABLE)
                .addTag(ItemTags.BOW_ENCHANTABLE)
                .addTag(ItemTags.CROSSBOW_ENCHANTABLE)
                .addTag(ItemTags.TRIDENT_ENCHANTABLE);
// --- 3. Armor Sets & Trims ---
        tag(TIN_ARMOR).add(ItemsRegister.TIN_HELMET.get(), ItemsRegister.TIN_CHESTPLATE.get(), ItemsRegister.TIN_LEGGINGS.get(), ItemsRegister.TIN_BOOTS.get());
        tag(BRONZE_ARMOR).add(ItemsRegister.BRONZE_HELMET.get(), ItemsRegister.BRONZE_CHESTPLATE.get(), ItemsRegister.BRONZE_LEGGINGS.get(), ItemsRegister.BRONZE_BOOTS.get());
        tag(STEEL_ARMOR).add(ItemsRegister.STEEL_HELMET.get(), ItemsRegister.STEEL_CHESTPLATE.get(), ItemsRegister.STEEL_LEGGINGS.get(), ItemsRegister.STEEL_BOOTS.get());
        tag(RED_STEEL_ARMOR).add(ItemsRegister.RED_STEEL_HELMET.get(), ItemsRegister.RED_STEEL_CHESTPLATE.get(), ItemsRegister.RED_STEEL_LEGGINGS.get(), ItemsRegister.RED_STEEL_BOOTS.get());
        tag(MYSTIC_ARMOR).add(ItemsRegister.MYSTIC_STEEL_HELMET.get(), ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get(), ItemsRegister.MYSTIC_STEEL_LEGGINGS.get(), ItemsRegister.MYSTIC_STEEL_BOOTS.get());
        tag(MYTHIC_ARMOR).add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get(), ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get(), ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get(), ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());
        tag(CELESTIAL_ARMOR).add(ItemsRegister.CELESTIAL_HELMET.get(), ItemsRegister.CELESTIAL_CHESTPLATE.get(), ItemsRegister.CELESTIAL_LEGGINGS.get(), ItemsRegister.CELESTIAL_BOOTS.get());
        Item[] allHelmets = {
                ItemsRegister.TIN_HELMET.get(), ItemsRegister.BRONZE_HELMET.get(), ItemsRegister.STEEL_HELMET.get(),
                ItemsRegister.RED_STEEL_HELMET.get(), ItemsRegister.MYSTIC_STEEL_HELMET.get(),
                ItemsRegister.MYTHIC_MYSTIC_HELMET.get(), ItemsRegister.CELESTIAL_HELMET.get()
        };
        Item[] allChestplates = {
                ItemsRegister.TIN_CHESTPLATE.get(), ItemsRegister.BRONZE_CHESTPLATE.get(), ItemsRegister.STEEL_CHESTPLATE.get(),
                ItemsRegister.RED_STEEL_CHESTPLATE.get(), ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get(),
                ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get(), ItemsRegister.CELESTIAL_CHESTPLATE.get()
        };
        Item[] allLeggings = {
                ItemsRegister.TIN_LEGGINGS.get(), ItemsRegister.BRONZE_LEGGINGS.get(), ItemsRegister.STEEL_LEGGINGS.get(),
                ItemsRegister.RED_STEEL_LEGGINGS.get(), ItemsRegister.MYSTIC_STEEL_LEGGINGS.get(),
                ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get(), ItemsRegister.CELESTIAL_LEGGINGS.get()
        };
        Item[] allBoots = {
                ItemsRegister.TIN_BOOTS.get(), ItemsRegister.BRONZE_BOOTS.get(), ItemsRegister.STEEL_BOOTS.get(),
                ItemsRegister.RED_STEEL_BOOTS.get(), ItemsRegister.MYSTIC_STEEL_BOOTS.get(),
                ItemsRegister.MYTHIC_MYSTIC_BOOTS.get(), ItemsRegister.CELESTIAL_BOOTS.get()
        };
        tag(ItemTags.HEAD_ARMOR).add(allHelmets);
        tag(ItemTags.HEAD_ARMOR_ENCHANTABLE).add(allHelmets);
        tag(ItemTags.CHEST_ARMOR).add(allChestplates);
        tag(ItemTags.CHEST_ARMOR_ENCHANTABLE).add(allChestplates);
        tag(ItemTags.LEG_ARMOR).add(allLeggings);
        tag(ItemTags.LEG_ARMOR_ENCHANTABLE).add(allLeggings);
        tag(ItemTags.FOOT_ARMOR).add(allBoots);
        tag(ItemTags.FOOT_ARMOR_ENCHANTABLE).add(allBoots);
        tag(Tags.Items.ARMORS).add(allHelmets).add(allChestplates).add(allLeggings).add(allBoots);
        tag(Tags.Items.ENCHANTABLES).add(allHelmets).add(allChestplates).add(allLeggings).add(allBoots);
        tag(ItemTags.TRIMMABLE_ARMOR).add(allHelmets).add(allChestplates).add(allLeggings).add(allBoots);
        tag(ItemTags.TRIM_MATERIALS).add(
                ItemsRegister.TIN_INGOT.get(), ItemsRegister.BRONZE_INGOT.get(), ItemsRegister.STEEL_INGOT.get(),
                ItemsRegister.RED_STEEL_INGOT.get(), ItemsRegister.MYSTIC_STEEL_INGOT.get(), ItemsRegister.MYSTIC_GEM.get()
        );
        tag(ItemTags.TRIM_TEMPLATES).add(ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get());
// --- 4. Woods, Saplings, Music Discs, Plushies & Creative Drawer Modpack Tags ---
        copy(BlockTags.LOGS_THAT_BURN, ItemTags.LOGS_THAT_BURN);
        copy(BlockTags.LOGS, ItemTags.LOGS);
        copy(BlockTags.PLANKS, ItemTags.PLANKS);
        copy(BlockTags.LEAVES, ItemTags.LEAVES);
        copy(BlockTags.SAPLINGS, ItemTags.SAPLINGS);
        copy(BlockTags.WOODEN_STAIRS, ItemTags.WOODEN_STAIRS);
        copy(BlockTags.WOODEN_SLABS, ItemTags.WOODEN_SLABS);
        copy(BlockTags.WOODEN_FENCES, ItemTags.WOODEN_FENCES);
        copy(BlockTags.FENCE_GATES, ItemTags.FENCE_GATES);
        copy(BlockTags.WOODEN_DOORS, ItemTags.WOODEN_DOORS);
        copy(BlockTags.WOODEN_TRAPDOORS, ItemTags.WOODEN_TRAPDOORS);
        copy(BlockTags.WOODEN_BUTTONS, ItemTags.WOODEN_BUTTONS);
        copy(BlockTags.WOODEN_PRESSURE_PLATES, ItemTags.WOODEN_PRESSURE_PLATES);
        tag(MYSTIC_SAPLINGS).add(
                BlocksRegister.BLOODWOOD_SAPLING.asItem(), BlocksRegister.BOW_ELDER_SAPLING.asItem(),
                BlocksRegister.PURPLE_HEART_SAPLING.asItem(), BlocksRegister.ENCHANTED_MYSTIC_SAPLING.asItem()
        );
        tag(ItemTags.CREEPER_DROP_MUSIC_DISCS).add(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.get());
        tag(MYSTIC_DISCS).add(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.get(), ItemsRegister.BLANK_DISC.get());
        tag(MUSIC_DISCS).add(
                Items.MUSIC_DISC_5, Items.MUSIC_DISC_11, Items.MUSIC_DISC_13, Items.MUSIC_DISC_BLOCKS,
                Items.MUSIC_DISC_CAT, Items.MUSIC_DISC_CHIRP, Items.MUSIC_DISC_CREATOR, Items.MUSIC_DISC_CREATOR_MUSIC_BOX,
                Items.MUSIC_DISC_FAR, Items.MUSIC_DISC_MALL, Items.MUSIC_DISC_MELLOHI, Items.MUSIC_DISC_OTHERSIDE,
                Items.MUSIC_DISC_PIGSTEP, Items.MUSIC_DISC_PRECIPICE, Items.MUSIC_DISC_RELIC, Items.MUSIC_DISC_STAL,
                Items.MUSIC_DISC_STRAD, Items.MUSIC_DISC_WAIT, Items.MUSIC_DISC_WARD,
                ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.get(), ItemsRegister.BLANK_DISC.get()
        );
        tag(ItemTags.ANVIL).add(BlocksRegister.RED_STEEL_ANVIL.asItem(), BlocksRegister.MYTHIC_ANVIL.asItem());
        tag(PLUSHIES).add(
                BlocksRegister.RED_FOX.asItem(), BlocksRegister.SNOW_FOX.asItem(),
                BlocksRegister.SLEEPING_RED_FOX.asItem(), BlocksRegister.SLEEPING_SNOW_FOX.asItem(),
                BlocksRegister.ALLAY.asItem(), BlocksRegister.YELLOW_ALLAY.asItem()
        );
        tag(PIGLIN).add(
                ItemsRegister.RED_STEEL_INGOT.get(), ItemsRegister.MYSTIC_STEEL_INGOT.get(), ItemsRegister.MYSTIC_GEM.get(),
                ItemsRegister.RED_STEEL_SWORD.get(), ItemsRegister.MYSTIC_STEEL_SWORD.get(), (Item) ItemsRegister.MYTHIC_SWORD.get(), (Item) ItemsRegister.CELESTIAL_SWORD.get(),
                ItemsRegister.RED_STEEL_PICKAXE.get(), ItemsRegister.MYSTIC_STEEL_PICKAXE.get(), (Item) ItemsRegister.MYTHIC_PICKAXE.get(), (Item) ItemsRegister.CELESTIAL_PICKAXE.get(),
                ItemsRegister.RED_STEEL_AXE.get(), ItemsRegister.MYSTIC_STEEL_AXE.get(), (Item) ItemsRegister.MYTHIC_AXE.get(), (Item) ItemsRegister.CELESTIAL_AXE.get(),
                ItemsRegister.RED_STEEL_HOE.get(), ItemsRegister.MYSTIC_STEEL_HOE.get(), (Item) ItemsRegister.MYTHIC_HOE.get(), (Item) ItemsRegister.CELESTIAL_HOE.get(),
                ItemsRegister.RED_STEEL_SHOVEL.get(), ItemsRegister.MYSTIC_STEEL_SHOVEL.get(), (Item) ItemsRegister.MYTHIC_SHOVEL.get(), (Item) ItemsRegister.CELESTIAL_SHOVEL.get(),
                ItemsRegister.RED_STEEL_HELMET.get(), ItemsRegister.MYSTIC_STEEL_HELMET.get(), ItemsRegister.MYTHIC_MYSTIC_HELMET.get(), ItemsRegister.CELESTIAL_HELMET.get(),
                ItemsRegister.RED_STEEL_CHESTPLATE.get(), ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get(), ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get(), ItemsRegister.CELESTIAL_CHESTPLATE.get(),
                ItemsRegister.RED_STEEL_LEGGINGS.get(), ItemsRegister.MYSTIC_STEEL_LEGGINGS.get(), ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get(), ItemsRegister.CELESTIAL_LEGGINGS.get(),
                ItemsRegister.RED_STEEL_BOOTS.get(), ItemsRegister.MYSTIC_STEEL_BOOTS.get(), ItemsRegister.MYTHIC_MYSTIC_BOOTS.get(), ItemsRegister.CELESTIAL_BOOTS.get()
        );
// Modpack Blacklist & NBT Whitelist for Creative Drawer
        tag(MysticTagRegister.CREATIVE_DRAWER_BLACKLIST).add(
                BlocksRegister.CREATIVE_DRAWER.asItem(),
                BlocksRegister.CREATIVE_FLUID_TANK.asItem(),
                BlocksRegister.CREATIVE_ENERGY_CELL.asItem(),
                ItemsRegister.CREATIVE_BATTERY.get()
        );
        tag(MysticTagRegister.CREATIVE_DRAWER_NBT_WHITELIST).add(
                Items.ENCHANTED_BOOK
        );

        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_flight_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "night_vision_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "water_breathing_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "fire_ward_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "speed_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "haste_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "strength_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "resistance_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "regeneration_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "absorption_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "chrono_acceleration_ring"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_ring_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "magnetic_attraction_ring"));

        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_back_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_warding_cloak"));

        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_charm_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "celestial_flight_charm"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_charm_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "void_anchor_charm"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_charm_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "abyssal_clarity_charm"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_charm_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "wither_ward_charm"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_charm_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "soul_leech_totem"));

        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_necklace_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "dragons_wrath_amulet"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_necklace_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_vitality_necklace"));

        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_belt_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_swiftness_belt"));

        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_battery_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "red_steel_battery"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_battery_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_battery"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_battery_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mythic_battery"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_battery_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "creative_battery"));

        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "curio")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "sound_linker"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "curio")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "kit_charm"));

        this.tag(ModTags.Items.FLIGHT_RING_FUEL_LOW)
                .add(ItemsRegister.RED_COAL_CHUNK.get())
                .add(ItemsRegister.EXPERIENCE_ITEM.get());

        this.tag(ModTags.Items.FLIGHT_RING_FUEL_MEDIUM)
                .add(ItemsRegister.RED_COAL.get())
                .add(ItemsRegister.MYSTIC_DUST.get());

        this.tag(ModTags.Items.FLIGHT_RING_FUEL_HIGH)
                .add(ItemsRegister.MYSTIC_GEM.get())
                .add(BlocksRegister.RED_COAL_BLOCK.asItem());

        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_plushie_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "red_fox"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_plushie_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "sleeping_red_fox"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_plushie_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "snow_fox"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_plushie_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "sleeping_snow_fox"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_plushie_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "allay"));
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "mystic_plushie_slot")))
                .addOptional(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "yellow_allay"));



        // Infinite Arrows Whitelist (never consumed when infiniteAmmo is enabled)
        this.tag(ModTags.Items.INFINITE_ARROWS_WHITELIST)
                .add(Items.SPECTRAL_ARROW)
                .add(Items.ARROW);

        // Infinite Arrows Blacklist (always consumed even when infiniteAmmo is enabled)
        this.tag(ModTags.Items.INFINITE_ARROWS_BLACKLIST)
                .add(Items.TIPPED_ARROW);
    }

    @Override
    public String getName() {
        return "Mystic Tools Item Tags";
    }
}
