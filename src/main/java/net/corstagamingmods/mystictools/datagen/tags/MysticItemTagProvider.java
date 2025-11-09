package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class MysticItemTagProvider extends ItemTagsProvider {
    public MysticItemTagProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider, BlockTagsProvider blockTags, ExistingFileHelper helper) {
        super(packOutput, lookupProvider, blockTags.contentsGetter(), MysticTools.MOD_ID, helper);
    }
//    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
//        super(output, lookupProvider, blockTags, MysticTools.MOD_ID, existingFileHelper);
//    }
    public static final TagKey<Item> RAW_TIN = forgeTag("raw_materials/tin");
    public static final TagKey<Item> TIN_INGOT = forgeTag("ingots/tin");
    public static final TagKey<Item> TIN_NUGGET = forgeTag("nuggets/tin");
    public static final TagKey<Item> TIN_DUST = forgeTag("dusts/tin");

    public static final TagKey<Item> BRONZE_INGOT = forgeTag("ingots/bronze");
    public static final TagKey<Item> BRONZE_NUGGET = forgeTag("nuggets/bronze");
    public static final TagKey<Item> BRONZE_DUST = forgeTag("dusts/bronze");

    public static final TagKey<Item> STEEL_INGOT = forgeTag("ingots/steel");
    public static final TagKey<Item> STEEL_NUGGET = forgeTag("nuggets/steel");
    public static final TagKey<Item> STEEL_DUST = forgeTag("dusts/steel");

    public static final TagKey<Item> RED_STEEL_INGOT = forgeTag("ingots/red_steel");
    public static final TagKey<Item> RED_STEEL_NUGGET = forgeTag("nuggets/red_steel");
    public static final TagKey<Item> RED_STEEL_DUST = forgeTag("dusts/red_steel");

    public static final TagKey<Item> MYSTIC_STEEL_INGOT = forgeTag("ingots/mystic_steel");
    public static final TagKey<Item> MYSTIC_STEEL_NUGGET = forgeTag("nuggets/mystic_steel");
    public static final TagKey<Item> MYSTIC_STEEL_DUST = forgeTag("dusts/mystic_steel");

    public static final TagKey<Item> MYTHIC_CRYSTAL = forgeTag("gems/mythic_crystal");

    public static final TagKey<Item> BOWS = forgeTag("tools/bow");
    public static final TagKey<Item> RANGED_WEAPON = forgeTag("tools/ranged_weapon");
    public static final TagKey<Item> MELEE_WEAPON = forgeTag("tools/melee_weapon");

    public static final TagKey<Item> ALLTHEMODIUM = forgeTag("ores/allthemodium");

//    public static final TagKey<Item> STORAGEBLOCKS = forgeTag("storage_blocks");



    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.SWORDS)
                .add(ItemsRegister.TIN_SWORD.get())
                .add(ItemsRegister.BRONZE_SWORD.get())
                .add(ItemsRegister.STEEL_SWORD.get())
                .add(ItemsRegister.RED_STEEL_SWORD.get())
                .add(ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .add(ItemsRegister.MYTHIC_SWORD.get());
        tag(ItemTags.SWORD_ENCHANTABLE)
                .add(ItemsRegister.TIN_SWORD.get())
                .add(ItemsRegister.BRONZE_SWORD.get())
                .add(ItemsRegister.STEEL_SWORD.get())
                .add(ItemsRegister.RED_STEEL_SWORD.get())
                .add(ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .add(ItemsRegister.MYTHIC_SWORD.get());
        tag(ItemTags.PICKAXES)
                .add(ItemsRegister.TIN_PICKAXE.get())
                .add(ItemsRegister.BRONZE_PICKAXE.get())
                .add(ItemsRegister.STEEL_PICKAXE.get())
                .add(ItemsRegister.RED_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYTHIC_PICKAXE.get());
        tag(ItemTags.AXES)
                .add(ItemsRegister.TIN_AXE.get())
                .add(ItemsRegister.BRONZE_AXE.get())
                .add(ItemsRegister.STEEL_AXE.get())
                .add(ItemsRegister.RED_STEEL_AXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_AXE.get())
                .add(ItemsRegister.MYTHIC_AXE.get());
        tag(ItemTags.HOES)
                .add(ItemsRegister.TIN_HOE.get())
                .add(ItemsRegister.BRONZE_HOE.get())
                .add(ItemsRegister.STEEL_HOE.get())
                .add(ItemsRegister.RED_STEEL_HOE.get())
                .add(ItemsRegister.MYSTIC_STEEL_HOE.get())
                .add(ItemsRegister.MYTHIC_HOE.get());
        tag(ItemTags.SHOVELS)
                .add(ItemsRegister.TIN_SHOVEL.get())
                .add(ItemsRegister.BRONZE_SHOVEL.get())
                .add(ItemsRegister.STEEL_SHOVEL.get())
                .add(ItemsRegister.RED_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYTHIC_SHOVEL.get());
        tag(ItemTags.MINING_ENCHANTABLE)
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
                .add(ItemsRegister.MYTHIC_PICKAXE.get());
        tag(ItemTags.MINING_LOOT_ENCHANTABLE)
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
                .add(ItemsRegister.MYTHIC_PICKAXE.get());
        tag(Tags.Items.RAW_MATERIALS)
                .add(ItemsRegister.RAW_TIN.get());
        tag(Tags.Items.DUSTS)
                .add(ItemsRegister.TIN_DUST.get())
                .add(ItemsRegister.BRONZE_DUST.get())
                .add(ItemsRegister.RED_COAL_DUST.get())
                .add(ItemsRegister.COAL_DUST.get())
                .add(ItemsRegister.COPPER_DUST.get())
                .add(ItemsRegister.IRON_DUST.get())
                .add(ItemsRegister.GOLD_DUST.get());
        tag(Tags.Items.INGOTS)
                .add(ItemsRegister.TIN_INGOT.get())
                .add(ItemsRegister.BRONZE_INGOT.get())
                .add(ItemsRegister.RED_STEEL_INGOT.get())
                .add(ItemsRegister.STEEL_INGOT.get())
                .add(ItemsRegister.MYSTIC_STEEL_INGOT.get());
        tag(Tags.Items.NUGGETS)
                .add(ItemsRegister.TIN_NUGGET.get())
                .add(ItemsRegister.BRONZE_NUGGET.get());
        tag(Tags.Items.GEMS)
                .add(ItemsRegister.MYSTIC_GEM.get());
//        tag(Tags.Items.STORAGE_BLOCKS);
        tag(ItemTags.HEAD_ARMOR)
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get());
        tag(ItemTags.CHEST_ARMOR)
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR)
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR)
                .add(ItemsRegister.TIN_BOOTS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get())
                .add(ItemsRegister.STEEL_BOOTS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());
        tag(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                .add(ItemsRegister.TIN_HELMET.get())
                .add(ItemsRegister.BRONZE_HELMET.get())
                .add(ItemsRegister.STEEL_HELMET.get())
                .add(ItemsRegister.RED_STEEL_HELMET.get())
                .add(ItemsRegister.MYSTIC_STEEL_HELMET.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_HELMET.get());
        tag(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                .add(ItemsRegister.TIN_CHESTPLATE.get())
                .add(ItemsRegister.BRONZE_CHESTPLATE.get())
                .add(ItemsRegister.STEEL_CHESTPLATE.get())
                .add(ItemsRegister.RED_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR_ENCHANTABLE)
                .add(ItemsRegister.TIN_LEGGINGS.get())
                .add(ItemsRegister.BRONZE_LEGGINGS.get())
                .add(ItemsRegister.STEEL_LEGGINGS.get())
                .add(ItemsRegister.RED_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYSTIC_STEEL_LEGGINGS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(ItemsRegister.TIN_BOOTS.get())
                .add(ItemsRegister.BRONZE_BOOTS.get())
                .add(ItemsRegister.STEEL_BOOTS.get())
                .add(ItemsRegister.RED_STEEL_BOOTS.get())
                .add(ItemsRegister.MYSTIC_STEEL_BOOTS.get())
                .add(ItemsRegister.MYTHIC_MYSTIC_BOOTS.get());

        tag(ItemTags.BOW_ENCHANTABLE)
                .add(ItemsRegister.REINFORCED_BOW.get())
                .add(ItemsRegister.TEST_BOW.get())
                .add(ItemsRegister.MYSTIC_BOW.get())
                .add(ItemsRegister.MYTHIC_BOW.get());

        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ItemsRegister.REINFORCED_BOW.get())
                .add(ItemsRegister.TEST_BOW.get())
                .add(ItemsRegister.MYSTIC_BOW.get())
                .add(ItemsRegister.MYTHIC_BOW.get())
                .add(ItemsRegister.TIN_SHOVEL.get())
                .add(ItemsRegister.BRONZE_SHOVEL.get())
                .add(ItemsRegister.STEEL_SHOVEL.get())
                .add(ItemsRegister.RED_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYSTIC_STEEL_SHOVEL.get())
                .add(ItemsRegister.MYTHIC_SHOVEL.get())
                .add(ItemsRegister.TIN_AXE.get())
                .add(ItemsRegister.BRONZE_AXE.get())
                .add(ItemsRegister.STEEL_AXE.get())
                .add(ItemsRegister.RED_STEEL_AXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_AXE.get())
                .add(ItemsRegister.MYTHIC_AXE.get())
                .add(ItemsRegister.TIN_PICKAXE.get())
                .add(ItemsRegister.BRONZE_PICKAXE.get())
                .add(ItemsRegister.STEEL_PICKAXE.get())
                .add(ItemsRegister.RED_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYSTIC_STEEL_PICKAXE.get())
                .add(ItemsRegister.MYTHIC_HOE.get())
                .add(ItemsRegister.TIN_HOE.get())
                .add(ItemsRegister.BRONZE_HOE.get())
                .add(ItemsRegister.STEEL_HOE.get())
                .add(ItemsRegister.RED_STEEL_HOE.get())
                .add(ItemsRegister.MYSTIC_STEEL_HOE.get())
                .add(ItemsRegister.MYTHIC_PICKAXE.get())
                .add(ItemsRegister.TIN_SWORD.get())
                .add(ItemsRegister.BRONZE_SWORD.get())
                .add(ItemsRegister.STEEL_SWORD.get())
                .add(ItemsRegister.RED_STEEL_SWORD.get())
                .add(ItemsRegister.MYSTIC_STEEL_SWORD.get())
                .add(ItemsRegister.MYTHIC_SWORD.get())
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

        tag(BOWS)
                .add(ItemsRegister.REINFORCED_BOW.get())
                .add(ItemsRegister.TEST_BOW.get())
                .add(ItemsRegister.MYSTIC_BOW.get())
                .add(ItemsRegister.MYTHIC_BOW.get());

        tag(RANGED_WEAPON)
                .add(ItemsRegister.REINFORCED_BOW.get())
                .add(ItemsRegister.TEST_BOW.get())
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
                .add(ItemsRegister.MYTHIC_SWORD.get())
                .add(ItemsRegister.MYTHIC_AXE.get());
        tag(RAW_TIN)
                .add(ItemsRegister.RAW_TIN.get());
//        tag(INGOT_TIN)
//                .add(ItemsRegister.TIN_INGOT.get());
//        tag(NUGGET_TIN)
//                .add(ItemsRegister.TIN_NUGGET.get());
//        tag(DUST_TIN)
//                .add(ItemsRegister.TIN_DUST.get());

        this.tag(ItemTags.TRIMMABLE_ARMOR)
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

        this.tag(ItemTags.TRIM_MATERIALS)
                .add(ItemsRegister.TIN_INGOT.get())
                .add(ItemsRegister.BRONZE_INGOT.get())
                .add(ItemsRegister.STEEL_INGOT.get())
                .add(ItemsRegister.RED_STEEL_INGOT.get())
                .add(ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .add(ItemsRegister.MYSTIC_GEM.get());

        this.tag(ItemTags.TRIM_TEMPLATES)
                .add(ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get());

        this.tag(ItemTags.LOGS_THAT_BURN)
                .add(BlockRegister.BLOODWOOD_LOG.get().asItem())
                .add(BlockRegister.BOW_ELDER_LOG.get().asItem())
                .add(BlockRegister.PURPLE_HEART_LOG.get().asItem())
                .add(BlockRegister.ENCHANTED_MYSTIC_LOG.get().asItem())
                .add(BlockRegister.BLOODWOOD_WOOD.get().asItem())
                .add(BlockRegister.BOW_ELDER_WOOD.get().asItem())
                .add(BlockRegister.PURPLE_HEART_WOOD.get().asItem())
                .add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get().asItem())
                .add(BlockRegister.STRIPPED_BLOODWOOD_LOG.get().asItem())
                .add(BlockRegister.STRIPPED_BOW_ELDER_LOG.get().asItem())
                .add(BlockRegister.STRIPPED_PURPLE_HEART_LOG.get().asItem())
                .add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get().asItem())
                .add(BlockRegister.STRIPPED_BLOODWOOD_WOOD.get().asItem())
                .add(BlockRegister.STRIPPED_BOW_ELDER_WOOD.get().asItem())
                .add(BlockRegister.STRIPPED_PURPLE_HEART_WOOD.get().asItem())
                .add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get().asItem());

        this.tag(ItemTags.PLANKS)
                .add(BlockRegister.BLOODWOOD_PLANKS.asItem())
                .add(BlockRegister.BOW_ELDER_PLANKS.asItem())
                .add(BlockRegister.PURPLE_HEART_PLANKS.asItem())
                .add(BlockRegister.ENCHANTED_MYSTIC_PLANKS.asItem());

    }
    private static TagKey<Item> forgeTag(String name) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
    }
    @Override
    public String getName() {
        return "Mystic Tools Item Tags";
    }
}
