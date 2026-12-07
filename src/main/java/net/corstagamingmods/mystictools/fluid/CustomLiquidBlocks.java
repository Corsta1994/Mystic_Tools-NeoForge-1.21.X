package net.corstagamingmods.mystictools.fluid;

import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.effect.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ComparatorBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

public class CustomLiquidBlocks {

    public static BlockBehaviour.Properties baseLiquidProps(MapColor color, int light) {
        return BlockBehaviour.Properties.of()
                .mapColor(color)
                .replaceable()
                .noCollission()
                .strength(100.0F)
                .pushReaction(PushReaction.DESTROY)
                .noLootTable()
                .liquid()
                .lightLevel(state -> light);
    }

    /**
     * 1. Liquid Redstone: Outputs signal strength & does not pop redstone components
     */
    public static class LiquidRedstoneBlock extends LiquidBlock {
        public LiquidRedstoneBlock(Supplier<? extends FlowingFluid> fluid) {
            super(fluid.get(), baseLiquidProps(MapColor.COLOR_RED, 7));
        }

        public static boolean isProtectedRedstone(BlockState state) {
            net.minecraft.world.level.block.Block b = state.getBlock();
            return b instanceof RedStoneWireBlock
                    || b instanceof RepeaterBlock
                    || b instanceof ComparatorBlock
                    || b instanceof net.minecraft.world.level.block.RedstoneTorchBlock
                    || b instanceof net.minecraft.world.level.block.LeverBlock
                    || b instanceof net.minecraft.world.level.block.ButtonBlock
                    || b instanceof net.minecraft.world.level.block.PressurePlateBlock
                    || b instanceof net.corstagamingmods.mystictools.block.custom.RedstoneSignalDialBlock
                    || b instanceof net.corstagamingmods.mystictools.block.custom.SilentRedstoneLatchBlock
                    || b instanceof net.corstagamingmods.mystictools.block.custom.RedstonePulseClockBlock
                    || b instanceof net.corstagamingmods.mystictools.block.custom.WirelessRedstoneBlock;
        }

        @Override
        protected boolean isSignalSource(BlockState state) {
            return true;
        }

        @Override
        protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            int fluidLevel = state.getValue(LEVEL);
            return Math.max(1, 15 - fluidLevel);
        }

        @Override
        protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
            super.onPlace(state, level, pos, oldState, movedByPiston);
            level.updateNeighborsAt(pos, this);
        }

        @Override
        protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
            super.onRemove(state, level, pos, newState, movedByPiston);
            level.updateNeighborsAt(pos, this);
        }
    }

    /** 2. Liquid Glowstone: Stacks Glowing up to 60s (1200 ticks) & gently buoys entities upward */
    public static class LiquidGlowstoneBlock extends LiquidBlock {
        public LiquidGlowstoneBlock(Supplier<? extends FlowingFluid> fluid) {
            super(fluid.get(), baseLiquidProps(MapColor.GOLD, 15));
        }

        @Override
        protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
            super.entityInside(state, level, pos, entity);
            if (Double.compare(entity.getDeltaMovement().y, 0.08) != 1) {
                entity.setDeltaMovement(entity.getDeltaMovement().add(0, 0.04, 0));
            }
            if (!level.isClientSide() && entity instanceof LivingEntity living) {
                MobEffectInstance existing = living.getEffect(MobEffects.GLOWING);
                int currentDur = existing != null ? existing.getDuration() : 0;
                int nextDur = Math.min(1200, currentDur + 10);
                living.addEffect(new MobEffectInstance(MobEffects.GLOWING, nextDur, 0, true, true, true));
            }
        }
    }

    /** 3. Liquid Ender: Chorus-fruit random teleportation (configurable for entities & items) */
    public static class LiquidEnderBlock extends LiquidBlock {
        public LiquidEnderBlock(Supplier<? extends FlowingFluid> fluid) {
            super(fluid.get(), baseLiquidProps(MapColor.COLOR_CYAN, 5));
        }

        @Override
        protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
            super.entityInside(state, level, pos, entity);
            if (level.isClientSide() || !MachinesConfig.LIQUID_ENDER_TELEPORT_ENABLED.get()) return;
            if (entity instanceof ItemEntity && !MachinesConfig.LIQUID_ENDER_TELEPORT_ITEMS.get()) return;

            double radius = MachinesConfig.LIQUID_ENDER_TELEPORT_RADIUS.get();
            for (int attempt = 0; attempt != 16; attempt++) {
                double targetX = entity.getX() + (level.random.nextDouble() - 0.5) * 2.0 * radius;
                double targetY = Mth.clamp(
                        entity.getY() + (level.random.nextInt(16) - 8),
                        level.getMinBuildHeight() + 1,
                        level.getMaxBuildHeight() - 2
                );
                double targetZ = entity.getZ() + (level.random.nextDouble() - 0.5) * 2.0 * radius;

                if (entity instanceof LivingEntity living) {
                    if (living.randomTeleport(targetX, targetY, targetZ, true)) {
                        level.playSound(null, pos, SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
                        break;
                    }
                } else {
                    BlockPos dest = BlockPos.containing(targetX, targetY, targetZ);
                    if (level.getBlockState(dest).isAir() && level.getBlockState(dest.above()).isAir()) {
                        entity.teleportTo(targetX, targetY, targetZ);
                        level.playSound(null, pos, SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.BLOCKS, 0.8F, 1.2F);
                        break;
                    }
                }
            }
        }
    }

    /** 4. Liquid Mystic: Grants Arcane Surge (FE recharge + Speed + Haste + Regen + XP Magnet) */
    public static class LiquidMysticBlock extends LiquidBlock {
        public LiquidMysticBlock(Supplier<? extends FlowingFluid> fluid) {
            super(fluid.get(), baseLiquidProps(MapColor.COLOR_MAGENTA, 12));
        }

        @Override
        protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
            super.entityInside(state, level, pos, entity);
            if (!level.isClientSide() && entity instanceof LivingEntity living) {
                MobEffectInstance existing = living.getEffect(ModEffects.ARCANE_SURGE);
                int cur = existing != null ? existing.getDuration() : 0;
                int next = Math.min(1200, Math.max(200, cur + 15));
                living.addEffect(new MobEffectInstance(ModEffects.ARCANE_SURGE, next, 0, true, true, true));
            }
        }
    }

    /** 5. Liquid Experience: Grants Luck & configurable Hero of the Village */
    public static class LiquidExperienceBlock extends LiquidBlock {
        public LiquidExperienceBlock(Supplier<? extends FlowingFluid> fluid) {
            super(fluid.get(), baseLiquidProps(MapColor.COLOR_LIGHT_GREEN, 10));
        }

        @Override
        protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
            super.entityInside(state, level, pos, entity);
            if (!level.isClientSide() && entity instanceof LivingEntity living) {
                int dur = MachinesConfig.LIQUID_XP_EFFECT_DURATION_TICKS.get();
                if (MachinesConfig.LIQUID_XP_GRANT_LUCK.get()) {
                    living.addEffect(new MobEffectInstance(MobEffects.LUCK, dur, 0, true, true, true));
                }
                if (MachinesConfig.LIQUID_XP_GRANT_HERO_OF_VILLAGE.get()) {
                    living.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, dur, 0, true, true, true));
                }
            }
        }
    }

    /** 6. Dragon's Blood: Grants Fire Resistance & Strength II */
    public static class DragonsBloodBlock extends LiquidBlock {
        public DragonsBloodBlock(Supplier<? extends FlowingFluid> fluid) {
            super(fluid.get(), baseLiquidProps(MapColor.COLOR_PURPLE, 12));
        }

        @Override
        protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
            super.entityInside(state, level, pos, entity);
            if (!level.isClientSide() && entity instanceof LivingEntity living) {
                living.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 300, 0, true, true, true));
                living.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 1, true, true, true));
            }
        }
    }
}
