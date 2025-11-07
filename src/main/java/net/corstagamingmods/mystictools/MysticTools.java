package net.corstagamingmods.mystictools;

import net.corstagamingmods.mystictools.enchantment.CustomEnchantmentEffects;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.loot.CustomItemModifier;
import net.corstagamingmods.mystictools.loot.CustomLootModifier;
import net.corstagamingmods.mystictools.util.CustomCreativeModeTabs;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.sound.ThePartyNextDoorSounds;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(MysticTools.MOD_ID)
public class MysticTools {
    public static final String MOD_ID = "mystictools";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static MysticTools instance;

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public MysticTools(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);



        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        //CustomCreativeModeTabs.register(modEventBus);
        ItemsRegister.register(modEventBus);
        BlockRegister.register(modEventBus);
        ThePartyNextDoorSounds.register(modEventBus);
        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        CustomCreativeModeTabs.register(modEventBus);
        CustomEnchantmentEffects.register(modEventBus);
        CustomLootModifier.register(modEventBus);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {

        }
        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {

        }
        if(event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS){

        }
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES){

        }
        if
        (event.getTabKey() == CreativeModeTabs.COMBAT){

        }
        if
        (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS){

        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
    public static void onClientSetup(FMLClientSetupEvent event) {
    }
}
