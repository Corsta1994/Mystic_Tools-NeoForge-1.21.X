package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(ItemsRegister.RED_COAL.getId(),new FurnaceFuel(3200),false)
                .add(ItemsRegister.RED_COAL_CHUNK.getId(),new FurnaceFuel(400),false)
                .add(ItemsRegister.RED_COAL_NUGGET.getId(),new FurnaceFuel(200),false)
                .add(BlocksRegister.RED_COAL_BLOCK.getId(),new FurnaceFuel(32000),false)
                .add(ItemsRegister.COAL_NUGGET.getId(),new FurnaceFuel(200),false)
                .add(ItemsRegister.MYSTIC_ROD.getId(),new FurnaceFuel(800),false)
                .add(BlocksRegister.BLOODWOOD_LOG.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BLOODWOOD_WOOD.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.STRIPPED_BLOODWOOD_LOG.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.STRIPPED_BLOODWOOD_WOOD.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BLOODWOOD_PLANKS.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BLOODWOOD_STAIRS.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BLOODWOOD_SLAB.getId(),new FurnaceFuel(150),false)
                .add(BlocksRegister.BLOODWOOD_FENCE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BLOODWOOD_FENCE_GATE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BLOODWOOD_DOOR.getId(),new FurnaceFuel(200),false)
                .add(BlocksRegister.BLOODWOOD_TRAPDOOR.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BLOODWOOD_PRESSURE_PLATE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BLOODWOOD_BUTTON.getId(),new FurnaceFuel(100),false)
                .add(BlocksRegister.BLOODWOOD_SAPLING.getId(),new FurnaceFuel(100),false)
                .add(BlocksRegister.BOW_ELDER_LOG.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BOW_ELDER_WOOD.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.STRIPPED_BOW_ELDER_LOG.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.STRIPPED_BOW_ELDER_WOOD.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BOW_ELDER_PLANKS.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BOW_ELDER_STAIRS.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BOW_ELDER_SLAB.getId(),new FurnaceFuel(150),false)
                .add(BlocksRegister.BOW_ELDER_FENCE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BOW_ELDER_FENCE_GATE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BOW_ELDER_DOOR.getId(),new FurnaceFuel(200),false)
                .add(BlocksRegister.BOW_ELDER_TRAPDOOR.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BOW_ELDER_PRESSURE_PLATE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.BOW_ELDER_BUTTON.getId(),new FurnaceFuel(100),false)
                .add(BlocksRegister.BOW_ELDER_SAPLING.getId(),new FurnaceFuel(100),false)
                .add(BlocksRegister.PURPLE_HEART_LOG.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.PURPLE_HEART_WOOD.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.STRIPPED_PURPLE_HEART_LOG.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.PURPLE_HEART_PLANKS.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.PURPLE_HEART_STAIRS.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.PURPLE_HEART_SLAB.getId(),new FurnaceFuel(150),false)
                .add(BlocksRegister.PURPLE_HEART_FENCE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.PURPLE_HEART_FENCE_GATE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.PURPLE_HEART_DOOR.getId(),new FurnaceFuel(200),false)
                .add(BlocksRegister.PURPLE_HEART_TRAPDOOR.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.PURPLE_HEART_PRESSURE_PLATE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.PURPLE_HEART_BUTTON.getId(),new FurnaceFuel(100),false)
                .add(BlocksRegister.PURPLE_HEART_SAPLING.getId(),new FurnaceFuel(100),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_LOG.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_WOOD.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_STAIRS.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_SLAB.getId(),new FurnaceFuel(150),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_FENCE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_DOOR.getId(),new FurnaceFuel(200),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_TRAPDOOR.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE.getId(),new FurnaceFuel(300),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_BUTTON.getId(),new FurnaceFuel(100),false)
                .add(BlocksRegister.ENCHANTED_MYSTIC_SAPLING.getId(),new FurnaceFuel(100),false);

        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ItemsRegister.CHILLI.getId(), new Compostable(0.25f), false)
                .add(ItemsRegister.CHILLI_SEEDS.getId(), new Compostable(0.1f), false)
                .add(ItemsRegister.LETTUCE.getId(), new Compostable(0.25f), false)
                .add(ItemsRegister.LETTUCE_SEEDS.getId(), new Compostable(0.1f), false)
                .add(ItemsRegister.PINEAPPLE.getId(), new Compostable(0.25f), false)
                .add(ItemsRegister.PINEAPPLE_SEEDS.getId(), new Compostable(0.1f), false)
                .add(ItemsRegister.RICE.getId(), new Compostable(0.25f), false)
                .add(ItemsRegister.RICE_SEEDS.getId(), new Compostable(0.1f), false)
                .add(ItemsRegister.TOMATO.getId(), new Compostable(0.25f), false)
                .add(ItemsRegister.TOMATO_SEEDS.getId(), new Compostable(0.1f), false)
                .add(ItemsRegister.PEPPER.getId(), new Compostable(0.25f), false)
                .add(ItemsRegister.PEPPER_SEEDS.getId(), new Compostable(0.1f), false)
                .add(ItemsRegister.COFFEE_BEAN.getId(), new Compostable(0.1f), false);
    }
}
