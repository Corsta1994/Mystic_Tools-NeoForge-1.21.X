package net.corstagamingmods.mystictools.block;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.baseblocks.BaseBlock;
import net.corstagamingmods.mystictools.block.baseblocks.BaseOreBlock;
import net.corstagamingmods.mystictools.block.baseblocks.BaseSaplingBlock;
import net.corstagamingmods.mystictools.block.crops.*;
import net.corstagamingmods.mystictools.block.crops.bushes.CoffeeBushBlock;
import net.corstagamingmods.mystictools.block.custom.*;
import net.corstagamingmods.mystictools.block.custom.PipeBlock;
import net.corstagamingmods.mystictools.block.custom.plush.AllayPlush;
import net.corstagamingmods.mystictools.block.custom.plush.FoxPlush;
import net.corstagamingmods.mystictools.block.entity.crystal.CrystalTier;
import net.corstagamingmods.mystictools.block.entity.crystal.EnergyCrystalBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.EnergyStorageBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.SolarPanelBlockEntity;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeBlockEntity;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeTier;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.config.WorldAndCommandsConfig;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.worldgen.tree.CustomTreeGrowers;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public abstract class BlocksRegister {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(MysticTools.MOD_ID);
    //Ores
    public static final DeferredBlock<Block> TIN_ORE = registerBlock("tin_ore", () -> new BaseOreBlock(SoundType.STONE, 3.0F, 3.0F,0,0));
    public static final DeferredBlock<Block> DEEPSLATE_TIN_ORE = registerBlock("deepslate_tin_ore", () -> new BaseOreBlock(SoundType.STONE, 3.0F, 3.0F,0,0));
    public static final DeferredBlock<Block> RED_COAL_ORE = registerBlock("red_coal_ore", () -> new BaseOreBlock(SoundType.STONE, 3.0F, 3.0F, 2, 5));
    public static final DeferredBlock<Block> DEEPSLATE_RED_COAL_ORE = registerBlock("deepslate_red_coal_ore", () -> new BaseOreBlock(SoundType.STONE, 3.0F, 3.0F, 2, 5));
    public static final DeferredBlock<Block> EXPERIENCE_ORE = registerBlock("experience_ore", () -> new BaseOreBlock(SoundType.STONE, 3.0F, 3.0F, 5, 10));
    public static final DeferredBlock<Block> DEEPSLATE_EXPERIENCE_ORE = registerBlock("deepslate_experience_ore", () -> new BaseOreBlock(SoundType.STONE, 3.0F, 3.0F, 5, 10));
    public static final DeferredBlock<Block> NETHER_EXPERIENCE_ORE = registerBlock("nether_experience_ore", () -> new BaseOreBlock(SoundType.STONE, 3.0F, 3.0F, 5, 10));
    public static final DeferredBlock<Block> END_EXPERIENCE_ORE = registerBlock("end_experience_ore", () -> new BaseOreBlock(SoundType.STONE, 3.0F, 3.0F, 5, 10));
    public static final DeferredBlock<Block> NETHER_MYSTIC_ORE = registerBlock("nether_mystic_ore", () -> new BaseOreBlock(SoundType.NETHERRACK, 3.0F, 3.0F, 10, 20) {
    @Override public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.mystictools.nether_mystic_ore.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        tooltipComponents.add(Component.translatable("tooltip.mystictools.nether_mystic_ore_line2.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        tooltipComponents.add(Component.translatable("tooltip.mystictools.nether_mystic_ore_line3.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);}});
    public static final DeferredBlock<Block> END_MYSTIC_ORE = registerBlock("end_mystic_ore", () -> new BaseOreBlock(SoundType.ANCIENT_DEBRIS, 3.0F, 3.0F, 10, 20) {
        @Override public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.end_mystic_ore.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            tooltipComponents.add(Component.translatable("tooltip.mystictools.end_mystic_ore_line2.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            tooltipComponents.add(Component.translatable("tooltip.mystictools.end_mystic_ore_line3.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);}});
    //Storage Blocks
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block", () -> new BaseBlock(SoundType.METAL, 3.0F, 3.0F, true));
    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock("tin_block", () -> new BaseBlock(SoundType.METAL,3.0F,3.0F,true));
    public static final DeferredBlock<Block> RED_COAL_BLOCK = registerBlock("red_coal_block", () -> new BaseBlock(SoundType.CALCITE, 3.0F, 3.0F,true));
    public static final DeferredBlock<Block> BRONZE_BLOCK = registerBlock("bronze_block", () -> new BaseBlock(SoundType.METAL, 3.0F, 3.0F,true));
    public static final DeferredBlock<Block> ANIMATED_RAINBOW_BLOCK = registerBlock("animated_rainbow_block", () -> new BaseBlock(SoundType.AMETHYST, 3.0F, 3.0F, false));
    public static final DeferredBlock<Block> STEEL_BLOCK = registerBlock("steel_block", () -> new BaseBlock(SoundType.METAL, 3.0F, 3.0F, false));
    public static final DeferredBlock<Block> RED_STEEL_BLOCK = registerBlock("red_steel_block", () -> new BaseBlock(SoundType.METAL, 3.0F, 3.0F, false));
    public static final DeferredBlock<Block> MYSTIC_STEEL_BLOCK = registerBlock("mystic_steel_block", () -> new BaseBlock(SoundType.METAL, 3.0F, 3.0F, false));
    //Log
    public static final DeferredBlock<Block> BLOODWOOD_LOG = registerBlock("bloodwood_log", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> BOW_ELDER_LOG = registerBlock("bow_elder_log", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> PURPLE_HEART_LOG = registerBlock("purple_heart_log", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> ENCHANTED_MYSTIC_LOG = registerBlock("enchanted_mystic_log", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LOG)));
    //Wood
    public static final DeferredBlock<Block> BLOODWOOD_WOOD = registerBlock("bloodwood_wood", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final DeferredBlock<Block> BOW_ELDER_WOOD = registerBlock("bow_elder_wood", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final DeferredBlock<Block> PURPLE_HEART_WOOD = registerBlock("purple_heart_wood", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final DeferredBlock<Block> ENCHANTED_MYSTIC_WOOD = registerBlock("enchanted_mystic_wood", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_WOOD)));
    //Stripped Log
    public static final DeferredBlock<Block> STRIPPED_BLOODWOOD_LOG = registerBlock("stripped_bloodwood_log", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_BOW_ELDER_LOG = registerBlock("stripped_bow_elder_log", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_PURPLE_HEART_LOG = registerBlock("stripped_purple_heart_log", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_ENCHANTED_MYSTIC_LOG = registerBlock("stripped_enchanted_mystic_log", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_CHERRY_LOG)));
    //Stripped Wood
    public static final DeferredBlock<Block> STRIPPED_BLOODWOOD_WOOD = registerBlock("stripped_bloodwood_wood", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_BOW_ELDER_WOOD = registerBlock("stripped_bow_elder_wood", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_PURPLE_HEART_WOOD = registerBlock("stripped_purple_heart_wood", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_ENCHANTED_MYSTIC_WOOD = registerBlock("stripped_enchanted_mystic_wood", () -> new CustomFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_CHERRY_WOOD)));
    //Plank
    public static final DeferredBlock<Block> BLOODWOOD_PLANKS = registerBlock("bloodwood_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS)) {
        @Override
        public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return true;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 20;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 5;
        }
    });
    public static final DeferredBlock<Block> BOW_ELDER_PLANKS= registerBlock("bow_elder_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)) {
        @Override
        public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return true;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 20;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 5;
        }
    });
    public static final DeferredBlock<Block> PURPLE_HEART_PLANKS = registerBlock("purple_heart_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS)) {
        @Override
        public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return true;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 20;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 5;
        }
    });
    public static final DeferredBlock<Block> ENCHANTED_MYSTIC_PLANKS = registerBlock("enchanted_mystic_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS)) {
        @Override
        public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return true;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 20;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 5;
        }
    });
    //Stair
    public static final DeferredBlock<StairBlock> BLOODWOOD_STAIRS = registerBlock("bloodwood_stairs", () -> new StairBlock(BlocksRegister.BLOODWOOD_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<StairBlock> BOW_ELDER_STAIRS = registerBlock("bow_elder_stairs", () -> new StairBlock(BlocksRegister.BOW_ELDER_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<StairBlock> PURPLE_HEART_STAIRS = registerBlock("purple_heart_stairs", () -> new StairBlock(BlocksRegister.PURPLE_HEART_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<StairBlock> ENCHANTED_MYSTIC_STAIRS = registerBlock("enchanted_mystic_stairs", () -> new StairBlock(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<StairBlock> ANIMATED_RAINBOW_STAIRS = registerBlock("animated_rainbow_stairs", () -> new StairBlock(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Slabs
    public static final DeferredBlock<SlabBlock> BLOODWOOD_SLAB = registerBlock("bloodwood_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<SlabBlock> BOW_ELDER_SLAB = registerBlock("bow_elder_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<SlabBlock> PURPLE_HEART_SLAB = registerBlock("purple_heart_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<SlabBlock> ENCHANTED_MYSTIC_SLAB = registerBlock("enchanted_mystic_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<SlabBlock> ANIMATED_RAINBOW_SLAB = registerBlock("animated_rainbow_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Fence
    public static final DeferredBlock<FenceBlock> BLOODWOOD_FENCE = registerBlock("bloodwood_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceBlock> BOW_ELDER_FENCE = registerBlock("bow_elder_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceBlock> PURPLE_HEART_FENCE = registerBlock("purple_heart_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceBlock> ENCHANTED_MYSTIC_FENCE = registerBlock("enchanted_mystic_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceBlock> ANIMATED_RAINBOW_FENCE = registerBlock("animated_rainbow_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Fence Gate
    public static final DeferredBlock<FenceGateBlock> BLOODWOOD_FENCE_GATE = registerBlock("bloodwood_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceGateBlock> BOW_ELDER_FENCE_GATE = registerBlock("bow_elder_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceGateBlock> PURPLE_HEART_FENCE_GATE = registerBlock("purple_heart_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceGateBlock> ENCHANTED_MYSTIC_FENCE_GATE = registerBlock("enchanted_mystic_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceGateBlock> ANIMATED_RAINBOW_FENCE_GATE = registerBlock("animated_rainbow_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Pressure Plate
    public static final DeferredBlock<PressurePlateBlock> BLOODWOOD_PRESSURE_PLATE = registerBlock("bloodwood_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<PressurePlateBlock> BOW_ELDER_PRESSURE_PLATE = registerBlock("bow_elder_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<PressurePlateBlock> PURPLE_HEART_PRESSURE_PLATE = registerBlock("purple_heart_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<PressurePlateBlock> ENCHANTED_MYSTIC_PRESSURE_PLATE = registerBlock("enchanted_mystic_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<PressurePlateBlock> ANIMATED_RAINBOW_PRESSURE_PLATE = registerBlock("animated_rainbow_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    //Button
    public static final DeferredBlock<ButtonBlock> BLOODWOOD_BUTTON = registerBlock("bloodwood_button", () -> new ButtonBlock(BlockSetType.CHERRY, 30, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    public static final DeferredBlock<ButtonBlock> BOW_ELDER_BUTTON = registerBlock("bow_elder_button", () -> new ButtonBlock(BlockSetType.CHERRY, 30, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    public static final DeferredBlock<ButtonBlock> PURPLE_HEART_BUTTON= registerBlock("purple_heart_button", () -> new ButtonBlock(BlockSetType.CHERRY, 30, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    public static final DeferredBlock<ButtonBlock> ENCHANTED_MYSTIC_BUTTON = registerBlock("enchanted_mystic_button", () -> new ButtonBlock(BlockSetType.CHERRY, 30, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    public static final DeferredBlock<ButtonBlock> ANIMATED_RAINBOW_BUTTON = registerBlock("animated_rainbow_button", () -> new ButtonBlock(BlockSetType.POLISHED_BLACKSTONE, 20, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    //Wall
    public static final DeferredBlock<WallBlock> ANIMATED_RAINBOW_WALL = registerBlock("animated_rainbow_wall", () -> new WallBlock(BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Door
    public static final DeferredBlock<DoorBlock> BLOODWOOD_DOOR = registerBlock("bloodwood_door", () -> new DoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<DoorBlock> BOW_ELDER_DOOR = registerBlock("bow_elder_door", () -> new DoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<DoorBlock> PURPLE_HEART_DOOR = registerBlock("purple_heart_door", () -> new DoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<DoorBlock> ENCHANTED_MYSTIC_DOOR = registerBlock("enchanted_mystic_door", () -> new DoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<DoorBlock> ANIMATED_RAINBOW_DOOR = registerBlock("animated_rainbow_door", () -> new DoorBlock(BlockSetType.IRON, BlockBehaviour.Properties.of().strength(1f).noOcclusion().requiresCorrectToolForDrops()));
    //Trap Door
    public static final DeferredBlock<TrapDoorBlock> BLOODWOOD_TRAPDOOR= registerBlock("bloodwood_trapdoor", () -> new TrapDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().noOcclusion().strength(1f)));
    public static final DeferredBlock<TrapDoorBlock> BOW_ELDER_TRAPDOOR = registerBlock("bow_elder_trapdoor", () -> new TrapDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().noOcclusion().strength(1f)));
    public static final DeferredBlock<TrapDoorBlock> PURPLE_HEART_TRAPDOOR = registerBlock("purple_heart_trapdoor", () -> new TrapDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().noOcclusion().strength(1f)));
    public static final DeferredBlock<TrapDoorBlock> ENCHANTED_MYSTIC_TRAPDOOR = registerBlock("enchanted_mystic_trapdoor", () -> new TrapDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().noOcclusion().strength(1f)));
    public static final DeferredBlock<TrapDoorBlock> ANIMATED_RAINBOW_TRAPDOOR = registerBlock("animated_rainbow_trapdoor", () -> new TrapDoorBlock(BlockSetType.IRON, BlockBehaviour.Properties.of().noOcclusion().strength(1f).requiresCorrectToolForDrops()));
    //Sign
    //Hanging Sign
    //Leaves
    public static final DeferredBlock<Block> BLOODWOOD_LEAVES = registerBlock("bloodwood_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_LEAVES)) {
        @Override
        public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return true;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 60;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 30;
        }
    });
    public static final DeferredBlock<Block> BOW_ELDER_LEAVES = registerBlock("bow_elder_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_LEAVES)) {
        @Override
        public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return true;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 60;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 30;
        }
    });
    public static final DeferredBlock<Block> PURPLE_HEART_LEAVES = registerBlock("purple_heart_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_LEAVES)) {
        @Override
        public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return true;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 60;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 30;
        }
    });
    public static final DeferredBlock<Block> ENCHANTED_MYSTIC_LEAVES = registerBlock("enchanted_mystic_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES)) {
        @Override
        public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return true;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 60;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return 30;
        }
    });
    //Sapling
    public static final DeferredBlock<Block> BLOODWOOD_SAPLING = registerBlock("bloodwood_sapling", () -> new BaseSaplingBlock(CustomTreeGrowers.BLOODWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_SAPLING).randomTicks().pushReaction(PushReaction.DESTROY).mapColor(MapColor.PLANT).instabreak().noCollission(), WorldAndCommandsConfig.MYSTIC_TREES_GROWTH_CHANCE::get){
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.bloodwood_sapling.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
      }
    });
    public static final DeferredBlock<Block> BOW_ELDER_SAPLING = registerBlock("bow_elder_sapling", () -> new BaseSaplingBlock(CustomTreeGrowers.BOW_ELDER, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_SAPLING).randomTicks().pushReaction(PushReaction.DESTROY).mapColor(MapColor.PLANT).instabreak().noCollission(), WorldAndCommandsConfig.MYSTIC_TREES_GROWTH_CHANCE::get){
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.bow_elder_sapling.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    });
    public static final DeferredBlock<Block> PURPLE_HEART_SAPLING = registerBlock("purple_heart_sapling", () -> new BaseSaplingBlock(CustomTreeGrowers.PURPLE_HEART, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_SAPLING).randomTicks().pushReaction(PushReaction.DESTROY).mapColor(MapColor.PLANT).instabreak().noCollission(), WorldAndCommandsConfig.MYSTIC_TREES_GROWTH_CHANCE::get) {
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.purple_heart_sapling.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    });
    public static final DeferredBlock<Block> ENCHANTED_MYSTIC_SAPLING = registerBlock("enchanted_mystic_sapling", () -> new BaseSaplingBlock(CustomTreeGrowers.ENCHANTED_MYSTIC, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_SAPLING).randomTicks().pushReaction(PushReaction.DESTROY).mapColor(MapColor.PLANT).instabreak().noCollission(), WorldAndCommandsConfig.MYSTIC_TREES_GROWTH_CHANCE::get) {
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.enchanted_mystic_sapling1.tooltip"));
            tooltipComponents.add(Component.translatable("tooltip.mystictools.enchanted_mystic_sapling2.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    });
    //Entity Block
    public static final DeferredBlock<Block> PEDESTAL = registerBlock("pedestal", () -> new PedestalBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion()));
    //Plush
    public static final DeferredBlock<Block> RED_FOX = registerPlushieBlock("red_fox", () -> new FoxPlush(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().noCollission().strength(1f)));
    public static final DeferredBlock<Block> SLEEPING_RED_FOX = registerPlushieBlock("sleeping_red_fox", () -> new FoxPlush(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().noCollission().strength(1f)));
    public static final DeferredBlock<Block> SNOW_FOX = registerPlushieBlock("snow_fox", () -> new FoxPlush(BlockBehaviour.Properties.of().noCollission().sound(SoundType.WOOL).noCollission().strength(1f)));
    public static final DeferredBlock<Block> SLEEPING_SNOW_FOX = registerPlushieBlock("sleeping_snow_fox", () -> new FoxPlush(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().noCollission().strength(1f)));
    public static final DeferredBlock<Block> ALLAY = registerPlushieBlock("allay", () -> new AllayPlush(BlockBehaviour.Properties.of().noOcclusion().sound(SoundType.WOOL).noCollission().strength(1f)));
    public static final DeferredBlock<Block> YELLOW_ALLAY = registerPlushieBlock("yellow_allay", () -> new AllayPlush(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().noCollission().strength(1f)));
    //Crops
    public static final DeferredBlock<Block> CHILLI_CROP = registerBlock("chilli_crop", () -> new ChilliCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> LETTUCE_CROP = registerBlock("lettuce_crop", () -> new LettuceCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> PINEAPPLE_CROP = registerBlock("pineapple_crop", () -> new PineappleCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> RICE_CROP = registerBlock("rice_crop", () -> new RiceCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> TOMATO_CROP = registerBlock("tomato_crop", () -> new TomatoCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> PEPPER_CROP = registerBlock("pepper_crop", () -> new PepperCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> CORN_CROP = registerBlock("corn_crop", () -> new CornCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> COFFEE_BUSH = registerBlock("coffee_bush", () -> new CoffeeBushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)));

    // Anvils
    public static final DeferredBlock<Block> RED_STEEL_ANVIL = registerBlock("red_steel_anvil",
            () -> new MysticAnvilBlock(
                    Component.translatable("block.mystictools.red_steel_anvil"),
                    MachinesConfig.RED_STEEL_ANVIL_UNBREAKABLE::get,
                    MachinesConfig.RED_STEEL_ANVIL_XP_MULTIPLIER::get,
                    MachinesConfig.RED_STEEL_ANVIL_MAX_LEVEL_CAP::get,
                    MachinesConfig.RED_STEEL_ANVIL_PRESERVE_REPAIR_COST::get,
                    () -> List.of(
                            Component.literal(MachinesConfig.RED_STEEL_ANVIL_UNBREAKABLE.get() ? "Unbreakable Anvil" : "Reinforced Anvil")
                                    .withStyle(ChatFormatting.RED)
                    )
            ));

    public static final DeferredBlock<Block> MYTHIC_ANVIL = registerBlock("mythic_anvil",
            () -> new MysticAnvilBlock(
                    Component.translatable("block.mystictools.mythic_anvil"),
                    MachinesConfig.MYTHIC_ANVIL_UNBREAKABLE::get,
                    MachinesConfig.MYTHIC_ANVIL_XP_MULTIPLIER::get,
                    MachinesConfig.MYTHIC_ANVIL_MAX_LEVEL_CAP::get,
                    MachinesConfig.MYTHIC_ANVIL_PRESERVE_REPAIR_COST::get,
                    () -> {
                        double mult = MachinesConfig.MYTHIC_ANVIL_XP_MULTIPLIER.get();
                        String costText = mult <= 0.0
                                ? "0 XP Cost Repairs & Combining"
                                : (int) Math.round(mult * 100) + "% XP Cost";
                        return List.of(
                                Component.literal("Unbreakable Anvil").withStyle(ChatFormatting.LIGHT_PURPLE),
                                Component.literal(costText).withStyle(ChatFormatting.AQUA)
                        );
                    }
            ));
    public static final DeferredBlock<Block> RED_STEEL_GENERATOR = registerBlock("red_steel_generator", RedCoalGeneratorBlock::new);
    public static final DeferredBlock<Block> POWERED_MYSTIC_CRUSHER = registerBlock("powered_mystic_crusher", PoweredMysticCrusherBlock::new);
    public static final DeferredBlock<Block> ENERGY_STORAGE_CELL = registerBlock("energy_storage_cell",
            () -> new EnergyStorageBlock(EnergyStorageBlockEntity.CellTier.BASIC));
    public static final DeferredBlock<Block> RED_STEEL_ENERGY_CELL = registerBlock("red_steel_energy_cell",
            () -> new EnergyStorageBlock(EnergyStorageBlockEntity.CellTier.RED_STEEL));
    public static final DeferredBlock<Block> MYSTIC_ENERGY_CELL = registerBlock("mystic_energy_cell",
            () -> new EnergyStorageBlock(EnergyStorageBlockEntity.CellTier.MYSTIC));
    public static final DeferredBlock<Block> MYTHIC_ENERGY_CELL = registerBlock("mythic_energy_cell",
            () -> new EnergyStorageBlock(EnergyStorageBlockEntity.CellTier.MYTHIC));
    public static final DeferredBlock<Block> CREATIVE_ENERGY_CELL = registerBlock("creative_energy_cell",
            () -> new EnergyStorageBlock(EnergyStorageBlockEntity.CellTier.CREATIVE));
    public static final DeferredBlock<Block> MYSTIC_FLUID_TANK = registerBlock("mystic_fluid_tank",
            () -> new FluidTankBlock(false));
    public static final DeferredBlock<Block> CREATIVE_FLUID_TANK = registerBlock("creative_fluid_tank",
            () -> new FluidTankBlock(true));
    public static final DeferredBlock<Block> CATALYST_REPLICATOR = registerBlock("catalyst_replicator",
            CatalystReplicatorBlock::new);
    public static final DeferredBlock<Block> MYSTIC_ALTAR = registerBlock("mystic_altar", MysticAltarBlock::new);
    public static final DeferredBlock<Block> ARCANE_MAGNET_INHIBITOR =
            registerBlock("arcane_magnet_inhibitor", ArcaneMagnetInhibitorBlock::new);

    public static final DeferredBlock<Block> BASIC_SOLAR_PANEL =
            registerBlock("basic_solar_panel", () -> new SolarPanelBlock(SolarPanelBlockEntity.SolarTier.BASIC));
    public static final DeferredBlock<Block> STEEL_SOLAR_PANEL =
            registerBlock("steel_solar_panel", () -> new SolarPanelBlock(SolarPanelBlockEntity.SolarTier.STEEL));
    public static final DeferredBlock<Block> RED_STEEL_SOLAR_PANEL =
            registerBlock("red_steel_solar_panel", () -> new SolarPanelBlock(SolarPanelBlockEntity.SolarTier.RED_STEEL));
    public static final DeferredBlock<Block> MYSTIC_SOLAR_PANEL =
            registerBlock("mystic_solar_panel", () -> new SolarPanelBlock(SolarPanelBlockEntity.SolarTier.MYSTIC));
    public static final DeferredBlock<Block> MYTHIC_SOLAR_PANEL =
            registerBlock("mythic_solar_panel", () -> new SolarPanelBlock(SolarPanelBlockEntity.SolarTier.MYTHIC));

    public static final DeferredBlock<Block> ELECTRIC_SMELTER = registerBlock("electric_smelter", ElectricSmelterBlock::new);
    public static final DeferredBlock<Block> ALLOY_SMELTER = registerBlock("alloy_smelter", AlloySmelterBlock::new);
    public static final DeferredBlock<Block> ARCANE_HARVESTER = registerBlock("arcane_harvester", ArcaneHarvesterBlock::new);
    public static final DeferredBlock<Block> ARCANE_PLANTER = registerBlock("arcane_planter", ArcanePlanterBlock::new);
    public static final DeferredBlock<Block> REDSTONE_SIGNAL_DIAL = registerBlock("redstone_signal_dial", RedstoneSignalDialBlock::new);
    public static final DeferredBlock<Block> SILENT_REDSTONE_LATCH = registerBlock("silent_redstone_latch", SilentRedstoneLatchBlock::new);
    public static final DeferredBlock<Block> REDSTONE_PULSE_CLOCK = registerBlock("redstone_pulse_clock", RedstonePulseClockBlock::new);
    public static final DeferredBlock<Block> WIRELESS_REDSTONE_TRANSCEIVER = registerBlock("wireless_redstone_transceiver",
            () -> new WirelessRedstoneBlock(false));
    public static final DeferredBlock<Block> DIMENSIONAL_REDSTONE_TRANSCEIVER = registerBlock("dimensional_redstone_transceiver",
            () -> new WirelessRedstoneBlock(true));
    // Tiered Machine Frames (Crafting Bases)
    public static final DeferredBlock<Block> BASIC_MACHINE_FRAME = registerBlock("basic_machine_frame",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(2.5F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> STEEL_MACHINE_FRAME = registerBlock("steel_machine_frame",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F, 7.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RED_STEEL_MACHINE_FRAME = registerBlock("red_steel_machine_frame",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5F, 8.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MYSTIC_MACHINE_FRAME = registerBlock("mystic_machine_frame",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).strength(4.0F, 10.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MYTHIC_MACHINE_FRAME = registerBlock("mythic_machine_frame",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(5.0F, 12.0F).sound(SoundType.NETHERITE_BLOCK).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> FLUID_MELTER = registerBlock("fluid_melter", FluidMelterBlock::new);
    public static final DeferredBlock<Block> FLUID_BOTTLER = registerBlock("fluid_bottler", FluidBottlerBlock::new);
    public static final DeferredBlock<Block> TELEPORTER_PAD = registerBlock("teleporter_pad", TeleporterPadBlock::new);
    public static final DeferredBlock<Block> MINING_TELEPORTER = registerBlock("mining_teleporter", MiningTeleporterBlock::new);
    public static final DeferredBlock<Block> MUSIC_SYNTHESIZER = registerBlock("music_synthesizer", MusicSynthesizerBlock::new);
    public static final DeferredBlock<Block> AUTO_JUKEBOX = registerBlock("auto_jukebox", AutoJukeboxBlock::new);
    public static final DeferredBlock<Block> WIRELESS_SPEAKER = registerBlock("wireless_speaker", WirelessSpeakerBlock::new);
    public static final DeferredBlock<Block> DISC_RACK = registerBlock("disc_rack", DiscRackBlock::new);
    public static final DeferredBlock<Block> CREATIVE_DRAWER = registerBlock("creative_drawer", CreativeDrawerBlock::new);
    public static final DeferredBlock<Block> PLAYER_CHARGING_CRYSTAL = registerBlock("player_charging_crystal", PlayerChargingCrystalBlock::new);





    public static final Map<PipeTier, DeferredBlock<Block>> ITEM_PIPES = new EnumMap<>(PipeTier.class);
    public static final Map<PipeTier, DeferredBlock<Block>> FLUID_PIPES = new EnumMap<>(PipeTier.class);
    public static final Map<PipeTier, DeferredBlock<Block>> ENERGY_CABLES = new EnumMap<>(PipeTier.class);

    static {
        for (PipeTier tier : PipeTier.values()) {
            ITEM_PIPES.put(tier, registerBlock(tier.idPrefix + "_item_pipe",
                    () -> new PipeBlock(PipeBlockEntity.PipeKind.ITEM, tier)));
            FLUID_PIPES.put(tier, registerBlock(tier.idPrefix + "_fluid_pipe",
                    () -> new PipeBlock(PipeBlockEntity.PipeKind.FLUID, tier)));
            ENERGY_CABLES.put(tier, registerBlock(tier.idPrefix + "_energy_cable",
                    () -> new PipeBlock(PipeBlockEntity.PipeKind.ENERGY, tier)));
        }
    }
    public static final DeferredBlock<Block> MYSTIC_WIRELESS_CRYSTAL = registerBlock("mystic_wireless_energy_crystal",
            () -> new EnergyCrystalBlock(EnergyCrystalBlockEntity.CrystalKind.WIRELESS, CrystalTier.MYSTIC));
    public static final DeferredBlock<Block> MYTHIC_WIRELESS_CRYSTAL = registerBlock("mythic_wireless_energy_crystal",
            () -> new EnergyCrystalBlock(EnergyCrystalBlockEntity.CrystalKind.WIRELESS, CrystalTier.MYTHIC));

    public static final DeferredBlock<Block> MYSTIC_IO_CRYSTAL = registerBlock("mystic_io_crystal",
            () -> new EnergyCrystalBlock(EnergyCrystalBlockEntity.CrystalKind.IO, CrystalTier.MYSTIC));
    public static final DeferredBlock<Block> MYTHIC_IO_CRYSTAL = registerBlock("mythic_io_crystal",
            () -> new EnergyCrystalBlock(EnergyCrystalBlockEntity.CrystalKind.IO, CrystalTier.MYTHIC));

    //Helper Methods
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    private static <T extends Block> DeferredBlock<T> registerPlushieBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        ItemsRegister.ITEMS.register(name, () -> new net.corstagamingmods.mystictools.item.custom.PlushieBlockItem(
                toReturn.get(), new Item.Properties()
        ));
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ItemsRegister.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

    public abstract void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag);
}