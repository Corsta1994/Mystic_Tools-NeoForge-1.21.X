package net.corstagamingmods.mystictools.util;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class MysticTagRegister {
    public static final TagKey<Block> NEEDS_MYSTIC_STEEL_TOOL = BlockTags.create(TagReference.forge("need_mystic_steel_tool"));
    public static final TagKey<Block> NEEDS_RED_STEEL_TOOL = BlockTags.create(TagReference.forge("need_red_steel_tool"));
    public static final TagKey<Block> NEEDS_MYTHIC_TOOL = BlockTags.create(TagReference.forge("need_mythic_tool"));
    public static final TagKey<Block> NEEDS_CELESTIAL_TOOL = BlockTags.create(TagReference.forge("need_celestial_tool"));


    public static final TagKey<Block> INCORRECT_FOR_RED_STEEL_TOOL = BlockTags.create(TagReference.forge("incorrect_for_red_steel_tool"));
    public static final TagKey<Block> INCORRECT_FOR_MYSTIC_STEEL_TOOL = BlockTags.create(TagReference.forge("incorrect_for_mystic_steel_tool"));
    public static final TagKey<Block> INCORRECT_FOR_MYTHIC_TOOL = BlockTags.create(TagReference.forge("incorrect_for_mythic_tool"));
    public static final TagKey<Block> INCORRECT_FOR_CELESTIAL_TOOL = BlockTags.create(TagReference.forge("incorrect_for_celestial_tool"));

    public static final TagKey<Item> CREATIVE_DRAWER_BLACKLIST = net.minecraft.tags.ItemTags.create(
            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(net.corstagamingmods.mystictools.MysticTools.MOD_ID, "creative_drawer_blacklist"));
    public static final TagKey<Item> CREATIVE_DRAWER_NBT_WHITELIST = net.minecraft.tags.ItemTags.create(
            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(net.corstagamingmods.mystictools.MysticTools.MOD_ID, "creative_drawer_nbt_whitelist"));
    public static final TagKey<net.minecraft.world.level.material.Fluid> CREATIVE_TANK_BLACKLIST = net.minecraft.tags.FluidTags.create(
            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(net.corstagamingmods.mystictools.MysticTools.MOD_ID, "creative_tank_blacklist"));

}
