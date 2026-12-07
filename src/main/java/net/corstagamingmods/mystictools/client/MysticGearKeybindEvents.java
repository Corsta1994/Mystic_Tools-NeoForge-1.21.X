package net.corstagamingmods.mystictools.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.client.screen.MysticGearConfigScreen;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class MysticGearKeybindEvents {

    public static final KeyMapping OPEN_GEAR_CONFIG_KEY = new KeyMapping(
            "key.mystictools.open_gear_config",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_K,
            "key.categories.mystictools"
    );

    @EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
    public static class ModBus {
        @SubscribeEvent
        public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
            event.register(OPEN_GEAR_CONFIG_KEY);
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null) return;
        while (OPEN_GEAR_CONFIG_KEY.consumeClick()) {
            mc.setScreen(new MysticGearConfigScreen());
        }
    }
}