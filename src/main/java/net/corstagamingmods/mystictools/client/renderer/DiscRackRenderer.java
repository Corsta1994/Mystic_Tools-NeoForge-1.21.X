package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.corstagamingmods.mystictools.block.custom.DiscRackBlock;
import net.corstagamingmods.mystictools.block.entity.machine.DiscRackBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class DiscRackRenderer implements BlockEntityRenderer<DiscRackBlockEntity> {

    public DiscRackRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(DiscRackBlockEntity rack, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        if (rack.getLevel() == null) return;

        Direction facing = rack.getBlockState().getOptionalValue(DiscRackBlock.FACING).orElse(Direction.NORTH);
        float yRot = switch (facing) {
            case SOUTH -> 180.0F;
            case WEST -> 90.0F;
            case EAST -> 270.0F;
            default -> 0.0F;
        };

        poseStack.pushPose();
        poseStack.translate(0.5, 0.0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(yRot));

        // 2 rows of 8 discs standing upright inside the shelf!
        for (int i = 0; i != 16; i++) {
            ItemStack disc = rack.inventory.getStackInSlot(i);
            if (disc.isEmpty()) continue;

            int row = i / 8;
            int col = i % 8;
            double xOffset = -0.35 + (col * 0.10);
            double yOffset = row == 0 ? 0.22 : 0.56;

            poseStack.pushPose();
            poseStack.translate(xOffset, yOffset, 0.0);
            poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
            poseStack.scale(0.32F, 0.32F, 0.32F);

            Minecraft.getInstance().getItemRenderer().renderStatic(
                    disc,
                    ItemDisplayContext.FIXED,
                    packedLight,
                    packedOverlay,
                    poseStack,
                    bufferSource,
                    rack.getLevel(),
                    0
            );
            poseStack.popPose();
        }
        poseStack.popPose();
    }
}
