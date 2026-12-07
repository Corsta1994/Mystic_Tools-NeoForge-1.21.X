package net.corstagamingmods.mystictools.item.tool;

import net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool;
import net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class MysticCombatWeapons {

    // --- 1. Sword (Supports Arcane Cleave AoE & Thunderbolt) ---
    public static class MysticSwordItem extends SwordItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        private final DoubleSupplier cfgDamage;

        public MysticSwordItem(Tier tier, int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots,
                               DoubleSupplier cfgDamage, Properties props) {
            super(tier, props.stacksTo(1).fireResistant().attributes(
                    SwordItem.createAttributes(tier, tierNum * 8.0F, -2.2F)));
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
            this.cfgDamage = cfgDamage;
        }

        @Override
        public net.minecraft.world.item.component.ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
            int sharpMods = MysticToolHelper.countModule(stack, ToolModuleType.SHARPNESS_POWER);
            int overclock = MysticToolHelper.countModule(stack, ToolModuleType.OVERCLOCK_EFFICIENCY);
            double dmg = MysticToolHelper.hasPower(stack)
                    ? cfgDamage.getAsDouble() * (1.0 + 0.25 * sharpMods)
                    : 1.0;
            double spd = -2.2 + (0.25 * overclock);
            return SwordItem.createAttributes(getTier(), (float) dmg, (float) spd);
        }


        @Override public int getToolTier() { return tierNum; }
        @Override public long getBaseCapacity() { return cap.getAsLong(); }
        @Override public long getMaxTransfer() { return xfer.getAsLong(); }
        @Override public int getBaseUpgradeSlots() { return slots.getAsInt(); }
        @Override public boolean isDamageable(ItemStack stack) { return false; }
        @Override public boolean isBarVisible(ItemStack stack) { return true; }
        @Override public int getBarWidth(ItemStack stack) { return MysticToolHelper.getBarWidth(stack); }
        @Override public int getBarColor(ItemStack stack) { return MysticToolHelper.getBarColor(tierNum); }

        @Override
        public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
            if (!attacker.level().isClientSide() && MysticToolHelper.hasPower(stack)) {
                int sharpMods = MysticToolHelper.countModule(stack, ToolModuleType.SHARPNESS_POWER);
                float baseDmg = (float) cfgDamage.getAsDouble() * (1.0F + 0.25F * sharpMods);
                MysticToolHelper.consumeEnergy(stack, 50L);

                if (MysticToolHelper.hasModule(stack, ToolModuleType.CLEAVE_LOOTING) && MysticToolHelper.consumeEnergy(stack, 120L)) {
                    AABB box = target.getBoundingBox().inflate(2.5 + tierNum * 0.5);
                    for (LivingEntity nearby : attacker.level().getEntitiesOfClass(LivingEntity.class, box)) {
                        if (nearby != attacker && nearby != target && nearby.isAlive()) {
                            nearby.hurt(attacker.damageSources().magic(), baseDmg * 0.65F);
                        }
                    }
                    if (attacker.level() instanceof ServerLevel sl) {
                        sl.sendParticles(ParticleTypes.SWEEP_ATTACK, target.getX(), target.getY() + 1.0, target.getZ(), 3, 0.4, 0.2, 0.4, 0.0);
                    }
                }

                if (MysticToolHelper.hasModule(stack, ToolModuleType.THUNDER_RIPTIDE) && MysticToolHelper.consumeEnergy(stack, 250L)) {
                    if (attacker.level() instanceof ServerLevel sl) {
                        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(sl);
                        if (bolt != null) {
                            bolt.moveTo(target.getX(), target.getY(), target.getZ());
                            bolt.setVisualOnly(false);
                            sl.addFreshEntity(bolt);
                        }
                    }
                }
            }
            return true;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }

    // --- 2. Mace (Heavy Smash + Right-Click FE Wind/Gravity Slam!) ---
    public static class MysticMaceItem extends MaceItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        private final DoubleSupplier cfgDamage;

        public MysticMaceItem(int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots,
                              DoubleSupplier cfgDamage, Properties props) {
            super(props.stacksTo(1).fireResistant().attributes(MaceItem.createAttributes()));
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
            this.cfgDamage = cfgDamage;
        }

        @Override public int getToolTier() { return tierNum; }
        @Override public long getBaseCapacity() { return cap.getAsLong(); }
        @Override public long getMaxTransfer() { return xfer.getAsLong(); }
        @Override public int getBaseUpgradeSlots() { return slots.getAsInt(); }
        @Override public boolean isDamageable(ItemStack stack) { return false; }
        @Override public boolean isBarVisible(ItemStack stack) { return true; }
        @Override public int getBarWidth(ItemStack stack) { return MysticToolHelper.getBarWidth(stack); }
        @Override public int getBarColor(ItemStack stack) { return MysticToolHelper.getBarColor(tierNum); }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (MysticToolHelper.consumeEnergy(stack, 400L)) {
                if (!level.isClientSide() && level instanceof ServerLevel sl) {
                    double radius = 3.5 + tierNum;
                    float dmg = (float) cfgDamage.getAsDouble() * (1.2F + 0.25F * MysticToolHelper.countModule(stack, ToolModuleType.SHARPNESS_POWER));
                    for (LivingEntity e : sl.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(radius))) {
                        if (e != player && e.isAlive()) {
                            e.hurt(player.damageSources().playerAttack(player), dmg);
                            Vec3 push = e.position().subtract(player.position()).normalize().scale(1.1);
                            e.push(push.x, 0.55, push.z);
                        }
                    }
                    sl.sendParticles(ParticleTypes.EXPLOSION_EMITTER, player.getX(), player.getY() + 0.5, player.getZ(), 1, 0, 0, 0, 0);
                    sl.playSound(null, player.blockPosition(), SoundEvents.MACE_SMASH_GROUND_HEAVY, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
                player.getCooldowns().addCooldown(this, Math.max(10, 30 - tierNum * 4));
                return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
            }
            return InteractionResultHolder.pass(stack);
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }

    // --- 3. Trident (FE-Powered Auto-Return & Riptide Dash) ---
    public static class MysticTridentItem extends TridentItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;

        public MysticTridentItem(int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots, Properties props) {
            super(props.stacksTo(1).fireResistant().attributes(TridentItem.createAttributes()));
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
        }

        @Override public int getToolTier() { return tierNum; }
        @Override public long getBaseCapacity() { return cap.getAsLong(); }
        @Override public long getMaxTransfer() { return xfer.getAsLong(); }
        @Override public int getBaseUpgradeSlots() { return slots.getAsInt(); }
        @Override public boolean isDamageable(ItemStack stack) { return false; }
        @Override public boolean isBarVisible(ItemStack stack) { return true; }
        @Override public int getBarWidth(ItemStack stack) { return MysticToolHelper.getBarWidth(stack); }
        @Override public int getBarColor(ItemStack stack) { return MysticToolHelper.getBarColor(tierNum); }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!MysticToolHelper.hasPower(stack)) return InteractionResultHolder.fail(stack);

            // Riptide FE Dash when Thunderbolt & Riptide module is installed (works in water, rain, or mid-air!)
            if (MysticToolHelper.hasModule(stack, ToolModuleType.THUNDER_RIPTIDE) && player.isShiftKeyDown()) {
                if (MysticToolHelper.consumeEnergy(stack, 300L)) {
                    Vec3 look = player.getLookAngle().scale(1.6 + tierNum * 0.35);
                    player.setDeltaMovement(look);
                    player.hurtMarked = true;
                    level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_3.value(), SoundSource.PLAYERS, 1.0F, 1.1F);
                    player.getCooldowns().addCooldown(this, 15);
                    return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                }
            }
            return super.use(level, player, hand);
        }
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }
    // --- 4. Crossbow (FE-Powered Instant Load & Multi-Volley) ---
    public static class MysticCrossbowItem extends CrossbowItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        public MysticCrossbowItem(int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots, Properties props) {
            super(props.stacksTo(1).fireResistant());
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
        }
        @Override public int getToolTier() { return tierNum; }
        @Override public long getBaseCapacity() { return cap.getAsLong(); }
        @Override public long getMaxTransfer() { return xfer.getAsLong(); }
        @Override public int getBaseUpgradeSlots() { return slots.getAsInt(); }
        @Override public boolean isDamageable(ItemStack stack) { return false; }
        @Override public boolean isBarVisible(ItemStack stack) { return true; }
        @Override public int getBarWidth(ItemStack stack) { return MysticToolHelper.getBarWidth(stack); }
        @Override public int getBarColor(ItemStack stack) { return MysticToolHelper.getBarColor(tierNum); }
        @Override
        public int getUseDuration(ItemStack stack, LivingEntity entity) {
            int overclock = MysticToolHelper.countModule(stack, ToolModuleType.OVERCLOCK_EFFICIENCY);
            return Math.max(4, (22 - tierNum * 3) - overclock * 3);
        }
        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!isCharged(stack)
                    && player.getProjectile(stack).isEmpty()
                    && MysticToolHelper.hasModule(stack, ToolModuleType.INFINITY_VOLLEY)
                    && MysticToolHelper.hasPower(stack)) {
                player.startUsingItem(hand);
                return InteractionResultHolder.consume(stack);
            }
            return super.use(level, player, hand);
        }

        @Override
        public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
            int used = this.getUseDuration(stack, entity) - timeLeft;
            if (!isCharged(stack)
                    && used >= getChargeDuration(stack, entity)
                    && entity instanceof Player player
                    && player.getProjectile(stack).isEmpty()
                    && MysticToolHelper.hasModule(stack, ToolModuleType.INFINITY_VOLLEY)
                    && MysticToolHelper.consumeEnergy(stack, 200L)) {
                ItemStack virtualArrow = new ItemStack(Items.ARROW);
                virtualArrow.set(net.minecraft.core.component.DataComponents.INTANGIBLE_PROJECTILE, net.minecraft.util.Unit.INSTANCE);
                stack.set(net.minecraft.core.component.DataComponents.CHARGED_PROJECTILES,
                        net.minecraft.world.item.component.ChargedProjectiles.of(virtualArrow));
                level.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.CROSSBOW_LOADING_END.value(), SoundSource.PLAYERS, 1.0F, 1.0F);
                return;
            }
            if (!isCharged(stack) && used >= getChargeDuration(stack, entity)) {
                MysticToolHelper.consumeEnergy(stack, 150L);
            }
            super.releaseUsing(stack, level, entity, timeLeft);
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }
}