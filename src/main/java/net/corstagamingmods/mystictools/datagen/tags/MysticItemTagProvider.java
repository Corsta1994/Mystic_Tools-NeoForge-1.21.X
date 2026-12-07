package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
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
    //Tin
    public static final TagKey<Item> RAW_TIN = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "raw_materials/tin"));
    public static final TagKey<Item> TIN_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/tin"));
    public static final TagKey<Item> TIN_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nugget/tin"));
    public static final TagKey<Item> TIN_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/tin"));
    public static final TagKey<Item> TIN_ORE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ore/tin"));
    //Iron
    public static final TagKey<Item> IRON_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/iron"));
    //Gold
    public static final TagKey<Item> GOLD_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/gold"));
    //Copper
    public static final TagKey<Item> COPPER_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/copper"));
    //Coal
    public static final TagKey<Item> COAL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/coal"));
    public static final TagKey<Item> COAL_NUGGET_FUELS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fuels/coal_nugget"));
    public static final TagKey<Item> COAL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tiny_coal"));
    public static final TagKey<Item> COAL_NUGGET_2 = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tiny_coal/coal"));
    public static final TagKey<Item> COAL_NUGGET_3 = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("actuallyadditions", "tiny_coals"));
    //Red Coal
    public static final TagKey<Item> RED_COAL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tiny_red_coal"));
    public static final TagKey<Item> RED_COAL_NUGGET_2 = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tiny_red_coal/red_coal"));
    public static final TagKey<Item> RED_COAL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/red_coal"));
    public static final TagKey<Item> RED_COAL_ORE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ore/red_coal"));
    public static final TagKey<Item> RED_COAL = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "raw/red_coal"));
    public static final TagKey<Item> RED_COAL_CHUNK = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "chunks/red_coal"));
    public static final TagKey<Item> RED_COAL_FUELS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fuels/red_coal"));
    public static final TagKey<Item> RED_COAL_CHUNK_FUELS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fuels/red_coal_chunk"));
    public static final TagKey<Item> RED_COAL_NUGGET_FUELS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fuels/red_coal_nugget"));
    //Bronze
    public static final TagKey<Item> BRONZE_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/bronze"));
    public static final TagKey<Item> BRONZE_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nugget/bronze"));
    public static final TagKey<Item> BRONZE_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/bronze"));
    //Steel
    public static final TagKey<Item> STEEL_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/steel"));
    public static final TagKey<Item> STEEL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nugget/steel"));
    public static final TagKey<Item> STEEL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/steel"));
    //Red Steel
    public static final TagKey<Item> RED_STEEL_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/red_steel"));
    public static final TagKey<Item> RED_STEEL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nugget/red_steel"));
    public static final TagKey<Item> RED_STEEL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/red_steel"));
    //Mystic Steel
    public static final TagKey<Item> MYSTIC_STEEL_INGOT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/mystic_steel"));
    public static final TagKey<Item> MYSTIC_STEEL_NUGGET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "nugget/mystic_steel"));
    public static final TagKey<Item> MYSTIC_STEEL_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/mystic_steel"));
    public static final TagKey<Item> MYSTIC_DUST = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dusts/mystic_dust"));
    public static final TagKey<Item> MYSTIC_ORE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ore/mystic"));
    //Mythic Mystic
    public static final TagKey<Item> MYSTIC_GEM = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "gems/mythic_crystal"));
    //Tools
    public static final TagKey<Item> TOOLS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools"));
    public static final TagKey<Item> TOOLS_MINING = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/mining_tool"));
    public static final TagKey<Item> BOW = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/bow"));
    public static final TagKey<Item> RANGED_WEAPON = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/ranged_weapon"));
    public static final TagKey<Item> MELEE_WEAPON = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/melee_weapon"));
    //Plushies
    public static final TagKey<Item> PLUSHIES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "plushie"));
    //MISC
    public static final TagKey<Item> MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "music_discs"));
    public static final TagKey<Item> MYSTIC_SAPLINGS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "mystic_saplings"));
    public static final TagKey<Item> PIGLIN = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("minecraft", "items/piglin_loved"));
    public static final TagKey<Item> MYSTIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "music_discs"));

    //Tin Armor
    public static final TagKey<Item> TIN_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "tin_armor"));
    //Bronze Armor
    public static final TagKey<Item> BRONZE_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "bronze_armor"));
    //Steel Armor
    public static final TagKey<Item> STEEL_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "steel_armor"));
    //Red Steel Armor
    public static final TagKey<Item> RED_STEEL_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "red_steel_armor"));
    //Mystic Armor
    public static final TagKey<Item> MYSTIC_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "mystic_armor"));
    //Mythic Armor
    public static final TagKey<Item> MYTHIC_ARMOR = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("mystictools", "mythic_armor"));
    //Wrench
    public static final TagKey<Item> WRENCH = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/wrench"));

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(WRENCH)
                .add(ItemsRegister.MYSTIC_WRENCH.get());

        tag(COAL_NUGGET)
                .add(ItemsRegister.COAL_NUGGET.get());

        tag(COAL_NUGGET_FUELS)
                .add(ItemsRegister.COAL_NUGGET.get());

        tag(COAL_NUGGET_2)
                .add(ItemsRegister.COAL_NUGGET.get());

        tag(COAL_NUGGET_3)
                .add(ItemsRegister.COAL_NUGGET.get());

        tag(RED_COAL_CHUNK_FUELS)
                .add(ItemsRegister.RED_COAL_CHUNK.get());

        tag(RED_COAL_FUELS)
                .add(ItemsRegister.RED_COAL.get())
                .add(BlocksRegister.RED_COAL_BLOCK.asItem());

        tag(RED_COAL_NUGGET_FUELS)
                .add(ItemsRegister.RED_COAL_NUGGET.get());

        tag(RED_COAL_NUGGET)
                .add(ItemsRegister.RED_COAL_NUGGET.get());

        tag(RED_COAL_NUGGET_2)
                .add(ItemsRegister.RED_COAL_NUGGET.get());

        tag(RED_COAL_CHUNK)
                .add(ItemsRegister.RED_COAL_CHUNK.get());

        tag(MUSIC_DISCS)
                .add(Items.MUSIC_DISC_5)
                .add(Items.MUSIC_DISC_11)
                .add(Items.MUSIC_DISC_13)
                .add(Items.MUSIC_DISC_BLOCKS)
                .add(Items.MUSIC_DISC_CAT)
                .add(Items.MUSIC_DISC_CHIRP)
                .add(Items.MUSIC_DISC_CREATOR)
                .add(Items.MUSIC_DISC_CREATOR_MUSIC_BOX)
                .add(Items.MUSIC_DISC_FAR)
                .add(Items.MUSIC_DISC_MALL)
                .add(Items.MUSIC_DISC_MELLOHI)
                .add(Items.MUSIC_DISC_OTHERSIDE)
                .add(Items.MUSIC_DISC_PIGSTEP)
                .add(Items.MUSIC_DISC_PRECIPICE)
                .add(Items.MUSIC_DISC_RELIC)
                .add(Items.MUSIC_DISC_STAL)
                .add(Items.MUSIC_DISC_STRAD)
                .add(Items.MUSIC_DISC_WAIT)
                .add(Items.MUSIC_DISC_WARD)
                .add(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.get())
                .add(ItemsRegister.BLANK_DISC.get());



        tag(MYSTIC_SAPLINGS)
                .add(BlocksRegister.BLOODWOOD_SAPLING.asItem())
                .add(BlocksRegister.BOW_ELDER_SAPLING.asItem())
                .add(BlocksRegister.PURPLE_HEART_SAPLING.asItem())
                .add(BlocksRegister.ENCHANTED_MYSTIC_SAPLING.asItem());

        tag(TIN_ARMOR)
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.TIN_BOOTS.get());

        tag(BRONZE_ARMOR)
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get());

        tag(STEEL_ARMOR)
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.STEEL_BOOTS.get());

        tag(RED_STEEL_ARMOR)
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get());

        tag(MYSTIC_ARMOR)
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get());

        tag(MYTHIC_ARMOR)
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());

        tag(PIGLIN)
                .add(ItemsRegister.RED_STEEL_INGOT.get())
                .add(ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .add(ItemsRegister.MYSTIC_GEM.get())
                .add(ItemsRegister.RED_STEEL_SWORD.get())
                .add(ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .add((Item) ItemsRegister.MYTHIC_SWORD.get())
                .add(ItemsRegister.RED_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .add((Item) ItemsRegister.MYTHIC_PICKAXE.get())
                .add(ItemsRegister.RED_STEEL_AXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_AXE.get())
                .add((Item) ItemsRegister.MYTHIC_AXE.get())
                .add(ItemsRegister.RED_STEEL_HOE.get())
                .add(ItemsRegister.MYSTIC_STEEL_HOE.get())
                .add((Item) ItemsRegister.MYTHIC_HOE.get())
                .add(ItemsRegister.RED_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .add((Item) ItemsRegister.MYTHIC_SHOVEL.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());


        tag(RAW_TIN)
                .add(ItemsRegister.RAW_TIN.get());

        tag(TIN_NUGGET)
                .add(ItemsRegister.TIN_NUGGET.get());

        tag(BRONZE_INGOT)
                .add(ItemsRegister.BRONZE_INGOT.get());

        tag(BRONZE_DUST)
                .add(ItemsRegister.BRONZE_DUST.get());

        tag(BRONZE_NUGGET)
                .add(ItemsRegister.BRONZE_NUGGET.get());

        tag(COAL_DUST)
                .add(ItemsRegister.COAL_DUST.get());

        tag(RED_COAL)
                .add(ItemsRegister.RED_COAL.get());

        tag(IRON_DUST)
                .add(ItemsRegister.IRON_DUST.get());

        tag(GOLD_DUST)
                .add(ItemsRegister.GOLD_DUST.get());

        tag(COPPER_DUST)
                .add(ItemsRegister.COPPER_DUST.get());

        tag(TIN_DUST)
                .add(ItemsRegister.TIN_DUST.get());

        tag(STEEL_INGOT)
                .add(ItemsRegister.STEEL_INGOT.get());

        tag(STEEL_DUST)
                .add(ItemsRegister.STEEL_DUST.get());

        tag(STEEL_NUGGET)
                .add(ItemsRegister.STEEL_NUGGET.get());

        tag(RED_STEEL_NUGGET)
                .add(ItemsRegister.RED_STEEL_NUGGET.get());

        tag(RED_STEEL_DUST)
                .add(ItemsRegister.RED_STEEL_DUST.get());

        tag(RED_STEEL_INGOT)
                .add(ItemsRegister.RED_STEEL_INGOT.get());

        tag(RED_COAL_DUST)
                .add(ItemsRegister.RED_COAL_DUST.get());

        tag(MYSTIC_STEEL_NUGGET)
                .add(ItemsRegister.MYSTIC_STEEL_NUGGET.get());

        tag(MYSTIC_STEEL_DUST)
                .add(ItemsRegister.MYSTIC_STEEL_DUST.get());

        tag(MYSTIC_STEEL_INGOT)
                .add(ItemsRegister.MYSTIC_STEEL_INGOT.get());

        tag(MYSTIC_GEM)
                .add(ItemsRegister.MYSTIC_GEM.get());

        tag(MYSTIC_DUST)
                .add(ItemsRegister.MYSTIC_DUST.get());

        tag(RED_COAL_ORE)
                .add(BlocksRegister.RED_COAL_ORE.asItem())
                .add(BlocksRegister.DEEPSLATE_RED_COAL_ORE.asItem());

        tag(TIN_ORE)
                .add(BlocksRegister.TIN_ORE.asItem())
                .add(BlocksRegister.DEEPSLATE_TIN_ORE.asItem());

        tag(MYSTIC_ORE)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.asItem())
                .add(BlocksRegister.END_MYSTIC_ORE.asItem());

        tag(PLUSHIES)
                .add(BlocksRegister.RED_FOX.asItem())
                .add(BlocksRegister.SNOW_FOX.asItem())
                .add(BlocksRegister.SLEEPING_RED_FOX.asItem())
                .add(BlocksRegister.SLEEPING_SNOW_FOX.asItem())
                .add(BlocksRegister.ALLAY.asItem())
                .add(BlocksRegister.YELLOW_ALLAY.asItem());

        this.tag(ModTags.Items.EXPERIENCE_SIPHON_ENCHANTABLE)
                .addTag(ItemTags.WEAPON_ENCHANTABLE)
                .addTag(ItemTags.BOW_ENCHANTABLE)
                .addTag(ItemTags.CROSSBOW_ENCHANTABLE)
                .addTag(ItemTags.TRIDENT_ENCHANTABLE);

        tag(ItemTags.CREEPER_DROP_MUSIC_DISCS)
                .add(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.get());

        tag(MUSIC_DISCS)
                .add(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.get());

        tag(ItemTags.ANVIL)
                .add(BlocksRegister.RED_STEEL_ANVIL.asItem())
                .add(BlocksRegister.MYTHIC_ANVIL.asItem());

        tag(ItemTags.SWORDS)//Minecraft
                .add(ItemsRegister.TIN_SWORD.get())
                .add(ItemsRegister.BRONZE_SWORD.get())
                .add(ItemsRegister.STEEL_SWORD.get())
                .add(ItemsRegister.RED_STEEL_SWORD.get())
                .add(ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .add((Item) ItemsRegister.MYTHIC_SWORD.get());

        tag(ItemTags.SWORD_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.TIN_SWORD.get())
                .add(ItemsRegister.BRONZE_SWORD.get())
                .add(ItemsRegister.STEEL_SWORD.get())
                .add(ItemsRegister.RED_STEEL_SWORD.get())
                .add(ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .add((Item) ItemsRegister.MYTHIC_SWORD.get());

        tag(ItemTags.PICKAXES)//Minecraft
                .add(ItemsRegister.TIN_PICKAXE.get())
                .add(ItemsRegister.BRONZE_PICKAXE.get())
                .add(ItemsRegister.STEEL_PICKAXE.get())
                .add(ItemsRegister.RED_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .add((Item) ItemsRegister.MYTHIC_PICKAXE.get());

        tag(ItemTags.AXES)//Minecraft
                .add(ItemsRegister.TIN_AXE.get())
                .add(ItemsRegister.BRONZE_AXE.get())
                .add(ItemsRegister.STEEL_AXE.get())
                .add(ItemsRegister.RED_STEEL_AXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_AXE.get())
                .add((Item) ItemsRegister.MYTHIC_AXE.get());

        tag(ItemTags.HOES)//Minecraft
                .add(ItemsRegister.TIN_HOE.get())
                .add(ItemsRegister.BRONZE_HOE.get())
                .add(ItemsRegister.STEEL_HOE.get())
                .add(ItemsRegister.RED_STEEL_HOE.get())
                .add(ItemsRegister.MYSTIC_STEEL_HOE.get())
                .add((Item) ItemsRegister.MYTHIC_HOE.get());

        tag(ItemTags.SHOVELS)//Minecraft
                .add(ItemsRegister.TIN_SHOVEL.get())
                .add(ItemsRegister.BRONZE_SHOVEL.get())
                .add(ItemsRegister.STEEL_SHOVEL.get())
                .add(ItemsRegister.RED_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .add((Item) ItemsRegister.MYTHIC_SHOVEL.get());

        tag(TOOLS_MINING)
                .add(ItemsRegister.TIN_PICKAXE.get())
                .add(ItemsRegister.BRONZE_PICKAXE.get())
                .add(ItemsRegister.STEEL_PICKAXE.get())
                .add(ItemsRegister.RED_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .add((Item) ItemsRegister.MYTHIC_PICKAXE.get());

        tag(ItemTags.MINING_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.TIN_SHOVEL.get())
                .add(ItemsRegister.BRONZE_SHOVEL.get())
                .add(ItemsRegister.STEEL_SHOVEL.get())
                .add(ItemsRegister.RED_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .add(ItemsRegister.TIN_AXE.get())
                .add(ItemsRegister.BRONZE_AXE.get())
                .add(ItemsRegister.STEEL_AXE.get())
                .add(ItemsRegister.RED_STEEL_AXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_AXE.get())
                .add(ItemsRegister.TIN_PICKAXE.get())
                .add(ItemsRegister.BRONZE_PICKAXE.get())
                .add(ItemsRegister.STEEL_PICKAXE.get())
                .add(ItemsRegister.RED_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .add((Item) ItemsRegister.MYTHIC_PICKAXE.get());

        tag(ItemTags.MINING_LOOT_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.TIN_SHOVEL.get())
                .add(ItemsRegister.BRONZE_SHOVEL.get())
                .add(ItemsRegister.STEEL_SHOVEL.get())
                .add(ItemsRegister.RED_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .add(ItemsRegister.TIN_AXE.get())
                .add(ItemsRegister.BRONZE_AXE.get())
                .add(ItemsRegister.STEEL_AXE.get())
                .add(ItemsRegister.RED_STEEL_AXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_AXE.get())
                .add(ItemsRegister.TIN_PICKAXE.get())
                .add(ItemsRegister.BRONZE_PICKAXE.get())
                .add(ItemsRegister.STEEL_PICKAXE.get())
                .add(ItemsRegister.RED_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .add((Item) ItemsRegister.MYTHIC_PICKAXE.get());

        tag(Tags.Items.RAW_MATERIALS)//Minecraft
                .add(ItemsRegister.RAW_TIN.get());

        tag(Tags.Items.DUSTS)
                .add(ItemsRegister.TIN_DUST.get())
                .add(ItemsRegister.BRONZE_DUST.get())
                .add(ItemsRegister.RED_COAL_DUST.get())
                .add(ItemsRegister.COAL_DUST.get())
                .add(ItemsRegister.COPPER_DUST.get())
                .add(ItemsRegister.IRON_DUST.get())
                .add(ItemsRegister.GOLD_DUST.get());

        tag(Tags.Items.INGOTS)//Minecraft
                .add(ItemsRegister.TIN_INGOT.get())
                .add(ItemsRegister.BRONZE_INGOT.get())
                .add(ItemsRegister.RED_STEEL_INGOT.get())
                .add(ItemsRegister.STEEL_INGOT.get())
                .add(ItemsRegister.MYSTIC_STEEL_INGOT.get());

        tag(Tags.Items.NUGGETS)//Minecraft
                .add(ItemsRegister.TIN_NUGGET.get())
                .add(ItemsRegister.BRONZE_NUGGET.get())
                .add(ItemsRegister.RED_STEEL_NUGGET.get())
                .add(ItemsRegister.STEEL_NUGGET.get());

        tag(Tags.Items.GEMS)//Minecraft
                .add(ItemsRegister.MYSTIC_GEM.get());

        tag(Tags.Items.ARMORS)
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get())
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get())
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get())
                .add(ItemsRegister.TIN_BOOTS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get())
                .add(ItemsRegister.STEEL_BOOTS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());

        tag(Tags.Items.ENCHANTABLES)
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get())
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get())
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get())
                .add(ItemsRegister.TIN_BOOTS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get())
                .add(ItemsRegister.STEEL_BOOTS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());

        tag(ItemTags.HEAD_ARMOR)//Minecraft
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get());

        tag(ItemTags.CHEST_ARMOR)//Minecraft
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get());

        tag(ItemTags.LEG_ARMOR)//Minecraft
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get());

        tag(ItemTags.FOOT_ARMOR)//Minecraft
                .add(ItemsRegister.TIN_BOOTS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get())
                .add(ItemsRegister.STEEL_BOOTS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());

        tag(ItemTags.HEAD_ARMOR_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get());

        tag(ItemTags.CHEST_ARMOR_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get());

        tag(ItemTags.LEG_ARMOR_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get());

        tag(ItemTags.FOOT_ARMOR_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.TIN_BOOTS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get())
                .add(ItemsRegister.STEEL_BOOTS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());

        tag(ItemTags.BOW_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.REINFORCED_BOW.get())
                .add(ItemsRegister.MYSTIC_BOW.get())
                .add(ItemsRegister.MYTHIC_BOW.get());

        tag(ItemTags.DURABILITY_ENCHANTABLE)//Minecraft
                .add(ItemsRegister.REINFORCED_BOW.get())
                .add(ItemsRegister.MYSTIC_BOW.get())
                .add(ItemsRegister.TIN_SHOVEL.get())
                .add(ItemsRegister.BRONZE_SHOVEL.get())
                .add(ItemsRegister.STEEL_SHOVEL.get())
                .add(ItemsRegister.RED_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .add(ItemsRegister.TIN_AXE.get())
                .add(ItemsRegister.BRONZE_AXE.get())
                .add(ItemsRegister.STEEL_AXE.get())
                .add(ItemsRegister.RED_STEEL_AXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_AXE.get())
                .add(ItemsRegister.TIN_PICKAXE.get())
                .add(ItemsRegister.BRONZE_PICKAXE.get())
                .add(ItemsRegister.STEEL_PICKAXE.get())
                .add(ItemsRegister.RED_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .add(ItemsRegister.TIN_HOE.get())
                .add(ItemsRegister.BRONZE_HOE.get())
                .add(ItemsRegister.STEEL_HOE.get())
                .add(ItemsRegister.RED_STEEL_HOE.get())
                .add(ItemsRegister.MYSTIC_STEEL_HOE.get())
                .add(ItemsRegister.TIN_SWORD.get())
                .add(ItemsRegister.BRONZE_SWORD.get())
                .add(ItemsRegister.STEEL_SWORD.get())
                .add(ItemsRegister.RED_STEEL_SWORD.get())
                .add(ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.TIN_BOOTS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get())
                .add(ItemsRegister.STEEL_BOOTS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get());

        tag(BOW)
                .add(ItemsRegister.REINFORCED_BOW.get())
                .add(ItemsRegister.MYSTIC_BOW.get())
                .add(ItemsRegister.MYTHIC_BOW.get());

        tag(RANGED_WEAPON)
                .add(ItemsRegister.REINFORCED_BOW.get())
                .add(ItemsRegister.MYSTIC_BOW.get())
                .add(ItemsRegister.MYTHIC_BOW.get());

        tag(MELEE_WEAPON)
                .add(ItemsRegister.TIN_SWORD.get())
                .add(ItemsRegister.TIN_AXE.get())
                .add(ItemsRegister.BRONZE_SWORD.get())
                .add(ItemsRegister.BRONZE_AXE.get())
                .add(ItemsRegister.STEEL_SWORD.get())
                .add(ItemsRegister.STEEL_AXE.get())
                .add(ItemsRegister.RED_STEEL_SWORD.get())
                .add(ItemsRegister.RED_STEEL_AXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .add(ItemsRegister.MYSTIC_STEEL_AXE.get())
                .add((Item) ItemsRegister.MYTHIC_SWORD.get())
                .add((Item) ItemsRegister.MYTHIC_AXE.get());

        tag(ItemTags.TRIMMABLE_ARMOR)//Minecraft
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get())
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get())
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get())
                .add(ItemsRegister.TIN_BOOTS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get())
                .add(ItemsRegister.STEEL_BOOTS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());

        tag(ItemTags.TRIM_MATERIALS)//Minecraft
                .add(ItemsRegister.TIN_INGOT.get())
                .add(ItemsRegister.BRONZE_INGOT.get())
                .add(ItemsRegister.STEEL_INGOT.get())
                .add(ItemsRegister.RED_STEEL_INGOT.get())
                .add(ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .add(ItemsRegister.MYSTIC_GEM.get());

        tag(ItemTags.TRIM_TEMPLATES)//Minecraft
                .add(ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get());

        tag(ItemTags.LOGS_THAT_BURN)//Minecraft
                .add(BlocksRegister.BLOODWOOD_LOG.get().asItem())
                .add(BlocksRegister.BOW_ELDER_LOG.get().asItem())
                .add(BlocksRegister.PURPLE_HEART_LOG.get().asItem())
                .add(BlocksRegister.ENCHANTED_MYSTIC_LOG.get().asItem())
                .add(BlocksRegister.BLOODWOOD_WOOD.get().asItem())
                .add(BlocksRegister.BOW_ELDER_WOOD.get().asItem())
                .add(BlocksRegister.PURPLE_HEART_WOOD.get().asItem())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get().asItem())
                .add(BlocksRegister.STRIPPED_BLOODWOOD_LOG.get().asItem())
                .add(BlocksRegister.STRIPPED_BOW_ELDER_LOG.get().asItem())
                .add(BlocksRegister.STRIPPED_PURPLE_HEART_LOG.get().asItem())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get().asItem())
                .add(BlocksRegister.STRIPPED_BLOODWOOD_WOOD.get().asItem())
                .add(BlocksRegister.STRIPPED_BOW_ELDER_WOOD.get().asItem())
                .add(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD.get().asItem())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get().asItem());

        tag(ItemTags.PLANKS)//Minecraft
                .add(BlocksRegister.BLOODWOOD_PLANKS.asItem())
                .add(BlocksRegister.BOW_ELDER_PLANKS.asItem())
                .add(BlocksRegister.PURPLE_HEART_PLANKS.asItem())
                .add(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.asItem());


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
