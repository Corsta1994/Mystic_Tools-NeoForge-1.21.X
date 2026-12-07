package net.corstagamingmods.mystictools.event;

import net.corstagamingmods.mystictools.config.ToolsConfig;
import net.corstagamingmods.mystictools.util.ModTags;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber(modid = "mystictools")
public class ModEnchantmentEvents {

    public static final ResourceKey<Enchantment> XP_ENCHANTMENT = ResourceKey.create(
            Registries.ENCHANTMENT,
            ResourceLocation.fromNamespaceAndPath("mystictools", "experience_siphon")
    );

    private static final String COOLDOWN_TAG = "mystictools:xp_siphon_last_proc";

    @SubscribeEvent
    public static void onLivingDamagePost(LivingDamageEvent.Post event) {
        if (!(event.getEntity().level() instanceof ServerLevel serverLevel)) {
            return;
        }

        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) {
            return;
        }

        LivingEntity victim = event.getEntity();
        ResourceLocation victimId = BuiltInRegistries.ENTITY_TYPE.getKey(victim.getType());

        // 1. Blacklist always takes highest priority (Tag OR Config)
        boolean isBlacklisted = victim.getType().is(ModTags.Entities.EXPERIENCE_SIPHON_BLACKLIST)
                || ToolsConfig.ENTITY_BLACKLIST.get().contains(victimId.toString());
        if (isBlacklisted) {
            return;
        }

        // 2. Check Whitelist (Tag OR Config)
        boolean isWhitelisted = victim.getType().is(ModTags.Entities.EXPERIENCE_SIPHON_WHITELIST)
                || ToolsConfig.ENTITY_WHITELIST.get().contains(victimId.toString());

        // 3. If not whitelisted, enforce the passive mob restriction
        if (!isWhitelisted && !ToolsConfig.ALLOW_PASSIVE_MOBS.get() && !(victim instanceof Enemy)) {
            return;
        }

        // 4. Check Cooldown
        int cooldown = ToolsConfig.COOLDOWN_TICKS.get();
        long currentTime = serverLevel.getGameTime();
        if (cooldown > 0) {
            long lastProc = attacker.getPersistentData().getLong(COOLDOWN_TAG);
            if (currentTime - lastProc < cooldown) {
                return;
            }
        }

        // 5. Determine the weapon used (Projectile weapon vs. Melee weapon)
        boolean isProjectile = event.getSource().getDirectEntity() instanceof AbstractArrow;
        ItemStack weapon;

        if (isProjectile) {
            if (!ToolsConfig.ALLOW_RANGED_WEAPONS.get()) {
                return;
            }
            AbstractArrow projectile = (AbstractArrow) event.getSource().getDirectEntity();
            weapon = projectile.getWeaponItem();
            if (weapon == null || weapon.isEmpty()) {
                return;
            }
        } else {
            weapon = attacker.getMainHandItem();
        }

        Holder<Enchantment> enchantHolder = serverLevel.registryAccess()
                .registryOrThrow(Registries.ENCHANTMENT)
                .getHolderOrThrow(XP_ENCHANTMENT);

        int level = EnchantmentHelper.getItemEnchantmentLevel(enchantHolder, weapon);
        if (level <= 0) {
            return;
        }

        // 6. Roll Random Chance & Update Cooldown Timestamp
        double chance = ToolsConfig.BASE_CHANCE.get() + ((level - 1) * ToolsConfig.CHANCE_PER_LEVEL.get());
        if (attacker.getRandom().nextDouble() >= chance) {
            return;
        }

        if (cooldown > 0) {
            attacker.getPersistentData().putLong(COOLDOWN_TAG, currentTime);
        }

        // 7. Calculate and Spawn XP (applying ranged multiplier if triggered by a projectile)
        double damage = ToolsConfig.USE_ACTUAL_DAMAGE.get()
                ? event.getNewDamage()
                : attacker.getAttributeValue(Attributes.ATTACK_DAMAGE);

        double multiplier = ToolsConfig.DAMAGE_TO_XP_MULTIPLIER.get();
        if (isProjectile) {
            multiplier *= ToolsConfig.RANGED_XP_MULTIPLIER.get();
        }

        int calculatedXp = (int) Math.round(damage * multiplier);
        int finalXp = Math.max(ToolsConfig.MIN_XP_AMOUNT.get(), calculatedXp);

        ExperienceOrb.award(serverLevel, victim.position(), finalXp);

        // 8. Play Visual and Sound Effects
        if (ToolsConfig.PLAY_EFFECTS.get()) {
            serverLevel.sendParticles(
                    ParticleTypes.ENCHANT,
                    victim.getX(),
                    victim.getY() + (victim.getBbHeight() * 0.5),
                    victim.getZ(),
                    15,   // particle count
                    0.35, // X spread
                    0.35, // Y spread
                    0.35, // Z spread
                    0.2   // speed
            );

            serverLevel.playSound(
                    null,
                    victim.blockPosition(),
                    SoundEvents.EXPERIENCE_ORB_PICKUP,
                    SoundSource.PLAYERS,
                    0.6f,
                    1.2f + (attacker.getRandom().nextFloat() * 0.3f) // slight pitch variation
            );
        }
    }
}
