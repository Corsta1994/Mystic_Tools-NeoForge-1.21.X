package net.corstagamingmods.mystictools.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.corstagamingmods.mystictools.block.entity.machine.FluidTankBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

public class FluidTankBlockEntityRenderer implements BlockEntityRenderer<FluidTankBlockEntity> {

    public FluidTankBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(FluidTankBlockEntity tank, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        IFluidHandler handler = tank.getSidedFluid(null);
        if (handler == null) return;

        FluidStack fluid = handler.getFluidInTank(0);
        int capacity = handler.getTankCapacity(0);
        if (fluid.isEmpty() || capacity <= 0) return;

        float fillRatio = Math.max(0.02F, Math.min(1.0F, (float) fluid.getAmount() / (float) capacity));

        IClientFluidTypeExtensions props = IClientFluidTypeExtensions.of(fluid.getFluid());
        ResourceLocation stillTex = props.getStillTexture(fluid);
        if (stillTex == null) return;

        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                .apply(stillTex);

        int tint = props.getTintColor(fluid);
        float a = ((tint >> 24) & 0xFF) / 255.0F;
        if (a <= 0.01F) a = 1.0F;
        float r = ((tint >> 16) & 0xFF) / 255.0F;
        float g = ((tint >> 8) & 0xFF) / 255.0F;
        float b = (tint & 0xFF) / 255.0F;

        // Inset inside Mekanism-style [2..14, 1..15, 2..14] tank cavity to avoid z-fighting
        float minX = 2.10F / 16.0F;
        float maxX = 13.90F / 16.0F;
        float minZ = 2.10F / 16.0F;
        float maxZ = 13.90F / 16.0F;
        float minY = 1.05F / 16.0F;
        float maxY = minY + ((13.90F / 16.0F) * fillRatio);

        Level level = tank.getLevel();
        BlockPos pos = tank.getBlockPos();
        int light = level != null
                ? LightTexture.pack(
                Math.max(level.getBrightness(LightLayer.BLOCK, pos), fluid.getFluid().getFluidType().getLightLevel(fluid)),
                level.getBrightness(LightLayer.SKY, pos))
                : packedLight;

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucentCull(InventoryMenu.BLOCK_ATLAS));
        PoseStack.Pose pose = poseStack.last();

        float u0 = sprite.getU0();
        float u1 = sprite.getU1();
        float v0 = sprite.getV0();
        float v1 = sprite.getV0() + (sprite.getV1() - sprite.getV0()) * fillRatio;

        // Top face (full sprite UVs)
        // Top face (+Y) — CCW when viewed from above
        float topV1 = sprite.getV1();
        addQuad(consumer, pose,
                minX, maxY, minZ, u0, v0,
                minX, maxY, maxZ, u0, topV1,
                maxX, maxY, maxZ, u1, topV1,
                maxX, maxY, minZ, u1, v0,
                0, 1, 0, r, g, b, a, light);

        // Bottom face (-Y) — CCW when viewed from below
        addQuad(consumer, pose,
                minX, minY, maxZ, u0, topV1,
                minX, minY, minZ, u0, v0,
                maxX, minY, minZ, u1, v0,
                maxX, minY, maxZ, u1, topV1,
                0, -1, 0, r, g, b, a, light);

        // North (-Z) — CCW when viewed from North (looking +Z)
        addQuad(consumer, pose,
                minX, minY, minZ, u1, v1,
                minX, maxY, minZ, u1, v0,
                maxX, maxY, minZ, u0, v0,
                maxX, minY, minZ, u0, v1,
                0, 0, -1, r, g, b, a, light);

        // South (+Z) — CCW when viewed from South (looking -Z)
        addQuad(consumer, pose,
                maxX, minY, maxZ, u1, v1,
                maxX, maxY, maxZ, u1, v0,
                minX, maxY, maxZ, u0, v0,
                minX, minY, maxZ, u0, v1,
                0, 0, 1, r, g, b, a, light);

        // West (-X) — CCW when viewed from West (looking +X)
        addQuad(consumer, pose,
                minX, minY, maxZ, u1, v1,
                minX, maxY, maxZ, u1, v0,
                minX, maxY, minZ, u0, v0,
                minX, minY, minZ, u0, v1,
                -1, 0, 0, r, g, b, a, light);

        // East (+X) — CCW when viewed from East (looking -X)
        addQuad(consumer, pose,
                maxX, minY, minZ, u1, v1,
                maxX, maxY, minZ, u1, v0,
                maxX, maxY, maxZ, u0, v0,
                maxX, minY, maxZ, u0, v1,
                1, 0, 0, r, g, b, a, light);

    }

    private static void addQuad(VertexConsumer consumer, PoseStack.Pose pose,
                                float x1, float y1, float z1, float u1, float v1,
                                float x2, float y2, float z2, float u2, float v2,
                                float x3, float y3, float z3, float u3, float v3,
                                float x4, float y4, float z4, float u4, float v4,
                                float nx, float ny, float nz,
                                float r, float g, float b, float a, int light) {
        consumer.addVertex(pose, x1, y1, z1).setColor(r, g, b, a).setUv(u1, v1).setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, nx, ny, nz);
        consumer.addVertex(pose, x2, y2, z2).setColor(r, g, b, a).setUv(u2, v2).setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, nx, ny, nz);
        consumer.addVertex(pose, x3, y3, z3).setColor(r, g, b, a).setUv(u3, v3).setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, nx, ny, nz);
        consumer.addVertex(pose, x4, y4, z4).setColor(r, g, b, a).setUv(u4, v4).setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, nx, ny, nz);
    }
}
