package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.util.MysticTagRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class MysticBlockTagProvider extends BlockTagsProvider {
    public MysticBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MysticTools.MOD_ID, existingFileHelper);
    }

    public static final TagKey<Block> ALLTHEMODIUM = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "incorrect_for_allthemodium_tool"));
    public static final TagKey<Block> VIBRANIUM = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "incorrect_for_vibranium_tool"));
    public static final TagKey<Block> UNOBTAINIUM = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "incorrect_for_unobtainium_tool"));
    public static final TagKey<Block> ALLOY = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "incorrect_for_allthemodiumalloy_tool"));

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ALLTHEMODIUM)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(VIBRANIUM)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(UNOBTAINIUM)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(ALLOY)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(BlockTags.LEAVES)
                .add(BlocksRegister.BLOODWOOD_LEAVES.get())
                .add(BlocksRegister.BOW_ELDER_LEAVES.get())
                .add(BlocksRegister.PURPLE_HEART_LEAVES.get())
                .add(BlocksRegister.ENCHANTED_MYSTIC_LEAVES.get())
                .add(Block.byItem(BlocksRegister.BLOODWOOD_LEAVES.asItem()))
                .add(Block.byItem(BlocksRegister.BOW_ELDER_LEAVES.asItem()))
                .add(Block.byItem(BlocksRegister.PURPLE_HEART_LEAVES.asItem()))
                .add(Block.byItem(BlocksRegister.ENCHANTED_MYSTIC_LEAVES.asItem()));

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BlocksRegister.TIN_BLOCK.get())
                .add(BlocksRegister.RAW_TIN_BLOCK.get())
                .add(BlocksRegister.TIN_ORE.get())
                .add(BlocksRegister.DEEPSLATE_TIN_ORE.get())
                .add(BlocksRegister.RED_COAL_BLOCK.get())
                .add(BlocksRegister.DEEPSLATE_RED_COAL_ORE.get())
                .add(BlocksRegister.RED_COAL_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get())
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.BRONZE_BLOCK.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_STAIRS.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_SLAB.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_FENCE.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_PRESSURE_PLATE.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_BUTTON.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_TRAPDOOR.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_DOOR.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_WALL.get())
                .add(BlocksRegister.EXPERIENCE_ORE.get())
                .add(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get())
                .add(BlocksRegister.NETHER_EXPERIENCE_ORE.get())
                .add(BlocksRegister.END_EXPERIENCE_ORE.get())
                .add(BlocksRegister.STEEL_BLOCK.get())
                .add(BlocksRegister.RED_STEEL_BLOCK.get())
                .add(BlocksRegister.MYSTIC_STEEL_BLOCK.get())
                .add(BlocksRegister.MYTHIC_ANVIL.get())
                .add(BlocksRegister.RED_STEEL_ANVIL.get());

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BlocksRegister.RED_STEEL_GENERATOR.get())
                .add(BlocksRegister.CATALYST_REPLICATOR.get());
        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(BlocksRegister.RED_STEEL_GENERATOR.get());
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BlocksRegister.POWERED_MYSTIC_CRUSHER.get())
                .add(BlocksRegister.ENERGY_STORAGE_CELL.get())
                .add(BlocksRegister.RED_STEEL_ENERGY_CELL.get())
                .add(BlocksRegister.MYSTIC_ENERGY_CELL.get())
                .add(BlocksRegister.MYTHIC_ENERGY_CELL.get())
                .add(BlocksRegister.MYSTIC_FLUID_TANK.get())
                .add(BlocksRegister.MYSTIC_FLUID_TANK.get())
                .add(BlocksRegister.CREATIVE_FLUID_TANK.get())
                .add(BlocksRegister.MYSTIC_ALTAR.get());
        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(BlocksRegister.POWERED_MYSTIC_CRUSHER.get())
                .add(BlocksRegister.ENERGY_STORAGE_CELL.get())
                .add(BlocksRegister.RED_STEEL_ENERGY_CELL.get())
                .add(BlocksRegister.MYSTIC_ENERGY_CELL.get())
                .add(BlocksRegister.MYTHIC_ENERGY_CELL.get())
                .add(BlocksRegister.MYSTIC_FLUID_TANK.get())
                .add(BlocksRegister.MYSTIC_FLUID_TANK.get())
                .add(BlocksRegister.CREATIVE_FLUID_TANK.get());
        // Inside MysticBlockTagProvider#addTags(HolderLookup.Provider provider):
        var pickaxeTag = this.tag(BlockTags.MINEABLE_WITH_PICKAXE);
        BlocksRegister.ITEM_PIPES.values().forEach(b -> pickaxeTag.add(b.get()));
        BlocksRegister.FLUID_PIPES.values().forEach(b -> pickaxeTag.add(b.get()));
        BlocksRegister.ENERGY_CABLES.values().forEach(b -> pickaxeTag.add(b.get()));

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                BlocksRegister.MYSTIC_WIRELESS_CRYSTAL.get(),
                BlocksRegister.MYTHIC_WIRELESS_CRYSTAL.get(),
                BlocksRegister.MYSTIC_IO_CRYSTAL.get(),
                BlocksRegister.MYTHIC_IO_CRYSTAL.get()
        );

        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get())
                .add(BlocksRegister.TIN_ORE.get())
                .add(BlocksRegister.DEEPSLATE_TIN_ORE.get())
                .add(BlocksRegister.EXPERIENCE_ORE.get())
                .add(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get())
                .add(BlocksRegister.NETHER_EXPERIENCE_ORE.get())
                .add(BlocksRegister.END_EXPERIENCE_ORE.get())
                .add(BlocksRegister.STEEL_BLOCK.get())
                .add(BlocksRegister.RED_STEEL_BLOCK.get())
                .add(BlocksRegister.MYSTIC_STEEL_BLOCK.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(BlocksRegister.TIN_BLOCK.get())
                .add(BlocksRegister.BRONZE_BLOCK.get())
                .add(BlocksRegister.TIN_ORE.get())
                .add(BlocksRegister.EXPERIENCE_ORE.get())
                .add(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get())
                .add(BlocksRegister.NETHER_EXPERIENCE_ORE.get())
                .add(BlocksRegister.END_EXPERIENCE_ORE.get())
                .add(BlocksRegister.DEEPSLATE_TIN_ORE.get())
                .add(BlocksRegister.RAW_TIN_BLOCK.get())
                .add(BlocksRegister.RED_COAL_BLOCK.get());

        tag(BlockTags.INCORRECT_FOR_STONE_TOOL)
                .add(BlocksRegister.RED_COAL_BLOCK.get())
                .add(BlocksRegister.DEEPSLATE_RED_COAL_ORE.get())
                .add(BlocksRegister.RED_COAL_ORE.get())
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get())
                .add(BlocksRegister.STEEL_BLOCK.get())
                .add(BlocksRegister.RED_STEEL_BLOCK.get())
                .add(BlocksRegister.MYSTIC_STEEL_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(BlocksRegister.EXPERIENCE_ORE.get())
                .add(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get())
                .add(BlocksRegister.NETHER_EXPERIENCE_ORE.get())
                .add(BlocksRegister.END_EXPERIENCE_ORE.get())
                .add(BlocksRegister.STEEL_BLOCK.get())
                .add(BlocksRegister.RED_STEEL_BLOCK.get())
                .add(BlocksRegister.MYSTIC_STEEL_BLOCK.get());

        tag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL)
                .add(BlocksRegister.RED_COAL_BLOCK.get())
                .add(BlocksRegister.DEEPSLATE_RED_COAL_ORE.get())
                .add(BlocksRegister.RED_COAL_ORE.get())
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(BlocksRegister.DEEPSLATE_RED_COAL_ORE.get())
                .add(BlocksRegister.RED_COAL_ORE.get());

        tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(MysticTagRegister.NEEDS_RED_STEEL_TOOL)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        tag(Tags.Blocks.RELOCATION_NOT_SUPPORTED)
                .add(BlocksRegister.NETHER_MYSTIC_ORE.get())
                .add(BlocksRegister.END_MYSTIC_ORE.get());

        this.tag(BlockTags.ANVIL)
                .add(BlocksRegister.RED_STEEL_ANVIL.get())
                .add(BlocksRegister.MYTHIC_ANVIL.get());


        tag(BlockTags.LOGS_THAT_BURN)
                .add(BlocksRegister.BLOODWOOD_LOG.get())
                .add(BlocksRegister.BOW_ELDER_LOG.get())
                .add(BlocksRegister.PURPLE_HEART_LOG.get())
                .add(BlocksRegister.ENCHANTED_MYSTIC_LOG.get())
                .add(BlocksRegister.BLOODWOOD_WOOD.get())
                .add(BlocksRegister.BOW_ELDER_WOOD.get())
                .add(BlocksRegister.PURPLE_HEART_WOOD.get())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get())
                .add(BlocksRegister.STRIPPED_BLOODWOOD_LOG.get())
                .add(BlocksRegister.STRIPPED_BOW_ELDER_LOG.get())
                .add(BlocksRegister.STRIPPED_PURPLE_HEART_LOG.get())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get())
                .add(BlocksRegister.STRIPPED_BLOODWOOD_WOOD.get())
                .add(BlocksRegister.STRIPPED_BOW_ELDER_WOOD.get())
                .add(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD.get())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());

        tag(BlockTags.LOGS)
                .add(BlocksRegister.BLOODWOOD_LOG.get())
                .add(BlocksRegister.BOW_ELDER_LOG.get())
                .add(BlocksRegister.PURPLE_HEART_LOG.get())
                .add(BlocksRegister.ENCHANTED_MYSTIC_LOG.get())
                .add(BlocksRegister.BLOODWOOD_WOOD.get())
                .add(BlocksRegister.BOW_ELDER_WOOD.get())
                .add(BlocksRegister.PURPLE_HEART_WOOD.get())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get())
                .add(BlocksRegister.STRIPPED_BLOODWOOD_LOG.get())
                .add(BlocksRegister.STRIPPED_BOW_ELDER_LOG.get())
                .add(BlocksRegister.STRIPPED_PURPLE_HEART_LOG.get())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get())
                .add(BlocksRegister.STRIPPED_BLOODWOOD_WOOD.get())
                .add(BlocksRegister.STRIPPED_BOW_ELDER_WOOD.get())
                .add(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD.get())
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());

        tag(BlockTags.WALLS)
                .add(BlocksRegister.ANIMATED_RAINBOW_WALL.get());

        tag(BlockTags.FENCES)
                .add(BlocksRegister.BLOODWOOD_FENCE.get())
                .add(BlocksRegister.BOW_ELDER_FENCE.get())
                .add(BlocksRegister.PURPLE_HEART_FENCE.get())
                .add(BlocksRegister.ENCHANTED_MYSTIC_FENCE.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE.get());

        tag(BlockTags.FENCE_GATES)
                .add(BlocksRegister.BLOODWOOD_FENCE_GATE.get())
                .add(BlocksRegister.BOW_ELDER_FENCE_GATE.get())
                .add(BlocksRegister.PURPLE_HEART_FENCE_GATE.get())
                .add(BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE.get())
                .add(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE.get());

        tag(BlockTags.PLANKS)
                .add(BlocksRegister.BLOODWOOD_PLANKS.get())
                .add(BlocksRegister.BOW_ELDER_PLANKS.get())
                .add(BlocksRegister.PURPLE_HEART_PLANKS.get())
                .add(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get());

        tag(Tags.Blocks.STORAGE_BLOCKS)
                .add(BlocksRegister.TIN_BLOCK.get())
                .add(BlocksRegister.RAW_TIN_BLOCK.get())
                .add(BlocksRegister.BRONZE_BLOCK.get())
                .add(BlocksRegister.RED_COAL_BLOCK.get())
                .add(BlocksRegister.RED_STEEL_BLOCK.get())
                .add(BlocksRegister.MYSTIC_STEEL_BLOCK.get());
    }
}
