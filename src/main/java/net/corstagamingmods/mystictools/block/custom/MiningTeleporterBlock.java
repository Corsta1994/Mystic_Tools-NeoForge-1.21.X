package net.corstagamingmods.mystictools.block.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.config.WorldAndCommandsConfig;
import net.corstagamingmods.mystictools.worldgen.ModWorldGen;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MiningTeleporterBlock extends Block {
    public static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 3, 15);

    public MiningTeleporterBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_PURPLE)
                .strength(4.0F, 10.0F)
                .sound(SoundType.AMETHYST)
                .lightLevel(state -> 12)
                .noOcclusion()
                .forceSolidOn());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
            return InteractionResult.sidedSuccess(level.isClientSide());
        }

        if (!WorldAndCommandsConfig.ENABLE_MINING_DIMENSION.get()) {
            serverPlayer.displayClientMessage(Component.literal("The Mining Dimension is disabled in the server config.")
                    .withStyle(ChatFormatting.RED), true);
            return InteractionResult.CONSUME;
        }

        if (level.dimension() == ModWorldGen.MINING_DIMENSION_KEY) {
            serverPlayer.displayClientMessage(Component.literal("Already inside the Mining Dimension! Use a bound Warp Linker or /home to return.")
                    .withStyle(ChatFormatting.YELLOW), true);
            return InteractionResult.CONSUME;
        }

        ServerLevel miningLevel = serverPlayer.server.getLevel(ModWorldGen.MINING_DIMENSION_KEY);
        if (miningLevel == null) {
            serverPlayer.displayClientMessage(Component.literal("Mining Dimension is not loaded.")
                    .withStyle(ChatFormatting.RED), true);
            return InteractionResult.CONSUME;
        }

        int tx = pos.getX();
        int tz = pos.getZ();
        miningLevel.getChunk(tx >> 4, tz >> 4);
        int surfaceY = Math.max(65, miningLevel.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, tx, tz));
        BlockPos padPos = new BlockPos(tx, surfaceY, tz);

        // Build a safe 3x3 stone platform and place a linkable Teleporter Pad at the arrival spot
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockPos floor = padPos.offset(dx, -1, dz);
                if (!miningLevel.getBlockState(floor).isSolid()) {
                    miningLevel.setBlock(floor, Blocks.SMOOTH_STONE.defaultBlockState(), 3);
                }
                miningLevel.setBlock(padPos.offset(dx, 0, dz), Blocks.AIR.defaultBlockState(), 3);
                miningLevel.setBlock(padPos.offset(dx, 1, dz), Blocks.AIR.defaultBlockState(), 3);
            }
        }
        miningLevel.setBlock(padPos, BlocksRegister.TELEPORTER_PAD.get().defaultBlockState().setValue(TeleporterPadBlock.GENERATED, true), 3);

        serverPlayer.teleportTo(miningLevel, tx + 0.5, surfaceY + 0.3, tz + 0.5, serverPlayer.getYRot(), serverPlayer.getXRot());
        miningLevel.playSound(null, padPos, SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.1F);
        serverPlayer.displayClientMessage(
                Component.literal("Arrived in Mining Dimension! Sneak + Right-Click the pad at your feet with a Warp Linker to save it.")
                        .withStyle(ChatFormatting.LIGHT_PURPLE),
                false
        );
        return InteractionResult.CONSUME;
    }
}
