package net.corstagamingmods.mystictools.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class MysticTiers {

    public static final TagKey<Block> TIN_TOOL_TAG = BlockTags.create(ResourceLocation.withDefaultNamespace("mineable/pickaxe"));
    public static final TagKey<Block> BRONZE_TOOL_TAG = BlockTags.create(ResourceLocation.withDefaultNamespace("mineable/pickaxe"));
    public static final TagKey<Block> STEEL_TOOL_TAG = BlockTags.create(ResourceLocation.withDefaultNamespace("mineable/pickaxe"));
    public static final TagKey<Block> RED_STEEL_TOOL_TAG = BlockTags.create(ResourceLocation.withDefaultNamespace("mineable/pickaxe"));
    public static final TagKey<Block> MYSTIC_STEEL_TOOL_TAG = BlockTags.create(ResourceLocation.withDefaultNamespace("mineable/pickaxe"));

    private static Object TagRegistry;
    public static final TagKey<Block> TIN_TIER_TAG = MysticTagRegister.NEEDS_TIN_TOOL;
    public static final TagKey<Block> BRONZE_TIER_TAG = MysticTagRegister.NEEDS_BRONZE_TOOL;
    public static final TagKey<Block> STEEL_TIER_TAG = MysticTagRegister.NEEDS_STEEL_TOOL;
    public static final TagKey<Block> RED_STEEL_TIER_TAG = MysticTagRegister.NEEDS_RED_STEEL_TOOL;
    public static final TagKey<Block> MYSTIC_STEEL_TIER_TAG = MysticTagRegister.NEEDS_MYSTIC_STEEL_TOOL;
}
