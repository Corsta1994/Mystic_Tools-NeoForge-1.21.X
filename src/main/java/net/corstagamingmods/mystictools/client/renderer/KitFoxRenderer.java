package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.corstagamingmods.mystictools.entity.custom.KitFoxEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.client.model.FoxModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class KitFoxRenderer extends MobRenderer<KitFoxEntity, FoxModel<KitFoxEntity>> {

    private static final ResourceLocation RED_FOX_TEX = ResourceLocation.withDefaultNamespace("textures/entity/fox/fox.png");
    private static final ResourceLocation SNOW_FOX_TEX = ResourceLocation.withDefaultNamespace("textures/entity/fox/snow_fox.png");

    public KitFoxRenderer(EntityRendererProvider.Context context) {
        super(context, new FoxModel<>(context.bakeLayer(ModelLayers.FOX)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(KitFoxEntity entity) {
        return entity.isSnowFox() ? SNOW_FOX_TEX : RED_FOX_TEX;
    }

    @Override
    protected void scale(KitFoxEntity entity, PoseStack poseStack, float partialTick) {
        if (entity.isBaby()) {
            poseStack.scale(0.55F, 0.55F, 0.55F);
        }
        super.scale(entity, poseStack, partialTick);
    }

    @Override
    protected void renderNameTag(KitFoxEntity entity, Component displayName, PoseStack poseStack,
                                 MultiBufferSource bufferSource, int packedLight, float partialTick) {
        // Render "Kit" in the player's chosen custom color
        super.renderNameTag(entity, displayName, poseStack, bufferSource, packedLight, partialTick);

        // Render "Owner: <PlayerName>" cleanly right underneath "Kit"
        String ownerName = entity.getOwnerName();
        if (!ownerName.isEmpty()) {
            poseStack.pushPose();
            poseStack.translate(0.0, -0.24, 0.0);
            Component ownerLine = Component.literal("Owner: " + ownerName).withStyle(ChatFormatting.GRAY);
            super.renderNameTag(entity, ownerLine, poseStack, bufferSource, packedLight, partialTick);
            poseStack.popPose();
        }
    }
}