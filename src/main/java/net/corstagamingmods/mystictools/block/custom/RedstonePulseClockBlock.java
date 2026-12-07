package net.corstagamingmods.mystictools.block.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RedstonePulseClockBlock extends Block {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final IntegerProperty PRESET = IntegerProperty.create("preset", 0, 6);
    public static final IntegerProperty STEP = IntegerProperty.create("step", 0, 120);
    public static final int[] INTERVAL_TICKS = {10, 20, 40, 100, 200, 600, 1200};
    public static final String[] INTERVAL_LABELS = {"0.5s (10t)", "1.0s (20t)", "2.0s (40t)", "5.0s (100t)", "10s (200t)", "30s (600t)", "60s (1200t)"};
    public static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 2, 16);

    public RedstonePulseClockBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .strength(1.5F, 4.0F)
                .sound(SoundType.STONE)
                .noOcclusion());
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(POWERED, false)
                .setValue(PRESET, 1)
                .setValue(STEP, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED, PRESET, STEP);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide() && !oldState.is(this)) {
            level.scheduleTick(pos, this, 10);
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            int cur = state.getValue(PRESET);
            int next = player.isShiftKeyDown() ? (cur + 6) % 7 : (cur + 1) % 7;
            BlockState updated = state.setValue(PRESET, next).setValue(POWERED, false).setValue(STEP, 0);
            level.setBlock(pos, updated, 3);
            level.updateNeighborsAt(pos, this);
            player.displayClientMessage(Component.literal("Clock Interval: " + INTERVAL_LABELS[next])
                    .withStyle(ChatFormatting.AQUA), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(POWERED)) {
            level.setBlock(pos, state.setValue(POWERED, false).setValue(STEP, 1), 3);
            level.updateNeighborsAt(pos, this);
            level.scheduleTick(pos, this, 8);
            return;
        }

        if (level.hasNeighborSignal(pos)) {
            level.scheduleTick(pos, this, 5);
            return;
        }

        int targetSteps = INTERVAL_TICKS[state.getValue(PRESET)] / 10;
        int nextStep = state.getValue(STEP) + 1;
        if (nextStep >= targetSteps) {
            level.setBlock(pos, state.setValue(POWERED, true).setValue(STEP, 0), 3);
            level.updateNeighborsAt(pos, this);
            level.scheduleTick(pos, this, 2);
        } else {
            level.setBlock(pos, state.setValue(STEP, nextStep), 2);
            level.scheduleTick(pos, this, 10);
        }
    }


    @Override
    protected boolean isSignalSource(BlockState state) { return true; }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWERED) ? 15 : 0;
    }
}
