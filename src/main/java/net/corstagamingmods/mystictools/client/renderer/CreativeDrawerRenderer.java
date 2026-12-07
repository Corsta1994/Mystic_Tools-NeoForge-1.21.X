package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.corstagamingmods.mystictools.block.custom.CreativeDrawerBlock;
import net.corstagamingmods.mystictools.block.entity.machine.CreativeDrawerBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class CreativeDrawerRenderer implements BlockEntityRenderer<CreativeDrawerBlockEntity> {

    public CreativeDrawerRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(CreativeDrawerBlockEntity drawer, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        ItemStack stack = drawer.getCoreItem();
        if (stack.isEmpty() || drawer.getLevel() == null) return;

        Direction facing = drawer.getBlockState().getOptionalValue(CreativeDrawerBlock.FACING).orElse(Direction.NORTH);
        float yRot = switch (facing) {
            case SOUTH -> 180.0F;
            case WEST -> 90.0F;
            case EAST -> 270.0F;
            default -> 0.0F;
        };

        poseStack.pushPose();
        poseStack.translate(0.5, 0.5, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(yRot));
        // Recessed 1px front face sits at -0.4375 (1/16th inset from -0.5)
        poseStack.translate(0.0, 0.0, -0.445);
        poseStack.scale(0.55F, 0.55F, 0.55F);

        Minecraft.getInstance().getItemRenderer().renderStatic(
                stack,
                ItemDisplayContext.FIXED,
                LightTexture.FULL_BRIGHT,
                packedOverlay,
                poseStack,
                bufferSource,
                drawer.getLevel(),
                0
        );
        poseStack.popPose();
    }
}
