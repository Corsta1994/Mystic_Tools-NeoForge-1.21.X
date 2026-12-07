package net.corstagamingmods.mystictools.client.curios;

import com.mojang.blaze3d.vertex.PoseStack;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;
import top.theillusivec4.curios.api.client.ICurioRenderer;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class MysticCurioRenderers {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // Render Mystic Belt of Swiftness around the player's waist
            CuriosRendererRegistry.register(CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT.get(), () -> new ICurioRenderer() {
                @Override
                public <T extends LivingEntity, M extends EntityModel<T>> void render(
                        ItemStack stack, SlotContext slotContext, PoseStack poseStack,
                        RenderLayerParent<T, M> renderLayerParent, MultiBufferSource renderTypeBuffer,
                        int light, float limbSwing, float limbSwingAmount, float partialTicks,
                        float ageInTicks, float netHeadYaw, float headPitch) {

                    poseStack.pushPose();
                    if (renderLayerParent.getModel() instanceof HumanoidModel<?> humanoid) {
                        humanoid.body.translateAndRotate(poseStack);
                    }
                    // Position at waist height on front of torso
                    poseStack.translate(0.0D, 0.62D, -0.14D);
                    poseStack.scale(0.55F, 0.35F, 0.55F);
                    Minecraft.getInstance().getItemRenderer().renderStatic(
                            stack, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY,
                            poseStack, renderTypeBuffer, slotContext.entity().level(), 0);
                    poseStack.popPose();
                }
            });

            // Render Mystic Necklace of Vitality on the player's chest
            CuriosRendererRegistry.register(CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE.get(), () -> new ICurioRenderer() {
                @Override
                public <T extends LivingEntity, M extends EntityModel<T>> void render(
                        ItemStack stack, SlotContext slotContext, PoseStack poseStack,
                        RenderLayerParent<T, M> renderLayerParent, MultiBufferSource renderTypeBuffer,
                        int light, float limbSwing, float limbSwingAmount, float partialTicks,
                        float ageInTicks, float netHeadYaw, float headPitch) {

                    poseStack.pushPose();
                    if (renderLayerParent.getModel() instanceof HumanoidModel<?> humanoid) {
                        humanoid.body.translateAndRotate(poseStack);
                    }
                    // Position on upper chest
                    poseStack.translate(0.0D, 0.24D, -0.145D);
                    poseStack.scale(0.45F, 0.45F, 0.45F);
                    Minecraft.getInstance().getItemRenderer().renderStatic(
                            stack, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY,
                            poseStack, renderTypeBuffer, slotContext.entity().level(), 0);
                    poseStack.popPose();
                }
            });
        });
    }
}