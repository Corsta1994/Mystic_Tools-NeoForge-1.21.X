package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import org.joml.Matrix4f;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class JukeboxSpeakerLineRenderer {

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        Level level = mc.level;
        if (player == null || level == null) return;

        boolean holdingBindWrench = false;
        for (ItemStack hand : new ItemStack[]{player.getMainHandItem(), player.getOffhandItem()}) {
            if (hand.getItem() instanceof MysticWrenchItem
                    && MysticWrenchItem.getMode(hand) == MysticWrenchItem.WrenchMode.BIND) {
                holdingBindWrench = true;
                break;
            }
        }
        if (!holdingBindWrench) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 cam = event.getCamera().getPosition();
        MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
        VertexConsumer consumer = buffers.getBuffer(RenderType.lines());

        poseStack.pushPose();
        poseStack.translate(-cam.x, -cam.y, -cam.z);
        Matrix4f mat = poseStack.last().pose();

        BlockPos center = player.blockPosition();
        int r = 24;
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-r, -r, -r), center.offset(r, r, r))) {
            if (!(level.getBlockEntity(pos) instanceof AutoJukeboxBlockEntity jukebox)) continue;
            if (jukebox.getLinkedSpeakers().isEmpty()) continue;

            LevelRenderer.renderLineBox(poseStack, consumer, new AABB(pos), 0.91F, 0.47F, 0.98F, 0.95F);
            float jx = pos.getX() + 0.5F;
            float jy = pos.getY() + 0.6F;
            float jz = pos.getZ() + 0.5F;

            for (BlockPos sp : jukebox.getLinkedSpeakers()) {
                LevelRenderer.renderLineBox(poseStack, consumer, new AABB(sp), 0.22F, 0.74F, 0.97F, 0.95F);
                float sx = sp.getX() + 0.5F;
                float sy = sp.getY() + 0.5F;
                float sz = sp.getZ() + 0.5F;

                consumer.addVertex(mat, jx, jy, jz).setColor(0.91F, 0.47F, 0.98F, 1.0F).setNormal(0, 1, 0);
                consumer.addVertex(mat, sx, sy, sz).setColor(0.22F, 0.74F, 0.97F, 1.0F).setNormal(0, 1, 0);
            }
        }

        poseStack.popPose();
        buffers.endBatch(RenderType.lines());
    }
}
