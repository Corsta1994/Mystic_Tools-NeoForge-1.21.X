package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;
import java.util.function.Supplier;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(BlockRegister.BRONZE_BLOCK.get());
        dropSelf(BlockRegister.TIN_BLOCK.get());
        dropSelf(BlockRegister.RAW_TIN_BLOCK.get());
        dropSelf(BlockRegister.RED_COAL_BLOCK.get());
        dropSelf(BlockRegister.RED_FOX.get());
        dropSelf(BlockRegister.SNOW_FOX.get());
        dropSelf(BlockRegister.SLEEPING_RED_FOX.get());
        dropSelf(BlockRegister.SLEEPING_SNOW_FOX.get());
        dropSelf(BlockRegister.ALLAY.get());
        dropSelf(BlockRegister.YELLOW_ALLAY.get());
        dropSelf(BlockRegister.TEST_BLOCK.get());
        //Woods
        dropSelf(BlockRegister.BLOODWOOD_LOG.get());
        dropSelf(BlockRegister.BLOODWOOD_WOOD.get());
        dropSelf(BlockRegister.STRIPPED_BLOODWOOD_LOG.get());
        dropSelf(BlockRegister.STRIPPED_BLOODWOOD_WOOD.get());
        dropSelf(BlockRegister.BLOODWOOD_PLANKS.get());
        dropSelf(BlockRegister.BLOODWOOD_SAPLING.get());
        this.add(BlockRegister.BLOODWOOD_LEAVES.get(), block -> createLeavesDrops(block, BlockRegister.BLOODWOOD_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        dropSelf(BlockRegister.BOW_ELDER_LOG.get());
        dropSelf(BlockRegister.BOW_ELDER_WOOD.get());
        dropSelf(BlockRegister.STRIPPED_BOW_ELDER_LOG.get());
        dropSelf(BlockRegister.STRIPPED_BOW_ELDER_WOOD.get());
        dropSelf(BlockRegister.BOW_ELDER_PLANKS.get());
        dropSelf(BlockRegister.BOW_ELDER_SAPLING.get());
        this.add(BlockRegister.BOW_ELDER_LEAVES.get(), block -> createLeavesDrops(block, BlockRegister.BOW_ELDER_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        dropSelf(BlockRegister.PURPLE_HEART_LOG.get());
        dropSelf(BlockRegister.PURPLE_HEART_WOOD.get());
        dropSelf(BlockRegister.STRIPPED_PURPLE_HEART_LOG.get());
        dropSelf(BlockRegister.STRIPPED_PURPLE_HEART_WOOD.get());
        dropSelf(BlockRegister.PURPLE_HEART_PLANKS.get());
        dropSelf(BlockRegister.PURPLE_HEART_SAPLING.get());
        this.add(BlockRegister.PURPLE_HEART_LEAVES.get(), block -> createLeavesDrops(block, BlockRegister.PURPLE_HEART_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        dropSelf(BlockRegister.ENCHANTED_MYSTIC_LOG.get());
        dropSelf(BlockRegister.ENCHANTED_MYSTIC_WOOD.get());
        dropSelf(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get());
        dropSelf(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());
        dropSelf(BlockRegister.ENCHANTED_MYSTIC_PLANKS.get());
        dropSelf(BlockRegister.ENCHANTED_MYSTIC_SAPLING.get());
        this.add(BlockRegister.ENCHANTED_MYSTIC_LEAVES.get(), block -> createLeavesDrops(block, BlockRegister.ENCHANTED_MYSTIC_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        add(BlockRegister.TIN_ORE.get(),
                block -> createMultipleDrops(BlockRegister.TIN_ORE.get(), ItemsRegister.RAW_TIN.get(),1,1));
        add(BlockRegister.RED_COAL_ORE.get(),
                block -> createMultipleDrops(BlockRegister.RED_COAL_ORE.get(), ItemsRegister.RED_COAL.get(),1,2));
        add(BlockRegister.NETHER_MYSTIC_ORE.get(),
                block -> createMultipleDrops(BlockRegister.NETHER_MYSTIC_ORE.get(), ItemsRegister.MYSTIC_DUST.get(),1,1));
        add(BlockRegister.NETHER_MYSTIC_ORE.get(),
                block -> createMultipleDrops(BlockRegister.NETHER_MYSTIC_ORE.get(), ItemsRegister.MYSTIC_DUST.get(),1,1));
        add(BlockRegister.END_MYSTIC_ORE.get(),
                block -> createMultipleDrops(BlockRegister.END_MYSTIC_ORE.get(), ItemsRegister.MYSTIC_DUST.get(),1,2));
        add(BlockRegister.DEEPSLATE_TIN_ORE.get(),
                block -> createMultipleDrops(BlockRegister.DEEPSLATE_TIN_ORE.get(), ItemsRegister.RAW_TIN.get(),1,1));
        add(BlockRegister.DEEPSLATE_RED_COAL_ORE.get(),
                block -> createMultipleDrops(BlockRegister.DEEPSLATE_RED_COAL_ORE.get(), ItemsRegister.RED_COAL.get(),1,2));

        addCrop(BlockRegister.CHILLI_CROP, ItemsRegister.CHILLI, ItemsRegister.CHILLI_SEEDS);
        addCrop(BlockRegister.LETTUCE_CROP, ItemsRegister.LETTUCE, ItemsRegister.LETTUCE_SEEDS);
        addCrop(BlockRegister.PINEAPPLE_CROP, ItemsRegister.PINEAPPLE, ItemsRegister.PINEAPPLE_SEEDS);
        addCrop(BlockRegister.RICE_CROP, ItemsRegister.RICE, ItemsRegister.RICE_SEEDS);
        addCrop(BlockRegister.TOMATO_CROP, ItemsRegister.TOMATO, ItemsRegister.TOMATO_SEEDS);
        addCrop(BlockRegister.PEPPER_CROP, ItemsRegister.PEPPER, ItemsRegister.PEPPER_SEEDS);
        addCrop(BlockRegister.CORN_CROP, ItemsRegister.CORN, ItemsRegister.CORN_SEEDS);

        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        this.add(BlockRegister.COFFEE_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(BlockRegister.COFFEE_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ItemsRegister.COFFEE_BEAN.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(BlockRegister.COFFEE_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ItemsRegister.COFFEE_BEAN.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));
    }

    private void addCrop(Supplier<? extends Block> block, Supplier<? extends Item> item, Supplier<? extends Item> seed) {
        add(block.get(), createCropDrops(block.get(), item.get(), seed.get(),
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, 7))));
    }
    protected LootTable.Builder createMultipleDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return BlockRegister.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
