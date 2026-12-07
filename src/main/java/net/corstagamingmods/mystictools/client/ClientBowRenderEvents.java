package net.corstagamingmods.mystictools.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.weapons.ranged.CustomBowItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderHandEvent;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class ClientBowRenderEvents {

    @SubscribeEvent
    public static void onRenderHand(RenderHandEvent event) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || !player.isUsingItem()) {
            return;
        }

        ItemStack stack = event.getItemStack();
        if (!(stack.getItem() instanceof CustomBowItem customBow) || player.getUseItem() != stack) {
            return;
        }

        int drawTicks = customBow.getDrawTicks();
        if (drawTicks == 20) {
            return; // Already matches vanilla 20-tick animation
        }

        float partialTicks = event.getPartialTick();
        float ticksUsed = (float) stack.getUseDuration(player) - ((float) player.getUseItemRemainingTicks() - partialTicks + 1.0F);

        // Calculate what vanilla did vs. what our custom drawTicks should be
        float vanillaProgress = Math.min(1.0F, (ticksUsed / 20.0F * (ticksUsed / 20.0F) + (ticksUsed / 20.0F) * 2.0F) / 3.0F);
        float rawCustom = ticksUsed / (float) drawTicks;
        float customProgress = Math.min(1.0F, (rawCustom * rawCustom + rawCustom * 2.0F) / 3.0F);

        float diff = customProgress - vanillaProgress;
        if (Math.abs(diff) > 0.001F) {
            PoseStack poseStack = event.getPoseStack();
            int armSign = (event.getHand() == net.minecraft.world.InteractionHand.MAIN_HAND
                    ? player.getMainArm()
                    : player.getMainArm().getOpposite()) == HumanoidArm.RIGHT ? 1 : -1;

            // Adjust first-person pull-back depth and subtle full-charge quiver to match custom drawTicks
            poseStack.translate(armSign * -0.04F * diff, 0.02F * diff, 0.12F * diff);
            if (customProgress >= 1.0F && vanillaProgress < 1.0F) {
                float shake = Mth.sin((ticksUsed - 0.1F) * 1.3F) * 0.005F;
                poseStack.translate(0.0F, shake, 0.0F);
            }
        }
    }
}
