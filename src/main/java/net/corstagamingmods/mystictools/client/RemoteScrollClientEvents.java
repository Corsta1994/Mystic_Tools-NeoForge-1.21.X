package net.corstagamingmods.mystictools.client;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.JukeboxRemoteItem;
import net.corstagamingmods.mystictools.item.custom.WarpLinkerItem;
import net.corstagamingmods.mystictools.item.custom.WirelessRedstoneControllerItem;
import net.corstagamingmods.mystictools.network.payloads.RemoteScrollPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class RemoteScrollClientEvents {

    @SubscribeEvent
    public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.screen != null || !player.isShiftKeyDown()) return;

        double delta = event.getScrollDeltaY();
        if (delta == 0.0) return;

        if (isCycleableRemote(player.getMainHandItem().getItem())) {
            PacketDistributor.sendToServer(new RemoteScrollPayload(true, delta > 0));
            event.setCanceled(true);
        } else if (isCycleableRemote(player.getOffhandItem().getItem())) {
            PacketDistributor.sendToServer(new RemoteScrollPayload(false, delta > 0));
            event.setCanceled(true);
        }
    }

    private static boolean isCycleableRemote(Item item) {
        return item instanceof WirelessRedstoneControllerItem
                || item instanceof JukeboxRemoteItem
                || item instanceof WarpLinkerItem;
    }
}
