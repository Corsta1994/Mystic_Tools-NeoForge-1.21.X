package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.block.BlocksRegister;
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

public class MysticBlockLootTableProvider extends BlockLootSubProvider {
    protected MysticBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(BlocksRegister.BRONZE_BLOCK.get());
        dropSelf(BlocksRegister.TIN_BLOCK.get());
        dropSelf(BlocksRegister.RAW_TIN_BLOCK.get());
        dropSelf(BlocksRegister.RED_COAL_BLOCK.get());
        dropSelf(BlocksRegister.RED_FOX.get());
        dropSelf(BlocksRegister.SNOW_FOX.get());
        dropSelf(BlocksRegister.SLEEPING_RED_FOX.get());
        dropSelf(BlocksRegister.SLEEPING_SNOW_FOX.get());
        dropSelf(BlocksRegister.ALLAY.get());
        dropSelf(BlocksRegister.YELLOW_ALLAY.get());
        dropSelf(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get());
        dropSelf(BlocksRegister.STEEL_BLOCK.get());
        dropSelf(BlocksRegister.RED_STEEL_BLOCK.get());
        dropSelf(BlocksRegister.MYSTIC_STEEL_BLOCK.get());
        dropSelf(BlocksRegister.MYTHIC_ANVIL.get());
        dropSelf(BlocksRegister.RED_STEEL_ANVIL.get());
        dropSelf(BlocksRegister.RED_STEEL_GENERATOR.get());
        dropSelf(BlocksRegister.POWERED_MYSTIC_CRUSHER.get());
        dropSelf(BlocksRegister.CATALYST_REPLICATOR.get());
        dropSelf(BlocksRegister.MYSTIC_ALTAR.get());
        dropSelf(BlocksRegister.MYSTIC_WIRELESS_CRYSTAL.get());
        dropSelf(BlocksRegister.MYTHIC_WIRELESS_CRYSTAL.get());
        dropSelf(BlocksRegister.MYSTIC_IO_CRYSTAL.get());
        dropSelf(BlocksRegister.MYTHIC_IO_CRYSTAL.get());
        dropSelf(BlocksRegister.ARCANE_MAGNET_INHIBITOR.get());
        dropSelf(BlocksRegister.ALLOY_SMELTER.get());
        dropSelf(BlocksRegister.ELECTRIC_SMELTER.get());
        dropSelf(BlocksRegister.BASIC_SOLAR_PANEL.get());
        dropSelf(BlocksRegister.STEEL_SOLAR_PANEL.get());
        dropSelf(BlocksRegister.RED_STEEL_SOLAR_PANEL.get());
        dropSelf(BlocksRegister.MYSTIC_SOLAR_PANEL.get());
        dropSelf(BlocksRegister.MYTHIC_SOLAR_PANEL.get());
        dropSelf(BlocksRegister.ARCANE_HARVESTER.get());
        dropSelf(BlocksRegister.ARCANE_PLANTER.get());
        dropSelf(BlocksRegister.REDSTONE_PULSE_CLOCK.get());
        dropSelf(BlocksRegister.REDSTONE_SIGNAL_DIAL.get());
        dropSelf(BlocksRegister.WIRELESS_REDSTONE_TRANSCEIVER.get());
        dropSelf(BlocksRegister.DIMENSIONAL_REDSTONE_TRANSCEIVER.get());
        dropSelf(BlocksRegister.SILENT_REDSTONE_LATCH.get());
        dropSelf(BlocksRegister.BASIC_MACHINE_FRAME.get());
        dropSelf(BlocksRegister.STEEL_MACHINE_FRAME.get());
        dropSelf(BlocksRegister.RED_STEEL_MACHINE_FRAME.get());
        dropSelf(BlocksRegister.MYSTIC_MACHINE_FRAME.get());
        dropSelf(BlocksRegister.MYTHIC_MACHINE_FRAME.get());
        dropSelf(BlocksRegister.FLUID_MELTER.get());
        dropSelf(BlocksRegister.FLUID_BOTTLER.get());
        dropSelf(BlocksRegister.TELEPORTER_PAD.get());
        dropSelf(BlocksRegister.MINING_TELEPORTER.get());
        dropSelf(BlocksRegister.AUTO_JUKEBOX.get());
        dropSelf(BlocksRegister.MUSIC_SYNTHESIZER.get());
        dropSelf(BlocksRegister.WIRELESS_SPEAKER.get());
        dropSelf(BlocksRegister.DISC_RACK.get());
        dropSelf(BlocksRegister.CREATIVE_DRAWER.get());
        dropSelf(BlocksRegister.PLAYER_CHARGING_CRYSTAL.get());


        // Inside MysticBlockLootTableProvider#generate():
        add(BlocksRegister.ENERGY_STORAGE_CELL.get(), noDrop());
        add(BlocksRegister.RED_STEEL_ENERGY_CELL.get(), noDrop());
        add(BlocksRegister.MYSTIC_ENERGY_CELL.get(), noDrop());
        add(BlocksRegister.MYTHIC_ENERGY_CELL.get(), noDrop());
        add(BlocksRegister.CREATIVE_ENERGY_CELL.get(), noDrop());

        add(BlocksRegister.MYSTIC_FLUID_TANK.get(), noDrop());
        add(BlocksRegister.CREATIVE_FLUID_TANK.get(), noDrop());
        BlocksRegister.ITEM_PIPES.values().forEach(b -> dropSelf(b.get()));
        BlocksRegister.FLUID_PIPES.values().forEach(b -> dropSelf(b.get()));
        BlocksRegister.ENERGY_CABLES.values().forEach(b -> dropSelf(b.get()));

        //Woods
        dropSelf(BlocksRegister.BLOODWOOD_LOG.get());
        dropSelf(BlocksRegister.BLOODWOOD_WOOD.get());
        dropSelf(BlocksRegister.STRIPPED_BLOODWOOD_LOG.get());
        dropSelf(BlocksRegister.STRIPPED_BLOODWOOD_WOOD.get());
        dropSelf(BlocksRegister.BLOODWOOD_PLANKS.get());
        dropSelf(BlocksRegister.BLOODWOOD_SAPLING.get());
        this.add(BlocksRegister.BLOODWOOD_LEAVES.get(), block -> createLeavesDrops(block, BlocksRegister.BLOODWOOD_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        dropSelf(BlocksRegister.BOW_ELDER_LOG.get());
        dropSelf(BlocksRegister.BOW_ELDER_WOOD.get());
        dropSelf(BlocksRegister.STRIPPED_BOW_ELDER_LOG.get());
        dropSelf(BlocksRegister.STRIPPED_BOW_ELDER_WOOD.get());
        dropSelf(BlocksRegister.BOW_ELDER_PLANKS.get());
        dropSelf(BlocksRegister.BOW_ELDER_SAPLING.get());
        this.add(BlocksRegister.BOW_ELDER_LEAVES.get(), block -> createLeavesDrops(block, BlocksRegister.BOW_ELDER_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        dropSelf(BlocksRegister.PURPLE_HEART_LOG.get());
        dropSelf(BlocksRegister.PURPLE_HEART_WOOD.get());
        dropSelf(BlocksRegister.STRIPPED_PURPLE_HEART_LOG.get());
        dropSelf(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD.get());
        dropSelf(BlocksRegister.PURPLE_HEART_PLANKS.get());
        dropSelf(BlocksRegister.PURPLE_HEART_SAPLING.get());
        this.add(BlocksRegister.PURPLE_HEART_LEAVES.get(), block -> createLeavesDrops(block, BlocksRegister.PURPLE_HEART_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_LOG.get());
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_WOOD.get());
        dropSelf(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get());
        dropSelf(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get());
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_PLANKS.get());
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_SAPLING.get());
        this.add(BlocksRegister.ENCHANTED_MYSTIC_LEAVES.get(), block -> createLeavesDrops(block, BlocksRegister.ENCHANTED_MYSTIC_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        add(BlocksRegister.TIN_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.TIN_ORE.get(), ItemsRegister.RAW_TIN.get(),1,1));
        add(BlocksRegister.RED_COAL_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.RED_COAL_ORE.get(), ItemsRegister.RED_COAL.get(),1,1));
        add(BlocksRegister.NETHER_MYSTIC_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.NETHER_MYSTIC_ORE.get(), ItemsRegister.MYSTIC_DUST.get(),0,1));
        add(BlocksRegister.END_MYSTIC_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.END_MYSTIC_ORE.get(), ItemsRegister.MYSTIC_DUST.get(),0,1));
        add(BlocksRegister.DEEPSLATE_TIN_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.DEEPSLATE_TIN_ORE.get(), ItemsRegister.RAW_TIN.get(),1,1));
        add(BlocksRegister.DEEPSLATE_RED_COAL_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.DEEPSLATE_RED_COAL_ORE.get(), ItemsRegister.RED_COAL.get(),1,1));
        add(BlocksRegister.EXPERIENCE_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.EXPERIENCE_ORE.get(), ItemsRegister.DUMMY_ITEM.get(),0,0));
        add(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.get(), ItemsRegister.DUMMY_ITEM.get(),0,0));
        add(BlocksRegister.NETHER_EXPERIENCE_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.NETHER_EXPERIENCE_ORE.get(), ItemsRegister.DUMMY_ITEM.get(),0,0));
        add(BlocksRegister.END_EXPERIENCE_ORE.get(),
                block -> createMultipleDrops(BlocksRegister.END_EXPERIENCE_ORE.get(), ItemsRegister.DUMMY_ITEM.get(),0,0));

        addCrop(BlocksRegister.CHILLI_CROP, ItemsRegister.CHILLI, ItemsRegister.CHILLI_SEEDS);
        addCrop(BlocksRegister.LETTUCE_CROP, ItemsRegister.LETTUCE, ItemsRegister.LETTUCE_SEEDS);
        addCrop(BlocksRegister.PINEAPPLE_CROP, ItemsRegister.PINEAPPLE, ItemsRegister.PINEAPPLE_SEEDS);
        addCrop(BlocksRegister.RICE_CROP, ItemsRegister.RICE, ItemsRegister.RICE_SEEDS);
        addCrop(BlocksRegister.TOMATO_CROP, ItemsRegister.TOMATO, ItemsRegister.TOMATO_SEEDS);
        addCrop(BlocksRegister.PEPPER_CROP, ItemsRegister.PEPPER, ItemsRegister.PEPPER_SEEDS);
        addCrop(BlocksRegister.CORN_CROP, ItemsRegister.CORN, ItemsRegister.CORN_SEEDS);

        dropSelf(BlocksRegister.BLOODWOOD_STAIRS.get());
        dropSelf(BlocksRegister.BLOODWOOD_BUTTON.get());
        dropSelf(BlocksRegister.BLOODWOOD_PRESSURE_PLATE.get());
        dropSelf(BlocksRegister.BLOODWOOD_FENCE.get());
        dropSelf(BlocksRegister.BLOODWOOD_FENCE_GATE.get());
        dropSelf(BlocksRegister.BLOODWOOD_TRAPDOOR.get());
        add(BlocksRegister.BLOODWOOD_DOOR.get(), block -> createDoorTable(BlocksRegister.BLOODWOOD_DOOR.get()));
        add(BlocksRegister.BLOODWOOD_SLAB.get(), block -> createSlabItemTable(BlocksRegister.BLOODWOOD_SLAB.get()));
        dropSelf(BlocksRegister.BOW_ELDER_STAIRS.get());
        dropSelf(BlocksRegister.BOW_ELDER_BUTTON.get());
        dropSelf(BlocksRegister.BOW_ELDER_PRESSURE_PLATE.get());
        dropSelf(BlocksRegister.BOW_ELDER_FENCE.get());
        dropSelf(BlocksRegister.BOW_ELDER_FENCE_GATE.get());
        dropSelf(BlocksRegister.BOW_ELDER_TRAPDOOR.get());
        add(BlocksRegister.BOW_ELDER_DOOR.get(), block -> createDoorTable(BlocksRegister.BOW_ELDER_DOOR.get()));
        add(BlocksRegister.BOW_ELDER_SLAB.get(), block -> createSlabItemTable(BlocksRegister.BOW_ELDER_SLAB.get()));
        dropSelf(BlocksRegister.PURPLE_HEART_STAIRS.get());
        dropSelf(BlocksRegister.PURPLE_HEART_BUTTON.get());
        dropSelf(BlocksRegister.PURPLE_HEART_PRESSURE_PLATE.get());
        dropSelf(BlocksRegister.PURPLE_HEART_FENCE.get());
        dropSelf(BlocksRegister.PURPLE_HEART_FENCE_GATE.get());
        dropSelf(BlocksRegister.PURPLE_HEART_TRAPDOOR.get());
        add(BlocksRegister.PURPLE_HEART_DOOR.get(), block -> createDoorTable(BlocksRegister.PURPLE_HEART_DOOR.get()));
        add(BlocksRegister.PURPLE_HEART_SLAB.get(), block -> createSlabItemTable(BlocksRegister.PURPLE_HEART_SLAB.get()));
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_STAIRS.get());
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_BUTTON.get());
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE.get());
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_FENCE.get());
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE.get());
        dropSelf(BlocksRegister.ENCHANTED_MYSTIC_TRAPDOOR.get());
        add(BlocksRegister.ENCHANTED_MYSTIC_DOOR.get(), block -> createDoorTable(BlocksRegister.ENCHANTED_MYSTIC_DOOR.get()));
        add(BlocksRegister.ENCHANTED_MYSTIC_SLAB.get(), block -> createSlabItemTable(BlocksRegister.ENCHANTED_MYSTIC_SLAB.get()));
        dropSelf(BlocksRegister.ANIMATED_RAINBOW_STAIRS.get());
        dropSelf(BlocksRegister.ANIMATED_RAINBOW_BUTTON.get());
        dropSelf(BlocksRegister.ANIMATED_RAINBOW_PRESSURE_PLATE.get());
        dropSelf(BlocksRegister.ANIMATED_RAINBOW_FENCE.get());
        dropSelf(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE.get());
        dropSelf(BlocksRegister.ANIMATED_RAINBOW_TRAPDOOR.get());
        dropSelf(BlocksRegister.ANIMATED_RAINBOW_WALL.get());
        add(BlocksRegister.ANIMATED_RAINBOW_DOOR.get(), block -> createDoorTable(BlocksRegister.ANIMATED_RAINBOW_DOOR.get()));
        add(BlocksRegister.ANIMATED_RAINBOW_SLAB.get(), block -> createSlabItemTable(BlocksRegister.ANIMATED_RAINBOW_SLAB.get()));

        //Entity Blocks
        dropSelf(BlocksRegister.PEDESTAL.get());

        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        this.add(BlocksRegister.COFFEE_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(BlocksRegister.COFFEE_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ItemsRegister.COFFEE_BEAN.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(BlocksRegister.COFFEE_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ItemsRegister.COFFEE_BEAN.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        // Safety fallback: any other registered solid/machine block not explicitly listed drops itself!
        for (Holder<Block> holder : BlocksRegister.BLOCKS.getEntries()) {
            Block b = holder.value();
            if (!(b instanceof net.minecraft.world.level.block.LiquidBlock)
                    && !this.map.containsKey(b.getLootTable())) {
                dropSelf(b);
            }
        }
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
        return BlocksRegister.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
