package net.corstagamingmods.mystictools.util;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class MysticTagRegister {
    public static final TagKey<Block> NEEDS_TIN_TOOL = BlockTags.create(TagReference.forge("need_tin_tool"));
    public static final TagKey<Block> NEEDS_BRONZE_TOOL = BlockTags.create(TagReference.forge("need_bronze_tool"));
    public static final TagKey<Block> NEEDS_STEEL_TOOL = BlockTags.create(TagReference.forge("need_steel_tool"));
    public static final TagKey<Block> NEEDS_RED_STEEL_TOOL = BlockTags.create(TagReference.forge("need_red_steel_tool"));
    public static final TagKey<Block> NEEDS_MYSTIC_STEEL_TOOL = BlockTags.create(TagReference.forge("need_mystic_steel_tool"));

    public static final TagKey<Block> INCORRECT_FOR_TIN_TOOL = BlockTags.create(TagReference.forge("incorrect_for_tin_tool"));
    public static final TagKey<Block> INCORRECT_FOR_BRONZE_TOOL = BlockTags.create(TagReference.forge("incorrect_for_bronze_tool"));
    public static final TagKey<Block> INCORRECT_FOR_STEEL_TOOL = BlockTags.create(TagReference.forge("incorrect_for_steel_tool"));
    public static final TagKey<Block> INCORRECT_FOR_RED_STEEL_TOOL = BlockTags.create(TagReference.forge("incorrect_for_red_steel_tool"));
    public static final TagKey<Block> INCORRECT_FOR_MYSTIC_STEEL_TOOL = BlockTags.create(TagReference.forge("incorrect_for_mystic_steel_tool"));

}
