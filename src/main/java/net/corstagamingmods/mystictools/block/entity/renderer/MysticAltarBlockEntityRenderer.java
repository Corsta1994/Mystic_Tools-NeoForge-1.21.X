package net.corstagamingmods.mystictools.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.corstagamingmods.mystictools.block.entity.machine.MysticAltarBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;

public class MysticAltarBlockEntityRenderer implements BlockEntityRenderer<MysticAltarBlockEntity> {

    public MysticAltarBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(MysticAltarBlockEntity altar, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        ItemStack stack = altar.inventory.getStackInSlot(0);
        if (stack.isEmpty()) return;

        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        Level level = altar.getLevel();
        float time = (level != null ? level.getGameTime() : 0L) + partialTick;

        double bobOffset = Math.sin(time * (altar.isCrafting() ? 0.25 : 0.08)) * 0.06;
        double lift = altar.isCrafting() ? 1.25 : 1.05;
        float rotation = (time * (altar.isCrafting() ? 8.0F : 2.0F)) % 360.0F;

        poseStack.pushPose();
        poseStack.translate(0.5, lift + bobOffset, 0.5);
        poseStack.scale(0.55F, 0.55F, 0.55F);
        poseStack.mulPose(Axis.YP.rotationDegrees(rotation));

        int light = level != null ? getLightLevel(level, altar.getBlockPos().above()) : packedLight;
        itemRenderer.renderStatic(stack, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY, poseStack, bufferSource, level, 1);

        poseStack.popPose();
    }

    private int getLightLevel(Level level, BlockPos pos) {
        int blockLight = level.getBrightness(LightLayer.BLOCK, pos);
        int skyLight = level.getBrightness(LightLayer.SKY, pos);
        return LightTexture.pack(blockLight, skyLight);
    }
}
