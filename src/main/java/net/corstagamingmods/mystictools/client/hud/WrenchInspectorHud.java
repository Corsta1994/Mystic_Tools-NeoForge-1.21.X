package net.corstagamingmods.mystictools.client.hud;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.corstagamingmods.mystictools.network.payloads.WrenchInspectRequestPayload;
import net.corstagamingmods.mystictools.config.ModClientConfig;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class WrenchInspectorHud {

    private static BlockPos cachedPos = null;
    private static String cachedTitle = "";
    private static List<String> cachedLines = List.of();

    public static void updateCache(BlockPos pos, String title, List<String> lines) {
        cachedPos = pos;
        cachedTitle = title;
        cachedLines = new ArrayList<>(lines);
    }

    @SubscribeEvent
    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(
                VanillaGuiLayers.CROSSHAIR,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "wrench_inspector"),
                WrenchInspectorHud::renderHud
        );
    }

    @EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
    public static class ClientTicker {
        @SubscribeEvent
        public static void onClientTick(ClientTickEvent.Post event) {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;
            Level level = mc.level;
            if (player == null || level == null) return;

            if (!isHoldingWrench(player)) {
                cachedPos = null;
                return;
            }

            if (mc.hitResult instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK) {
                BlockPos targetPos = hit.getBlockPos();
                if (!targetPos.equals(cachedPos) || player.tickCount % 5 == 0) {
                    PacketDistributor.sendToServer(new WrenchInspectRequestPayload(targetPos));
                }
            } else {
                cachedPos = null;
            }
        }
    }

    private static boolean isHoldingWrench(Player player) {
        return player.getMainHandItem().getItem() instanceof MysticWrenchItem
                || player.getOffhandItem().getItem() instanceof MysticWrenchItem;
    }

    public static int[] measurePreviewBox(Font font, String title, List<String> lines) {
        int padX = 8;
        int padY = 6;
        int lineHeight = 11;
        int maxTextWidth = font.width(title);
        for (String line : lines) {
            maxTextWidth = Math.max(maxTextWidth, font.width(line));
        }
        int boxWidth = maxTextWidth + padX * 2;
        int boxHeight = padY * 2 + 10 + (lines.isEmpty() ? 0 : 4 + lines.size() * lineHeight);
        return new int[]{boxWidth, boxHeight};
    }

    public static int resolveHudX(int screenW, int boxW) {
        int maxX = Math.max(0, screenW - boxW);
        return (int) Math.round(maxX * ModClientConfig.WRENCH_HUD_X_RATIO.get());
    }

    public static int resolveHudY(int screenH, int boxH) {
        int maxY = Math.max(0, screenH - boxH);
        return (int) Math.round(maxY * ModClientConfig.WRENCH_HUD_Y_RATIO.get());
    }

    public static void renderPanelAt(GuiGraphics graphics, Font font, int x, int y, String title, List<String> lines) {
        int padX = 8;
        int padY = 6;
        int lineHeight = 11;
        int[] dims = measurePreviewBox(font, title, lines);
        int boxWidth = dims[0];
        int boxHeight = dims[1];

        graphics.fill(x, y, x + boxWidth, y + boxHeight, 0xD8111520);
        graphics.renderOutline(x, y, boxWidth, boxHeight, 0xFF38BDF8);
        graphics.drawString(font, title, x + padX, y + padY, 0xFFFACC15, true);

        if (!lines.isEmpty()) {
            graphics.fill(x + padX, y + padY + 11, x + boxWidth - padX, y + padY + 12, 0x5538BDF8);
            int curY = y + padY + 15;
            for (String line : lines) {
                graphics.drawString(font, line, x + padX, curY, 0xFFE2E8F0, true);
                curY += lineHeight;
            }
        }
    }

    private static void renderHud(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        Level level = mc.level;
        if (player == null || level == null || mc.options.hideGui || mc.screen instanceof net.corstagamingmods.mystictools.client.hud.HudPositionScreen) return;
        if (!isHoldingWrench(player)) return;
        if (!(mc.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) return;

        BlockPos pos = hit.getBlockPos();
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) return;

        String title = (pos.equals(cachedPos) && !cachedTitle.isEmpty())
                ? cachedTitle
                : state.getBlock().getName().getString();
        List<String> lines = pos.equals(cachedPos) ? cachedLines : List.of();

        boolean isMysticBlock = state.getBlock().getDescriptionId().contains("mystictools");
        boolean hasBlockEntity = level.getBlockEntity(pos) != null;
        if (!isMysticBlock && !hasBlockEntity && lines.isEmpty()) return;

        Font font = mc.font;
        int x = ModClientConfig.WRENCH_HUD_X.get();
        int y = ModClientConfig.WRENCH_HUD_Y.get();

        renderPanelAt(graphics, font, x, y, title, lines);

    }

}
