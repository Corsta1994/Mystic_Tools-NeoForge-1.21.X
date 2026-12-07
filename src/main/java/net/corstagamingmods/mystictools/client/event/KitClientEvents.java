package net.corstagamingmods.mystictools.client.event;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.client.renderer.KitFoxRenderer;
import net.corstagamingmods.mystictools.entity.CustomEntities;
import net.corstagamingmods.mystictools.item.custom.KitCharmItem;
import net.corstagamingmods.mystictools.network.payloads.KitCharmActionPayload;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.network.PacketDistributor;

public class KitClientEvents {

    @EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
    public static class ModBus {
        @SubscribeEvent
        public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(CustomEntities.KIT_FOX.get(), KitFoxRenderer::new);
        }
    }

    @EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
    public static class GameBus {
        @SubscribeEvent
        public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || !mc.player.isShiftKeyDown() || mc.screen != null) return;
            if (mc.player.getMainHandItem().getItem() instanceof KitCharmItem) {
                int dir = event.getScrollDeltaY() > 0 ? -1 : 1;
                int next = Math.floorMod(KitCharmItem.getVariant(mc.player.getMainHandItem()) + dir, 4);
                PacketDistributor.sendToServer(new KitCharmActionPayload(0, next, true));
                event.setCanceled(true);
            }
        }
    }
}
