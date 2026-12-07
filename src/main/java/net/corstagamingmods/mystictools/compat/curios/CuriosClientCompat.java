package net.corstagamingmods.mystictools.compat.curios;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.client.model.WardingCloakModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class CuriosClientCompat {
    public static void registerRenderers() {
        final ResourceLocation CLOAK_TEXTURE =
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/models/curio/warding_cloak.png");

// Replace the Cloak renderer with:
        CuriosRendererRegistry.register(CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK.get(), () -> new ICurioRenderer() {
            private WardingCloakModel<LivingEntity> model;

            @Override
            public <T extends LivingEntity, M extends EntityModel<T>> void render(
                    ItemStack stack, SlotContext slotContext, PoseStack poseStack,
                    RenderLayerParent<T, M> renderLayerParent, MultiBufferSource renderTypeBuffer,
                    int light, float limbSwing, float limbSwingAmount, float partialTicks,
                    float ageInTicks, float netHeadYaw, float headPitch) {

                if (this.model == null) {
                    this.model = new WardingCloakModel<>(
                            Minecraft.getInstance().getEntityModels().bakeLayer(WardingCloakModel.LAYER_LOCATION)
                    );
                }

                LivingEntity entity = slotContext.entity();
                poseStack.pushPose();
                ICurioRenderer.translateIfSneaking(poseStack, entity);
                ICurioRenderer.rotateIfSneaking(poseStack, entity);

                this.model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
                VertexConsumer consumer = renderTypeBuffer.getBuffer(RenderType.entityCutoutNoCull(CLOAK_TEXTURE));
                this.model.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, -1);

                poseStack.popPose();
            }
        });
        // 1. Necklace Renderer (Renders flat against the upper chest)
        CuriosRendererRegistry.register(CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE.get(), () -> new ICurioRenderer() {
            @Override
            public <T extends LivingEntity, M extends EntityModel<T>> void render(
                    ItemStack stack, SlotContext slotContext, PoseStack poseStack,
                    RenderLayerParent<T, M> renderLayerParent, MultiBufferSource renderTypeBuffer,
                    int light, float limbSwing, float limbSwingAmount, float partialTicks,
                    float ageInTicks, float netHeadYaw, float headPitch) {

                LivingEntity entity = slotContext.entity();
                poseStack.pushPose();
                ICurioRenderer.translateIfSneaking(poseStack, entity);
                ICurioRenderer.rotateIfSneaking(poseStack, entity);

                poseStack.translate(0.0, 0.22, -0.14);
                poseStack.mulPose(Axis.XP.rotationDegrees(180.0F));
                poseStack.scale(0.35F, 0.35F, 0.35F);

                Minecraft.getInstance().getItemRenderer().renderStatic(
                        stack, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY,
                        poseStack, renderTypeBuffer, entity.level(), 0
                );
                poseStack.popPose();
            }
        });

        // 2. Belt Renderer (Renders around the waist/hip)
        CuriosRendererRegistry.register(CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT.get(), () -> new ICurioRenderer() {
            @Override
            public <T extends LivingEntity, M extends EntityModel<T>> void render(
                    ItemStack stack, SlotContext slotContext, PoseStack poseStack,
                    RenderLayerParent<T, M> renderLayerParent, MultiBufferSource renderTypeBuffer,
                    int light, float limbSwing, float limbSwingAmount, float partialTicks,
                    float ageInTicks, float netHeadYaw, float headPitch) {

                LivingEntity entity = slotContext.entity();
                poseStack.pushPose();
                ICurioRenderer.translateIfSneaking(poseStack, entity);
                ICurioRenderer.rotateIfSneaking(poseStack, entity);

                poseStack.translate(0.0, 0.68, -0.14);
                poseStack.mulPose(Axis.XP.rotationDegrees(180.0F));
                poseStack.scale(0.45F, 0.45F, 0.45F);

                Minecraft.getInstance().getItemRenderer().renderStatic(
                        stack, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY,
                        poseStack, renderTypeBuffer, entity.level(), 0
                );
                poseStack.popPose();
            }
        });

        // 3. Cloak Renderer (Renders draped across the player's back)
        CuriosRendererRegistry.register(CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK.get(), () -> new ICurioRenderer() {
            @Override
            public <T extends LivingEntity, M extends EntityModel<T>> void render(
                    ItemStack stack, SlotContext slotContext, PoseStack poseStack,
                    RenderLayerParent<T, M> renderLayerParent, MultiBufferSource renderTypeBuffer,
                    int light, float limbSwing, float limbSwingAmount, float partialTicks,
                    float ageInTicks, float netHeadYaw, float headPitch) {

                LivingEntity entity = slotContext.entity();
                poseStack.pushPose();
                ICurioRenderer.translateIfSneaking(poseStack, entity);
                ICurioRenderer.rotateIfSneaking(poseStack, entity);

                // Position on the back and angle slightly outward while moving
                poseStack.translate(0.0, 0.48, 0.16);
                poseStack.mulPose(Axis.XP.rotationDegrees(180.0F));
                float sway = Math.min(25.0F, limbSwingAmount * 30.0F);
                poseStack.mulPose(Axis.XP.rotationDegrees(-6.0F - sway));
                poseStack.scale(0.85F, 0.95F, 0.45F);

                Minecraft.getInstance().getItemRenderer().renderStatic(
                        stack, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY,
                        poseStack, renderTypeBuffer, entity.level(), 0
                );
                poseStack.popPose();
            }

        });
    }
}
