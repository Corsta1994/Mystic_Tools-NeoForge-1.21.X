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

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
                             MultiBufferSource buffer, int packedLight, int packedOverlay) {
        Minecraft mc = Minecraft.getInstance();
        ItemRenderer itemRenderer = mc.getItemRenderer();
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
        String path = itemId.getPath();

        ResourceLocation frameLoc = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "item/" + path + "_frame");
        BakedModel frameModel = mc.getModelManager().getModel(ModelResourceLocation.standalone(frameLoc));

        boolean leftHand = displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                || displayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;

        // 1. Render Vibrant Magenta Border & Handle Texture
        if (frameModel != mc.getModelManager().getMissingModel()) {
            poseStack.pushPose();
            poseStack.translate(0.5, 0.5, 0.5);
            frameModel.applyTransform(displayContext, poseStack, leftHand);
            poseStack.translate(-0.5, -0.5, -0.5);

            VertexConsumer frameConsumer = buffer.getBuffer(RenderType.cutout());
            itemRenderer.renderModelLists(frameModel, stack, packedLight, packedOverlay, poseStack, frameConsumer);
            poseStack.popPose();
        }

        // 2. Render End Portal Shader ONLY on the exact opaque pixels of <item>_core.png!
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
                // Front face (+Z)
                portalConsumer.addVertex(mat, b.x0, b.y0, zFront);
                portalConsumer.addVertex(mat, b.x1, b.y0, zFront);
                portalConsumer.addVertex(mat, b.x1, b.y1, zFront);
                portalConsumer.addVertex(mat, b.x0, b.y1, zFront);

                // Back face (-Z)
                portalConsumer.addVertex(mat, b.x0, b.y1, zBack);
                portalConsumer.addVertex(mat, b.x1, b.y1, zBack);
                portalConsumer.addVertex(mat, b.x1, b.y0, zBack);
                portalConsumer.addVertex(mat, b.x0, b.y0, zBack);
            }
            poseStack.popPose();
        }
    }
}
