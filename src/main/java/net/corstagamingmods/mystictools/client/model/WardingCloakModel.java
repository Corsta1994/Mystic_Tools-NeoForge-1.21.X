package net.corstagamingmods.mystictools.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class WardingCloakModel<T extends LivingEntity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "warding_cloak"), "main"
    );

    private final ModelPart cloak;

    public WardingCloakModel(ModelPart root) {
        this.cloak = root.getChild("cloak");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        // Standard 10x16x1 cape dimensions anchored at the upper back (y = 0, z = 2)
        partdefinition.addOrReplaceChild(
                "cloak",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-5.0F, 0.0F, 0.0F, 10.0F, 16.0F, 1.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, 2.0F)
        );

        return LayerDefinition.create(meshdefinition, 64, 32);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        // Base outward tilt + smooth walking/sprinting billow + gentle idle breeze
        float walkBillow = Mth.clamp(limbSwingAmount * 45.0F, 0.0F, 45.0F);
        float idleBreeze = Mth.sin(ageInTicks * 0.08F) * 2.5F;
        float sneakTilt = entity.isCrouching() ? 25.0F : 0.0F;

        this.cloak.xRot = (float) Math.toRadians(6.0F + walkBillow + idleBreeze + sneakTilt);
        this.cloak.zRot = (float) Math.toRadians(Mth.cos(limbSwing * 0.6662F) * 2.5F * limbSwingAmount);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.cloak.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
