package net.corstagamingmods.mystictools.datagen.models;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.baseblocks.BaseCropBlock;
import net.corstagamingmods.mystictools.block.crops.bushes.CoffeeBushBlock;
import net.corstagamingmods.mystictools.block.custom.PipeBlock;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeTier;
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

import java.util.Map;
import java.util.function.Function;

public class MysticBlockStateProvider extends BlockStateProvider {
    public MysticBlockStateProvider(DataGenerator generator, ExistingFileHelper fileHelper) {
        super(generator.getPackOutput(), MysticTools.MOD_ID, fileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(BlocksRegister.TIN_BLOCK);
        blockWithItem(BlocksRegister.TIN_ORE);
        blockWithItem(BlocksRegister.RAW_TIN_BLOCK);
        blockWithItem(BlocksRegister.DEEPSLATE_TIN_ORE);
        blockWithItem(BlocksRegister.RED_COAL_BLOCK);
        blockWithItem(BlocksRegister.DEEPSLATE_RED_COAL_ORE);
        blockWithItem(BlocksRegister.RED_COAL_ORE);
        blockWithItem(BlocksRegister.BRONZE_BLOCK);
        blockWithItem(BlocksRegister.ANIMATED_RAINBOW_BLOCK);
        blockWithItem(BlocksRegister.END_MYSTIC_ORE);
        blockWithItem(BlocksRegister.NETHER_MYSTIC_ORE);
        blockWithItem(BlocksRegister.EXPERIENCE_ORE);
        blockWithItem(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE);
        blockWithItem(BlocksRegister.END_EXPERIENCE_ORE);
        blockWithItem(BlocksRegister.NETHER_EXPERIENCE_ORE);
        blockWithItem(BlocksRegister.STEEL_BLOCK);
        blockWithItem(BlocksRegister.RED_STEEL_BLOCK);
        blockWithItem(BlocksRegister.MYSTIC_STEEL_BLOCK);

        blockWithItem(BlocksRegister.BLOODWOOD_PLANKS);
        blockWithItem(BlocksRegister.BOW_ELDER_PLANKS);
        blockWithItem(BlocksRegister.PURPLE_HEART_PLANKS);
        blockWithItem(BlocksRegister.ENCHANTED_MYSTIC_PLANKS);


        // Inside MysticBlockStateProvider#registerStatesAndModels():
        registerPipeSet(BlocksRegister.ITEM_PIPES, "item_pipe");
        registerPipeSet(BlocksRegister.FLUID_PIPES, "fluid_pipe");
        registerPipeSet(BlocksRegister.ENERGY_CABLES, "energy_cable");

        stairsBlock(BlocksRegister.BLOODWOOD_STAIRS.get(), blockTexture(BlocksRegister.BLOODWOOD_PLANKS.get()));
        stairsBlock(BlocksRegister.BOW_ELDER_STAIRS.get(), blockTexture(BlocksRegister.BOW_ELDER_PLANKS.get()));
        stairsBlock(BlocksRegister.PURPLE_HEART_STAIRS.get(), blockTexture(BlocksRegister.PURPLE_HEART_PLANKS.get()));
        stairsBlock(BlocksRegister.ENCHANTED_MYSTIC_STAIRS.get(), blockTexture(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        stairsBlock(BlocksRegister.ANIMATED_RAINBOW_STAIRS.get(), blockTexture(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()));

        slabBlock(BlocksRegister.BLOODWOOD_SLAB.get(), blockTexture(BlocksRegister.BLOODWOOD_PLANKS.get()), blockTexture(BlocksRegister.BLOODWOOD_PLANKS.get()));
        slabBlock(BlocksRegister.BOW_ELDER_SLAB.get(), blockTexture(BlocksRegister.BOW_ELDER_PLANKS.get()), blockTexture(BlocksRegister.BOW_ELDER_PLANKS.get()));
        slabBlock(BlocksRegister.PURPLE_HEART_SLAB.get(), blockTexture(BlocksRegister.PURPLE_HEART_PLANKS.get()),blockTexture(BlocksRegister.PURPLE_HEART_PLANKS.get()));
        slabBlock(BlocksRegister.ENCHANTED_MYSTIC_SLAB.get(), blockTexture(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get()), blockTexture(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        slabBlock(BlocksRegister.ANIMATED_RAINBOW_SLAB.get(), blockTexture(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()), blockTexture(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()));

        buttonBlock(BlocksRegister.BLOODWOOD_BUTTON.get(), blockTexture(BlocksRegister.BLOODWOOD_PLANKS.get()));
        buttonBlock(BlocksRegister.BOW_ELDER_BUTTON.get(), blockTexture(BlocksRegister.BOW_ELDER_PLANKS.get()));
        buttonBlock(BlocksRegister.PURPLE_HEART_BUTTON.get(), blockTexture(BlocksRegister.PURPLE_HEART_PLANKS.get()));
        buttonBlock(BlocksRegister.ENCHANTED_MYSTIC_BUTTON.get(), blockTexture(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        buttonBlock(BlocksRegister.ANIMATED_RAINBOW_BUTTON.get(), blockTexture(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()));

        pressurePlateBlock(BlocksRegister.BLOODWOOD_PRESSURE_PLATE.get(), blockTexture(BlocksRegister.BLOODWOOD_PLANKS.get()));
        pressurePlateBlock(BlocksRegister.BOW_ELDER_PRESSURE_PLATE.get(), blockTexture(BlocksRegister.BOW_ELDER_PLANKS.get()));
        pressurePlateBlock(BlocksRegister.PURPLE_HEART_PRESSURE_PLATE.get(), blockTexture(BlocksRegister.PURPLE_HEART_PLANKS.get()));
        pressurePlateBlock(BlocksRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE.get(), blockTexture(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        pressurePlateBlock(BlocksRegister.ANIMATED_RAINBOW_PRESSURE_PLATE.get(), blockTexture(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()));

        fenceBlock(BlocksRegister.BLOODWOOD_FENCE.get(), blockTexture(BlocksRegister.BLOODWOOD_PLANKS.get()));
        fenceBlock(BlocksRegister.BOW_ELDER_FENCE.get(), blockTexture(BlocksRegister.BOW_ELDER_PLANKS.get()));
        fenceBlock(BlocksRegister.PURPLE_HEART_FENCE.get(), blockTexture(BlocksRegister.PURPLE_HEART_PLANKS.get()));
        fenceBlock(BlocksRegister.ENCHANTED_MYSTIC_FENCE.get(), blockTexture(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        fenceBlock(BlocksRegister.ANIMATED_RAINBOW_FENCE.get(), blockTexture(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()));

        fenceGateBlock(BlocksRegister.BLOODWOOD_FENCE_GATE.get(), blockTexture(BlocksRegister.BLOODWOOD_PLANKS.get()));
        fenceGateBlock(BlocksRegister.BOW_ELDER_FENCE_GATE.get(), blockTexture(BlocksRegister.BOW_ELDER_PLANKS.get()));
        fenceGateBlock(BlocksRegister.PURPLE_HEART_FENCE_GATE.get(), blockTexture(BlocksRegister.PURPLE_HEART_PLANKS.get()));
        fenceGateBlock(BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE.get(), blockTexture(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get()));
        fenceGateBlock(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE.get(), blockTexture(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()));

        doorBlockWithRenderType(BlocksRegister.BLOODWOOD_DOOR.get(), modLoc("block/bloodwood_door_bottom"), modLoc("block/bloodwood_door_top"), "cutout");
        doorBlockWithRenderType(BlocksRegister.BOW_ELDER_DOOR.get(), modLoc("block/bow_elder_door_bottom"), modLoc("block/bow_elder_door_top"), "cutout");
        doorBlockWithRenderType(BlocksRegister.PURPLE_HEART_DOOR.get(), modLoc("block/purple_heart_door_bottom"), modLoc("block/purple_heart_door_top"), "cutout");
        doorBlockWithRenderType(BlocksRegister.ENCHANTED_MYSTIC_DOOR.get(), modLoc("block/enchanted_mystic_door_bottom"), modLoc("block/enchanted_mystic_door_top"), "cutout");
        doorBlockWithRenderType(BlocksRegister.ANIMATED_RAINBOW_DOOR.get(), modLoc("block/animated_rainbow_block_door_bottom"), modLoc("block/animated_rainbow_block_door_top"), "cutout");

        trapdoorBlockWithRenderType(BlocksRegister.BLOODWOOD_TRAPDOOR.get(), modLoc("block/bloodwood_trapdoor"), true, "cutout");
        trapdoorBlockWithRenderType(BlocksRegister.BOW_ELDER_TRAPDOOR.get(), modLoc("block/bow_elder_trapdoor"), true, "cutout");
        trapdoorBlockWithRenderType(BlocksRegister.PURPLE_HEART_TRAPDOOR.get(), modLoc("block/purple_heart_trapdoor"),true, "cutout");
        trapdoorBlockWithRenderType(BlocksRegister.ENCHANTED_MYSTIC_TRAPDOOR.get(), modLoc("block/enchanted_mystic_trapdoor"), true, "cutout");
        trapdoorBlockWithRenderType(BlocksRegister.ANIMATED_RAINBOW_TRAPDOOR.get(), modLoc("block/animated_rainbow_block_trapdoor"),true, "cutout");

        wallBlock(BlocksRegister.ANIMATED_RAINBOW_WALL.get(), blockTexture(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()));

        blockItem(BlocksRegister.BLOODWOOD_STAIRS);
        blockItem(BlocksRegister.BLOODWOOD_SLAB);
        blockItem(BlocksRegister.BLOODWOOD_PRESSURE_PLATE);
        blockItem(BlocksRegister.BLOODWOOD_FENCE_GATE);
        blockItem(BlocksRegister.BLOODWOOD_TRAPDOOR, "_bottom");

        blockItem(BlocksRegister.BOW_ELDER_STAIRS);
        blockItem(BlocksRegister.BOW_ELDER_SLAB);
        blockItem(BlocksRegister.BOW_ELDER_PRESSURE_PLATE);
        blockItem(BlocksRegister.BOW_ELDER_FENCE_GATE);
        blockItem(BlocksRegister.BOW_ELDER_TRAPDOOR, "_bottom");

        blockItem(BlocksRegister.PURPLE_HEART_STAIRS);
        blockItem(BlocksRegister.PURPLE_HEART_SLAB);
        blockItem(BlocksRegister.PURPLE_HEART_PRESSURE_PLATE);
        blockItem(BlocksRegister.PURPLE_HEART_FENCE_GATE);
        blockItem(BlocksRegister.PURPLE_HEART_TRAPDOOR, "_bottom");

        blockItem(BlocksRegister.ENCHANTED_MYSTIC_STAIRS);
        blockItem(BlocksRegister.ENCHANTED_MYSTIC_SLAB);
        blockItem(BlocksRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE);
        blockItem(BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE);
        blockItem(BlocksRegister.ENCHANTED_MYSTIC_TRAPDOOR, "_bottom");

        blockItem(BlocksRegister.ANIMATED_RAINBOW_STAIRS);
        blockItem(BlocksRegister.ANIMATED_RAINBOW_SLAB);
        blockItem(BlocksRegister.ANIMATED_RAINBOW_PRESSURE_PLATE);
        blockItem(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE);
        blockItem(BlocksRegister.ANIMATED_RAINBOW_TRAPDOOR, "_bottom");

        makeCrop(((CropBlock) BlocksRegister.CHILLI_CROP.get()), "chilli_crop_stage", "chilli_crop_stage");
        makeCrop(((CropBlock) BlocksRegister.LETTUCE_CROP.get()), "lettuce_crop_stage", "lettuce_crop_stage");
        makeCrop(((CropBlock) BlocksRegister.PINEAPPLE_CROP.get()), "pineapple_crop_stage", "pineapple_crop_stage");
        makeCrop(((CropBlock) BlocksRegister.RICE_CROP.get()), "rice_crop_stage", "rice_crop_stage");
        makeCrop(((CropBlock) BlocksRegister.TOMATO_CROP.get()), "tomato_crop_stage", "tomato_crop_stage");
        makeCrop(((CropBlock) BlocksRegister.PEPPER_CROP.get()), "pepper_crop_stage", "pepper_crop_stage");

        makeBush(((SweetBerryBushBlock) BlocksRegister.COFFEE_BUSH.get()),"coffee_bush_stage","coffee_bush_stage");

        logBlock(((RotatedPillarBlock) BlocksRegister.BLOODWOOD_LOG.get()));
        logBlock(((RotatedPillarBlock) BlocksRegister.BOW_ELDER_LOG.get()));
        logBlock(((RotatedPillarBlock) BlocksRegister.PURPLE_HEART_LOG.get()));
        logBlock(((RotatedPillarBlock) BlocksRegister.ENCHANTED_MYSTIC_LOG.get()));
        logBlock(((RotatedPillarBlock) BlocksRegister.STRIPPED_BLOODWOOD_LOG.get()));
        logBlock(((RotatedPillarBlock) BlocksRegister.STRIPPED_BOW_ELDER_LOG.get()));
        logBlock(((RotatedPillarBlock) BlocksRegister.STRIPPED_PURPLE_HEART_LOG.get()));
        logBlock(((RotatedPillarBlock) BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()));

        axisBlock(((RotatedPillarBlock) BlocksRegister.BLOODWOOD_WOOD.get()), blockTexture(BlocksRegister.BLOODWOOD_LOG.get()), blockTexture(BlocksRegister.BLOODWOOD_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlocksRegister.BOW_ELDER_WOOD.get()), blockTexture(BlocksRegister.BOW_ELDER_LOG.get()), blockTexture(BlocksRegister.BOW_ELDER_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlocksRegister.PURPLE_HEART_WOOD.get()), blockTexture(BlocksRegister.PURPLE_HEART_LOG.get()), blockTexture(BlocksRegister.PURPLE_HEART_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlocksRegister.ENCHANTED_MYSTIC_WOOD.get()), blockTexture(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()), blockTexture(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlocksRegister.STRIPPED_BLOODWOOD_WOOD.get()), blockTexture(BlocksRegister.STRIPPED_BLOODWOOD_LOG.get()), blockTexture(BlocksRegister.STRIPPED_BLOODWOOD_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlocksRegister.STRIPPED_BOW_ELDER_WOOD.get()), blockTexture(BlocksRegister.STRIPPED_BOW_ELDER_LOG.get()), blockTexture(BlocksRegister.STRIPPED_BOW_ELDER_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlocksRegister.STRIPPED_PURPLE_HEART_WOOD.get()), blockTexture(BlocksRegister.STRIPPED_PURPLE_HEART_LOG.get()), blockTexture(BlocksRegister.STRIPPED_PURPLE_HEART_LOG.get()));
        axisBlock(((RotatedPillarBlock) BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get()), blockTexture(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()), blockTexture(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get()));

        blockItem(BlocksRegister.BLOODWOOD_LOG);
        blockItem(BlocksRegister.BOW_ELDER_LOG);
        blockItem(BlocksRegister.PURPLE_HEART_LOG);
        blockItem(BlocksRegister.ENCHANTED_MYSTIC_LOG);
        blockItem(BlocksRegister.STRIPPED_BLOODWOOD_LOG);
        blockItem(BlocksRegister.STRIPPED_BOW_ELDER_LOG);
        blockItem(BlocksRegister.STRIPPED_PURPLE_HEART_LOG);
        blockItem(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG);
        blockItem(BlocksRegister.BLOODWOOD_WOOD);
        blockItem(BlocksRegister.BOW_ELDER_WOOD);
        blockItem(BlocksRegister.PURPLE_HEART_WOOD);
        blockItem(BlocksRegister.ENCHANTED_MYSTIC_WOOD);
        blockItem(BlocksRegister.STRIPPED_BLOODWOOD_WOOD);
        blockItem(BlocksRegister.STRIPPED_BOW_ELDER_WOOD);
        blockItem(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD);
        blockItem(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD);

        saplingBlock(BlocksRegister.BLOODWOOD_SAPLING);
        saplingBlock(BlocksRegister.BOW_ELDER_SAPLING);
        saplingBlock(BlocksRegister.PURPLE_HEART_SAPLING);
        saplingBlock(BlocksRegister.ENCHANTED_MYSTIC_SAPLING);
        leavesBlock(BlocksRegister.BLOODWOOD_LEAVES);
        leavesBlock(BlocksRegister.BOW_ELDER_LEAVES);
        leavesBlock(BlocksRegister.PURPLE_HEART_LEAVES);
        leavesBlock(BlocksRegister.ENCHANTED_MYSTIC_LEAVES);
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
    private void registerPipeSet(Map<PipeTier, DeferredBlock<Block>> map, String typeSuffix) {
        // Shared colored collar models (Orange = EXTRACT, Blue = INSERT)
        var extractCollar = models().withExistingParent("pipe_collar_extract", mcLoc("block/block"))
                .texture("collar", modLoc("block/pipe_collar_extract"))
                .texture("particle", modLoc("block/pipe_collar_extract"))
                .element().from(4, 4, 0).to(12, 12, 2)
                .allFaces((dir, face) -> face.texture("#collar").uvs(0, 0, 16, 16)).end();

        var insertCollar = models().withExistingParent("pipe_collar_insert", mcLoc("block/block"))
                .texture("collar", modLoc("block/pipe_collar_insert"))
                .texture("particle", modLoc("block/pipe_collar_insert"))
                .element().from(4, 4, 0).to(12, 12, 2)
                .allFaces((dir, face) -> face.texture("#collar").uvs(0, 0, 16, 16)).end();




        for (var entry : map.entrySet()) {
            PipeTier tier = entry.getKey();
            Block block = entry.getValue().get();
            String name = tier.idPrefix + "_" + typeSuffix;
            ResourceLocation tex = modLoc("block/" + name);

            var coreModel = models().withExistingParent(name + "_core", mcLoc("block/block"))
                    .texture("pipe", tex).texture("particle", tex)
                    .element().from(5, 5, 5).to(11, 11, 11)
                    .allFaces((dir, face) -> face.texture("#pipe").uvs(5, 5, 11, 11)).end();

            var armModel = models().withExistingParent(name + "_arm", mcLoc("block/block"))
                    .texture("pipe", tex).texture("particle", tex)
                    .element().from(5, 5, 0).to(11, 11, 5)
                    .allFaces((dir, face) -> face.texture("#pipe").uvs(5, 0, 11, 5)).end();

            var builder = getMultipartBuilder(block);
            builder.part().modelFile(coreModel).addModel().end();

            addPipeSideParts(builder, armModel, extractCollar, insertCollar, PipeBlock.NORTH, 0, 0);
            addPipeSideParts(builder, armModel, extractCollar, insertCollar, PipeBlock.SOUTH, 0, 180);
            addPipeSideParts(builder, armModel, extractCollar, insertCollar, PipeBlock.EAST, 0, 90);
            addPipeSideParts(builder, armModel, extractCollar, insertCollar, PipeBlock.WEST, 0, 270);
            addPipeSideParts(builder, armModel, extractCollar, insertCollar, PipeBlock.UP, 270, 0);
            addPipeSideParts(builder, armModel, extractCollar, insertCollar, PipeBlock.DOWN, 90, 0);

            itemModels().withExistingParent(name, mcLoc("block/block"))
                    .texture("pipe", tex)
                    .texture("particle", tex)
                    .element().from(5, 5, 0).to(11, 11, 16)
                    .allFaces((dir, face) -> {
                        if (dir == net.minecraft.core.Direction.NORTH || dir == net.minecraft.core.Direction.SOUTH) {
                            face.texture("#pipe").uvs(5, 5, 11, 11);
                        } else {
                            face.texture("#pipe").uvs(0, 5, 16, 11);
                        }
                    })
                .end();
        }
    }

    private void addPipeSideParts(
            net.neoforged.neoforge.client.model.generators.MultiPartBlockStateBuilder builder,
            net.neoforged.neoforge.client.model.generators.ModelFile armModel,
            net.neoforged.neoforge.client.model.generators.ModelFile extractCollar,
            net.neoforged.neoforge.client.model.generators.ModelFile insertCollar,
            net.minecraft.world.level.block.state.properties.EnumProperty<PipeBlock.ArmState> prop,
            int rotX, int rotY
    ) {
        // Draw the pipe arm whenever CONNECTED, INPUT, or OUTPUT
        builder.part().modelFile(armModel).rotationX(rotX).rotationY(rotY).addModel()
                .condition(prop, PipeBlock.ArmState.CONNECTED, PipeBlock.ArmState.INPUT, PipeBlock.ArmState.OUTPUT).end();

        // Draw Orange collar on INPUT ends (extracting from machine/chest into pipe)
        builder.part().modelFile(extractCollar).rotationX(rotX).rotationY(rotY).addModel()
                .condition(prop, PipeBlock.ArmState.INPUT).end();

        // Draw Blue collar on OUTPUT ends (pushing from pipe into machine/chest)
        builder.part().modelFile(insertCollar).rotationX(rotX).rotationY(rotY).addModel()
                .condition(prop, PipeBlock.ArmState.OUTPUT).end();
    }
}
