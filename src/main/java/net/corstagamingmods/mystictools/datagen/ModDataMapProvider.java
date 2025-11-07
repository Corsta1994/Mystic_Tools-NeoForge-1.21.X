package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.block.BlockRegister;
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
                .add(BlockRegister.RED_COAL_BLOCK.getId(),new FurnaceFuel(32000),false);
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
