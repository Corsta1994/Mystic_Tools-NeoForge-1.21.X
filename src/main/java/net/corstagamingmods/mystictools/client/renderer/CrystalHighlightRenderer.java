package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.crystal.CrystalTier;
import net.corstagamingmods.mystictools.block.entity.crystal.EnergyCrystalBlockEntity;
import net.corstagamingmods.mystictools.compat.draconic.DraconicCrystalCompat;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.corstagamingmods.mystictools.config.ModClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class CrystalHighlightRenderer {

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        Level level = mc.level;
        if (player == null || level == null) return;

        boolean showActiveBeams = ModClientConfig.RENDER_CRYSTAL_BEAMS.get();

        ItemStack held = player.getMainHandItem();
        if (!(held.getItem() instanceof MysticWrenchItem)) {
            held = player.getOffhandItem();
        }
        boolean isBindWrench = (held.getItem() instanceof MysticWrenchItem)
                && MysticWrenchItem.getMode(held) == MysticWrenchItem.WrenchMode.BIND;
        BlockPos boundPos = isBindWrench ? MysticWrenchItem.getBoundCrystalPos(held) : null;

        if (!showActiveBeams && boundPos == null) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 cam = event.getCamera().getPosition();
        var bufferSource = mc.renderBuffers().bufferSource();
        VertexConsumer lineConsumer = bufferSource.getBuffer(RenderType.lines());

        poseStack.pushPose();
        poseStack.translate(-cam.x, -cam.y, -cam.z);

        // 1. Render Active Power Transfer Beams (when enabled in ClientConfig)
        if (showActiveBeams) {
            float pulse = 0.65F + 0.35F * (float) Math.sin((level.getGameTime() + event.getPartialTick().getGameTimeDeltaPartialTick(false)) * 0.25);
            int chunkRadius = 6;
            int playerChunkX = player.chunkPosition().x;
            int playerChunkZ = player.chunkPosition().z;

            for (int cx = playerChunkX - chunkRadius; cx <= playerChunkX + chunkRadius; cx++) {
                for (int cz = playerChunkZ - chunkRadius; cz <= playerChunkZ + chunkRadius; cz++) {
                    if (!level.hasChunk(cx, cz)) continue;
                    LevelChunk chunk = level.getChunk(cx, cz);
                    for (var be : chunk.getBlockEntities().values()) {
                        if (!(be instanceof EnergyCrystalBlockEntity crystal) || !crystal.isTransferring()) continue;

                        Vec3 from = Vec3.atCenterOf(crystal.getBlockPos());
                        boolean isMythic = crystal.getTier() == CrystalTier.MYTHIC;
                        float r = isMythic ? 0.95F : 0.15F;
                        float g = isMythic ? 0.30F : 0.85F;
                        float b = isMythic ? 1.00F : 1.00F;

                        for (BlockPos peerPos : crystal.getLinkedCrystalsArray()) {
                            if (level.isLoaded(peerPos)) {
                                renderBeamLine(poseStack, lineConsumer, from, Vec3.atCenterOf(peerPos), r, g, b, pulse);
                            }
                        }
                        for (BlockPos machPos : crystal.getLinkedMachinesArray()) {
                            if (level.isLoaded(machPos)) {
                                renderBeamLine(poseStack, lineConsumer, from, Vec3.atCenterOf(machPos), r, g, b, pulse);
                            }
                        }
                    }
                }
            }
        }

        // 2. Render Wrench BIND Mode Wireframe Outlines & Preview Box (supports both Mystic & Draconic Crystals!)
        if (boundPos != null && level.isLoaded(boundPos)) {
            BlockEntity boundBe = level.getBlockEntity(boundPos);

            if (boundBe instanceof EnergyCrystalBlockEntity boundCrystal) {
                renderBlockOutline(poseStack, lineConsumer, level, boundPos, 0.90F, 0.25F, 1.00F, 1.00F);
                Vec3 startCenter = Vec3.atCenterOf(boundPos);

                for (BlockPos cPos : boundCrystal.getLinkedCrystalsArray()) {
                    if (!level.isLoaded(cPos)) continue;
                    renderBlockOutline(poseStack, lineConsumer, level, cPos, 0.20F, 1.00F, 0.45F, 0.95F);
                    renderBeamLine(poseStack, lineConsumer, startCenter, Vec3.atCenterOf(cPos), 0.20F, 1.00F, 0.45F, 0.85F);
                }

                for (BlockPos mPos : boundCrystal.getLinkedMachinesArray()) {
                    if (!level.isLoaded(mPos)) continue;
                    renderBlockOutline(poseStack, lineConsumer, level, mPos, 0.15F, 0.85F, 1.00F, 0.95F);
                    renderBeamLine(poseStack, lineConsumer, startCenter, Vec3.atCenterOf(mPos), 0.15F, 0.85F, 1.00F, 0.85F);
                }

                if (mc.hitResult instanceof BlockHitResult hit && !hit.getBlockPos().equals(boundPos)) {
                    renderBlockOutline(poseStack, lineConsumer, level, hit.getBlockPos(), 1.00F, 0.90F, 0.15F, 0.85F);
                }
            } else if (DraconicCrystalCompat.isDraconicCrystal(boundBe)) {
                renderBlockOutline(poseStack, lineConsumer, level, boundPos, 1.00F, 0.55F, 0.10F, 1.00F);

                if (mc.hitResult instanceof BlockHitResult hit && !hit.getBlockPos().equals(boundPos)) {
                    renderBlockOutline(poseStack, lineConsumer, level, hit.getBlockPos(), 1.00F, 0.90F, 0.15F, 0.85F);
                }
            }
        }

        poseStack.popPose();
        bufferSource.endBatch(RenderType.lines());
    }

    private static void renderBlockOutline(PoseStack poseStack, VertexConsumer consumer, Level level, BlockPos pos,
                                           float r, float g, float b, float a) {
        BlockState state = level.getBlockState(pos);
        VoxelShape shape = state.getShape(level, pos);
        AABB box = shape.isEmpty()
                ? new AABB(pos)
                : shape.bounds().move(pos).inflate(0.004);
        LevelRenderer.renderLineBox(poseStack, consumer, box, r, g, b, a);
    }

    private static void renderBeamLine(PoseStack poseStack, VertexConsumer consumer, Vec3 from, Vec3 to,
                                       float r, float g, float b, float a) {
        PoseStack.Pose pose = poseStack.last();
        Vec3 dir = to.subtract(from).normalize();
        float nx = (float) dir.x;
        float ny = (float) dir.y;
        float nz = (float) dir.z;

        consumer.addVertex(pose, (float) from.x, (float) from.y, (float) from.z)
                .setColor(r, g, b, a)
                .setNormal(pose, nx, ny, nz);
        consumer.addVertex(pose, (float) to.x, (float) to.y, (float) to.z)
                .setColor(r, g, b, a)
                .setNormal(pose, nx, ny, nz);
    }
}
