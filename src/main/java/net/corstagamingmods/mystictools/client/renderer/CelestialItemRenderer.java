package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import org.joml.Matrix4f;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CelestialItemRenderer extends BlockEntityWithoutLevelRenderer {

    public static final CelestialItemRenderer INSTANCE = new CelestialItemRenderer();

    public static final IClientItemExtensions EXTENSION = new IClientItemExtensions() {
        @Override
        public BlockEntityWithoutLevelRenderer getCustomRenderer() {
            return INSTANCE;
        }
    };

    private record PixelBox(float x0, float y0, float x1, float y1) {}
    private static final Map<String, List<PixelBox>> CORE_PIXEL_CACHE = new HashMap<>();

    private CelestialItemRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    private static List<PixelBox> getCorePixels(String itemPath) {
        return CORE_PIXEL_CACHE.computeIfAbsent(itemPath, path -> {
            List<PixelBox> boxes = new ArrayList<>();
            ResourceLocation texLoc = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/item/" + path + "_core.png");
            Optional<Resource> resOpt = Minecraft.getInstance().getResourceManager().getResource(texLoc);
            if (resOpt.isEmpty()) return boxes;

            try (InputStream is = resOpt.get().open(); NativeImage img = NativeImage.read(is)) {
                int w = img.getWidth();
                int h = img.getHeight();
                for (int py = 0; py < h; py++) {
                    for (int px = 0; px < w; px++) {
                        int abgr = img.getPixelRGBA(px, py);
                        int alpha = (abgr >>> 24) & 0xFF;
                        if (alpha > 16) {
                            float x0 = px / (float) w;
                            float x1 = (px + 1) / (float) w;
                            float y0 = 1.0F - ((py + 1) / (float) h);
                            float y1 = 1.0F - (py / (float) h);
                            boxes.add(new PixelBox(x0, y0, x1, y1));
                        }
                    }
                }
            } catch (Exception ignored) {
            }
            return boxes;
        });
    }

    private static String resolveVariantPath(ItemStack stack, String basePath) {
        Minecraft mc = Minecraft.getInstance();
        if (stack.getItem() instanceof net.corstagamingmods.mystictools.item.custom.MysticWrenchItem) {
            var mode = net.corstagamingmods.mystictools.item.custom.MysticWrenchItem.getMode(stack);
            return mode.ordinal() == 0 ? "mystic_wrench" : "mystic_wrench_" + mode.name().toLowerCase();
        }
        if (basePath.equals("celestial_bow") && mc.player != null && mc.player.isUsingItem() && mc.player.getUseItem() == stack) {
            int used = stack.getUseDuration(mc.player) - mc.player.getUseItemRemainingTicks();
            float pull = used / 8.0F;
            if (pull >= 0.9F) return "celestial_bow_pulling_2";
            if (pull >= 0.45F) return "celestial_bow_pulling_1";
            return "celestial_bow_pulling_0";
        }
        if (basePath.equals("celestial_crossbow")) {
            if (net.minecraft.world.item.CrossbowItem.isCharged(stack)) {
                var charged = stack.get(net.minecraft.core.component.DataComponents.CHARGED_PROJECTILES);
                if (charged != null && charged.contains(net.minecraft.world.item.Items.FIREWORK_ROCKET)) {
                    return "celestial_crossbow_firework";
                }
                return "celestial_crossbow_arrow";
            }
            if (mc.player != null && mc.player.isUsingItem() && mc.player.getUseItem() == stack) {
                float pull = (float) (stack.getUseDuration(mc.player) - mc.player.getUseItemRemainingTicks())
                        / Math.max(1.0F, net.minecraft.world.item.CrossbowItem.getChargeDuration(stack, mc.player));
                if (pull >= 1.0F) return "celestial_crossbow_pulling_2";
                if (pull >= 0.58F) return "celestial_crossbow_pulling_1";
                return "celestial_crossbow_pulling_0";
            }
        }
        return basePath;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
                             MultiBufferSource buffer, int packedLight, int packedOverlay) {
        Minecraft mc = Minecraft.getInstance();
        ItemRenderer itemRenderer = mc.getItemRenderer();
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
        String path = resolveVariantPath(stack, itemId.getPath());

        ResourceLocation frameLoc = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "item/" + path + "_frame");
        BakedModel frameModel = mc.getModelManager().getModel(ModelResourceLocation.standalone(frameLoc));

        boolean leftHand = displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                || displayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;

        if (frameModel != mc.getModelManager().getMissingModel()) {
            poseStack.pushPose();
            poseStack.translate(0.5, 0.5, 0.5);
            frameModel.applyTransform(displayContext, poseStack, leftHand);
            poseStack.translate(-0.5, -0.5, -0.5);

            VertexConsumer frameConsumer = buffer.getBuffer(RenderType.cutout());
            itemRenderer.renderModelLists(frameModel, stack, packedLight, packedOverlay, poseStack, frameConsumer);
            poseStack.popPose();
        }

        List<PixelBox> corePixels = getCorePixels(path);
        if (!corePixels.isEmpty() && frameModel != mc.getModelManager().getMissingModel()) {
            poseStack.pushPose();
            poseStack.translate(0.5, 0.5, 0.5);
            frameModel.applyTransform(displayContext, poseStack, leftHand);
            poseStack.translate(-0.5, -0.5, -0.5);

            Matrix4f mat = poseStack.last().pose();
            VertexConsumer portalConsumer = buffer.getBuffer(RenderType.endPortal());
            float zFront = 0.53135F;
            float zBack = 0.46865F;

            for (PixelBox b : corePixels) {
                portalConsumer.addVertex(mat, b.x0, b.y0, zFront);
                portalConsumer.addVertex(mat, b.x1, b.y0, zFront);
                portalConsumer.addVertex(mat, b.x1, b.y1, zFront);
                portalConsumer.addVertex(mat, b.x0, b.y1, zFront);

                portalConsumer.addVertex(mat, b.x0, b.y1, zBack);
                portalConsumer.addVertex(mat, b.x1, b.y1, zBack);
                portalConsumer.addVertex(mat, b.x1, b.y0, zBack);
                portalConsumer.addVertex(mat, b.x0, b.y0, zBack);
            }
            poseStack.popPose();
        }
    }

}
