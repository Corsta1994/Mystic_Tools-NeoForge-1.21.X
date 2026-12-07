package net.corstagamingmods.mystictools.item.weapons.ranged;

import net.corstagamingmods.mystictools.config.ToolsConfig;
import net.corstagamingmods.mystictools.util.ModTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Unit;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.EventHooks;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;

public class CustomBowItem extends BowItem {
    public static final String GRAVITY_MULT_TAG = "mystictools:arrow_gravity_mult";

    private final DoubleSupplier damageMultiplier;
    private final IntSupplier drawTicks;
    private final DoubleSupplier gravityMultiplier;
    private final DoubleSupplier zoomFactor;
    private final BooleanSupplier infiniteAmmo;
    private final float baseVelocity;
    private final BooleanSupplier consumeSpecialArrows;

    public CustomBowItem(
            Properties properties,
            DoubleSupplier damageMultiplier,
            IntSupplier drawTicks,
            DoubleSupplier gravityMultiplier,
            DoubleSupplier zoomFactor,
            BooleanSupplier infiniteAmmo,
            BooleanSupplier consumeSpecialArrows,
            float baseVelocity
    ) {
        super(properties);
        this.damageMultiplier = damageMultiplier;
        this.drawTicks = drawTicks;
        this.gravityMultiplier = gravityMultiplier;
        this.zoomFactor = zoomFactor;
        this.infiniteAmmo = infiniteAmmo;
        this.consumeSpecialArrows = consumeSpecialArrows;
        this.baseVelocity = baseVelocity;
    }

    public float getZoomFactor() {
        return (float) zoomFactor.getAsDouble();
    }

    public boolean hasInfiniteAmmo() {
        return infiniteAmmo.getAsBoolean();
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack bowStack = player.getItemInHand(hand);
        boolean hasAmmo = !player.getProjectile(bowStack).isEmpty() || infiniteAmmo.getAsBoolean();

        InteractionResultHolder<ItemStack> ret = EventHooks.onArrowNock(bowStack, level, player, hand, hasAmmo);
        if (ret != null) {
            return ret;
        }

        if (!player.hasInfiniteMaterials() && !hasAmmo) {
            return InteractionResultHolder.fail(bowStack);
        }

        player.startUsingItem(hand);
        return InteractionResultHolder.consume(bowStack);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
        if (!(entityLiving instanceof Player player)) {
            return;
        }

        boolean isInfinite = infiniteAmmo.getAsBoolean() || player.hasInfiniteMaterials();
        ItemStack ammo = player.getProjectile(stack);

        // Supply a default arrow if inventory has none and infiniteAmmo is enabled
        if (ammo.isEmpty() && isInfinite) {
            ammo = new ItemStack(Items.ARROW);
        }

        if (ammo.isEmpty()) {
            return;
        }

        int charge = this.getUseDuration(stack, entityLiving) - timeLeft;
        charge = EventHooks.onArrowLoose(stack, level, player, charge, true);
        if (charge < 0) {
            return;
        }

        float power = getCustomPowerForTime(charge);
        if ((double) power < 0.1) {
            return;
        }

        String ammoId = BuiltInRegistries.ITEM.getKey(ammo.getItem()).toString();

        boolean isPotionBlacklisted = false;
        boolean isPotionWhitelisted = false;

        PotionContents potionContents = ammo.get(DataComponents.POTION_CONTENTS);
        if (potionContents != null && potionContents.potion().isPresent()) {
            Holder<Potion> potionHolder = potionContents.potion().get();
            String potionId = potionHolder.unwrapKey()
                    .map(key -> key.location().toString())
                    .orElse(null);

            isPotionBlacklisted = potionHolder.is(ModTags.Potions.INFINITE_POTIONS_BLACKLIST)
                    || (potionId != null && ToolsConfig.INFINITE_POTIONS_BLACKLIST.get().contains(potionId));

            isPotionWhitelisted = potionHolder.is(ModTags.Potions.INFINITE_POTIONS_WHITELIST)
                    || (potionId != null && ToolsConfig.INFINITE_POTIONS_WHITELIST.get().contains(potionId));
        }

        boolean isItemBlacklisted = ammo.is(ModTags.Items.INFINITE_ARROWS_BLACKLIST)
                || ToolsConfig.INFINITE_ARROWS_BLACKLIST.get().contains(ammoId);
        boolean isItemWhitelisted = ammo.is(ModTags.Items.INFINITE_ARROWS_WHITELIST)
                || ToolsConfig.INFINITE_ARROWS_WHITELIST.get().contains(ammoId);

        boolean shouldConsume;
        if (player.hasInfiniteMaterials()) {
            shouldConsume = false;
        } else if (!infiniteAmmo.getAsBoolean()) {
            shouldConsume = true;
        } else if (isPotionBlacklisted) {
            shouldConsume = true;
        } else if (isPotionWhitelisted) {
            shouldConsume = false;
        } else if (isItemBlacklisted) {
            shouldConsume = true;
        } else if (isItemWhitelisted) {
            shouldConsume = false;
        } else {
            shouldConsume = consumeSpecialArrows.getAsBoolean();
        }

        List<ItemStack> projectiles;
        if (!shouldConsume) {
            ItemStack virtualArrow = ammo.copyWithCount(1);
            virtualArrow.set(DataComponents.INTANGIBLE_PROJECTILE, Unit.INSTANCE);
            projectiles = List.of(virtualArrow);
        } else {
            projectiles = draw(stack, ammo, player);
        }

        if (level instanceof ServerLevel serverLevel && !projectiles.isEmpty()) {
            this.shoot(
                    serverLevel,
                    player,
                    player.getUsedItemHand(),
                    stack,
                    projectiles,
                    power * baseVelocity,
                    1.0F,
                    power == 1.0F,
                    null
            );
        }

        level.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.ARROW_SHOOT,
                SoundSource.PLAYERS,
                1.0F,
                1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + power * 0.5F
        );
        player.awardStat(Stats.ITEM_USED.get(this));
    }

    @Override
    public AbstractArrow customArrow(AbstractArrow arrow, ItemStack projectileStack, ItemStack weaponStack) {
        AbstractArrow modifiedArrow = super.customArrow(arrow, projectileStack, weaponStack);

        // 1. Apply configurable damage multiplier
        modifiedArrow.setBaseDamage(modifiedArrow.getBaseDamage() * damageMultiplier.getAsDouble());

        // 2. Store configurable gravity multiplier on the arrow
        double gravMult = gravityMultiplier.getAsDouble();
        if (gravMult <= 0.0) {
            modifiedArrow.setNoGravity(true);
        } else if (gravMult != 1.0) {
            modifiedArrow.getPersistentData().putDouble(GRAVITY_MULT_TAG, gravMult);
        }
        return modifiedArrow;
    }

    public float getCustomPowerForTime(int charge) {
        float maxTicks = Math.max(1.0F, (float) drawTicks.getAsInt());
        float f = (float) charge / maxTicks;
        f = (f * f + f * 2.0F) / 3.0F;
        return Math.min(f, 1.0F);
    }

    public int getDrawTicks() {
        return Math.max(1, drawTicks.getAsInt());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        double dmg = damageMultiplier.getAsDouble();
        if (dmg != 1.0) {
            int pct = (int) Math.round((dmg - 1.0) * 100);
            tooltipComponents.add(Component.literal((pct > 0 ? "+" : "") + pct + "% Arrow Damage")
                    .withStyle(ChatFormatting.DARK_GREEN));
        }

        int ticks = drawTicks.getAsInt();
        if (ticks != 20) {
            double seconds = ticks / 20.0;
            tooltipComponents.add(Component.literal(String.format("Draw Time: %.2fs", seconds))
                    .withStyle(ChatFormatting.AQUA));
        }

        double grav = gravityMultiplier.getAsDouble();
        if (grav != 1.0) {
            int dropPct = (int) Math.round((1.0 - grav) * 100);
            tooltipComponents.add(Component.literal((dropPct > 0 ? "-" + dropPct : "+" + Math.abs(dropPct)) + "% Arrow Drop")
                    .withStyle(ChatFormatting.YELLOW));
        }

        if (infiniteAmmo.getAsBoolean()) {
            tooltipComponents.add(Component.literal("Infinite Arrows")
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
        }

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
    public static class CelestialBowItem extends CustomBowItem implements net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool {
        public CelestialBowItem(Properties props) {
            super(props.stacksTo(1).fireResistant().rarity(net.minecraft.world.item.Rarity.EPIC),
                    ToolsConfig.CELESTIAL_BOW_DAMAGE::get,
                    ToolsConfig.CELESTIAL_BOW_DRAW_TICKS::get,
                    ToolsConfig.CELESTIAL_BOW_GRAVITY::get,
                    ToolsConfig.CELESTIAL_BOW_ZOOM::get,
                    ToolsConfig.CELESTIAL_BOW_INFINITE_AMMO::get,
                    ToolsConfig.CELESTIAL_BOW_CONSUME_SPECIAL_ARROWS::get,
                    4.4F);
        }

        @Override public int getToolTier() { return 4; }
        @Override public long getBaseCapacity() { return ToolsConfig.TOOL_T4_CAPACITY.get(); }
        @Override public long getMaxTransfer() { return ToolsConfig.TOOL_T4_TRANSFER.get(); }
        @Override public int getBaseUpgradeSlots() { return ToolsConfig.TOOL_T4_SLOTS.get(); }
        @Override public boolean isDamageable(ItemStack stack) { return false; }
        @Override public boolean isBarVisible(ItemStack stack) { return true; }
        @Override public int getBarWidth(ItemStack stack) { return net.corstagamingmods.mystictools.item.tool.MysticToolHelper.getBarWidth(stack); }
        @Override public int getBarColor(ItemStack stack) { return net.corstagamingmods.mystictools.item.tool.MysticToolHelper.getBarColor(4); }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, java.util.List<net.minecraft.network.chat.Component> tooltip, net.minecraft.world.item.TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            net.corstagamingmods.mystictools.item.tool.MysticToolHelper.appendToolTooltip(stack, 4, tooltip);
        }
    }

}
