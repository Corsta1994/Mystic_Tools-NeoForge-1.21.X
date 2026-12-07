package net.corstagamingmods.mystictools.item.tool;

import net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool;
import net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class MysticHarvestTools {

    public static float computeMiningSpeed(ItemStack stack, float baseTierSpeed, DoubleSupplier cfgSpeed, boolean effective) {
        if (!effective) return 1.0F;
        if (!MysticToolHelper.hasPower(stack)) return 1.5F;
        float speed = (float) Math.max(baseTierSpeed, cfgSpeed.getAsDouble());
        int overclock = MysticToolHelper.countModule(stack, ToolModuleType.OVERCLOCK_EFFICIENCY);
        return speed * (1.0F + 0.35F * overclock);
    }

    // --- 1. Pickaxe (Enforces Custom Tier for Mystic Ore!) ---
    public static class MysticPickaxeItem extends PickaxeItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        private final DoubleSupplier cfgDamage;
        private final DoubleSupplier cfgSpeed;

        public MysticPickaxeItem(Tier tier, int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots,
                                 DoubleSupplier cfgDamage, DoubleSupplier cfgSpeed, Properties props) {
            super(tier, props.stacksTo(1).fireResistant().attributes(
                    PickaxeItem.createAttributes(tier, tierNum * 5.0F, -2.8F)));
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
            this.cfgDamage = cfgDamage;
            this.cfgSpeed = cfgSpeed;
        }

        @Override
        public net.minecraft.world.item.component.ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
            double dmg = MysticToolHelper.hasPower(stack) ? Math.max(1.0, cfgDamage.getAsDouble() - 3.0) : 1.0;
            return PickaxeItem.createAttributes(getTier(), (float) dmg, -2.8F);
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
        public float getDestroySpeed(ItemStack stack, BlockState state) {
            boolean eff = state.is(BlockTags.MINEABLE_WITH_PICKAXE);
            return computeMiningSpeed(stack, super.getDestroySpeed(stack, state), cfgSpeed, eff);
        }

        @Override
        public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
            if (!level.isClientSide() && state.getDestroySpeed(level, pos) > 0.0F) {
                MysticToolHelper.consumeEnergy(stack, 25L);
            }
            return true;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }

    // --- 2. Axe ---
    public static class MysticAxeItem extends AxeItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        private final DoubleSupplier cfgDamage;
        private final DoubleSupplier cfgSpeed;

        public MysticAxeItem(Tier tier, int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots,
                             DoubleSupplier cfgDamage, DoubleSupplier cfgSpeed, Properties props) {
            super(tier, props.stacksTo(1).fireResistant().attributes(
                    AxeItem.createAttributes(tier, tierNum * 6.0F, -3.0F)));
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
            this.cfgDamage = cfgDamage;
            this.cfgSpeed = cfgSpeed;
        }

        @Override
        public net.minecraft.world.item.component.ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
            int sharpMods = MysticToolHelper.countModule(stack, ToolModuleType.SHARPNESS_POWER);
            int overclock = MysticToolHelper.countModule(stack, ToolModuleType.OVERCLOCK_EFFICIENCY);
            double dmg = MysticToolHelper.hasPower(stack)
                    ? (cfgDamage.getAsDouble() + 2.0) * (1.0 + 0.25 * sharpMods)
                    : 1.0;
            double spd = -3.0 + (0.20 * overclock);
            return AxeItem.createAttributes(getTier(), (float) dmg, (float) spd);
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
        public float getDestroySpeed(ItemStack stack, BlockState state) {
            boolean eff = state.is(BlockTags.MINEABLE_WITH_AXE);
            return computeMiningSpeed(stack, super.getDestroySpeed(stack, state), cfgSpeed, eff);
        }

        @Override
        public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
            if (!level.isClientSide() && state.getDestroySpeed(level, pos) > 0.0F) {
                MysticToolHelper.consumeEnergy(stack, 25L);
            }
            return true;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }

    // --- 3. Shovel ---
    public static class MysticShovelItem extends ShovelItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        private final DoubleSupplier cfgDamage;
        private final DoubleSupplier cfgSpeed;

        public MysticShovelItem(Tier tier, int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots,
                                DoubleSupplier cfgDamage, DoubleSupplier cfgSpeed, Properties props) {
            super(tier, props.stacksTo(1).fireResistant().attributes(
                    ShovelItem.createAttributes(tier, tierNum * 4.0F, -3.0F)));
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
            this.cfgDamage = cfgDamage;
            this.cfgSpeed = cfgSpeed;
        }

        @Override
        public net.minecraft.world.item.component.ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
            double dmg = MysticToolHelper.hasPower(stack) ? Math.max(1.0, cfgDamage.getAsDouble() - 3.5) : 1.0;
            return ShovelItem.createAttributes(getTier(), (float) dmg, -3.0F);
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
        public float getDestroySpeed(ItemStack stack, BlockState state) {
            boolean eff = state.is(BlockTags.MINEABLE_WITH_SHOVEL);
            return computeMiningSpeed(stack, super.getDestroySpeed(stack, state), cfgSpeed, eff);
        }

        @Override
        public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
            if (!level.isClientSide() && state.getDestroySpeed(level, pos) > 0.0F) {
                MysticToolHelper.consumeEnergy(stack, 20L);
            }
            return true;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }

    // --- 4. Hoe (Supports Wide Tilling & Replanting!) ---
    public static class MysticHoeItem extends HoeItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        private final DoubleSupplier cfgSpeed;

        public MysticHoeItem(Tier tier, int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots,
                             DoubleSupplier cfgSpeed, Properties props) {
            super(tier, props.stacksTo(1).fireResistant().attributes(HoeItem.createAttributes(tier, -2.0F, 0.0F)));
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
            this.cfgSpeed = cfgSpeed;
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
        public float getDestroySpeed(ItemStack stack, BlockState state) {
            boolean eff = state.is(BlockTags.MINEABLE_WITH_HOE);
            return computeMiningSpeed(stack, super.getDestroySpeed(stack, state), cfgSpeed, eff);
        }
        @Override
        public InteractionResult useOn(UseOnContext ctx) {
            Level level = ctx.getLevel();
            BlockPos center = ctx.getClickedPos();
            ItemStack stack = ctx.getItemInHand();
            BlockState clickedState = level.getBlockState(center);
// Right-click mature crop -> harvest & replant automatically using FE!
            if (clickedState.getBlock() instanceof CropBlock crop && crop.isMaxAge(clickedState) && MysticToolHelper.hasPower(stack)) {
                if (!level.isClientSide() && level instanceof ServerLevel sl) {
                    int radius = tierNum >= 4 ? 2 : (tierNum >= 2 ? 1 : 0);
                    for (BlockPos p : BlockPos.betweenClosed(center.offset(-radius, 0, -radius), center.offset(radius, 0, radius))) {
                        BlockState bs = sl.getBlockState(p);
                        if (bs.getBlock() instanceof CropBlock c && c.isMaxAge(bs) && MysticToolHelper.consumeEnergy(stack, 25L)) {
                            c.playerDestroy(sl, ctx.getPlayer(), p, bs, sl.getBlockEntity(p), stack);
                            sl.setBlockAndUpdate(p, c.getStateForAge(0));
                        }
                    }
                    sl.playSound(null, center, SoundEvents.CROP_BREAK, SoundSource.BLOCKS, 0.8F, 1.1F);
                }
                return InteractionResult.sidedSuccess(level.isClientSide());
            }
// Area tilling when Area Excavation module is installed
            int radius = MysticToolHelper.hasModule(stack, ToolModuleType.AREA_EXCAVATION) ? (tierNum >= 4 ? 2 : 1) : 0;
            if (radius > 0 && MysticToolHelper.hasPower(stack)) {
                boolean tilledAny = false;
                for (BlockPos p : BlockPos.betweenClosed(center.offset(-radius, 0, -radius), center.offset(radius, 0, radius))) {
                    BlockState bs = level.getBlockState(p);
                    if ((bs.is(Blocks.DIRT) || bs.is(Blocks.GRASS_BLOCK) || bs.is(Blocks.DIRT_PATH))
                            && level.getBlockState(p.above()).isAir() && MysticToolHelper.consumeEnergy(stack, 15L)) {
                        if (!level.isClientSide()) {
                            level.setBlockAndUpdate(p, Blocks.FARMLAND.defaultBlockState());
                        }
                        tilledAny = true;
                    }
                }
                if (tilledAny) {
                    level.playSound(ctx.getPlayer(), center, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0F, 1.0F);
                    return InteractionResult.sidedSuccess(level.isClientSide());
                }
            }
            return super.useOn(ctx);
        }
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }
    // --- 5. Omni-Breaker / Star-Breaker (Mythic & Celestial Paxel: Pickaxe + Axe + Shovel + Hoe + Mystic Ore!) ---
    public static class MysticOmniBreakerItem extends DiggerItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        private final DoubleSupplier cfgDamage;
        private final DoubleSupplier cfgSpeed;
        public MysticOmniBreakerItem(Tier tier, int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots,
                                     DoubleSupplier cfgDamage, DoubleSupplier cfgSpeed, Properties props) {
            super(tier, BlockTags.MINEABLE_WITH_PICKAXE, props.stacksTo(1).fireResistant().attributes(
                    DiggerItem.createAttributes(tier, tierNum * 6.0F, -2.6F)));
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
            this.cfgDamage = cfgDamage;
            this.cfgSpeed = cfgSpeed;
        }

        @Override
        public net.minecraft.world.item.component.ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
            int sharpMods = MysticToolHelper.countModule(stack, ToolModuleType.SHARPNESS_POWER);
            int overclock = MysticToolHelper.countModule(stack, ToolModuleType.OVERCLOCK_EFFICIENCY);
            double dmg = MysticToolHelper.hasPower(stack)
                    ? (cfgDamage.getAsDouble() + 1.0) * (1.0 + 0.25 * sharpMods)
                    : 1.0;
            double spd = -2.6 + (0.25 * overclock);
            return DiggerItem.createAttributes(getTier(), (float) dmg, (float) spd);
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
        public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
            return !state.is(getTier().getIncorrectBlocksForDrops());
        }
        @Override
        public float getDestroySpeed(ItemStack stack, BlockState state) {
            boolean eff = state.is(BlockTags.MINEABLE_WITH_PICKAXE)
                    || state.is(BlockTags.MINEABLE_WITH_AXE)
                    || state.is(BlockTags.MINEABLE_WITH_SHOVEL)
                    || state.is(BlockTags.MINEABLE_WITH_HOE);
            return computeMiningSpeed(stack, super.getDestroySpeed(stack, state), cfgSpeed, eff);
        }
        @Override
        public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
            if (!level.isClientSide() && state.getDestroySpeed(level, pos) > 0.0F) {
                MysticToolHelper.consumeEnergy(stack, 30L);
            }
            return true;
        }
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }
}