package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.util.TagReference;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class GlobalTagProvider {
    public static final TagKey<Block> NEEDS_TIN_TOOL = BlockTags.create(TagReference.forge("needs_tin_tool"));


}
