package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.event.TomeEvents;
import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class TomeXrayRenderer {

    private static long lastScanTick = -100L;
    private static final List<Map.Entry<BlockPos, Integer>> CACHED_HITS = new ArrayList<>();

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        Level level = mc.level;
        if (player == null || level == null) return;

        ItemStack tomeStack = TomeEvents.findActiveTome(player);
        if (tomeStack.isEmpty() || !(tomeStack.getItem() instanceof MysticTomeItem tome)
                || !MysticTomeItem.isMasterEnabled(tomeStack)
                || MysticTomeItem.getEnergy(tomeStack) <= 0) {
            CACHED_HITS.clear();
            return;
        }

        if (level.getGameTime() - lastScanTick >= 15) {
            lastScanTick = level.getGameTime();
            CACHED_HITS.clear();

            NonNullList<ItemStack> contents = MysticTomeItem.loadContents(tomeStack, level.registryAccess());
            Map<Block, Integer> targetColors = new HashMap<>();
            int unlocked = tome.getUnlockedSlots();
            for (int i = 0; i != unlocked; i++) {
                if (!MysticTomeItem.isSlotEnabled(tomeStack, i)) continue;
                if (contents.get(i).getItem() instanceof BlockItem bi) {
                    int hueColor = java.awt.Color.HSBtoRGB((i * 0.13F) % 1.0F, 0.85F, 1.0F);
                    targetColors.put(bi.getBlock(), hueColor);
                }
            }

            if (!targetColors.isEmpty()) {
                int r = tome.getScanRange();
                BlockPos center = player.blockPosition();
                for (BlockPos pos : BlockPos.betweenClosed(center.offset(-r, -r, -r), center.offset(r, r, r))) {
                    Block b = level.getBlockState(pos).getBlock();
                    Integer col = targetColors.get(b);
                    if (col != null) {
                        CACHED_HITS.add(Map.entry(pos.immutable(), col));
                        if (CACHED_HITS.size() >= 600) break;
                    }
                }
            }
        }

        if (CACHED_HITS.isEmpty()) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 cam = event.getCamera().getPosition();
        MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
        VertexConsumer consumer = buffers.getBuffer(RenderType.lines());

        RenderSystem.disableDepthTest();
        poseStack.pushPose();
        poseStack.translate(-cam.x, -cam.y, -cam.z);

        for (var hit : CACHED_HITS) {
            int rgb = hit.getValue();
            float r = ((rgb >> 16) & 0xFF) / 255.0F;
            float g = ((rgb >> 8) & 0xFF) / 255.0F;
            float b = (rgb & 0xFF) / 255.0F;
            LevelRenderer.renderLineBox(poseStack, consumer, new AABB(hit.getKey()).deflate(0.02), r, g, b, 0.9F);
        }

        poseStack.popPose();
        buffers.endBatch(RenderType.lines());
        RenderSystem.enableDepthTest();
    }
}
