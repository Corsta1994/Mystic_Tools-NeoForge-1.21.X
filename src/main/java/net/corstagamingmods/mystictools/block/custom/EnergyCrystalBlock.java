package net.corstagamingmods.mystictools.block.custom;

import com.mojang.serialization.MapCodec;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.block.entity.crystal.CrystalTier;
import net.corstagamingmods.mystictools.block.entity.crystal.EnergyCrystalBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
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
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class EnergyCrystalBlock extends BaseEntityBlock {
    public static final MapCodec<EnergyCrystalBlock> CODEC = simpleCodec(props ->
            new EnergyCrystalBlock(EnergyCrystalBlockEntity.CrystalKind.WIRELESS, CrystalTier.MYSTIC));

    public static final DirectionProperty FACING = BlockStateProperties.FACING;

    // Exact Blockbench shape for Wireless Crystal: from [5, 3, 6] to [10, 13, 11]
    public static final VoxelShape WIRELESS_SHAPE = Block.box(5, 3, 6, 10, 13, 11);

    // Exact Blockbench shapes for I/O Crystal: base [5, 0, 5] to [11, 5, 11] rotated for all 6 faces
    public static final Map<Direction, VoxelShape> IO_SHAPES = Map.of(
            Direction.UP,    Block.box(5, 0, 5, 11, 5, 11),
            Direction.DOWN,  Block.box(5, 11, 5, 11, 16, 11),
            Direction.NORTH, Block.box(5, 5, 11, 11, 11, 16),
            Direction.SOUTH, Block.box(5, 5, 0, 11, 11, 5),
            Direction.WEST,  Block.box(11, 5, 5, 16, 11, 11),
            Direction.EAST,  Block.box(0, 5, 5, 5, 11, 11)
    );

    private final EnergyCrystalBlockEntity.CrystalKind kind;
    private final CrystalTier tier;

    public EnergyCrystalBlock(EnergyCrystalBlockEntity.CrystalKind kind, CrystalTier tier) {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_LIGHT_BLUE)
                .requiresCorrectToolForDrops()
                .strength(3.5F, 10.0F)
                .sound(SoundType.AMETHYST)
                .lightLevel(state -> 12)
                .noOcclusion()
                .forceSolidOn());
        this.kind = kind;
        this.tier = tier;
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.UP));
    }

    public EnergyCrystalBlockEntity.CrystalKind getKind() { return kind; }
    public CrystalTier getTier() { return tier; }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() { return CODEC; }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getClickedFace());
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (kind == EnergyCrystalBlockEntity.CrystalKind.WIRELESS) {
            return WIRELESS_SHAPE;
        }
        return IO_SHAPES.get(state.getValue(FACING));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof EnergyCrystalBlockEntity crystal) {
            String rateStr = crystal.getTier() == CrystalTier.MYTHIC
                    ? "MAX FE/t"
                    : String.format("%,d FE/t", crystal.getTier().getMaxTransferRate());

            player.displayClientMessage(
                    Component.literal(String.format("Buffer: %,d / %,d FE  |  %s  |  Links: %dC / %dM",
                                    crystal.getStoredEnergy(),
                                    crystal.getMaxBuffer(),
                                    rateStr,
                                    crystal.getLinkedCrystalsArray().length,
                                    crystal.getLinkedMachinesArray().length))
                            .withStyle(ChatFormatting.AQUA),
                    true
            );
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new EnergyCrystalBlockEntity(pos, state, kind, tier);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (state.getBlock() != newState.getBlock()) {
            if (level.getBlockEntity(pos) instanceof EnergyCrystalBlockEntity crystal) {
                crystal.clearAllLinks();
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) return null;
        return createTickerHelper(type, CustomBlockEntities.ENERGY_CRYSTAL_BE.get(), EnergyCrystalBlockEntity::serverTick);
    }
}