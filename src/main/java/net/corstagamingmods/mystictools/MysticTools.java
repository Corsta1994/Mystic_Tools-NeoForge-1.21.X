package net.corstagamingmods.mystictools;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.block.entity.renderer.PedestalBlockEntityRenderer;
import net.corstagamingmods.mystictools.enchantment.CustomEnchantmentEffects;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.curios.MysticCurioBase;
import net.corstagamingmods.mystictools.loot.CustomLootModifier;
import net.corstagamingmods.mystictools.recipe.MysticRecipes;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.corstagamingmods.mystictools.screen.custom.MysticCrusherScreen;
import net.corstagamingmods.mystictools.screen.custom.PedestalScreen;
import net.corstagamingmods.mystictools.util.CustomCreativeModeTabs;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.sound.ThePartyNextDoorSounds;
import net.corstagamingmods.mystictools.util.CustomItemProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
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
        CustomBlockEntities.register(modEventBus);
        CustomMenuTypes.register(modEventBus);
        MysticRecipes.register(modEventBus);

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


    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            CustomItemProperties.addCustomItemProperties();
        }
        @SubscribeEvent
        public static void registerBER(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(CustomBlockEntities.PEDESTAL_BE.get(), PedestalBlockEntityRenderer::new);
        }
        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(CustomMenuTypes.PEDESTAL_MENU.get(), PedestalScreen::new);
            event.register(CustomMenuTypes.MYSTIC_CRUSHER_MENU.get(), MysticCrusherScreen::new);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
    public static void onClientSetup(FMLClientSetupEvent event) {
    }
}