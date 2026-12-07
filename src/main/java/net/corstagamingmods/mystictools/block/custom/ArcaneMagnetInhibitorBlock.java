package net.corstagamingmods.mystictools.block.custom;

import com.mojang.serialization.MapCodec;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.block.entity.machine.ArcaneMagnetInhibitorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class ArcaneMagnetInhibitorBlock extends BaseEntityBlock {
    public static final MapCodec<ArcaneMagnetInhibitorBlock> CODEC = simpleCodec(ArcaneMagnetInhibitorBlock::new);

    // Exact VoxelShape matching your Blockbench model elements
    public static final VoxelShape SHAPE = Shapes.or(
            Block.box(6, 0, 6, 10, 1, 10),   // Center base plate
            Block.box(4, 0, 4, 6, 2, 6),     // NW foot
            Block.box(10, 0, 4, 12, 2, 6),   // NE foot
            Block.box(10, 0, 10, 12, 2, 12), // SE foot
            Block.box(4, 0, 10, 6, 2, 12),   // SW foot
            Block.box(7, 1, 7, 9, 9, 9),     // Central emitter spire
            Block.box(5, 3, 5, 11, 4, 11),   // Lower magnetic ring
            Block.box(5, 5, 5, 11, 6, 11),   // Middle magnetic ring
            Block.box(5, 7, 5, 11, 8, 11)    // Upper magnetic ring
    );

    public ArcaneMagnetInhibitorBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    public ArcaneMagnetInhibitorBlock() {
        this(BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(3.0F, 6.0F)
                .sound(SoundType.METAL)
                .noOcclusion());
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ArcaneMagnetInhibitorBlockEntity(pos, state);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!state.is(newState.getBlock())) {
            if (level.getBlockEntity(pos) instanceof ArcaneMagnetInhibitorBlockEntity inhibitor) {
                inhibitor.onRemovedFromWorld();
                inhibitor.drops();
            }
            super.onRemove(state, level, pos, newState, movedByPiston);
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            if (level.getBlockEntity(pos) instanceof ArcaneMagnetInhibitorBlockEntity inhibitor) {
                serverPlayer.openMenu(inhibitor, pos);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) return null;
        return createTickerHelper(type, CustomBlockEntities.ARCANE_MAGNET_INHIBITOR_BE.get(), ArcaneMagnetInhibitorBlockEntity::serverTick);
    }
}
