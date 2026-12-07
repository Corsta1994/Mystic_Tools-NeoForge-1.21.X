package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class MusicSynthesizerRenderer implements BlockEntityRenderer<MusicSynthesizerBlockEntity> {

    public MusicSynthesizerRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(MusicSynthesizerBlockEntity be, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        if (be.getLevel() == null) return;

        ItemStack displayStack = new ItemStack(ItemsRegister.DUMMY_ITEM.get());
        float time = (be.getLevel().getGameTime() + partialTick);
        float bob = (float) Math.sin(time * 0.1F) * 0.06F;
        float spin = (time * 3.0F) % 360.0F;

        poseStack.pushPose();
        poseStack.translate(0.5, 1.05 + bob, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(spin));
        poseStack.scale(0.65F, 0.65F, 0.65F);

        Minecraft.getInstance().getItemRenderer().renderStatic(
                displayStack,
                ItemDisplayContext.GROUND,
                packedLight,
                packedOverlay,
                poseStack,
                bufferSource,
                be.getLevel(),
                0
        );
        poseStack.popPose();
    }
}
