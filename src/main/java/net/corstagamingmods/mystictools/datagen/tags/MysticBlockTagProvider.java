package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class MysticBlockTagProvider extends BlockTagsProvider {
    public MysticBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MysticTools.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BlockRegister.TIN_BLOCK.get())
                .add(BlockRegister.RAW_TIN_BLOCK.get())
                .add(BlockRegister.TIN_ORE.get())
                .add(BlockRegister.DEEPSLATE_TIN_ORE.get())
                .add(BlockRegister.RED_COAL_BLOCK.get())
                .add(BlockRegister.DEEPSLATE_RED_COAL_ORE.get())
                .add(BlockRegister.RED_COAL_ORE.get())
                .add(BlockRegister.END_MYSTIC_ORE.get())
                .add(BlockRegister.NETHER_MYSTIC_ORE.get())
                .add(BlockRegister.BRONZE_BLOCK.get())
                .add(BlockRegister.TEST_BLOCK.get())
                .add(BlockRegister.TEST_BLOCK_STAIRS.get())
                .add(BlockRegister.TEST_BLOCK_SLAB.get())
                .add(BlockRegister.TEST_BLOCK_FENCE.get())
                .add(BlockRegister.TEST_BLOCK_FENCE_GATE.get())
                .add(BlockRegister.TEST_BLOCK_PRESSURE_PLATE.get())
                .add(BlockRegister.TEST_BLOCK_BUTTON.get())
                .add(BlockRegister.TEST_BLOCK_TRAPDOOR.get())
                .add(BlockRegister.TEST_BLOCK_DOOR.get())
                .add(BlockRegister.TEST_BLOCK_WALL.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(BlockRegister.TIN_BLOCK.get())
                .add(BlockRegister.BRONZE_BLOCK.get())
                .add(BlockRegister.TIN_ORE.get())
                .add(BlockRegister.DEEPSLATE_TIN_ORE.get())
                .add(BlockRegister.RAW_TIN_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(BlockRegister.RED_COAL_BLOCK.get())
                .add(BlockRegister.DEEPSLATE_RED_COAL_ORE.get())
                .add(BlockRegister.RED_COAL_ORE.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(BlockRegister.NETHER_MYSTIC_ORE.get())
                .add(BlockRegister.END_MYSTIC_ORE.get());

        this.tag(BlockTags.LOGS_THAT_BURN)
                .add(BlockRegister.BLOODWOOD_LOG.get())
                .add(BlockRegister.BOW_ELDER_LOG.get())
                .add(BlockRegister.PURPLE_HEART_LOG.get())
                .add(BlockRegister.ENCHANTED_MYSTIC_LOG.get())
                .add(BlockRegister.BLOODWOOD_WOOD.get())
                .add(BlockRegister.BOW_ELDER_WOOD.get())
                .add(BlockRegister.PURPLE_HEART_WOOD.get())
                .add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get())
                .add(BlockRegister.STRIPPED_BLOODWOOD_LOG.get())
                .add(BlockRegister.STRIPPED_BOW_ELDER_LOG.get())
                .add(BlockRegister.STRIPPED_PURPLE_HEART_LOG.get())
                .add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get())
                .add(BlockRegister.STRIPPED_BLOODWOOD_WOOD.get())
                .add(BlockRegister.STRIPPED_BOW_ELDER_WOOD.get())
                .add(BlockRegister.STRIPPED_PURPLE_HEART_WOOD.get())
                .add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());

        tag(BlockTags.WALLS)
                .add(BlockRegister.TEST_BLOCK_WALL.get());

        tag(BlockTags.FENCES)
                .add(BlockRegister.BLOODWOOD_FENCE.get())
                .add(BlockRegister.BOW_ELDER_FENCE.get())
                .add(BlockRegister.PURPLE_HEART_FENCE.get())
                .add(BlockRegister.ENCHANTED_MYSTIC_FENCE.get())
                .add(BlockRegister.TEST_BLOCK_FENCE.get());

        tag(BlockTags.FENCE_GATES)
                .add(BlockRegister.BLOODWOOD_FENCE_GATE.get())
                .add(BlockRegister.BOW_ELDER_FENCE_GATE.get())
                .add(BlockRegister.PURPLE_HEART_FENCE_GATE.get())
                .add(BlockRegister.ENCHANTED_MYSTIC_FENCE_GATE.get())
                .add(BlockRegister.TEST_BLOCK_FENCE_GATE.get());
    }
}
