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

    // Prevent other mods' end-game pickaxes from bypassing Red-Steel+ requirement on Mystic Ores
    public static final TagKey<Block> ALLTHEMODIUM = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "incorrect_for_allthemodium_tool"));
    public static final TagKey<Block> VIBRANIUM = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "incorrect_for_vibranium_tool"));
    public static final TagKey<Block> UNOBTAINIUM = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "incorrect_for_unobtainium_tool"));
    public static final TagKey<Block> ALLOY = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "incorrect_for_allthemodiumalloy_tool"));

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // --- 1. Mystic Ore Mining Restrictions (Red-Steel+ Only) ---
        Block[] mysticOres = {
                BlocksRegister.NETHER_MYSTIC_ORE.get(),
                BlocksRegister.END_MYSTIC_ORE.get()
        };

        tag(ALLTHEMODIUM).add(mysticOres);
        tag(VIBRANIUM).add(mysticOres);
        tag(UNOBTAINIUM).add(mysticOres);
        tag(ALLOY).add(mysticOres);

        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL)
                .add(mysticOres)
                .add(BlocksRegister.TIN_ORE.get(), BlocksRegister.DEEPSLATE_TIN_ORE.get())
                .add(BlocksRegister.EXPERIENCE_ORE.get(), BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get(),
                        BlocksRegister.NETHER_EXPERIENCE_ORE.get(), BlocksRegister.END_EXPERIENCE_ORE.get())
                .add(BlocksRegister.STEEL_BLOCK.get(), BlocksRegister.RED_STEEL_BLOCK.get(), BlocksRegister.MYSTIC_STEEL_BLOCK.get());

        tag(BlockTags.INCORRECT_FOR_STONE_TOOL)
                .add(mysticOres)
                .add(BlocksRegister.RED_COAL_BLOCK.get(), BlocksRegister.RED_COAL_ORE.get(), BlocksRegister.DEEPSLATE_RED_COAL_ORE.get())
                .add(BlocksRegister.STEEL_BLOCK.get(), BlocksRegister.RED_STEEL_BLOCK.get(), BlocksRegister.MYSTIC_STEEL_BLOCK.get());

        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL)
                .add(mysticOres)
                .add(BlocksRegister.RED_COAL_BLOCK.get(), BlocksRegister.RED_COAL_ORE.get(), BlocksRegister.DEEPSLATE_RED_COAL_ORE.get());

        tag(BlockTags.INCORRECT_FOR_IRON_TOOL).add(mysticOres);
        tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL).add(mysticOres);
        tag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL).add(mysticOres);
        tag(MysticTagRegister.NEEDS_RED_STEEL_TOOL).add(mysticOres);

        tag(BlockTags.NEEDS_STONE_TOOL).add(
                BlocksRegister.TIN_BLOCK.get(), BlocksRegister.RAW_TIN_BLOCK.get(),
                BlocksRegister.TIN_ORE.get(), BlocksRegister.DEEPSLATE_TIN_ORE.get(),
                BlocksRegister.BRONZE_BLOCK.get(), BlocksRegister.RED_COAL_BLOCK.get()
        );

        tag(BlockTags.NEEDS_IRON_TOOL).add(
                BlocksRegister.EXPERIENCE_ORE.get(), BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get(),
                BlocksRegister.NETHER_EXPERIENCE_ORE.get(), BlocksRegister.END_EXPERIENCE_ORE.get(),
                BlocksRegister.STEEL_BLOCK.get(), BlocksRegister.RED_STEEL_BLOCK.get(), BlocksRegister.MYSTIC_STEEL_BLOCK.get(),
                BlocksRegister.RED_STEEL_GENERATOR.get(), BlocksRegister.POWERED_MYSTIC_CRUSHER.get(),
                BlocksRegister.ELECTRIC_SMELTER.get(), BlocksRegister.ALLOY_SMELTER.get(),
                BlocksRegister.ARCANE_HARVESTER.get(), BlocksRegister.ARCANE_PLANTER.get(),
                BlocksRegister.FLUID_BOTTLER.get(), BlocksRegister.FLUID_MELTER.get(),
                BlocksRegister.ENERGY_STORAGE_CELL.get(), BlocksRegister.RED_STEEL_ENERGY_CELL.get(),
                BlocksRegister.MYSTIC_ENERGY_CELL.get(), BlocksRegister.MYTHIC_ENERGY_CELL.get(),
                BlocksRegister.MYSTIC_FLUID_TANK.get(), BlocksRegister.MYSTIC_ALTAR.get(),
                BlocksRegister.CATALYST_REPLICATOR.get()
        );

        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(
                BlocksRegister.RED_COAL_ORE.get(),
                BlocksRegister.DEEPSLATE_RED_COAL_ORE.get()
        );

        // --- 2. Pickaxe Mineable (Ores, Metal Blocks, Machines, Pipes, Crystals, Solar Panels) ---
        var pickaxeTag = tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                // Ores & Storage Blocks
                BlocksRegister.TIN_ORE.get(), BlocksRegister.DEEPSLATE_TIN_ORE.get(),
                BlocksRegister.RED_COAL_ORE.get(), BlocksRegister.DEEPSLATE_RED_COAL_ORE.get(),
                BlocksRegister.NETHER_MYSTIC_ORE.get(), BlocksRegister.END_MYSTIC_ORE.get(),
                BlocksRegister.EXPERIENCE_ORE.get(), BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get(),
                BlocksRegister.NETHER_EXPERIENCE_ORE.get(), BlocksRegister.END_EXPERIENCE_ORE.get(),
                BlocksRegister.RAW_TIN_BLOCK.get(), BlocksRegister.TIN_BLOCK.get(),
                BlocksRegister.BRONZE_BLOCK.get(), BlocksRegister.RED_COAL_BLOCK.get(),
                BlocksRegister.STEEL_BLOCK.get(), BlocksRegister.RED_STEEL_BLOCK.get(), BlocksRegister.MYSTIC_STEEL_BLOCK.get(),

                // Animated Rainbow Blocks
                BlocksRegister.ANIMATED_RAINBOW_BLOCK.get(), BlocksRegister.ANIMATED_RAINBOW_STAIRS.get(),
                BlocksRegister.ANIMATED_RAINBOW_SLAB.get(), BlocksRegister.ANIMATED_RAINBOW_FENCE.get(),
                BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE.get(), BlocksRegister.ANIMATED_RAINBOW_PRESSURE_PLATE.get(),
                BlocksRegister.ANIMATED_RAINBOW_BUTTON.get(), BlocksRegister.ANIMATED_RAINBOW_TRAPDOOR.get(),
                BlocksRegister.ANIMATED_RAINBOW_DOOR.get(), BlocksRegister.ANIMATED_RAINBOW_WALL.get(),

                // Anvils & Machines
                BlocksRegister.RED_STEEL_ANVIL.get(), BlocksRegister.MYTHIC_ANVIL.get(),
                BlocksRegister.RED_STEEL_GENERATOR.get(), BlocksRegister.POWERED_MYSTIC_CRUSHER.get(),
                BlocksRegister.ELECTRIC_SMELTER.get(), BlocksRegister.ALLOY_SMELTER.get(),
                BlocksRegister.ARCANE_HARVESTER.get(), BlocksRegister.ARCANE_PLANTER.get(),
                BlocksRegister.FLUID_BOTTLER.get(), BlocksRegister.FLUID_MELTER.get(),
                BlocksRegister.CATALYST_REPLICATOR.get(), BlocksRegister.MYSTIC_ALTAR.get(),
                BlocksRegister.MUSIC_SYNTHESIZER.get(), BlocksRegister.AUTO_JUKEBOX.get(), BlocksRegister.WIRELESS_SPEAKER.get(),
                BlocksRegister.PLAYER_CHARGING_CRYSTAL.get(), BlocksRegister.TELEPORTER_PAD.get(),
                BlocksRegister.WIRELESS_REDSTONE_TRANSCEIVER.get(), BlocksRegister.ARCANE_MAGNET_INHIBITOR.get(),

                // Energy Cells, Tanks & Creative Blocks
                BlocksRegister.ENERGY_STORAGE_CELL.get(), BlocksRegister.RED_STEEL_ENERGY_CELL.get(),
                BlocksRegister.MYSTIC_ENERGY_CELL.get(), BlocksRegister.MYTHIC_ENERGY_CELL.get(),
                BlocksRegister.CREATIVE_ENERGY_CELL.get(),
                BlocksRegister.MYSTIC_FLUID_TANK.get(), BlocksRegister.CREATIVE_FLUID_TANK.get(),
                BlocksRegister.CREATIVE_DRAWER.get(),

                // Wireless Crystals & Solar Panels
                BlocksRegister.MYSTIC_WIRELESS_CRYSTAL.get(), BlocksRegister.MYTHIC_WIRELESS_CRYSTAL.get(),
                BlocksRegister.MYSTIC_IO_CRYSTAL.get(), BlocksRegister.MYTHIC_IO_CRYSTAL.get(),
                BlocksRegister.BASIC_SOLAR_PANEL.get(), BlocksRegister.STEEL_SOLAR_PANEL.get(),
                BlocksRegister.RED_STEEL_SOLAR_PANEL.get(), BlocksRegister.MYSTIC_SOLAR_PANEL.get(),
                BlocksRegister.MYTHIC_SOLAR_PANEL.get()
        );
        BlocksRegister.ITEM_PIPES.values().forEach(b -> pickaxeTag.add(b.get()));
        BlocksRegister.FLUID_PIPES.values().forEach(b -> pickaxeTag.add(b.get()));
        BlocksRegister.ENERGY_CABLES.values().forEach(b -> pickaxeTag.add(b.get()));

        tag(BlockTags.ANVIL).add(BlocksRegister.RED_STEEL_ANVIL.get(), BlocksRegister.MYTHIC_ANVIL.get());

        // --- 3. Trees, Logs, Leaves, Saplings & Wood Blocks ---
        Block[] allLogsAndWoods = {
                BlocksRegister.BLOODWOOD_LOG.get(), BlocksRegister.BOW_ELDER_LOG.get(),
                BlocksRegister.PURPLE_HEART_LOG.get(), BlocksRegister.ENCHANTED_MYSTIC_LOG.get(),
                BlocksRegister.BLOODWOOD_WOOD.get(), BlocksRegister.BOW_ELDER_WOOD.get(),
                BlocksRegister.PURPLE_HEART_WOOD.get(), BlocksRegister.ENCHANTED_MYSTIC_WOOD.get(),
                BlocksRegister.STRIPPED_BLOODWOOD_LOG.get(), BlocksRegister.STRIPPED_BOW_ELDER_LOG.get(),
                BlocksRegister.STRIPPED_PURPLE_HEART_LOG.get(), BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get(),
                BlocksRegister.STRIPPED_BLOODWOOD_WOOD.get(), BlocksRegister.STRIPPED_BOW_ELDER_WOOD.get(),
                BlocksRegister.STRIPPED_PURPLE_HEART_WOOD.get(), BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get()
        };
        tag(BlockTags.LOGS_THAT_BURN).add(allLogsAndWoods);
        tag(BlockTags.LOGS).add(allLogsAndWoods);
        tag(BlockTags.LEAVES).add(
                BlocksRegister.BLOODWOOD_LEAVES.get(), BlocksRegister.BOW_ELDER_LEAVES.get(),
                BlocksRegister.PURPLE_HEART_LEAVES.get(), BlocksRegister.ENCHANTED_MYSTIC_LEAVES.get()
        );
        tag(BlockTags.SAPLINGS).add(
                BlocksRegister.BLOODWOOD_SAPLING.get(), BlocksRegister.BOW_ELDER_SAPLING.get(),
                BlocksRegister.PURPLE_HEART_SAPLING.get(), BlocksRegister.ENCHANTED_MYSTIC_SAPLING.get()
        );
        Block[] allPlanks = {
                BlocksRegister.BLOODWOOD_PLANKS.get(), BlocksRegister.BOW_ELDER_PLANKS.get(),
                BlocksRegister.PURPLE_HEART_PLANKS.get(), BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get()
        };
        tag(BlockTags.PLANKS).add(allPlanks);
        tag(BlockTags.WOODEN_STAIRS).add(
                BlocksRegister.BLOODWOOD_STAIRS.get(), BlocksRegister.BOW_ELDER_STAIRS.get(),
                BlocksRegister.PURPLE_HEART_STAIRS.get(), BlocksRegister.ENCHANTED_MYSTIC_STAIRS.get()
        );
        tag(BlockTags.WOODEN_SLABS).add(
                BlocksRegister.BLOODWOOD_SLAB.get(), BlocksRegister.BOW_ELDER_SLAB.get(),
                BlocksRegister.PURPLE_HEART_SLAB.get(), BlocksRegister.ENCHANTED_MYSTIC_SLAB.get()
        );
        tag(BlockTags.WOODEN_FENCES).add(
                BlocksRegister.BLOODWOOD_FENCE.get(), BlocksRegister.BOW_ELDER_FENCE.get(),
                BlocksRegister.PURPLE_HEART_FENCE.get(), BlocksRegister.ENCHANTED_MYSTIC_FENCE.get()
        );
        tag(BlockTags.FENCES).add(
                BlocksRegister.BLOODWOOD_FENCE.get(), BlocksRegister.BOW_ELDER_FENCE.get(),
                BlocksRegister.PURPLE_HEART_FENCE.get(), BlocksRegister.ENCHANTED_MYSTIC_FENCE.get(),
                BlocksRegister.ANIMATED_RAINBOW_FENCE.get()
        );
        tag(BlockTags.FENCE_GATES).add(
                BlocksRegister.BLOODWOOD_FENCE_GATE.get(), BlocksRegister.BOW_ELDER_FENCE_GATE.get(),
                BlocksRegister.PURPLE_HEART_FENCE_GATE.get(), BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE.get(),
                BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE.get()
        );
        tag(BlockTags.WOODEN_DOORS).add(
                BlocksRegister.BLOODWOOD_DOOR.get(), BlocksRegister.BOW_ELDER_DOOR.get(),
                BlocksRegister.PURPLE_HEART_DOOR.get(), BlocksRegister.ENCHANTED_MYSTIC_DOOR.get()
        );
        tag(BlockTags.WOODEN_TRAPDOORS).add(
                BlocksRegister.BLOODWOOD_TRAPDOOR.get(), BlocksRegister.BOW_ELDER_TRAPDOOR.get(),
                BlocksRegister.PURPLE_HEART_TRAPDOOR.get(), BlocksRegister.ENCHANTED_MYSTIC_TRAPDOOR.get()
        );
        tag(BlockTags.WOODEN_BUTTONS).add(
                BlocksRegister.BLOODWOOD_BUTTON.get(), BlocksRegister.BOW_ELDER_BUTTON.get(),
                BlocksRegister.PURPLE_HEART_BUTTON.get(), BlocksRegister.ENCHANTED_MYSTIC_BUTTON.get()
        );
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(
                BlocksRegister.BLOODWOOD_PRESSURE_PLATE.get(), BlocksRegister.BOW_ELDER_PRESSURE_PLATE.get(),
                BlocksRegister.PURPLE_HEART_PRESSURE_PLATE.get(), BlocksRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE.get()
        );
        tag(BlockTags.WALLS).add(BlocksRegister.ANIMATED_RAINBOW_WALL.get());
// --- 4. Common NeoForge c: Tags & Anti-Relocation Protection ---
        tag(Tags.Blocks.ORES).add(
                BlocksRegister.TIN_ORE.get(), BlocksRegister.DEEPSLATE_TIN_ORE.get(),
                BlocksRegister.RED_COAL_ORE.get(), BlocksRegister.DEEPSLATE_RED_COAL_ORE.get(),
                BlocksRegister.NETHER_MYSTIC_ORE.get(), BlocksRegister.END_MYSTIC_ORE.get(),
                BlocksRegister.EXPERIENCE_ORE.get(), BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get(),
                BlocksRegister.NETHER_EXPERIENCE_ORE.get(), BlocksRegister.END_EXPERIENCE_ORE.get()
        );
        tag(Tags.Blocks.STORAGE_BLOCKS).add(
                BlocksRegister.TIN_BLOCK.get(), BlocksRegister.RAW_TIN_BLOCK.get(),
                BlocksRegister.BRONZE_BLOCK.get(), BlocksRegister.RED_COAL_BLOCK.get(),
                BlocksRegister.STEEL_BLOCK.get(), BlocksRegister.RED_STEEL_BLOCK.get(), BlocksRegister.MYSTIC_STEEL_BLOCK.get()
        );
        tag(Tags.Blocks.RELOCATION_NOT_SUPPORTED).add(
                BlocksRegister.NETHER_MYSTIC_ORE.get(), BlocksRegister.END_MYSTIC_ORE.get(),
                BlocksRegister.CREATIVE_DRAWER.get(), BlocksRegister.CREATIVE_FLUID_TANK.get(), BlocksRegister.CREATIVE_ENERGY_CELL.get()
        );
    }
}