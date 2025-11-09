package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class MysticTagRegister {
    public static final TagKey<Block> NEEDS_MYSTIC_STEEL_TOOL = BlockTags.create(TagReference.forge("need_mystic_steel_tool"));
    public static final TagKey<Block> NEEDS_RED_STEEL_TOOL = BlockTags.create(TagReference.forge("need_red_steel_tool"));
    public static final TagKey<Block> NEEDS_MYTHIC_TOOL = BlockTags.create(TagReference.forge("need_mythic_tool"));

    public static final TagKey<Block> INCORRECT_FOR_RED_STEEL_TOOL = BlockTags.create(TagReference.forge("incorrect_for_red_steel_tool"));
    public static final TagKey<Block> INCORRECT_FOR_MYSTIC_STEEL_TOOL = BlockTags.create(TagReference.forge("incorrect_for_mystic_steel_tool"));
    public static final TagKey<Block> INCORRECT_FOR_MYTHIC_TOOL = BlockTags.create(TagReference.forge("incorrect_for_mythic_tool"));
}
