package net.corstagamingmods.mystictools.datagen.models;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.block.baseblocks.BaseCropBlock;
import net.corstagamingmods.mystictools.block.crops.bushes.CoffeeBushBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Function;

public class MysticBlockStateProvider extends BlockStateProvider {
    public MysticBlockStateProvider(DataGenerator generator, ExistingFileHelper fileHelper) {
        super(generator.getPackOutput(), MysticTools.MOD_ID, fileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(BlockRegister.TIN_BLOCK);
        blockWithItem(BlockRegister.TIN_ORE);
        blockWithItem(BlockRegister.RAW_TIN_BLOCK);
        blockWithItem(BlockRegister.DEEPSLATE_TIN_ORE);
        blockWithItem(BlockRegister.RED_COAL_BLOCK);
        blockWithItem(BlockRegister.DEEPSLATE_RED_COAL_ORE);
        blockWithItem(BlockRegister.RED_COAL_ORE);
        blockWithItem(BlockRegister.BRONZE_BLOCK);
        blockWithItem(BlockRegister.TEST_BLOCK);
        blockWithItem(BlockRegister.END_MYSTIC_ORE);
        blockWithItem(BlockRegister.NETHER_MYSTIC_ORE);
        blockWithItem(BlockRegister.EXPERIENCE_ORE);
        blockWithItem(BlockRegister.DEEPSLATE_EXPERIENCE_ORE);
        blockWithItem(BlockRegister.END_EXPERIENCE_ORE);
        blockWithItem(BlockRegister.NETHER_EXPERIENCE_ORE);
        blockWithItem(BlockRegister.STEEL_BLOCK);
        blockWithItem(BlockRegister.RED_STEEL_BLOCK);
        blockWithItem(BlockRegister.MYSTIC_STEEL_BLOCK);

        blockWithItem(BlockRegister.BLOODWOOD_PLANKS);
        blockWithItem(BlockRegister.BOW_ELDER_PLANKS);
        blockWithItem(BlockRegister.PURPLE_HEART_PLANKS);
        blockWithItem(BlockRegister.ENCHANTED_MYSTIC_PLANKS);

        stairsBlock(BlockRegister.BLOODWOOD_STAIRS.get(), blockTexture(BlockRegister.BLOODWOOD_PLANKS.get()));
        stairsBlock(BlockRegister.BOW_ELDER_STAIRS.get(), blockTexture(BlockRegister.BOW_ELDER_PLANKS.get()));
        stairsBlock(BlockRegister.PURPLE_HEART_STAIRS.get(), blockTexture(BlockRegister.PURPLE_HEART_PLANKS.get()));
        stairsBlock(BlockRegister.ENCHANTED_MYSTIC_STAIRS.get(), blockTexture(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        stairsBlock(BlockRegister.TEST_BLOCK_STAIRS.get(), blockTexture(BlockRegister.TEST_BLOCK.get()));

        slabBlock(BlockRegister.BLOODWOOD_SLAB.get(), blockTexture(BlockRegister.BLOODWOOD_PLANKS.get()), blockTexture(BlockRegister.BLOODWOOD_PLANKS.get()));
        slabBlock(BlockRegister.BOW_ELDER_SLAB.get(), blockTexture(BlockRegister.BOW_ELDER_PLANKS.get()), blockTexture(BlockRegister.BOW_ELDER_PLANKS.get()));
        slabBlock(BlockRegister.PURPLE_HEART_SLAB.get(), blockTexture(BlockRegister.PURPLE_HEART_PLANKS.get()),blockTexture(BlockRegister.PURPLE_HEART_PLANKS.get()));
        slabBlock(BlockRegister.ENCHANTED_MYSTIC_SLAB.get(), blockTexture(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get()), blockTexture(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        slabBlock(BlockRegister.TEST_BLOCK_SLAB.get(), blockTexture(BlockRegister.TEST_BLOCK.get()), blockTexture(BlockRegister.TEST_BLOCK.get()));

        buttonBlock(BlockRegister.BLOODWOOD_BUTTON.get(), blockTexture(BlockRegister.BLOODWOOD_PLANKS.get()));
        buttonBlock(BlockRegister.BOW_ELDER_BUTTON.get(), blockTexture(BlockRegister.BOW_ELDER_PLANKS.get()));
        buttonBlock(BlockRegister.PURPLE_HEART_BUTTON.get(), blockTexture(BlockRegister.PURPLE_HEART_PLANKS.get()));
        buttonBlock(BlockRegister.ENCHANTED_MYSTIC_BUTTON.get(), blockTexture(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        buttonBlock(BlockRegister.TEST_BLOCK_BUTTON.get(), blockTexture(BlockRegister.TEST_BLOCK.get()));

        pressurePlateBlock(BlockRegister.BLOODWOOD_PRESSURE_PLATE.get(), blockTexture(BlockRegister.BLOODWOOD_PLANKS.get()));
        pressurePlateBlock(BlockRegister.BOW_ELDER_PRESSURE_PLATE.get(), blockTexture(BlockRegister.BOW_ELDER_PLANKS.get()));
        pressurePlateBlock(BlockRegister.PURPLE_HEART_PRESSURE_PLATE.get(), blockTexture(BlockRegister.PURPLE_HEART_PLANKS.get()));
        pressurePlateBlock(BlockRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE.get(), blockTexture(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        pressurePlateBlock(BlockRegister.TEST_BLOCK_PRESSURE_PLATE.get(), blockTexture(BlockRegister.TEST_BLOCK.get()));

        fenceBlock(BlockRegister.BLOODWOOD_FENCE.get(), blockTexture(BlockRegister.BLOODWOOD_PLANKS.get()));
        fenceBlock(BlockRegister.BOW_ELDER_FENCE.get(), blockTexture(BlockRegister.BOW_ELDER_PLANKS.get()));
        fenceBlock(BlockRegister.PURPLE_HEART_FENCE.get(), blockTexture(BlockRegister.PURPLE_HEART_PLANKS.get()));
        fenceBlock(BlockRegister.ENCHANTED_MYSTIC_FENCE.get(), blockTexture(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        fenceBlock(BlockRegister.TEST_BLOCK_FENCE.get(), blockTexture(BlockRegister.TEST_BLOCK.get()));

        fenceGateBlock(BlockRegister.BLOODWOOD_FENCE_GATE.get(), blockTexture(BlockRegister.BLOODWOOD_PLANKS.get()));
        fenceGateBlock(BlockRegister.BOW_ELDER_FENCE_GATE.get(), blockTexture(BlockRegister.BOW_ELDER_PLANKS.get()));
        fenceGateBlock(BlockRegister.PURPLE_HEART_FENCE_GATE.get(), blockTexture(BlockRegister.PURPLE_HEART_PLANKS.get()));
        fenceGateBlock(BlockRegister.ENCHANTED_MYSTIC_FENCE_GATE.get(), blockTexture(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        fenceGateBlock(BlockRegister.TEST_BLOCK_FENCE_GATE.get(), blockTexture(BlockRegister.TEST_BLOCK.get()));

        doorBlockWithRenderType(BlockRegister.BLOODWOOD_DOOR.get(), modLoc("block/bloodwood_door_bottom"), modLoc("block/bloodwood_door_top"), "cutout");
        doorBlockWithRenderType(BlockRegister.BOW_ELDER_DOOR.get(), modLoc("block/bow_elder_door_bottom"), modLoc("block/bow_elder_door_top"), "cutout");
        doorBlockWithRenderType(BlockRegister.PURPLE_HEART_DOOR.get(), modLoc("block/purple_heart_door_bottom"), modLoc("block/purple_heart_door_top"), "cutout");
        doorBlockWithRenderType(BlockRegister.ENCHANTED_MYSTIC_DOOR.get(), modLoc("block/enchanted_mystic_door_bottom"), modLoc("block/enchanted_mystic_door_top"), "cutout");
        doorBlockWithRenderType(BlockRegister.TEST_BLOCK_DOOR.get(), modLoc("block/test_block_door_bottom"), modLoc("block/test_block_door_top"), "cutout");

        trapdoorBlockWithRenderType(BlockRegister.BLOODWOOD_TRAPDOOR.get(), modLoc("block/bloodwood_door_bottom"), true, "cutout");
        trapdoorBlockWithRenderType(BlockRegister.BOW_ELDER_TRAPDOOR.get(), modLoc("block/bow_elder_door_bottom"), true, "cutout");
        trapdoorBlockWithRenderType(BlockRegister.PURPLE_HEART_TRAPDOOR.get(), modLoc("block/purple_heart_door_bottom"),true, "cutout");
        trapdoorBlockWithRenderType(BlockRegister.ENCHANTED_MYSTIC_TRAPDOOR.get(), modLoc("block/enchanted_mystic_door_bottom"), true, "cutout");
        trapdoorBlockWithRenderType(BlockRegister.TEST_BLOCK_TRAPDOOR.get(), modLoc("block/test_block_door_bottom"),true, "cutout");

        wallBlock(BlockRegister.TEST_BLOCK_WALL.get(), blockTexture(BlockRegister.TEST_BLOCK.get()));

        blockItem(BlockRegister.BLOODWOOD_STAIRS);
        blockItem(BlockRegister.BLOODWOOD_SLAB);
        blockItem(BlockRegister.BLOODWOOD_PRESSURE_PLATE);
        blockItem(BlockRegister.BLOODWOOD_FENCE_GATE);
        blockItem(BlockRegister.BLOODWOOD_TRAPDOOR, "_bottom");

        blockItem(BlockRegister.BOW_ELDER_STAIRS);
        blockItem(BlockRegister.BOW_ELDER_SLAB);
        blockItem(BlockRegister.BOW_ELDER_PRESSURE_PLATE);
        blockItem(BlockRegister.BOW_ELDER_FENCE_GATE);
        blockItem(BlockRegister.BOW_ELDER_TRAPDOOR, "_bottom");

        blockItem(BlockRegister.PURPLE_HEART_STAIRS);
        blockItem(BlockRegister.PURPLE_HEART_SLAB);
        blockItem(BlockRegister.PURPLE_HEART_PRESSURE_PLATE);
        blockItem(BlockRegister.PURPLE_HEART_FENCE_GATE);
        blockItem(BlockRegister.PURPLE_HEART_TRAPDOOR, "_bottom");

        blockItem(BlockRegister.ENCHANTED_MYSTIC_STAIRS);
        blockItem(BlockRegister.ENCHANTED_MYSTIC_SLAB);
        blockItem(BlockRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE);
        blockItem(BlockRegister.ENCHANTED_MYSTIC_FENCE_GATE);
        blockItem(BlockRegister.ENCHANTED_MYSTIC_TRAPDOOR, "_bottom");

        blockItem(BlockRegister.TEST_BLOCK_STAIRS);
        blockItem(BlockRegister.TEST_BLOCK_SLAB);
        blockItem(BlockRegister.TEST_BLOCK_PRESSURE_PLATE);
        blockItem(BlockRegister.TEST_BLOCK_FENCE_GATE);
        blockItem(BlockRegister.TEST_BLOCK_TRAPDOOR, "_bottom");

        makeCrop(((CropBlock) BlockRegister.CHILLI_CROP.get()), "chilli_crop_stage", "chilli_crop_stage");
        makeCrop(((CropBlock) BlockRegister.LETTUCE_CROP.get()), "lettuce_crop_stage", "lettuce_crop_stage");
        makeCrop(((CropBlock) BlockRegister.PINEAPPLE_CROP.get()), "pineapple_crop_stage", "pineapple_crop_stage");
        makeCrop(((CropBlock) BlockRegister.RICE_CROP.get()), "rice_crop_stage", "rice_crop_stage");
        makeCrop(((CropBlock) BlockRegister.TOMATO_CROP.get()), "tomato_crop_stage", "tomato_crop_stage");
        makeCrop(((CropBlock) BlockRegister.PEPPER_CROP.get()), "pepper_crop_stage", "pepper_crop_stage");

        makeBush(((SweetBerryBushBlock) BlockRegister.COFFEE_BUSH.get()),"coffee_bush_stage","coffee_bush_stage");

        logBlock(((RotatedPillarBlock) BlockRegister.BLOODWOOD_LOG.get()));
        logBlock(((RotatedPillarBlock) BlockRegister.BOW_ELDER_LOG.get()));
        logBlock(((RotatedPillarBlock) BlockRegister.PURPLE_HEART_LOG.get()));
        logBlock(((RotatedPillarBlock) BlockRegister.ENCHANTED_MYSTIC_LOG.get()));
        logBlock(((RotatedPillarBlock) BlockRegister.STRIPPED_BLOODWOOD_LOG.get()));
        logBlock(((RotatedPillarBlock) BlockRegister.STRIPPED_BOW_ELDER_LOG.get()));
        logBlock(((RotatedPillarBlock) BlockRegister.STRIPPED_PURPLE_HEART_LOG.get()));
        logBlock(((RotatedPillarBlock) BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()));

        axisBlock(((RotatedPillarBlock) BlockRegister.BLOODWOOD_WOOD.get()), blockTexture(BlockRegister.BLOODWOOD_LOG.get()), blockTexture(BlockRegister.BLOODWOOD_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlockRegister.BOW_ELDER_WOOD.get()), blockTexture(BlockRegister.BOW_ELDER_LOG.get()), blockTexture(BlockRegister.BOW_ELDER_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlockRegister.PURPLE_HEART_WOOD.get()), blockTexture(BlockRegister.PURPLE_HEART_LOG.get()), blockTexture(BlockRegister.PURPLE_HEART_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlockRegister.ENCHANTED_MYSTIC_WOOD.get()), blockTexture(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()), blockTexture(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlockRegister.STRIPPED_BLOODWOOD_WOOD.get()), blockTexture(BlockRegister.STRIPPED_BLOODWOOD_LOG.get()), blockTexture(BlockRegister.STRIPPED_BLOODWOOD_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlockRegister.STRIPPED_BOW_ELDER_WOOD.get()), blockTexture(BlockRegister.STRIPPED_BOW_ELDER_LOG.get()), blockTexture(BlockRegister.STRIPPED_BOW_ELDER_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlockRegister.STRIPPED_PURPLE_HEART_WOOD.get()), blockTexture(BlockRegister.STRIPPED_PURPLE_HEART_LOG.get()), blockTexture(BlockRegister.PURPLE_HEART_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get()), blockTexture(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()), blockTexture(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()));

        blockItem(BlockRegister.BLOODWOOD_LOG);
        blockItem(BlockRegister.BOW_ELDER_LOG);
        blockItem(BlockRegister.PURPLE_HEART_LOG);
        blockItem(BlockRegister.ENCHANTED_MYSTIC_LOG);
        blockItem(BlockRegister.STRIPPED_BLOODWOOD_LOG);
        blockItem(BlockRegister.STRIPPED_BOW_ELDER_LOG);
        blockItem(BlockRegister.STRIPPED_PURPLE_HEART_LOG);
        blockItem(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG);
        blockItem(BlockRegister.BLOODWOOD_WOOD);
        blockItem(BlockRegister.BOW_ELDER_WOOD);
        blockItem(BlockRegister.PURPLE_HEART_WOOD);
        blockItem(BlockRegister.ENCHANTED_MYSTIC_WOOD);
        blockItem(BlockRegister.STRIPPED_BLOODWOOD_WOOD);
        blockItem(BlockRegister.STRIPPED_BOW_ELDER_WOOD);
        blockItem(BlockRegister.STRIPPED_PURPLE_HEART_WOOD);
        blockItem(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD);

        saplingBlock(BlockRegister.BLOODWOOD_SAPLING);
        saplingBlock(BlockRegister.BOW_ELDER_SAPLING);
        saplingBlock(BlockRegister.PURPLE_HEART_SAPLING);
        saplingBlock(BlockRegister.ENCHANTED_MYSTIC_SAPLING);
        leavesBlock(BlockRegister.BLOODWOOD_LEAVES);
        leavesBlock(BlockRegister.BOW_ELDER_LEAVES);
        leavesBlock(BlockRegister.PURPLE_HEART_LEAVES);
        leavesBlock(BlockRegister.ENCHANTED_MYSTIC_LEAVES);
    }
    private void saplingBlock(DeferredBlock<Block> blockRegistryObject) {
        simpleBlock(blockRegistryObject.get(),
                models().cross(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void leavesBlock(DeferredBlock<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(),
                models().singleTexture(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), ResourceLocation.parse("minecraft:block/leaves"),
                        "all", blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    public void makeCrop(CropBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> states(state, block, modelName, textureName);
        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] states(BlockState state, CropBlock block, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().crop(modelName + block.getAge(state),
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "block/" + textureName + state.getValue(((BaseCropBlock) block).getAgeProperty()))).renderType("cutout"));
        return models;
    }
    public void makeBush(SweetBerryBushBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> states(state, modelName, textureName);
        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] states(BlockState state, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().crop(modelName + state.getValue(CoffeeBushBlock.AGE),
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "block/" + textureName + state.getValue(CoffeeBushBlock.AGE))).renderType("cutout"));
        return models;
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("mystictools:block/" + deferredBlock.getId().getPath()));
    }
    private void blockItem(DeferredBlock<?> deferredBlock, String appendix) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("mystictools:block/" + deferredBlock.getId().getPath() + appendix));
    }
    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

//    private void customLamp() {
//        getVariantBuilder(BlockRegister.BISMUTH_LAMP.get()).forAllStates(state -> {
//            if(state.getValue(BismuthLampBlock.CLICKED)) {
//                return new ConfiguredModel[]{new ConfiguredModel(models().cubeAll("bismuth_lamp_on",
//                        ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "block/" + "bismuth_lamp_on")))};
//            } else {
//                return new ConfiguredModel[]{new ConfiguredModel(models().cubeAll("bismuth_lamp_off",
//                        ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "block/" + "bismuth_lamp_off")))};
//            }
//        });
//
//        simpleBlockItem(ModBlocks.BISMUTH_LAMP.get(), models().cubeAll("bismuth_lamp_on",
//                ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "block/" + "bismuth_lamp_on")));
//    }
}
