package net.corstagamingmods.mystictools.block.custom;

import com.mojang.serialization.MapCodec;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeBlockEntity;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeEndpointConfig;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeTier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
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
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.capabilities.Capabilities;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class PipeBlock extends BaseEntityBlock {
    public static final MapCodec<PipeBlock> CODEC = simpleCodec(props -> new PipeBlock(PipeBlockEntity.PipeKind.ITEM, PipeTier.BASIC));

    // Add inside PipeBlock.java:
    public enum ArmState implements net.minecraft.util.StringRepresentable {
        NONE("none"),
        CONNECTED("connected"),
        INPUT("input"),
        OUTPUT("output");

        private final String name;
        ArmState(String name) { this.name = name; }

        @Override
        public String getSerializedName() { return name; }
        public boolean isConnected() { return this != NONE; }
    }


    public static final net.minecraft.world.level.block.state.properties.EnumProperty<ArmState> NORTH =
            net.minecraft.world.level.block.state.properties.EnumProperty.create("north", ArmState.class);
    public static final net.minecraft.world.level.block.state.properties.EnumProperty<ArmState> SOUTH =
            net.minecraft.world.level.block.state.properties.EnumProperty.create("south", ArmState.class);
    public static final net.minecraft.world.level.block.state.properties.EnumProperty<ArmState> EAST =
            net.minecraft.world.level.block.state.properties.EnumProperty.create("east", ArmState.class);
    public static final net.minecraft.world.level.block.state.properties.EnumProperty<ArmState> WEST =
            net.minecraft.world.level.block.state.properties.EnumProperty.create("west", ArmState.class);
    public static final net.minecraft.world.level.block.state.properties.EnumProperty<ArmState> UP =
            net.minecraft.world.level.block.state.properties.EnumProperty.create("up", ArmState.class);
    public static final net.minecraft.world.level.block.state.properties.EnumProperty<ArmState> DOWN =
            net.minecraft.world.level.block.state.properties.EnumProperty.create("down", ArmState.class);

    public static final Map<Direction, net.minecraft.world.level.block.state.properties.EnumProperty<ArmState>> DIR_PROPERTIES = Map.of(
            Direction.NORTH, NORTH,
            Direction.SOUTH, SOUTH,
            Direction.EAST, EAST,
            Direction.WEST, WEST,
            Direction.UP, UP,
            Direction.DOWN, DOWN
    );


    private static final VoxelShape CORE_SHAPE = Block.box(5, 5, 5, 11, 11, 11);
    private static final Map<Direction, VoxelShape> ARM_SHAPES = Map.of(
            Direction.NORTH, Block.box(5, 5, 0, 11, 11, 5),
            Direction.SOUTH, Block.box(5, 5, 11, 11, 11, 16),
            Direction.WEST,  Block.box(0, 5, 5, 5, 11, 11),
            Direction.EAST,  Block.box(11, 5, 5, 16, 11, 11),
            Direction.DOWN,  Block.box(5, 0, 5, 11, 5, 11),
            Direction.UP,    Block.box(5, 11, 5, 11, 16, 11)
    );

    private final PipeBlockEntity.PipeKind kind;
    private final PipeTier tier;

    public PipeBlock(PipeBlockEntity.PipeKind kind, PipeTier tier) {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .requiresCorrectToolForDrops()
                .strength(2.0F, 6.0F)
                .sound(SoundType.METAL)
                .noOcclusion()
                .forceSolidOn());
        this.kind = kind;
        this.tier = tier;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(NORTH, ArmState.NONE).setValue(SOUTH, ArmState.NONE)
                .setValue(EAST, ArmState.NONE).setValue(WEST, ArmState.NONE)
                .setValue(UP, ArmState.NONE).setValue(DOWN, ArmState.NONE));
    }

    public PipeBlockEntity.PipeKind getKind() { return kind; }
    public PipeTier getTier() { return tier; }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() { return CODEC; }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(NORTH, SOUTH, EAST, WEST, UP, DOWN);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = CORE_SHAPE;
        for (Direction dir : Direction.values()) {
            if (state.getValue(DIR_PROPERTIES.get(dir)).isConnected()) {
                shape = Shapes.or(shape, ARM_SHAPES.get(dir));
            }
        }
        return shape;
    }

    /** Returns the arm Direction if the player aimed at an arm, or null if they aimed at the center core. */
    public static @Nullable Direction getClickedArm(BlockPos pos, Vec3 hitLocation) {
        double lx = hitLocation.x - pos.getX();
        double ly = hitLocation.y - pos.getY();
        double lz = hitLocation.z - pos.getZ();

        if (lx < 0.3125) return Direction.WEST;
        if (lx > 0.6875) return Direction.EAST;
        if (ly < 0.3125) return Direction.DOWN;
        if (ly > 0.6875) return Direction.UP;
        if (lz < 0.3125) return Direction.NORTH;
        if (lz > 0.6875) return Direction.SOUTH;
        return null; // Clicked center core
    }


    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return computeConnections(context.getLevel(), context.getClickedPos(), this.defaultBlockState());
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction dir, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (level instanceof Level realLevel) {
            if (realLevel.getBlockEntity(pos) instanceof PipeBlockEntity pipe) {
                if (!pipe.hasValidMachineEndpoint(dir)) {
                    var cfg = pipe.getSideConfig(dir);
                    if (cfg.connectionMode == PipeEndpointConfig.ConnectionMode.INPUT
                            || cfg.connectionMode == PipeEndpointConfig.ConnectionMode.OUTPUT) {
                        cfg.connectionMode = PipeEndpointConfig.ConnectionMode.NORMAL;
                        pipe.setChanged();
                    }
                }
                pipe.invalidateNetwork();
            }
            return computeConnections(realLevel, pos, state);
        }
        return state;
    }

    @Override
    protected net.minecraft.world.ItemInteractionResult useItemOn(
            net.minecraft.world.item.ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            net.minecraft.world.entity.player.Player player,
            net.minecraft.world.InteractionHand hand,
            net.minecraft.world.phys.BlockHitResult hitResult
    ) {
        if (stack.getItem() instanceof net.corstagamingmods.mystictools.item.custom.MysticWrenchItem
                && net.corstagamingmods.mystictools.item.custom.MysticWrenchItem.getMode(stack)
                == net.corstagamingmods.mystictools.item.custom.MysticWrenchItem.WrenchMode.CONFIGURE) {

            if (this.kind != PipeBlockEntity.PipeKind.ENERGY && level.getBlockEntity(pos) instanceof PipeBlockEntity pipe) {
                Direction clickedArm = getClickedArm(pos, hitResult.getLocation());
                Direction targetSide = (clickedArm != null) ? clickedArm : hitResult.getDirection();

                if (pipe.hasValidMachineEndpoint(targetSide) && player.isShiftKeyDown()) {
                    if (!level.isClientSide() && player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
                        serverPlayer.openMenu(
                                new net.minecraft.world.SimpleMenuProvider(
                                        (id, inv, p) -> new net.corstagamingmods.mystictools.screen.custom.PipeMenu(id, inv, pipe, targetSide),
                                        net.minecraft.network.chat.Component.literal("Pipe Configuration (" + targetSide.getName().toUpperCase() + ")")
                                ),
                                buf -> {
                                    buf.writeBlockPos(pos);
                                    buf.writeInt(targetSide.get3DDataValue());
                                }
                        );
                    }
                    return net.minecraft.world.ItemInteractionResult.sidedSuccess(level.isClientSide());
                }
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }


    public BlockState computeConnections(Level level, BlockPos pos, BlockState baseState) {
        PipeBlockEntity self = level.getBlockEntity(pos) instanceof PipeBlockEntity p ? p : null;
        BlockState updated = baseState;

        for (Direction dir : Direction.values()) {
            ArmState arm = ArmState.NONE;
            if (canConnectTo(level, pos, dir, self)) {
                if (self != null) {
                    arm = switch (self.getSideConfig(dir).connectionMode) {
                        case INPUT -> ArmState.INPUT;
                        case OUTPUT -> ArmState.OUTPUT;
                        default -> ArmState.CONNECTED;
                    };
                } else {
                    arm = ArmState.CONNECTED;
                }
            }
            updated = updated.setValue(DIR_PROPERTIES.get(dir), arm);
        }

        return updated;
    }

    private boolean canConnectTo(Level level, BlockPos pos, Direction dir, @Nullable PipeBlockEntity self) {
        if (self != null && self.getSideConfig(dir).connectionMode == PipeEndpointConfig.ConnectionMode.DISCONNECTED) {
            return false;
        }
        BlockPos neighborPos = pos.relative(dir);
        if (level.getBlockEntity(neighborPos) instanceof PipeBlockEntity neighborPipe) {
            return neighborPipe.getKind() == this.kind
                    && neighborPipe.getSideConfig(dir.getOpposite()).connectionMode != PipeEndpointConfig.ConnectionMode.DISCONNECTED;
        }

        return switch (this.kind) {
            case ITEM -> level.getCapability(Capabilities.ItemHandler.BLOCK, neighborPos, dir.getOpposite()) != null;
            case FLUID -> level.getCapability(Capabilities.FluidHandler.BLOCK, neighborPos, dir.getOpposite()) != null;
            case ENERGY -> level.getCapability(Capabilities.EnergyStorage.BLOCK, neighborPos, dir.getOpposite()) != null;
        };
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PipeBlockEntity(pos, state, kind, tier);
    }
    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        super.neighborChanged(state, level, pos, neighborBlock, neighborPos, movedByPiston);
        if (!level.isClientSide()) {
            if (level.getBlockEntity(pos) instanceof PipeBlockEntity pipe) {
                pipe.invalidateNetwork();
            }
            BlockState updated = computeConnections(level, pos, state);
            if (!updated.equals(state)) {
                level.setBlock(pos, updated, 3);
            }
        }
    }
    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (state.getBlock() != newState.getBlock()) {
            if (level.getBlockEntity(pos) instanceof PipeBlockEntity pipe) {
                pipe.dropInstalledUpgrades();
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) return null;
        return createTickerHelper(type, CustomBlockEntities.PIPE_BE.get(), PipeBlockEntity::serverTick);
    }
}