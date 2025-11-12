package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.corstagamingmods.mystictools.util.MysticTagRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagEntry;
import net.neoforged.neoforge.common.Tags;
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
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TIN_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.RAW_TIN_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TIN_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.DEEPSLATE_TIN_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.RED_COAL_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.DEEPSLATE_RED_COAL_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.RED_COAL_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.END_MYSTIC_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.NETHER_MYSTIC_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.BRONZE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_STAIRS.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_SLAB.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_FENCE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_FENCE_GATE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_PRESSURE_PLATE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_BUTTON.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_TRAPDOOR.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_DOOR.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.TEST_BLOCK_WALL.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.EXPERIENCE_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.DEEPSLATE_EXPERIENCE_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.NETHER_EXPERIENCE_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.END_EXPERIENCE_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.STEEL_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.RED_STEEL_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.MYSTIC_STEEL_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BlockRegister.MYSTIC_CRUSHER.get());

        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(BlockRegister.NETHER_MYSTIC_ORE.get());
        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(BlockRegister.END_MYSTIC_ORE.get());
        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(BlockRegister.TIN_ORE.get());
        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(BlockRegister.DEEPSLATE_TIN_ORE.get());
        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(BlockRegister.EXPERIENCE_ORE.get());
        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(BlockRegister.STEEL_BLOCK.get());
        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(BlockRegister.RED_STEEL_BLOCK.get());
        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(BlockRegister.MYSTIC_STEEL_BLOCK.get());

        tag(BlockTags.NEEDS_STONE_TOOL).add(BlockRegister.TIN_BLOCK.get());
        tag(BlockTags.NEEDS_STONE_TOOL).add(BlockRegister.BRONZE_BLOCK.get());
        tag(BlockTags.NEEDS_STONE_TOOL).add(BlockRegister.TIN_ORE.get());
        tag(BlockTags.NEEDS_STONE_TOOL).add(BlockRegister.DEEPSLATE_TIN_ORE.get());
        tag(BlockTags.NEEDS_STONE_TOOL).add(BlockRegister.RAW_TIN_BLOCK.get());
        tag(BlockTags.NEEDS_STONE_TOOL).add(BlockRegister.RED_COAL_BLOCK.get());

        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.RED_COAL_BLOCK.get());
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.DEEPSLATE_RED_COAL_ORE.get());
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.RED_COAL_ORE.get());
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.NETHER_MYSTIC_ORE.get());
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.END_MYSTIC_ORE.get());
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.EXPERIENCE_ORE.get());
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.STEEL_BLOCK.get());
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.RED_STEEL_BLOCK.get());
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(BlockRegister.MYSTIC_STEEL_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL).add(BlockRegister.EXPERIENCE_ORE.get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(BlockRegister.DEEPSLATE_EXPERIENCE_ORE.get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(BlockRegister.NETHER_EXPERIENCE_ORE.get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(BlockRegister.END_EXPERIENCE_ORE.get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(BlockRegister.STEEL_BLOCK.get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(BlockRegister.RED_STEEL_BLOCK.get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(BlockRegister.MYSTIC_STEEL_BLOCK.get());

        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL).add(BlockRegister.RED_COAL_BLOCK.get());
        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL).add(BlockRegister.DEEPSLATE_RED_COAL_ORE.get());
        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL).add(BlockRegister.RED_COAL_ORE.get());
        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL).add(BlockRegister.NETHER_MYSTIC_ORE.get());
        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL).add(BlockRegister.END_MYSTIC_ORE.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(BlockRegister.DEEPSLATE_RED_COAL_ORE.get());
        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(BlockRegister.RED_COAL_ORE.get());

        tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL).add(BlockRegister.NETHER_MYSTIC_ORE.get());
        tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL).add(BlockRegister.END_MYSTIC_ORE.get());

        tag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL).add(BlockRegister.NETHER_MYSTIC_ORE.get());
        tag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL).add(BlockRegister.END_MYSTIC_ORE.get());

        tag(MysticTagRegister.NEEDS_RED_STEEL_TOOL).add(BlockRegister.NETHER_MYSTIC_ORE.get());
        tag(MysticTagRegister.NEEDS_RED_STEEL_TOOL).add(BlockRegister.END_MYSTIC_ORE.get());

        tag(Tags.Blocks.RELOCATION_NOT_SUPPORTED).add(BlockRegister.NETHER_MYSTIC_ORE.get());
        tag(Tags.Blocks.RELOCATION_NOT_SUPPORTED).add(BlockRegister.END_MYSTIC_ORE.get());

        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.BLOODWOOD_LOG.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.BOW_ELDER_LOG.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.PURPLE_HEART_LOG.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.ENCHANTED_MYSTIC_LOG.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.BLOODWOOD_WOOD.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.BOW_ELDER_WOOD.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.PURPLE_HEART_WOOD.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_BLOODWOOD_LOG.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_BOW_ELDER_LOG.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_PURPLE_HEART_LOG.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_BLOODWOOD_WOOD.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_BOW_ELDER_WOOD.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_PURPLE_HEART_WOOD.get());
        this.tag(BlockTags.LOGS_THAT_BURN).add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());

        tag(BlockTags.LOGS).add(BlockRegister.BLOODWOOD_LOG.get());
        tag(BlockTags.LOGS).add(BlockRegister.BOW_ELDER_LOG.get());
        tag(BlockTags.LOGS).add(BlockRegister.PURPLE_HEART_LOG.get());
        tag(BlockTags.LOGS).add(BlockRegister.ENCHANTED_MYSTIC_LOG.get());
        tag(BlockTags.LOGS).add(BlockRegister.BLOODWOOD_WOOD.get());
        tag(BlockTags.LOGS).add(BlockRegister.BOW_ELDER_WOOD.get());
        tag(BlockTags.LOGS).add(BlockRegister.PURPLE_HEART_WOOD.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_BLOODWOOD_LOG.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_BOW_ELDER_LOG.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_PURPLE_HEART_LOG.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_BLOODWOOD_WOOD.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_BOW_ELDER_WOOD.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_PURPLE_HEART_WOOD.get());
        tag(BlockTags.LOGS).add(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());

        tag(BlockTags.WALLS).add(BlockRegister.TEST_BLOCK_WALL.get());

        tag(BlockTags.FENCES).add(BlockRegister.BLOODWOOD_FENCE.get());
        tag(BlockTags.FENCES).add(BlockRegister.BOW_ELDER_FENCE.get());
        tag(BlockTags.FENCES).add(BlockRegister.PURPLE_HEART_FENCE.get());
        tag(BlockTags.FENCES).add(BlockRegister.ENCHANTED_MYSTIC_FENCE.get());
        tag(BlockTags.FENCES).add(BlockRegister.TEST_BLOCK_FENCE.get());

        tag(BlockTags.FENCE_GATES).add(BlockRegister.BLOODWOOD_FENCE_GATE.get());
        tag(BlockTags.FENCE_GATES).add(BlockRegister.BOW_ELDER_FENCE_GATE.get());
        tag(BlockTags.FENCE_GATES).add(BlockRegister.PURPLE_HEART_FENCE_GATE.get());
        tag(BlockTags.FENCE_GATES).add(BlockRegister.ENCHANTED_MYSTIC_FENCE_GATE.get());
        tag(BlockTags.FENCE_GATES).add(BlockRegister.TEST_BLOCK_FENCE_GATE.get());
    }
}
