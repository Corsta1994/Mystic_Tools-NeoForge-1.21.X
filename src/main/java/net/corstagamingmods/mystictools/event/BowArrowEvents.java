package net.corstagamingmods.mystictools.event;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.weapons.ranged.CustomBowItem;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class BowArrowEvents {

    @SubscribeEvent
    public static void onArrowTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof AbstractArrow arrow)) {
            return;
        }

        // Public alternative to protected arrow.inGround
        if (arrow.onGround() || arrow.isNoGravity()) {
            return;
        }

        if (arrow.getPersistentData().contains(CustomBowItem.GRAVITY_MULT_TAG)) {
            double gravMult = arrow.getPersistentData().getDouble(CustomBowItem.GRAVITY_MULT_TAG);
            double defaultGravity = 0.05;
            double compensation = defaultGravity * (1.0 - gravMult);

            Vec3 motion = arrow.getDeltaMovement();
            arrow.setDeltaMovement(motion.x, motion.y + compensation, motion.z);
        }
    }
    @SubscribeEvent
    public static void onGetProjectile(net.neoforged.neoforge.event.entity.living.LivingGetProjectileEvent event) {
        if (event.getProjectileWeaponItemStack().getItem() instanceof CustomBowItem customBow) {
            if (customBow.hasInfiniteAmmo() && event.getProjectileItemStack().isEmpty()) {
                event.setProjectileItemStack(new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.ARROW));
            }
        }
    }
}

