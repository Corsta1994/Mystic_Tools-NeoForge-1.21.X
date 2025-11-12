package net.corstagamingmods.mystictools.datagen.loottable;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.loot.CustomItemModifier;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

import java.util.concurrent.CompletableFuture;

public class MysticGlobalLootTableModifierProvider extends GlobalLootModifierProvider {
    public MysticGlobalLootTableModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, MysticTools.MOD_ID);
    }

    @Override
    protected void start() {
        this.add("chilli_seeds_to_short_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.CHILLI_SEEDS.get()));
        this.add("corn_seeds_to_short_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.CORN_SEEDS.get()));
        this.add("pineapple_seeds_to_short_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.PINEAPPLE_SEEDS.get()));
        this.add("tomato_seeds_to_short_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.TOMATO_SEEDS.get()));
        this.add("pepper_seeds_to_short_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.PEPPER_SEEDS.get()));
        this.add("lettuce_seeds_to_short_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.LETTUCE_SEEDS.get()));
        this.add("rice_seeds_to_short_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.RICE_SEEDS.get()));
        this.add("chilli_seeds_to_tall_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.CHILLI_SEEDS.get()));
        this.add("corn_seeds_to_tall_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.CORN_SEEDS.get()));
        this.add("pineapple_seeds_to_tall_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.PINEAPPLE_SEEDS.get()));
        this.add("tomato_seeds_to_tall_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.TOMATO_SEEDS.get()));
        this.add("pepper_seeds_to_tall_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.PEPPER_SEEDS.get()));
        this.add("lettuce_seeds_to_tall_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.LETTUCE_SEEDS.get()));
        this.add("rice_seeds_to_tall_grass",
                new CustomItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.125f).build()}, ItemsRegister.RICE_SEEDS.get()));

        this.add("dragon_heart_from_ender_dragonr",
                new CustomItemModifier(new LootItemCondition[] {
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("entities/ender_dragon")).build(),
                        LootItemRandomChanceCondition.randomChance(0.1f).build()
                }, ItemsRegister.DRAGON_HEART.get()));
    }
}

