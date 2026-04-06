package net.corstagamingmods.mystictools.block;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.baseblocks.BaseBlock;
import net.corstagamingmods.mystictools.block.baseblocks.BaseOreBlock;
import net.corstagamingmods.mystictools.block.crops.*;
import net.corstagamingmods.mystictools.block.crops.bushes.CoffeeBushBlock;
import net.corstagamingmods.mystictools.block.custom.MysticCrusher;
import net.corstagamingmods.mystictools.block.custom.PedestalBlock;
import net.corstagamingmods.mystictools.block.custom.plush.AllayPlush;
import net.corstagamingmods.mystictools.block.custom.CustomFlammableRotatedPillarBlock;
import net.corstagamingmods.mystictools.block.custom.plush.FoxPlush;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.worldgen.tree.CustomTreeGrowers;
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
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public abstract class BlockRegister {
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
        tooltipComponents.add(Component.translatable("tooltip.mystictools.nether_mystic_ore_line2.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);}});
    public static final DeferredBlock<Block> END_MYSTIC_ORE = registerBlock("end_mystic_ore", () -> new BaseOreBlock(SoundType.ANCIENT_DEBRIS, 3.0F, 3.0F, 10, 20) {
        @Override public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.end_mystic_ore.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            tooltipComponents.add(Component.translatable("tooltip.mystictools.end_mystic_ore_line2.tooltip"));super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);}});
    //Storage Blocks
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block", () -> new BaseBlock(SoundType.METAL, 3.0F, 3.0F, true));
    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock("tin_block", () -> new BaseBlock(SoundType.METAL,3.0F,3.0F,true));
    public static final DeferredBlock<Block> RED_COAL_BLOCK = registerBlock("red_coal_block", () -> new BaseBlock(SoundType.CALCITE, 3.0F, 3.0F,true));
    public static final DeferredBlock<Block> BRONZE_BLOCK = registerBlock("bronze_block", () -> new BaseBlock(SoundType.METAL, 3.0F, 3.0F,true));
    public static final DeferredBlock<Block> TEST_BLOCK = registerBlock("test_block", () -> new BaseBlock(SoundType.AMETHYST, 3.0F, 3.0F, false));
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
    public static final DeferredBlock<StairBlock> BLOODWOOD_STAIRS = registerBlock("bloodwood_stairs", () -> new StairBlock(BlockRegister.BLOODWOOD_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<StairBlock> BOW_ELDER_STAIRS = registerBlock("bow_elder_stairs", () -> new StairBlock(BlockRegister.BOW_ELDER_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<StairBlock> PURPLE_HEART_STAIRS = registerBlock("purple_heart_stairs", () -> new StairBlock(BlockRegister.PURPLE_HEART_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<StairBlock> ENCHANTED_MYSTIC_STAIRS = registerBlock("enchanted_mystic_stairs", () -> new StairBlock(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<StairBlock> TEST_BLOCK_STAIRS = registerBlock("test_block_stairs", () -> new StairBlock(BlockRegister.TEST_BLOCK.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Slabs
    public static final DeferredBlock<SlabBlock> BLOODWOOD_SLAB = registerBlock("bloodwood_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<SlabBlock> BOW_ELDER_SLAB = registerBlock("bow_elder_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<SlabBlock> PURPLE_HEART_SLAB = registerBlock("purple_heart_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<SlabBlock> ENCHANTED_MYSTIC_SLAB = registerBlock("enchanted_mystic_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<SlabBlock> TEST_BLOCK_SLAB = registerBlock("test_block_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Fence
    public static final DeferredBlock<FenceBlock> BLOODWOOD_FENCE = registerBlock("bloodwood_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceBlock> BOW_ELDER_FENCE = registerBlock("bow_elder_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceBlock> PURPLE_HEART_FENCE = registerBlock("purple_heart_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceBlock> ENCHANTED_MYSTIC_FENCE = registerBlock("enchanted_mystic_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceBlock> TEST_BLOCK_FENCE = registerBlock("test_block_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Fence Gate
    public static final DeferredBlock<FenceGateBlock> BLOODWOOD_FENCE_GATE = registerBlock("bloodwood_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceGateBlock> BOW_ELDER_FENCE_GATE = registerBlock("bow_elder_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceGateBlock> PURPLE_HEART_FENCE_GATE = registerBlock("purple_heart_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceGateBlock> ENCHANTED_MYSTIC_FENCE_GATE = registerBlock("enchanted_mystic_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<FenceGateBlock> TEST_BLOCK_FENCE_GATE = registerBlock("test_block_fence_gate", () -> new FenceGateBlock(WoodType.CHERRY, BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Pressure Plate
    public static final DeferredBlock<PressurePlateBlock> BLOODWOOD_PRESSURE_PLATE = registerBlock("bloodwood_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<PressurePlateBlock> BOW_ELDER_PRESSURE_PLATE = registerBlock("bow_elder_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<PressurePlateBlock> PURPLE_HEART_PRESSURE_PLATE = registerBlock("purple_heart_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<PressurePlateBlock> ENCHANTED_MYSTIC_PRESSURE_PLATE = registerBlock("enchanted_mystic_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    public static final DeferredBlock<PressurePlateBlock> TEST_BLOCK_PRESSURE_PLATE = registerBlock("test_block_pressure_plate", () -> new PressurePlateBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f)));
    //Button
    public static final DeferredBlock<ButtonBlock> BLOODWOOD_BUTTON = registerBlock("bloodwood_button", () -> new ButtonBlock(BlockSetType.CHERRY, 30, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    public static final DeferredBlock<ButtonBlock> BOW_ELDER_BUTTON = registerBlock("bow_elder_button", () -> new ButtonBlock(BlockSetType.CHERRY, 30, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    public static final DeferredBlock<ButtonBlock> PURPLE_HEART_BUTTON= registerBlock("purple_heart_button", () -> new ButtonBlock(BlockSetType.CHERRY, 30, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    public static final DeferredBlock<ButtonBlock> ENCHANTED_MYSTIC_BUTTON = registerBlock("enchanted_mystic_button", () -> new ButtonBlock(BlockSetType.CHERRY, 30, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    public static final DeferredBlock<ButtonBlock> TEST_BLOCK_BUTTON = registerBlock("test_block_button", () -> new ButtonBlock(BlockSetType.POLISHED_BLACKSTONE, 20, BlockBehaviour.Properties.of().strength(1f).noCollission()));
    //Wall
    public static final DeferredBlock<WallBlock> TEST_BLOCK_WALL = registerBlock("test_block_wall", () -> new WallBlock(BlockBehaviour.Properties.of().strength(1f).requiresCorrectToolForDrops()));
    //Door
    public static final DeferredBlock<DoorBlock> BLOODWOOD_DOOR = registerBlock("bloodwood_door", () -> new DoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<DoorBlock> BOW_ELDER_DOOR = registerBlock("bow_elder_door", () -> new DoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<DoorBlock> PURPLE_HEART_DOOR = registerBlock("purple_heart_door", () -> new DoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<DoorBlock> ENCHANTED_MYSTIC_DOOR = registerBlock("enchanted_mystic_door", () -> new DoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<DoorBlock> TEST_BLOCK_DOOR = registerBlock("test_block_door", () -> new DoorBlock(BlockSetType.IRON, BlockBehaviour.Properties.of().strength(1f).noOcclusion().requiresCorrectToolForDrops()));
    //Trap Door
    public static final DeferredBlock<TrapDoorBlock> BLOODWOOD_TRAPDOOR= registerBlock("bloodwood_trapdoor", () -> new TrapDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().noOcclusion().strength(1f)));
    public static final DeferredBlock<TrapDoorBlock> BOW_ELDER_TRAPDOOR = registerBlock("bow_elder_trapdoor", () -> new TrapDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().noOcclusion().strength(1f)));
    public static final DeferredBlock<TrapDoorBlock> PURPLE_HEART_TRAPDOOR = registerBlock("purple_heart_trapdoor", () -> new TrapDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().noOcclusion().strength(1f)));
    public static final DeferredBlock<TrapDoorBlock> ENCHANTED_MYSTIC_TRAPDOOR = registerBlock("enchanted_mystic_trapdoor", () -> new TrapDoorBlock(BlockSetType.CHERRY, BlockBehaviour.Properties.of().noOcclusion().strength(1f)));
    public static final DeferredBlock<TrapDoorBlock> TEST_BLOCK_TRAPDOOR = registerBlock("test_block_trapdoor", () -> new TrapDoorBlock(BlockSetType.IRON, BlockBehaviour.Properties.of().noOcclusion().strength(1f).requiresCorrectToolForDrops()));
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
    public static final DeferredBlock<Block> BLOODWOOD_SAPLING = registerBlock("bloodwood_sapling", () -> new SaplingBlock(CustomTreeGrowers.BLOODWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)){
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.bloodwood_sapling.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    });
    public static final DeferredBlock<Block> BOW_ELDER_SAPLING = registerBlock("bow_elder_sapling", () -> new SaplingBlock(CustomTreeGrowers.BOW_ELDER ,BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)){
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.bow_elder_sapling.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    });
    public static final DeferredBlock<Block> PURPLE_HEART_SAPLING = registerBlock("purple_heart_sapling", () -> new SaplingBlock(CustomTreeGrowers.PURPLE_HEART ,BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_SAPLING)) {
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.purple_heart_sapling.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    });
    public static final DeferredBlock<Block> ENCHANTED_MYSTIC_SAPLING = registerBlock("enchanted_mystic_sapling", () -> new SaplingBlock(CustomTreeGrowers.ENCHANTED_MYSTIC ,BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_SAPLING)) {
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.enchanted_mystic_sapling1.tooltip"));
            tooltipComponents.add(Component.translatable("tooltip.mystictools.enchanted_mystic_sapling2.tooltip"));
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    });
    //Entity Block
    public static final DeferredBlock<Block> PEDESTAL = registerBlock("pedestal", () -> new PedestalBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion()));
    public static final DeferredBlock<Block> MYSTIC_CRUSHER = registerBlock("mystic_crusher", () -> new MysticCrusher(BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));
    //Plush
    public static final DeferredBlock<Block> RED_FOX = registerBlock("red_fox", () -> new FoxPlush(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().noCollission().strength(1f)));
    public static final DeferredBlock<Block> SLEEPING_RED_FOX = registerBlock("sleeping_red_fox", () -> new FoxPlush(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().noCollission().strength(1f)));
    public static final DeferredBlock<Block> SNOW_FOX = registerBlock("snow_fox", () -> new FoxPlush(BlockBehaviour.Properties.of().noCollission().sound(SoundType.WOOL).noCollission().strength(1f)));
    public static final DeferredBlock<Block> SLEEPING_SNOW_FOX = registerBlock("sleeping_snow_fox", () -> new FoxPlush(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().noCollission().strength(1f)));
    public static final DeferredBlock<Block> ALLAY = registerBlock("allay", () -> new AllayPlush(BlockBehaviour.Properties.of().noOcclusion().sound(SoundType.WOOL).noCollission().strength(1f)));
    public static final DeferredBlock<Block> YELLOW_ALLAY = registerBlock("yellow_allay", () -> new AllayPlush(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().noCollission().strength(1f)));
    //Crops
    public static final DeferredBlock<Block> CHILLI_CROP = registerBlock("chilli_crop", () -> new ChilliCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> LETTUCE_CROP = registerBlock("lettuce_crop", () -> new LettuceCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> PINEAPPLE_CROP = registerBlock("pineapple_crop", () -> new PineappleCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> RICE_CROP = registerBlock("rice_crop", () -> new RiceCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> TOMATO_CROP = registerBlock("tomato_crop", () -> new TomatoCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> PEPPER_CROP = registerBlock("pepper_crop", () -> new PepperCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> CORN_CROP = registerBlock("corn_crop", () -> new CornCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> COFFEE_BUSH = registerBlock("coffee_bush", () -> new CoffeeBushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)));

    //Helper Methods
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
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