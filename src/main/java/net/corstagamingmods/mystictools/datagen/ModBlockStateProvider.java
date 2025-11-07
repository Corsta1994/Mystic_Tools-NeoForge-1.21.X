package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.block.baseblocks.BaseCropBlock;
import net.corstagamingmods.mystictools.block.crops.ChilliCropBlock;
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

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(DataGenerator generator, ExistingFileHelper fileHelper) {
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

        blockWithItem(BlockRegister.BLOODWOOD_PLANKS);
        blockWithItem(BlockRegister.BOW_ELDER_PLANKS);
        blockWithItem(BlockRegister.PURPLE_HEART_PLANKS);
        blockWithItem(BlockRegister.ENCHANTED_MYSTIC_PLANKS);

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

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
    private void blockItem(DeferredBlock<?> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("mystictools:block/" + deferredBlock.getId().getPath()));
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
