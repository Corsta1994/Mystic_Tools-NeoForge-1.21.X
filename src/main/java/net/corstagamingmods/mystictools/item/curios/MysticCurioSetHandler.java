package net.corstagamingmods.mystictools.item.curios;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

import java.util.Optional;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class MysticCurioSetHandler {

    public static Optional<ItemStack> findEquipped(Player player, Item item) {
        if (item == null) return Optional.empty();
        return CuriosApi.getCuriosInventory(player)
                .flatMap(inv -> inv.findFirstCurio(item))
                .map(SlotResult::stack);
    }

    /** Removes the 5x mid-air mining slowdown when flying with the Celestial Flight Charm */
    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        if (!player.onGround() && player.getAbilities().flying && CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM != null) {
            findEquipped(player, CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get()).ifPresent(charm -> {
                if (CelestialFlightCharmItem.isNoMiningPenalty(charm)) {
                    event.setNewSpeed(event.getOriginalSpeed() * 5.0F);
                }
            });
        }
    }

    /** Dragon's Soul Shield: prevents lethal damage by consuming FE from Dragon's Wrath Amulet (respects cooldown & /kill!) */
    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        // Never block /kill or admin bypass-invulnerability damage!
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY)) return;
        if (CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET == null) return;

        var amuletItem = CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get();
        if (player.getCooldowns().isOnCooldown(amuletItem)) return;

        findEquipped(player, amuletItem).ifPresent(amulet -> {
            if (DragonsWrathAmuletItem.isSoulShieldEnabled(amulet)
                    && player.getHealth() - event.getAmount() <= 1.0F) {
                long cost = CuriosAndUtilityConfig.DRAGONS_WRATH_SHOCKWAVE_FE_COST.get() * 2L;
                long stored = DragonsWrathAmuletItem.getEnergyStored(amulet);
                if (stored >= cost) {
                    DragonsWrathAmuletItem.setEnergyStored(amulet, stored - cost);
                    int cooldown = Math.max(20, CuriosAndUtilityConfig.DRAGONS_WRATH_SHOCKWAVE_COOLDOWN_TICKS.get());
                    player.getCooldowns().addCooldown(amuletItem, cooldown);

                    event.setCanceled(true);
                    player.setHealth(Math.min(player.getMaxHealth(), 10.0F));
                    player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200, 3));
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 2));
                    player.level().playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 0.8F, 1.2F);
                    player.displayClientMessage(Component.literal("Dragon's Soul Shield absorbed lethal blow! (Cooldown: " + (cooldown / 20) + "s)")
                            .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD), true);
                }
            }
        });
    }


    /** Dragon's Wrath Shockwave: triggers when dropping below 35% HP */
    @SubscribeEvent
    public static void onPostDamage(LivingDamageEvent.Post event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        if (player.getHealth() > player.getMaxHealth() * 0.35F) return;
        if (CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET == null) return;

        findEquipped(player, CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get()).ifPresent(amulet -> {
            if (!DragonsWrathAmuletItem.isShockwaveEnabled(amulet)) return;
            if (player.getCooldowns().isOnCooldown(amulet.getItem())) return;

            long cost = CuriosAndUtilityConfig.DRAGONS_WRATH_SHOCKWAVE_FE_COST.get();
            long stored = DragonsWrathAmuletItem.getEnergyStored(amulet);
            if (stored < cost) return;

            DragonsWrathAmuletItem.setEnergyStored(amulet, stored - cost);
            player.getCooldowns().addCooldown(amulet.getItem(), CuriosAndUtilityConfig.DRAGONS_WRATH_SHOCKWAVE_COOLDOWN_TICKS.get());

            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200, 3));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 120, 2));

            if (player.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.DRAGON_BREATH,
                        player.getX(), player.getY() + 1.0, player.getZ(),
                        60, 2.5, 1.0, 2.5, 0.08);
                serverLevel.playSound(null, player.blockPosition(), SoundEvents.ENDER_DRAGON_GROWL, SoundSource.PLAYERS, 0.8F, 1.1F);

                AABB area = player.getBoundingBox().inflate(7.0D);
                for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, area, e -> e != player && e.isAlive())) {
                    double dx = target.getX() - player.getX();
                    double dz = target.getZ() - player.getZ();
                    target.knockback(2.2D, -dx, -dz);
                    target.hurt(player.damageSources().magic(), 14.0F);
                    target.igniteForSeconds(5);
                }
            }
        });
    }
}
