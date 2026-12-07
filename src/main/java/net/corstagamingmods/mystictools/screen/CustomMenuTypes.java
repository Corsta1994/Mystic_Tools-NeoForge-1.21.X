package net.corstagamingmods.mystictools.screen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.screen.custom.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CustomMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, MysticTools.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<PedestalMenu>> PEDESTAL_MENU =
            registerMenuType("pedestal_menu", PedestalMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<MysticAnvilMenu>> MYSTIC_ANVIL_MENU =
            MENUS.register("mystic_anvil_menu", () -> IMenuTypeExtension.create((id, inv, buf) -> {
                double clientXpMult = buf.readDouble();
                return new MysticAnvilMenu(id, inv, clientXpMult);
            }));

    public static final DeferredHolder<MenuType<?>, MenuType<RedCoalGeneratorMenu>> RED_COAL_GENERATOR_MENU =
            MENUS.register("red_coal_generator_menu", () -> IMenuTypeExtension.create(RedCoalGeneratorMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<PoweredMysticCrusherMenu>> POWERED_MYSTIC_CRUSHER_MENU =
            MENUS.register("powered_mystic_crusher_menu", () -> IMenuTypeExtension.create(PoweredMysticCrusherMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<EnergyStorageMenu>> ENERGY_STORAGE_MENU =
            MENUS.register("energy_storage_menu", () -> IMenuTypeExtension.create(EnergyStorageMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<BatteryMenu>> BATTERY_MENU =
            MENUS.register("battery_menu", () -> IMenuTypeExtension.create(BatteryMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<FluidTankMenu>> FLUID_TANK_MENU =
            MENUS.register("fluid_tank_menu", () -> IMenuTypeExtension.create(FluidTankMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<PipeMenu>> PIPE_MENU =
            MENUS.register("pipe_menu", () -> IMenuTypeExtension.create(PipeMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<CatalystReplicatorMenu>> CATALYST_REPLICATOR_MENU =
            MENUS.register("catalyst_replicator_menu", () -> IMenuTypeExtension.create(CatalystReplicatorMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<MagnetRingMenu>> MAGNET_RING_MENU =
            MENUS.register("magnet_ring_menu", () -> IMenuTypeExtension.create(MagnetRingMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<MagnetInhibitorMenu>> MAGNET_INHIBITOR_MENU =
            registerMenuType("magnet_inhibitor_menu", MagnetInhibitorMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<SolarPanelMenu>> SOLAR_PANEL_MENU =
            registerMenuType("solar_panel_menu", SolarPanelMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<ElectricSmelterMenu>> ELECTRIC_SMELTER_MENU =
            registerMenuType("electric_smelter_menu", ElectricSmelterMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<AlloySmelterMenu>> ALLOY_SMELTER_MENU =
            registerMenuType("alloy_smelter_menu", AlloySmelterMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<ArcaneHarvesterMenu>> ARCANE_HARVESTER_MENU =
            registerMenuType("arcane_harvester_menu", ArcaneHarvesterMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<ArcanePlanterMenu>> ARCANE_PLANTER_MENU =
            registerMenuType("arcane_planter_menu", ArcanePlanterMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<WirelessRedstoneMenu>> WIRELESS_REDSTONE_MENU =
            registerMenuType("wireless_redstone_menu", WirelessRedstoneMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<FluidMelterMenu>> FLUID_MELTER_MENU =
            registerMenuType("fluid_melter_menu", FluidMelterMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<FluidBottlerMenu>> FLUID_BOTTLER_MENU =
            registerMenuType("fluid_bottler_menu", FluidBottlerMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<MusicSynthesizerMenu>> MUSIC_SYNTHESIZER_MENU =
            registerMenuType("music_synthesizer_menu", MusicSynthesizerMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<AutoJukeboxMenu>> AUTO_JUKEBOX_MENU =
            registerMenuType("auto_jukebox_menu", AutoJukeboxMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<DiscRackMenu>> DISC_RACK_MENU =
            registerMenuType("disc_rack_menu", DiscRackMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<PlayerChargingCrystalMenu>> PLAYER_CHARGING_CRYSTAL_MENU =
            registerMenuType("player_charging_crystal_menu", PlayerChargingCrystalMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<TomeMenu>> TOME_MENU =
            registerMenuType("tome_menu", TomeMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<CreativeDrawerMenu>> CREATIVE_DRAWER_MENU =
            registerMenuType("creative_drawer_menu", CreativeDrawerMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<ArmorConfigMenu>> ARMOR_CONFIG_MENU =
            registerMenuType("armor_config_menu", ArmorConfigMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<ToolConfigMenu>> TOOL_CONFIG_MENU =
            registerMenuType("tool_config_menu", ToolConfigMenu::new);

    private static <T extends AbstractContainerMenu>DeferredHolder<MenuType<?>, MenuType<T>> registerMenuType(String name,
                                                                                                              IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
