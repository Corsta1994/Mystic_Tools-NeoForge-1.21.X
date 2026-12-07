package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.RelativeSide;
import net.corstagamingmods.mystictools.block.entity.machine.SideMode;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class WrenchSideOverlayRenderer {

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        Level level = mc.level;
        if (player == null || level == null) return;

        if (!isHoldingConfigureWrench(player)) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 cameraPos = event.getCamera().getPosition();
        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();
        VertexConsumer lineConsumer = bufferSource.getBuffer(RenderType.lines());

        poseStack.pushPose();
        poseStack.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);

        BlockPos center = player.blockPosition();
        int range = 10;

        for (BlockPos pos : BlockPos.betweenClosed(
                center.offset(-range, -range, -range),
                center.offset(range, range, range))) {

            if (!(level.getBlockEntity(pos) instanceof AbstractMachineBlockEntity machine)) continue;

            Direction facing = level.getBlockState(pos)
                    .getOptionalValue(BlockStateProperties.HORIZONTAL_FACING)
                    .orElse(Direction.NORTH);

            for (Direction worldDir : Direction.values()) {
                RelativeSide relSide = RelativeSide.fromWorldDirection(facing, worldDir);
                SideMode mode = machine.getSideMode(relSide);
                if (mode == SideMode.NONE) continue;

                renderFaceOverlay(poseStack, lineConsumer, pos, worldDir, mode);
            }
        }

        poseStack.popPose();
        bufferSource.endBatch(RenderType.lines());
    }

    private static boolean isHoldingConfigureWrench(Player player) {
        for (ItemStack hand : new ItemStack[]{player.getMainHandItem(), player.getOffhandItem()}) {
            if (hand.getItem() instanceof MysticWrenchItem
                    && MysticWrenchItem.getMode(hand) == MysticWrenchItem.WrenchMode.CONFIGURE) {
                return true;
            }
        }
        return false;
    }

    private static void renderFaceOverlay(PoseStack poseStack, VertexConsumer consumer,
                                          BlockPos pos, Direction face, SideMode mode) {
        float r, g, b;
        switch (mode) {
            case INPUT -> { r = 0.22F; g = 0.74F; b = 0.97F; }   // Cyan (Input)
            case OUTPUT -> { r = 0.98F; g = 0.57F; b = 0.24F; }  // Orange (Output)
            default -> { r = 0.75F; g = 0.52F; b = 0.99F; }      // Purple (Both)
        }

        AABB faceBox = buildFaceBox(pos, face, 0.14);
        LevelRenderer.renderLineBox(poseStack, consumer, faceBox, r, g, b, 0.95F);

        // Draw an inner concentric box for INPUT or BOTH so players can tell modes apart at a glance
        if (mode == SideMode.INPUT || mode == SideMode.BOTH) {
            AABB innerBox = buildFaceBox(pos, face, 0.30);
            LevelRenderer.renderLineBox(poseStack, consumer, innerBox, r, g, b, 0.95F);
        }
        // Draw a corner cross for OUTPUT or BOTH
        if (mode == SideMode.OUTPUT || mode == SideMode.BOTH) {
            AABB outerRim = buildFaceBox(pos, face, 0.06);
            LevelRenderer.renderLineBox(poseStack, consumer, outerRim, r, g, b, 0.75F);
        }
    }

    private static AABB buildFaceBox(BlockPos pos, Direction face, double inset) {
        double eps = 0.004;
        double minX = pos.getX() + inset;
        double minY = pos.getY() + inset;
        double minZ = pos.getZ() + inset;
        double maxX = pos.getX() + 1.0 - inset;
        double maxY = pos.getY() + 1.0 - inset;
        double maxZ = pos.getZ() + 1.0 - inset;

        return switch (face) {
            case DOWN  -> new AABB(minX, pos.getY() - eps, minZ, maxX, pos.getY() + eps, maxZ);
            case UP    -> new AABB(minX, pos.getY() + 1.0 - eps, minZ, maxX, pos.getY() + 1.0 + eps, maxZ);
            case NORTH -> new AABB(minX, minY, pos.getZ() - eps, maxX, maxY, pos.getZ() + eps);
            case SOUTH -> new AABB(minX, minY, pos.getZ() + 1.0 - eps, maxX, maxY, pos.getZ() + 1.0 + eps);
            case WEST  -> new AABB(pos.getX() - eps, minY, minZ, pos.getX() + eps, maxY, maxZ);
            case EAST  -> new AABB(pos.getX() + 1.0 - eps, minY, minZ, pos.getX() + 1.0 + eps, maxY, maxZ);
        };
    }
}
