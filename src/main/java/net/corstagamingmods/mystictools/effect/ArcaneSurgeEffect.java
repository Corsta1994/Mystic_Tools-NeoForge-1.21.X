package net.corstagamingmods.mystictools.effect;

import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

import java.util.List;

public class ArcaneSurgeEffect extends MobEffect {

    public ArcaneSurgeEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xE879F9);
        this.addAttributeModifier(
                Attributes.MOVEMENT_SPEED,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "arcane_surge_speed"),
                0.20,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
        this.addAttributeModifier(
                Attributes.ATTACK_SPEED,
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "arcane_surge_haste"),
                0.15,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.level().isClientSide()) return true;

        int levelMult = amplifier + 1;

        // 1. Passive Regeneration (every 30 ticks)
        if (entity.tickCount % 30 == 0 && Float.compare(entity.getHealth(), entity.getMaxHealth()) != 0) {
            entity.heal(1.0F * levelMult);
        }

        // 2. Purge harmful debuffs
        if (entity.tickCount % 20 == 0) {
            entity.removeEffect(MobEffects.POISON);
            entity.removeEffect(MobEffects.WITHER);
            entity.removeEffect(MobEffects.DARKNESS);
            entity.removeEffect(MobEffects.WEAKNESS);
            entity.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
        }

        if (entity instanceof Player player) {
            // 3. Passively recharge FE items in inventory, armor & offhand
            int fePerTick = 50 * levelMult;
            for (int i = 0; i != player.getInventory().getContainerSize(); i++) {
                ItemStack stack = player.getInventory().getItem(i);
                if (stack.isEmpty()) continue;
                IEnergyStorage energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
                if (energy != null && energy.canReceive() && energy.getEnergyStored() != energy.getMaxEnergyStored()) {
                    energy.receiveEnergy(fePerTick, false);
                    break;
                }
            }

            // 4. Pull nearby XP orbs within 8 blocks directly to the player
            if (player.tickCount % 5 == 0) {
                List<ExperienceOrb> orbs = player.level().getEntitiesOfClass(
                        ExperienceOrb.class, player.getBoundingBox().inflate(8.0));
                for (ExperienceOrb orb : orbs) {
                    if (orb.isAlive()) {
                        orb.setPos(player.getX(), player.getY() + 0.5, player.getZ());
                    }
                }
            }
        }
        return true;
    }
}
