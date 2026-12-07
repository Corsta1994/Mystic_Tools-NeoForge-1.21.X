package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.client.hud.MysticArmorHudRenderer;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.item.armor.MysticShieldHelper;
import net.corstagamingmods.mystictools.config.ModClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidArmorModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;

import java.awt.Color;
import java.util.EnumMap;
import java.util.Map;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class MysticArmorClientRenderer {

    private static final ResourceLocation WHITE_TEX = ResourceLocation.withDefaultNamespace("textures/misc/white.png");
    private static final ResourceLocation CELESTIAL_LAYER_1 = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/models/armor/celestial_layer_1.png");
    private static final ResourceLocation CELESTIAL_LAYER_2 = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/models/armor/celestial_layer_2.png");

    private static final RenderType SHIELD_SHELL_TYPE = RenderType.create(
            "mystictools_energy_shield",
            DefaultVertexFormat.NEW_ENTITY,
            VertexFormat.Mode.QUADS,
            256,
            false,
            true,
            RenderType.CompositeState.builder()
                    .setShaderState(RenderStateShard.RENDERTYPE_ENTITY_TRANSLUCENT_EMISSIVE_SHADER)
                    .setTextureState(new RenderStateShard.TextureStateShard(WHITE_TEX, false, false))
                    .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                    .setCullState(RenderStateShard.NO_CULL)
                    .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                    .setOverlayState(RenderStateShard.OVERLAY)
                    .createCompositeState(false)
    );

    private static HumanoidArmorModel<AbstractClientPlayer> outerArmorModel;
    private static HumanoidArmorModel<AbstractClientPlayer> innerArmorModel;

    private static final Map<EquipmentSlot, ItemStack> HIDDEN_ARMOR_BACKUP = new EnumMap<>(EquipmentSlot.class);
    private static int lastPlayedFlashTick = -1;

    private static void ensureArmorModels() {
        if (outerArmorModel == null) {
            var outerLayer = net.minecraft.client.model.geom.builders.LayerDefinition.create(
                    HumanoidArmorModel.createBodyLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(0.22F)), 64, 32);
            var innerLayer = net.minecraft.client.model.geom.builders.LayerDefinition.create(
                    HumanoidArmorModel.createBodyLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(0.12F)), 64, 32);
            outerArmorModel = new HumanoidArmorModel<>(outerLayer.bakeRoot());
            innerArmorModel = new HumanoidArmorModel<>(innerLayer.bakeRoot());
        }
    }

    private static HumanoidArmorModel<AbstractClientPlayer> snugOuterModel;
    private static HumanoidArmorModel<AbstractClientPlayer> snugInnerModel;

    public static HumanoidArmorModel<?> getSnugArmorModel(EquipmentSlot slot, net.minecraft.client.model.HumanoidModel<?> original) {
        if (snugOuterModel == null) {
            var outerLayer = net.minecraft.client.model.geom.builders.LayerDefinition.create(
                    HumanoidArmorModel.createBodyLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(0.22F)), 64, 32);
            var innerLayer = net.minecraft.client.model.geom.builders.LayerDefinition.create(
                    HumanoidArmorModel.createBodyLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(0.12F)), 64, 32);
            snugOuterModel = new HumanoidArmorModel<>(outerLayer.bakeRoot());
            snugInnerModel = new HumanoidArmorModel<>(innerLayer.bakeRoot());
        }
        HumanoidArmorModel<AbstractClientPlayer> snug = (slot == EquipmentSlot.LEGS) ? snugInnerModel : snugOuterModel;
        ((net.minecraft.client.model.HumanoidModel) original).copyPropertiesTo(snug);
        setArmorSlotVisibility(snug,
                slot == EquipmentSlot.HEAD,
                slot == EquipmentSlot.CHEST,
                slot == EquipmentSlot.LEGS,
                slot == EquipmentSlot.FEET);
        return snug;
    }


    @SubscribeEvent
    public static void onRenderPlayerPre(RenderPlayerEvent.Pre event) {
        Player player = event.getEntity();
        HIDDEN_ARMOR_BACKUP.clear();

        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack s = player.getItemBySlot(slot);
            if (s.getItem() instanceof MysticArmorItem) {
                HIDDEN_ARMOR_BACKUP.put(slot, s);
                player.setItemSlot(slot, ItemStack.EMPTY);
            }
        }
    }
    @SubscribeEvent
    public static void onClientTickPhase(net.neoforged.neoforge.client.event.ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || player.isSpectator()) return;

        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        boolean phaseActive = chest.getItem() instanceof MysticArmorItem a
                && a.getTier() >= 4
                && MysticArmorItem.hasPower(chest)
                && net.corstagamingmods.mystictools.config.ArmorConfig.ENABLE_CELESTIAL_PHASE_MODULE.get()
                && MysticArmorItem.hasInstalledModule(chest, net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType.CELESTIAL_PHASE)
                && MysticArmorItem.isModuleSettingEnabled(chest, "celestial_phase", false)
                && (player.getAbilities().flying || !player.onGround());

        player.noPhysics = phaseActive;
    }


    @SubscribeEvent
    public static void onRenderPlayerPost(RenderPlayerEvent.Post event) {
        Player player = event.getEntity();

        if (!HIDDEN_ARMOR_BACKUP.isEmpty()) {
            for (var entry : HIDDEN_ARMOR_BACKUP.entrySet()) {
                player.setItemSlot(entry.getKey(), entry.getValue());
            }
            HIDDEN_ARMOR_BACKUP.clear();
        }

        Minecraft mc = Minecraft.getInstance();
        if (!(player instanceof AbstractClientPlayer clientPlayer)) return;

        // Play Shield Hit Sound at configured volume (0%..100%)
        if (player == mc.player && MysticShieldHelper.clientHitFlashTicks >= 9 && lastPlayedFlashTick != player.tickCount) {
            lastPlayedFlashTick = player.tickCount;
            float vol = ModClientConfig.SHIELD_HIT_VOLUME.get() / 100.0F;
            if (vol > 0.01F) {
                player.level().playLocalSound(player.getX(), player.getY() + 1.0, player.getZ(),
                        SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, vol * 0.9F, 1.35F, false);
            }
        }

        // Never render 3rd-person shells in First-Person camera
        if (player == mc.player && mc.options.getCameraType().isFirstPerson()) return;

        ensureArmorModels();
        PlayerRenderer renderer = event.getRenderer();
        PlayerModel<AbstractClientPlayer> playerModel = renderer.getModel();
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource buffers = event.getMultiBufferSource();
        float partialTick = event.getPartialTick();
        long now = System.currentTimeMillis();

        // Sync pose from PlayerModel so joints, crouching, swimming & swinging align 1:1
        float bodyYaw = Mth.rotLerp(partialTick, clientPlayer.yBodyRotO, clientPlayer.yBodyRot);
        playerModel.copyPropertiesTo(outerArmorModel);
        playerModel.copyPropertiesTo(innerArmorModel);

        // Render all visible Mystic Armor tiers with our sleek 0.22F / 0.12F snug fit!
        boolean hasAnyVisibleMystic = false;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack s = player.getItemBySlot(slot);
            if (s.getItem() instanceof MysticArmorItem && !MysticArmorItem.isArmorModelHidden(s)) {
                hasAnyVisibleMystic = true;
                break;
            }
        }

        if (hasAnyVisibleMystic) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - bodyYaw));
            poseStack.scale(-1.0F, -1.0F, 1.0F);
            poseStack.translate(0.0F, -1.501F, 0.0F);

            for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                ItemStack s = player.getItemBySlot(slot);
                if (!(s.getItem() instanceof MysticArmorItem armor) || MysticArmorItem.isArmorModelHidden(s)) continue;

                String tierName = switch (armor.getTier()) {
                    case 4 -> "celestial";
                    case 3 -> "mythic_mystic";
                    case 2 -> "mystic_steel";
                    default -> "red_steel";
                };
                int layerNum = (slot == EquipmentSlot.LEGS) ? 2 : 1;
                ResourceLocation tex = ResourceLocation.fromNamespaceAndPath(
                        MysticTools.MOD_ID, "textures/models/armor/" + tierName + "_layer_" + layerNum + ".png");

                HumanoidArmorModel<AbstractClientPlayer> model = (slot == EquipmentSlot.LEGS) ? innerArmorModel : outerArmorModel;
                setArmorSlotVisibility(model,
                        slot == EquipmentSlot.HEAD,
                        slot == EquipmentSlot.CHEST,
                        slot == EquipmentSlot.LEGS,
                        slot == EquipmentSlot.FEET);

                if (armor.getTier() >= 4 && MysticArmorItem.hasPower(s)) {
                    VertexConsumer portalBuf = buffers.getBuffer(RenderType.endPortal());
                    float hue = (now % 4500L) / 4500.0F;
                    int rainbowTint = 0xFF000000 | (Color.HSBtoRGB(hue, 0.85F, 1.0F) & 0x00FFFFFF);
                    model.renderToBuffer(poseStack, portalBuf, 0xF000F0, OverlayTexture.NO_OVERLAY, rainbowTint);
                }

                VertexConsumer armorBuf = buffers.getBuffer(RenderType.armorCutoutNoCull(tex));
                model.renderToBuffer(poseStack, armorBuf, event.getPackedLight(), OverlayTexture.NO_OVERLAY, 0xFFFFFFFF);
            }

            poseStack.popPose();
        }


        // 2. Draconic-Style Tier-Colored 3D Energy Shield (Aligned 1:1 with Outer Armor Shell—no joint drift!)
        if (!ModClientConfig.SHOW_ENERGY_SHIELD.get()) return;
        if (player != mc.player || MysticShieldHelper.clientMaxShield <= 0.0F || MysticShieldHelper.clientCurrentShield <= 0.0F) return;

        int chestTier = 1;
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (chest.getItem() instanceof MysticArmorItem a) {
            chestTier = a.getTier();
        }

        int baseRgb = MysticArmorHudRenderer.getTierShieldRgb(chestTier, now);
        int r = FastColor.ARGB32.red(baseRgb);
        int g = FastColor.ARGB32.green(baseRgb);
        int b = FastColor.ARGB32.blue(baseRgb);
        int alpha = MysticShieldHelper.clientHitFlashTicks > 0 ? 110 : 42;
        int shieldArgb = FastColor.ARGB32.color(alpha, r, g, b);

        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - bodyYaw));
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);
// PLAYER_OUTER_ARMOR is already inflated +1.0px around every limb pivot cleanly!
        setArmorSlotVisibility(outerArmorModel, true, true, true, true);
        VertexConsumer shieldBuf = buffers.getBuffer(SHIELD_SHELL_TYPE);
        outerArmorModel.renderToBuffer(poseStack, shieldBuf, 0xF000F0, OverlayTexture.NO_OVERLAY, shieldArgb);
        poseStack.popPose();
    }
    private static boolean isVisibleCelestial(ItemStack stack) {
        return stack.getItem() instanceof MysticArmorItem a
                && a.getTier() >= 4
                && MysticArmorItem.hasPower(stack)
                && !MysticArmorItem.isArmorModelHidden(stack);
    }
    private static void setArmorSlotVisibility(HumanoidArmorModel<?> model, boolean head, boolean chest, boolean legs, boolean feet) {
        model.setAllVisible(false);
        model.head.visible = head;
        model.hat.visible = head;
        model.body.visible = chest || legs;
        model.rightArm.visible = chest;
        model.leftArm.visible = chest;
        model.rightLeg.visible = legs || feet;
        model.leftLeg.visible = legs || feet;
    }
    private static void renderCelestialArmorGeometry(PoseStack poseStack, VertexConsumer consumer,
                                                     Player player, int color) {
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack legs = player.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack feet = player.getItemBySlot(EquipmentSlot.FEET);
        boolean showHead = isVisibleCelestial(head);
        boolean showChest = isVisibleCelestial(chest);
        boolean showLegs = isVisibleCelestial(legs);
        boolean showFeet = isVisibleCelestial(feet);
        if (showHead || showChest || showFeet) {
            setArmorSlotVisibility(outerArmorModel, showHead, showChest, false, showFeet);
            outerArmorModel.renderToBuffer(poseStack, consumer, 0xF000F0, OverlayTexture.NO_OVERLAY, color);
        }
        if (showLegs) {
            setArmorSlotVisibility(innerArmorModel, false, false, true, false);
            innerArmorModel.renderToBuffer(poseStack, consumer, 0xF000F0, OverlayTexture.NO_OVERLAY, color);
        }
    }
}