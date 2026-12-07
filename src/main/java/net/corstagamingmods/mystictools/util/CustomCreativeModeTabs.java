package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.corstagamingmods.mystictools.component.ModDataComponents;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.fluid.ModFluids;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CustomCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MysticTools.MOD_ID);

    // 1. Materials, Components, Fluids, Curios & Seeds
    public static final Supplier<CreativeModeTab> MYSTIC_TOOLS_ITEMS_TAB = CREATIVE_MODE_TAB.register("mystic_tools_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ItemsRegister.EXPERIENCE_ITEM.get()))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_items"))
                    .displayItems((params, output) -> {
                        // Raw Materials, Dusts, Ingots, Nuggets & Gems
                        output.accept(ItemsRegister.RAW_TIN);
                        output.accept(ItemsRegister.TIN_DUST);
                        output.accept(ItemsRegister.TIN_INGOT);
                        output.accept(ItemsRegister.TIN_NUGGET);

                        output.accept(ItemsRegister.COPPER_DUST);
                        output.accept(ItemsRegister.IRON_DUST);
                        output.accept(ItemsRegister.GOLD_DUST);
                        output.accept(ItemsRegister.COAL_DUST);
                        output.accept(ItemsRegister.COAL_NUGGET);

                        output.accept(ItemsRegister.BRONZE_DUST);
                        output.accept(ItemsRegister.BRONZE_INGOT);
                        output.accept(ItemsRegister.BRONZE_NUGGET);

                        output.accept(ItemsRegister.RED_COAL);
                        output.accept(ItemsRegister.RED_COAL_CHUNK);
                        output.accept(ItemsRegister.RED_COAL_DUST);
                        output.accept(ItemsRegister.RED_COAL_NUGGET);

                        output.accept(ItemsRegister.STEEL_COMPOUND);
                        output.accept(ItemsRegister.STEEL_DUST);
                        output.accept(ItemsRegister.STEEL_INGOT);
                        output.accept(ItemsRegister.STEEL_NUGGET);

                        output.accept(ItemsRegister.RED_STEEL_COMPOUND);
                        output.accept(ItemsRegister.RED_STEEL_DUST);
                        output.accept(ItemsRegister.RED_STEEL_INGOT);
                        output.accept(ItemsRegister.RED_STEEL_NUGGET);

                        output.accept(ItemsRegister.MYSTIC_STEEL_COMPOUND);
                        output.accept(ItemsRegister.MYSTIC_STEEL_DUST);
                        output.accept(ItemsRegister.MYSTIC_STEEL_INGOT);
                        output.accept(ItemsRegister.MYSTIC_STEEL_NUGGET);

                        output.accept(ItemsRegister.MYSTIC_DUST);
                        output.accept(ItemsRegister.MYSTIC_DIAMOND);
                        output.accept(ItemsRegister.MYSTIC_GEM);
                        output.accept(ItemsRegister.EXPERIENCE_ITEM);
                        output.accept(ItemsRegister.CARBON_BLOB);
                        output.accept(ItemsRegister.CARBON_FIBER_INFUSED_STRING);
                        output.accept(ItemsRegister.DRAGON_HEART);
                        output.accept(ItemsRegister.MYSTIC_ROD);

                        // Electronic & Arcane Components
                        output.accept(ItemsRegister.BLANK_UPGRADE);
                        output.accept(ItemsRegister.RESONANCE_COIL);
                        output.accept(ItemsRegister.ARCANE_CORE);
                        output.accept(ItemsRegister.BASIC_CAPACITOR);
                        output.accept(ItemsRegister.STEEL_CAPACITOR);
                        output.accept(ItemsRegister.RED_STEEL_CAPACITOR);
                        output.accept(ItemsRegister.MYSTIC_CAPACITOR);
                        output.accept(ItemsRegister.MYTHIC_CAPACITOR);
                        output.accept(ItemsRegister.SILICON_WAFER);
                        output.accept(ItemsRegister.PRINTED_CIRCUIT_BOARD);
                        output.accept(ItemsRegister.RAM_MODULE);
                        output.accept(ItemsRegister.SOLID_STATE_DRIVE);
                        output.accept(ItemsRegister.BASIC_CPU);
                        output.accept(ItemsRegister.ADVANCED_CPU);
                        output.accept(ItemsRegister.QUANTUM_CPU);

                        // Fluid Buckets
                        output.accept(ModFluids.LIQUID_REDSTONE.bucket().get());
                        output.accept(ModFluids.LIQUID_GLOWSTONE.bucket().get());
                        output.accept(ModFluids.LIQUID_ENDER.bucket().get());
                        output.accept(ModFluids.LIQUID_MYSTIC.bucket().get());
                        output.accept(ModFluids.LIQUID_EXPERIENCE.bucket().get());
                        output.accept(ModFluids.DRAGONS_BLOOD.bucket().get());

                        // Curios, Tomes & Charms
                        output.accept(ItemsRegister.MYSTIC_TOME);
                        output.accept(ItemsRegister.MYTHIC_TOME);
                        output.accept(ItemsRegister.CELESTIAL_TOME);
                        output.accept(ItemsRegister.CELESTIAL_PAGE);
                        output.accept(ItemsRegister.KIT_CHARM);

                        if (CuriosCompat.isLoaded()) {
                            ItemStack emptyRing = new ItemStack(CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING.get());
                            output.accept(emptyRing);
                            if (CuriosAndUtilityConfig.FLIGHT_RING_MODE.get() == CuriosAndUtilityConfig.FlightRingMode.ENERGY) {
                                ItemStack chargedRing = emptyRing.copy();
                                chargedRing.set(ModDataComponents.ENERGY, CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_CAPACITY.get());
                                output.accept(chargedRing);
                            }
                            output.accept(CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE.get());
                            output.accept(CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT.get());
                            output.accept(CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK.get());
                            output.accept(CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get());
                            output.accept(CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get());
                            output.accept(CuriosCompat.CuriosItems.VOID_ANCHOR_CHARM.get());

                            output.accept(CuriosCompat.CuriosItems.NIGHT_VISION_RING.get());
                            output.accept(CuriosCompat.CuriosItems.WATER_BREATHING_RING.get());
                            output.accept(CuriosCompat.CuriosItems.FIRE_WARD_RING.get());
                            output.accept(CuriosCompat.CuriosItems.SPEED_RING.get());
                            output.accept(CuriosCompat.CuriosItems.HASTE_RING.get());
                            output.accept(CuriosCompat.CuriosItems.STRENGTH_RING.get());
                            output.accept(CuriosCompat.CuriosItems.RESISTANCE_RING.get());
                            output.accept(CuriosCompat.CuriosItems.REGENERATION_RING.get());
                            output.accept(CuriosCompat.CuriosItems.ABSORPTION_RING.get());

                            output.accept(CuriosCompat.CuriosItems.ABYSSAL_CLARITY_CHARM.get());
                            output.accept(CuriosCompat.CuriosItems.WITHER_WARD_CHARM.get());
                            output.accept(CuriosCompat.CuriosItems.CHRONO_ACCELERATION_RING.get());
                            output.accept(CuriosCompat.CuriosItems.MAGNETIC_ATTRACTION_RING.get());
                            output.accept(CuriosCompat.CuriosItems.SOUL_LEECH_TOTEM.get());
                        }

                        // Music, Kitchenware, Seeds & Saplings
                        output.accept(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC);
                        output.accept(ItemsRegister.BLANK_DISC);
                        output.accept(ItemsRegister.DISC_FRAGMENT);
                        output.accept(ItemsRegister.MIXING_BOWL);

                        output.accept(ItemsRegister.CHILLI_SEEDS);
                        output.accept(ItemsRegister.LETTUCE_SEEDS);
                        output.accept(ItemsRegister.PINEAPPLE_SEEDS);
                        output.accept(ItemsRegister.RICE_SEEDS);
                        output.accept(ItemsRegister.TOMATO_SEEDS);
                        output.accept(ItemsRegister.PEPPER_SEEDS);
                        output.accept(ItemsRegister.CORN_SEEDS);
                        output.accept(ItemsRegister.COFFEE_BEAN_SEEDS);

                        output.accept(BlocksRegister.BLOODWOOD_SAPLING);
                        output.accept(BlocksRegister.BOW_ELDER_SAPLING);
                        output.accept(BlocksRegister.PURPLE_HEART_SAPLING);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_SAPLING);
                    }).build());

// 2. Tools, Weapons, Armor & Upgrade Modules (New Tab!)
public static final Supplier MYSTIC_TOOLS_GEAR_TAB = CREATIVE_MODE_TAB.register("mystic_tools_gear_tab",
        () -> CreativeModeTab.builder().icon(() -> new ItemStack((ItemLike) ItemsRegister.CELESTIAL_SWORD.get()))
                .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_items_tab"))
                .title(Component.translatable("creativetab.mystictools.mystic_tools_gear"))
                .displayItems((params, output) -> {
// Gear Hub & Smithing Templates
                    output.accept(ItemsRegister.MYSTIC_SMITHING_TEMPLATE);
                    output.accept(ItemsRegister.RED_STEEL_TEMPLATE);
                    output.accept(ItemsRegister.MYSTIC_STEEL_TEMPLATE);
                    output.accept(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE);
                    output.accept(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM);
                    output.accept(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM);
// Early Metal Sets (Tin, Bronze, Steel)
                    output.accept(ItemsRegister.TIN_HELMET);
                    output.accept(ItemsRegister.TIN_CHESTPLATE);
                    output.accept(ItemsRegister.TIN_LEGGINGS);
                    output.accept(ItemsRegister.TIN_BOOTS);
                    output.accept(ItemsRegister.TIN_SWORD);
                    output.accept(ItemsRegister.TIN_PICKAXE);
                    output.accept(ItemsRegister.TIN_AXE);
                    output.accept(ItemsRegister.TIN_SHOVEL);
                    output.accept(ItemsRegister.TIN_HOE);
                    output.accept(ItemsRegister.BRONZE_HELMET);
                    output.accept(ItemsRegister.BRONZE_CHESTPLATE);
                    output.accept(ItemsRegister.BRONZE_LEGGINGS);
                    output.accept(ItemsRegister.BRONZE_BOOTS);
                    output.accept(ItemsRegister.BRONZE_SWORD);
                    output.accept(ItemsRegister.BRONZE_PICKAXE);
                    output.accept(ItemsRegister.BRONZE_AXE);
                    output.accept(ItemsRegister.BRONZE_SHOVEL);
                    output.accept(ItemsRegister.BRONZE_HOE);
                    output.accept(ItemsRegister.STEEL_HELMET);
                    output.accept(ItemsRegister.STEEL_CHESTPLATE);
                    output.accept(ItemsRegister.STEEL_LEGGINGS);
                    output.accept(ItemsRegister.STEEL_BOOTS);
                    output.accept(ItemsRegister.STEEL_SWORD);
                    output.accept(ItemsRegister.STEEL_PICKAXE);
                    output.accept(ItemsRegister.STEEL_AXE);
                    output.accept(ItemsRegister.STEEL_SHOVEL);
                    output.accept(ItemsRegister.STEEL_HOE);
                    output.accept(ItemsRegister.REINFORCED_BOW);
// Tier 1 Powered: Red-Steel
                    output.accept(ItemsRegister.RED_STEEL_HELMET);
                    output.accept(ItemsRegister.RED_STEEL_CHESTPLATE);
                    output.accept(ItemsRegister.RED_STEEL_LEGGINGS);
                    output.accept(ItemsRegister.RED_STEEL_BOOTS);
                    output.accept(ItemsRegister.RED_STEEL_SWORD);
                    output.accept(ItemsRegister.RED_STEEL_PICKAXE);
                    output.accept(ItemsRegister.RED_STEEL_AXE);
                    output.accept(ItemsRegister.RED_STEEL_SHOVEL);
                    output.accept(ItemsRegister.RED_STEEL_HOE);
                    output.accept(ItemsRegister.RED_STEEL_MACE);
                    output.accept(ItemsRegister.RED_STEEL_TRIDENT);
                    output.accept(ItemsRegister.RED_STEEL_CROSSBOW);
                    output.accept(ItemsRegister.RED_STEEL_PLASMA_IGNITER);
                    output.accept(ItemsRegister.RED_STEEL_SHEARS);
                    output.accept(ItemsRegister.RED_STEEL_FISHING_ROD);
// Tier 2 Powered: Mystic Steel
                    output.accept(ItemsRegister.MYSTIC_STEEL_HELMET);
                    output.accept(ItemsRegister.MYSTIC_STEEL_CHESTPLATE);
                    output.accept(ItemsRegister.MYSTIC_STEEL_LEGGINGS);
                    output.accept(ItemsRegister.MYSTIC_STEEL_BOOTS);
                    output.accept(ItemsRegister.MYSTIC_STEEL_SWORD);
                    output.accept(ItemsRegister.MYSTIC_STEEL_PICKAXE);
                    output.accept(ItemsRegister.MYSTIC_STEEL_AXE);
                    output.accept(ItemsRegister.MYSTIC_STEEL_SHOVEL);
                    output.accept(ItemsRegister.MYSTIC_STEEL_HOE);
                    output.accept(ItemsRegister.MYSTIC_BOW);
                    output.accept(ItemsRegister.MYSTIC_STEEL_MACE);
                    output.accept(ItemsRegister.MYSTIC_STEEL_TRIDENT);
                    output.accept(ItemsRegister.MYSTIC_STEEL_CROSSBOW);
                    output.accept(ItemsRegister.MYSTIC_STEEL_PLASMA_IGNITER);
                    output.accept(ItemsRegister.MYSTIC_STEEL_SHEARS);
                    output.accept(ItemsRegister.MYSTIC_STEEL_FISHING_ROD);
// Tier 3 Powered: Mythic Mystic
                    output.accept(ItemsRegister.MYTHIC_MYSTIC_HELMET);
                    output.accept(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE);
                    output.accept(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS);
                    output.accept(ItemsRegister.MYTHIC_MYSTIC_BOOTS);
                    output.accept(ItemsRegister.MYTHIC_SWORD);
                    output.accept(ItemsRegister.MYTHIC_PICKAXE);
                    output.accept(ItemsRegister.MYTHIC_AXE);
                    output.accept(ItemsRegister.MYTHIC_SHOVEL);
                    output.accept(ItemsRegister.MYTHIC_HOE);
                    output.accept(ItemsRegister.MYTHIC_PAXEL);
                    output.accept(ItemsRegister.MYTHIC_BOW);
                    output.accept(ItemsRegister.MYTHIC_MACE);
                    output.accept(ItemsRegister.MYTHIC_TRIDENT);
                    output.accept(ItemsRegister.MYTHIC_CROSSBOW);
                    output.accept(ItemsRegister.MYTHIC_PLASMA_IGNITER);
                    output.accept(ItemsRegister.MYTHIC_SHEARS);
                    output.accept(ItemsRegister.MYTHIC_FISHING_ROD);
// Tier 4 Powered: Celestial End-Game
                    output.accept(ItemsRegister.CELESTIAL_HELMET);
                    output.accept(ItemsRegister.CELESTIAL_CHESTPLATE);
                    output.accept(ItemsRegister.CELESTIAL_LEGGINGS);
                    output.accept(ItemsRegister.CELESTIAL_BOOTS);
                    output.accept(ItemsRegister.CELESTIAL_SWORD);
                    output.accept(ItemsRegister.CELESTIAL_PICKAXE);
                    output.accept(ItemsRegister.CELESTIAL_AXE);
                    output.accept(ItemsRegister.CELESTIAL_SHOVEL);
                    output.accept(ItemsRegister.CELESTIAL_HOE);
                    output.accept(ItemsRegister.CELESTIAL_PAXEL);
                    output.accept(ItemsRegister.CELESTIAL_BOW);
                    output.accept(ItemsRegister.CELESTIAL_MACE);
                    output.accept(ItemsRegister.CELESTIAL_TRIDENT);
                    output.accept(ItemsRegister.CELESTIAL_CROSSBOW);
                    output.accept(ItemsRegister.CELESTIAL_PLASMA_IGNITER);
                    output.accept(ItemsRegister.CELESTIAL_SHEARS);
                    output.accept(ItemsRegister.CELESTIAL_FISHING_ROD);
// Spatial & Exchange Wands
                    output.accept(ItemsRegister.BUILDERS_WAND);
                    output.accept(ItemsRegister.EXCHANGE_WAND);
// Modular Armor Upgrade Modules
                    output.accept(ItemsRegister.MODULE_ENERGY_CAPACITY);
                    output.accept(ItemsRegister.MODULE_SHIELD_CAPACITY);
                    output.accept(ItemsRegister.MODULE_SHIELD_RECHARGE);
                    output.accept(ItemsRegister.MODULE_SOLAR_KINETIC);
                    output.accept(ItemsRegister.MODULE_OPTICS_ABYSSAL);
                    output.accept(ItemsRegister.MODULE_PURIFICATION_VITALITY);
                    output.accept(ItemsRegister.MODULE_AUTO_FEED);
                    output.accept(ItemsRegister.MODULE_ELYTRA_JET_BOOST);
                    output.accept(ItemsRegister.MODULE_CREATIVE_FLIGHT);
                    output.accept(ItemsRegister.MODULE_CELESTIAL_PHASE);
                    output.accept(ItemsRegister.MODULE_THERMAL_WITHER_CORE);
                    output.accept(ItemsRegister.MODULE_MAGNETISM_FORTUNE);
                    output.accept(ItemsRegister.MODULE_KINETIC_STRIDE);
                    output.accept(ItemsRegister.MODULE_COMBAT_POWER);
                    output.accept(ItemsRegister.MODULE_SHOCK_ABSORBER);
                    output.accept(ItemsRegister.MODULE_ELEMENTAL_STRIDER);
// Modular Tool & Weapon Upgrade Modules
                    output.accept(ItemsRegister.MODULE_OVERCLOCK_EFFICIENCY);
                    output.accept(ItemsRegister.MODULE_SHARPNESS_POWER);
                    output.accept(ItemsRegister.MODULE_AREA_EXCAVATION);
                    output.accept(ItemsRegister.MODULE_VEIN_TIMBER);
                    output.accept(ItemsRegister.MODULE_SMELT_FORTUNE);
                    output.accept(ItemsRegister.MODULE_MAGNET_VOID);
                    output.accept(ItemsRegister.MODULE_CLEAVE_LOOTING);
                    output.accept(ItemsRegister.MODULE_THUNDER_RIPTIDE);
                    output.accept(ItemsRegister.MODULE_INFINITY_VOLLEY);
                }).build());
    // 3. Machines, Pipes, Power & Utility Blocks (New Tab!)
    public static final Supplier MYSTIC_TOOLS_MACHINES_TAB = CREATIVE_MODE_TAB.register("mystic_tools_machines_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(BlocksRegister.MYSTIC_ALTAR.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_gear_tab"))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_machines"))
                    .displayItems((params, output) -> {
// Wrenches, Remotes & Upgrades
                        output.accept(ItemsRegister.MYSTIC_WRENCH);
                        output.accept(ItemsRegister.JUKEBOX_REMOTE);
                        output.accept(ItemsRegister.SOUND_LINKER);
                        output.accept(ItemsRegister.WIRELESS_REDSTONE_CONTROLLER);
                        output.accept(ItemsRegister.BASIC_WARP_LINKER);
                        output.accept(ItemsRegister.MYSTIC_WARP_LINKER);
                        output.accept(ItemsRegister.MYTHIC_WARP_LINKER);
                        output.accept(ItemsRegister.SPEED_UPGRADE);
                        output.accept(ItemsRegister.EFFICIENCY_UPGRADE);
                        output.accept(ItemsRegister.CAPACITY_UPGRADE);
                        output.accept(ItemsRegister.PIPE_SPEED_UPGRADE);
                        output.accept(ItemsRegister.PIPE_REDSTONE_UPGRADE);
                        output.accept(ItemsRegister.PIPE_FILTER_UPGRADE);
                        output.accept(ItemsRegister.PIPE_FILTER_EXPANSION_UPGRADE);
                        output.accept(ItemsRegister.CROSS_DIMENSION_UPGRADE);
                        output.accept(ItemsRegister.CHUNK_LOADER_UPGRADE);
// Batteries
                        output.accept(ItemsRegister.RED_STEEL_BATTERY);
                        output.accept(ItemsRegister.MYSTIC_BATTERY);
                        output.accept(ItemsRegister.MYTHIC_BATTERY);
                        output.accept(ItemsRegister.CREATIVE_BATTERY);
// Machine Frames
                        output.accept(BlocksRegister.BASIC_MACHINE_FRAME);
                        output.accept(BlocksRegister.STEEL_MACHINE_FRAME);
                        output.accept(BlocksRegister.RED_STEEL_MACHINE_FRAME);
                        output.accept(BlocksRegister.MYSTIC_MACHINE_FRAME);
                        output.accept(BlocksRegister.MYTHIC_MACHINE_FRAME);
// Generators & Solar Panels
                        output.accept(BlocksRegister.RED_STEEL_GENERATOR);
                        output.accept(BlocksRegister.BASIC_SOLAR_PANEL);
                        output.accept(BlocksRegister.STEEL_SOLAR_PANEL);
                        output.accept(BlocksRegister.RED_STEEL_SOLAR_PANEL);
                        output.accept(BlocksRegister.MYSTIC_SOLAR_PANEL);
                        output.accept(BlocksRegister.MYTHIC_SOLAR_PANEL);
// Processing & Farming Machines
                        output.accept(BlocksRegister.POWERED_MYSTIC_CRUSHER);
                        output.accept(BlocksRegister.ELECTRIC_SMELTER);
                        output.accept(BlocksRegister.ALLOY_SMELTER);
                        output.accept(BlocksRegister.FLUID_MELTER);
                        output.accept(BlocksRegister.FLUID_BOTTLER);
                        output.accept(BlocksRegister.ARCANE_HARVESTER);
                        output.accept(BlocksRegister.ARCANE_PLANTER);
                        output.accept(BlocksRegister.CATALYST_REPLICATOR);
                        output.accept(BlocksRegister.MYSTIC_ALTAR);
                        output.accept(BlocksRegister.PEDESTAL);
// Anvils & Audio Machines
                        output.accept(BlocksRegister.RED_STEEL_ANVIL);
                        output.accept(BlocksRegister.MYTHIC_ANVIL);
                        output.accept(BlocksRegister.MUSIC_SYNTHESIZER);
                        output.accept(BlocksRegister.AUTO_JUKEBOX);
                        output.accept(BlocksRegister.WIRELESS_SPEAKER);
                        output.accept(BlocksRegister.DISC_RACK);
// Energy Cells, Tanks, Drawers & Wireless Crystals
                        output.accept(BlocksRegister.ENERGY_STORAGE_CELL);
                        output.accept(BlocksRegister.RED_STEEL_ENERGY_CELL);
                        output.accept(BlocksRegister.MYSTIC_ENERGY_CELL);
                        output.accept(BlocksRegister.MYTHIC_ENERGY_CELL);
                        output.accept(BlocksRegister.CREATIVE_ENERGY_CELL);
                        output.accept(BlocksRegister.MYSTIC_FLUID_TANK);
                        output.accept(BlocksRegister.CREATIVE_FLUID_TANK);
                        output.accept(BlocksRegister.CREATIVE_DRAWER);
                        output.accept(BlocksRegister.PLAYER_CHARGING_CRYSTAL);
                        output.accept(BlocksRegister.MYSTIC_WIRELESS_CRYSTAL);
                        output.accept(BlocksRegister.MYTHIC_WIRELESS_CRYSTAL);
                        output.accept(BlocksRegister.MYSTIC_IO_CRYSTAL);
                        output.accept(BlocksRegister.MYTHIC_IO_CRYSTAL);
// Teleporters, Redstone & Utility Blocks
                        output.accept(BlocksRegister.TELEPORTER_PAD);
                        output.accept(BlocksRegister.MINING_TELEPORTER);
                        output.accept(BlocksRegister.ARCANE_MAGNET_INHIBITOR);
                        output.accept(BlocksRegister.REDSTONE_SIGNAL_DIAL);
                        output.accept(BlocksRegister.SILENT_REDSTONE_LATCH);
                        output.accept(BlocksRegister.REDSTONE_PULSE_CLOCK);
                        output.accept(BlocksRegister.WIRELESS_REDSTONE_TRANSCEIVER);
                        output.accept(BlocksRegister.DIMENSIONAL_REDSTONE_TRANSCEIVER);
// Pipes & Cables
                        BlocksRegister.ITEM_PIPES.values().forEach(b -> output.accept(b.get()));
                        BlocksRegister.FLUID_PIPES.values().forEach(b -> output.accept(b.get()));
                        BlocksRegister.ENERGY_CABLES.values().forEach(b -> output.accept(b.get()));
                    }).build());
    // 4. Ores, Storage Blocks, Woods & Building Blocks
    public static final Supplier MYSTIC_TOOLS_BLOCKS_TAB = CREATIVE_MODE_TAB.register("mystic_tools_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(BlocksRegister.ANIMATED_RAINBOW_BLOCK.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_machines_tab"))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_blocks"))
                    .displayItems((params, output) -> {
                        output.accept(BlocksRegister.RAW_TIN_BLOCK);
                        output.accept(BlocksRegister.TIN_BLOCK);
                        output.accept(BlocksRegister.BRONZE_BLOCK);
                        output.accept(BlocksRegister.RED_COAL_BLOCK);
                        output.accept(BlocksRegister.STEEL_BLOCK);
                        output.accept(BlocksRegister.RED_STEEL_BLOCK);
                        output.accept(BlocksRegister.MYSTIC_STEEL_BLOCK);
                        output.accept(BlocksRegister.TIN_ORE);
                        output.accept(BlocksRegister.DEEPSLATE_TIN_ORE);
                        output.accept(BlocksRegister.RED_COAL_ORE);
                        output.accept(BlocksRegister.DEEPSLATE_RED_COAL_ORE);
                        output.accept(BlocksRegister.EXPERIENCE_ORE);
                        output.accept(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE);
                        output.accept(BlocksRegister.NETHER_EXPERIENCE_ORE);
                        output.accept(BlocksRegister.END_EXPERIENCE_ORE);
                        output.accept(BlocksRegister.NETHER_MYSTIC_ORE);
                        output.accept(BlocksRegister.END_MYSTIC_ORE);
                        output.accept(BlocksRegister.BLOODWOOD_LOG);
                        output.accept(BlocksRegister.BLOODWOOD_WOOD);
                        output.accept(BlocksRegister.STRIPPED_BLOODWOOD_LOG);
                        output.accept(BlocksRegister.STRIPPED_BLOODWOOD_WOOD);
                        output.accept(BlocksRegister.BLOODWOOD_PLANKS);
                        output.accept(BlocksRegister.BLOODWOOD_LEAVES);
                        output.accept(BlocksRegister.BLOODWOOD_STAIRS);
                        output.accept(BlocksRegister.BLOODWOOD_SLAB);
                        output.accept(BlocksRegister.BLOODWOOD_FENCE);
                        output.accept(BlocksRegister.BLOODWOOD_FENCE_GATE);
                        output.accept(BlocksRegister.BLOODWOOD_PRESSURE_PLATE);
                        output.accept(BlocksRegister.BLOODWOOD_BUTTON);
                        output.accept(BlocksRegister.BLOODWOOD_DOOR);
                        output.accept(BlocksRegister.BLOODWOOD_TRAPDOOR);
                        output.accept(BlocksRegister.BOW_ELDER_LOG);
                        output.accept(BlocksRegister.BOW_ELDER_WOOD);
                        output.accept(BlocksRegister.STRIPPED_BOW_ELDER_LOG);
                        output.accept(BlocksRegister.STRIPPED_BOW_ELDER_WOOD);
                        output.accept(BlocksRegister.BOW_ELDER_PLANKS);
                        output.accept(BlocksRegister.BOW_ELDER_LEAVES);
                        output.accept(BlocksRegister.BOW_ELDER_STAIRS);
                        output.accept(BlocksRegister.BOW_ELDER_SLAB);
                        output.accept(BlocksRegister.BOW_ELDER_FENCE);
                        output.accept(BlocksRegister.BOW_ELDER_FENCE_GATE);
                        output.accept(BlocksRegister.BOW_ELDER_PRESSURE_PLATE);
                        output.accept(BlocksRegister.BOW_ELDER_BUTTON);
                        output.accept(BlocksRegister.BOW_ELDER_DOOR);
                        output.accept(BlocksRegister.BOW_ELDER_TRAPDOOR);
                        output.accept(BlocksRegister.PURPLE_HEART_LOG);
                        output.accept(BlocksRegister.PURPLE_HEART_WOOD);
                        output.accept(BlocksRegister.STRIPPED_PURPLE_HEART_LOG);
                        output.accept(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD);
                        output.accept(BlocksRegister.PURPLE_HEART_PLANKS);
                        output.accept(BlocksRegister.PURPLE_HEART_LEAVES);
                        output.accept(BlocksRegister.PURPLE_HEART_STAIRS);
                        output.accept(BlocksRegister.PURPLE_HEART_SLAB);
                        output.accept(BlocksRegister.PURPLE_HEART_FENCE);
                        output.accept(BlocksRegister.PURPLE_HEART_FENCE_GATE);
                        output.accept(BlocksRegister.PURPLE_HEART_PRESSURE_PLATE);
                        output.accept(BlocksRegister.PURPLE_HEART_BUTTON);
                        output.accept(BlocksRegister.PURPLE_HEART_DOOR);
                        output.accept(BlocksRegister.PURPLE_HEART_TRAPDOOR);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_LOG);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_WOOD);
                        output.accept(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG);
                        output.accept(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_PLANKS);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_LEAVES);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_STAIRS);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_SLAB);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_FENCE);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_BUTTON);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_DOOR);
                        output.accept(BlocksRegister.ENCHANTED_MYSTIC_TRAPDOOR);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_BLOCK);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_STAIRS);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_SLAB);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_FENCE);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_PRESSURE_PLATE);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_BUTTON);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_DOOR);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_TRAPDOOR);
                        output.accept(BlocksRegister.ANIMATED_RAINBOW_WALL);
                    }).build());
    // 5. Foods & Drinks
    public static final Supplier MYSTIC_TOOLS_FOOD_TAB = CREATIVE_MODE_TAB.register("mystic_tools_foods_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ItemsRegister.CHILLI.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_blocks_tab"))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_foods"))
                    .displayItems((params, output) -> {
                        output.accept(ItemsRegister.CHILLI);
                        output.accept(ItemsRegister.LETTUCE);
                        output.accept(ItemsRegister.PINEAPPLE);
                        output.accept(ItemsRegister.RICE);
                        output.accept(ItemsRegister.TOMATO);
                        output.accept(ItemsRegister.PEPPER);
                        output.accept(ItemsRegister.COFFEE_BEAN);
                        output.accept(ItemsRegister.BACON);
                        output.accept(ItemsRegister.BLT_SANDWICH);
                        output.accept(ItemsRegister.CHEESE);
                        output.accept(ItemsRegister.CHICKEN_PASTA_BAKE);
                        output.accept(ItemsRegister.CHICKEN_SALT);
                        output.accept(ItemsRegister.CHICKEN_SANDWICH);
                        output.accept(ItemsRegister.CHICKEN_SCHNITZEL);
                        output.accept(ItemsRegister.CHOCOLATE_BAR);
                        output.accept(ItemsRegister.CORN);
                        output.accept(ItemsRegister.FLOUR);
                        output.accept(ItemsRegister.FRIES);
                        output.accept(ItemsRegister.HAM);
                        output.accept(ItemsRegister.HAMBURGER);
                        output.accept(ItemsRegister.HAMBURGER_WITH_CHEESE);
                        output.accept(ItemsRegister.HARD_TACO);
                        output.accept(ItemsRegister.MAYO);
                        output.accept(ItemsRegister.PASTA);
                        output.accept(ItemsRegister.RAW_CHICKEN_SCHNITZEL);
                        output.accept(ItemsRegister.RAW_FRIES);
                        output.accept(ItemsRegister.SALT);
                        output.accept(ItemsRegister.ORANGE);
                        output.accept(ItemsRegister.COOKED_CHICKEN_BREAST);
                        output.accept(ItemsRegister.RAW_CHICKEN_BREAST);
                        output.accept(ItemsRegister.ICED_CHOCOLATE);
                        output.accept(ItemsRegister.HOT_MOCHA);
                        output.accept(ItemsRegister.ICED_MOCHA);
                        output.accept(ItemsRegister.SHREDDED_CHEESE);
                        output.accept(ItemsRegister.SOFT_TACO);
                        output.accept(ItemsRegister.SPAGHETTI);
                        output.accept(ItemsRegister.SPAGHETTI_AND_MEATBALLS);
                        output.accept(ItemsRegister.TORTILLA);
                        output.accept(ItemsRegister.TACO_SHELL);
                        output.accept(ItemsRegister.ICED_COFFEE);
                        output.accept(ItemsRegister.HOT_CHOCOLATE);
                        output.accept(ItemsRegister.MANTA);
                        output.accept(ItemsRegister.MINECRAFT_DEW);
                        output.accept(ItemsRegister.CHILLI_CON_CARNE_WITH_RICE);
                        output.accept(ItemsRegister.HOT_COFFEE);
                        output.accept(ItemsRegister.MYSTIC_APPLE);
                        output.accept(ItemsRegister.ENCHANTED_MYSTIC_APPLE);
                        output.accept(ItemsRegister.MYSTIC_CARROT);
                    }).build());
    // 6. Plushies
    public static final Supplier MYSTIC_TOOLS_PLUSH_TAB = CREATIVE_MODE_TAB.register("mystic_tools_plush_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(BlocksRegister.SLEEPING_RED_FOX.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_foods_tab"))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_plush"))
                    .displayItems((params, output) -> {
                        output.accept(BlocksRegister.RED_FOX);
                        output.accept(BlocksRegister.SLEEPING_RED_FOX);
                        output.accept(BlocksRegister.SNOW_FOX);
                        output.accept(BlocksRegister.SLEEPING_SNOW_FOX);
                        output.accept(BlocksRegister.ALLAY);
                        output.accept(BlocksRegister.YELLOW_ALLAY);
                    }).build());
    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}