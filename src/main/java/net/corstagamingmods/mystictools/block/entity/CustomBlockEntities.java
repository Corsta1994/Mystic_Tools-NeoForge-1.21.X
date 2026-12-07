package net.corstagamingmods.mystictools.block.entity;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.custom.EnergyCrystalBlock;
import net.corstagamingmods.mystictools.block.custom.PipeBlock;
import net.corstagamingmods.mystictools.block.entity.crystal.EnergyCrystalBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.*;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class CustomBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MysticTools.MOD_ID);

    public static final Supplier<BlockEntityType<PedestalBlockEntity>> PEDESTAL_BE =
            BLOCK_ENTITIES.register("pedestal_be", () -> BlockEntityType.Builder.of(
                    PedestalBlockEntity::new, BlocksRegister.PEDESTAL.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RedCoalGeneratorBlockEntity>> RED_COAL_GENERATOR_BE =
            BLOCK_ENTITIES.register("red_coal_generator_be", () ->
                    BlockEntityType.Builder.of(RedCoalGeneratorBlockEntity::new, BlocksRegister.RED_STEEL_GENERATOR.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PoweredMysticCrusherBlockEntity>> POWERED_MYSTIC_CRUSHER_BE =
            BLOCK_ENTITIES.register("powered_mystic_crusher_be", () ->
                    BlockEntityType.Builder.of(PoweredMysticCrusherBlockEntity::new, BlocksRegister.POWERED_MYSTIC_CRUSHER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyStorageBlockEntity>> ENERGY_STORAGE_BE =
            BLOCK_ENTITIES.register("energy_storage_be", () ->
                    BlockEntityType.Builder.of((pos, state) -> new EnergyStorageBlockEntity(pos, state, EnergyStorageBlockEntity.CellTier.BASIC),
                            BlocksRegister.ENERGY_STORAGE_CELL.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyStorageBlockEntity>> RED_STEEL_ENERGY_CELL_BE =
            BLOCK_ENTITIES.register("red_steel_energy_cell_be", () ->
                    BlockEntityType.Builder.of((pos, state) -> new EnergyStorageBlockEntity(pos, state, EnergyStorageBlockEntity.CellTier.RED_STEEL),
                            BlocksRegister.RED_STEEL_ENERGY_CELL.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyStorageBlockEntity>> MYSTIC_ENERGY_CELL_BE =
            BLOCK_ENTITIES.register("mystic_energy_cell_be", () ->
                    BlockEntityType.Builder.of((pos, state) -> new EnergyStorageBlockEntity(pos, state, EnergyStorageBlockEntity.CellTier.MYSTIC),
                            BlocksRegister.MYSTIC_ENERGY_CELL.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyStorageBlockEntity>> MYTHIC_ENERGY_CELL_BE =
            BLOCK_ENTITIES.register("mythic_energy_cell_be", () ->
                    BlockEntityType.Builder.of((pos, state) -> new EnergyStorageBlockEntity(pos, state, EnergyStorageBlockEntity.CellTier.MYTHIC),
                            BlocksRegister.MYTHIC_ENERGY_CELL.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyStorageBlockEntity>> CREATIVE_ENERGY_CELL_BE =
            BLOCK_ENTITIES.register("creative_energy_cell_be", () ->
                    BlockEntityType.Builder.of((pos, state) -> new EnergyStorageBlockEntity(pos, state, EnergyStorageBlockEntity.CellTier.CREATIVE),
                            BlocksRegister.CREATIVE_ENERGY_CELL.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FluidTankBlockEntity>> FLUID_TANK_BE =
            BLOCK_ENTITIES.register("fluid_tank_be", () ->
                    BlockEntityType.Builder.of((pos, state) -> new FluidTankBlockEntity(pos, state, false),
                            BlocksRegister.MYSTIC_FLUID_TANK.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FluidTankBlockEntity>> CREATIVE_FLUID_TANK_BE =
            BLOCK_ENTITIES.register("creative_fluid_tank_be", () ->
                    BlockEntityType.Builder.of((pos, state) -> new FluidTankBlockEntity(pos, state, true),
                            BlocksRegister.CREATIVE_FLUID_TANK.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PipeBlockEntity>> PIPE_BE =
            BLOCK_ENTITIES.register("pipe_be", () -> {
                List<Block> allPipes = new ArrayList<>();
                BlocksRegister.ITEM_PIPES.values().forEach(b -> allPipes.add(b.get()));
                BlocksRegister.FLUID_PIPES.values().forEach(b -> allPipes.add(b.get()));
                BlocksRegister.ENERGY_CABLES.values().forEach(b -> allPipes.add(b.get()));

                return BlockEntityType.Builder.of(
                        (pos, state) -> {
                            PipeBlock pb = (PipeBlock) state.getBlock();
                            return new PipeBlockEntity(pos, state, pb.getKind(), pb.getTier());
                        },
                        allPipes.toArray(new Block[0])
                ).build(null);
            });
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CatalystReplicatorBlockEntity>> CATALYST_REPLICATOR_BE =
            BLOCK_ENTITIES.register("catalyst_replicator_be", () ->
                    BlockEntityType.Builder.of(CatalystReplicatorBlockEntity::new,
                            BlocksRegister.CATALYST_REPLICATOR.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MysticAltarBlockEntity>> MYSTIC_ALTAR_BE =
            BLOCK_ENTITIES.register("mystic_altar_be", () ->
                    BlockEntityType.Builder.of(MysticAltarBlockEntity::new,
                            BlocksRegister.MYSTIC_ALTAR.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyCrystalBlockEntity>> ENERGY_CRYSTAL_BE =
            BLOCK_ENTITIES.register("energy_crystal_be", () ->
                    BlockEntityType.Builder.of(
                            (pos, state) -> {
                                EnergyCrystalBlock cb = (EnergyCrystalBlock) state.getBlock();
                                return new EnergyCrystalBlockEntity(pos, state, cb.getKind(), cb.getTier());
                            },
                            BlocksRegister.MYSTIC_WIRELESS_CRYSTAL.get(),
                            BlocksRegister.MYTHIC_WIRELESS_CRYSTAL.get(),
                            BlocksRegister.MYSTIC_IO_CRYSTAL.get(),
                            BlocksRegister.MYTHIC_IO_CRYSTAL.get()
                    ).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ArcaneMagnetInhibitorBlockEntity>> ARCANE_MAGNET_INHIBITOR_BE =
            BLOCK_ENTITIES.register("arcane_magnet_inhibitor_be", () ->
                    BlockEntityType.Builder.of(ArcaneMagnetInhibitorBlockEntity::new,
                            BlocksRegister.ARCANE_MAGNET_INHIBITOR.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SolarPanelBlockEntity>> BASIC_SOLAR_BE =
            BLOCK_ENTITIES.register("basic_solar_be", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new SolarPanelBlockEntity(pos, state, SolarPanelBlockEntity.SolarTier.BASIC),
                    BlocksRegister.BASIC_SOLAR_PANEL.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SolarPanelBlockEntity>> STEEL_SOLAR_BE =
            BLOCK_ENTITIES.register("steel_solar_be", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new SolarPanelBlockEntity(pos, state, SolarPanelBlockEntity.SolarTier.STEEL),
                    BlocksRegister.STEEL_SOLAR_PANEL.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SolarPanelBlockEntity>> RED_STEEL_SOLAR_BE =
            BLOCK_ENTITIES.register("red_steel_solar_be", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new SolarPanelBlockEntity(pos, state, SolarPanelBlockEntity.SolarTier.RED_STEEL),
                    BlocksRegister.RED_STEEL_SOLAR_PANEL.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SolarPanelBlockEntity>> MYSTIC_SOLAR_BE =
            BLOCK_ENTITIES.register("mystic_solar_be", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new SolarPanelBlockEntity(pos, state, SolarPanelBlockEntity.SolarTier.MYSTIC),
                    BlocksRegister.MYSTIC_SOLAR_PANEL.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SolarPanelBlockEntity>> MYTHIC_SOLAR_BE =
            BLOCK_ENTITIES.register("mythic_solar_be", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new SolarPanelBlockEntity(pos, state, SolarPanelBlockEntity.SolarTier.MYTHIC),
                    BlocksRegister.MYTHIC_SOLAR_PANEL.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectricSmelterBlockEntity>> ELECTRIC_SMELTER_BE =
            BLOCK_ENTITIES.register("electric_smelter_be", () -> BlockEntityType.Builder.of(
                    ElectricSmelterBlockEntity::new, BlocksRegister.ELECTRIC_SMELTER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AlloySmelterBlockEntity>> ALLOY_SMELTER_BE =
            BLOCK_ENTITIES.register("alloy_smelter_be", () -> BlockEntityType.Builder.of(
                    AlloySmelterBlockEntity::new, BlocksRegister.ALLOY_SMELTER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ArcaneHarvesterBlockEntity>> ARCANE_HARVESTER_BE =
            BLOCK_ENTITIES.register("arcane_harvester_be", () -> BlockEntityType.Builder.of(
                    ArcaneHarvesterBlockEntity::new, BlocksRegister.ARCANE_HARVESTER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ArcanePlanterBlockEntity>> ARCANE_PLANTER_BE =
            BLOCK_ENTITIES.register("arcane_planter_be", () -> BlockEntityType.Builder.of(
                    ArcanePlanterBlockEntity::new, BlocksRegister.ARCANE_PLANTER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WirelessRedstoneBlockEntity>> WIRELESS_REDSTONE_BE =
            BLOCK_ENTITIES.register("wireless_redstone_be", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new WirelessRedstoneBlockEntity(pos, state, false),
                    BlocksRegister.WIRELESS_REDSTONE_TRANSCEIVER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WirelessRedstoneBlockEntity>> DIMENSIONAL_REDSTONE_BE =
            BLOCK_ENTITIES.register("dimensional_redstone_be", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new WirelessRedstoneBlockEntity(pos, state, true),
                    BlocksRegister.DIMENSIONAL_REDSTONE_TRANSCEIVER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FluidMelterBlockEntity>> FLUID_MELTER_BE =
            BLOCK_ENTITIES.register("fluid_melter_be", () -> BlockEntityType.Builder.of(
                    FluidMelterBlockEntity::new, BlocksRegister.FLUID_MELTER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FluidBottlerBlockEntity>> FLUID_BOTTLER_BE =
            BLOCK_ENTITIES.register("fluid_bottler_be", () -> BlockEntityType.Builder.of(
                    FluidBottlerBlockEntity::new, BlocksRegister.FLUID_BOTTLER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MusicSynthesizerBlockEntity>> MUSIC_SYNTHESIZER_BE =
            BLOCK_ENTITIES.register("music_synthesizer_be", () -> BlockEntityType.Builder.of(
                    MusicSynthesizerBlockEntity::new, BlocksRegister.MUSIC_SYNTHESIZER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AutoJukeboxBlockEntity>> AUTO_JUKEBOX_BE =
            BLOCK_ENTITIES.register("auto_jukebox_be", () -> BlockEntityType.Builder.of(
                    AutoJukeboxBlockEntity::new, BlocksRegister.AUTO_JUKEBOX.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DiscRackBlockEntity>> DISC_RACK_BE =
            BLOCK_ENTITIES.register("disc_rack_be", () -> BlockEntityType.Builder.of(
                    DiscRackBlockEntity::new, BlocksRegister.DISC_RACK.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CreativeDrawerBlockEntity>> CREATIVE_DRAWER_BE =
            BLOCK_ENTITIES.register("creative_drawer_be", () -> BlockEntityType.Builder.of(
                    CreativeDrawerBlockEntity::new, BlocksRegister.CREATIVE_DRAWER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PlayerChargingCrystalBlockEntity>> PLAYER_CHARGING_CRYSTAL_BE =
            BLOCK_ENTITIES.register("player_charging_crystal_be", () -> BlockEntityType.Builder.of(
                    PlayerChargingCrystalBlockEntity::new, BlocksRegister.PLAYER_CHARGING_CRYSTAL.get()).build(null));





}

