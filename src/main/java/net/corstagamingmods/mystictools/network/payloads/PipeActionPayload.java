package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.custom.PipeBlock;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeBlockEntity;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeEndpointConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record PipeActionPayload(BlockPos pos, int dirOrdinal, int actionId) implements CustomPacketPayload {
    public static final int ACTION_CYCLE_CONN_MODE = 0;
    public static final int ACTION_TOGGLE_WHITELIST = 1;
    public static final int ACTION_TOGGLE_NBT = 2;
    public static final int ACTION_TOGGLE_MOD = 3;
    public static final int ACTION_CYCLE_REDSTONE = 4;
    public static final int ACTION_CYCLE_ROUTING = 5;
    public static final int ACTION_PRIORITY_UP = 6;
    public static final int ACTION_PRIORITY_DOWN = 7;

    public static final Type<PipeActionPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "pipe_action"));

    public static final StreamCodec<ByteBuf, PipeActionPayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, PipeActionPayload::pos,
            ByteBufCodecs.VAR_INT, PipeActionPayload::dirOrdinal,
            ByteBufCodecs.VAR_INT, PipeActionPayload::actionId,
            PipeActionPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleOnServer(PipeActionPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            Level level = context.player().level();
            if (context.player().distanceToSqr(payload.pos().getCenter()) > 64.0) return;
            if (!(level.getBlockEntity(payload.pos()) instanceof PipeBlockEntity pipe)) return;

            Direction dir = Direction.from3DDataValue(payload.dirOrdinal());
            PipeEndpointConfig cfg = pipe.getSideConfig(dir);

            switch (payload.actionId()) {
                case ACTION_CYCLE_CONN_MODE -> {
                    if (pipe.hasValidMachineEndpoint(dir)) {
                        cfg.connectionMode = switch (cfg.connectionMode) {
                            case NORMAL -> PipeEndpointConfig.ConnectionMode.INPUT;
                            case INPUT -> PipeEndpointConfig.ConnectionMode.OUTPUT;
                            case OUTPUT -> PipeEndpointConfig.ConnectionMode.DISCONNECTED;
                            case DISCONNECTED -> PipeEndpointConfig.ConnectionMode.NORMAL;
                        };
                    } else {
                        cfg.connectionMode = (cfg.connectionMode == PipeEndpointConfig.ConnectionMode.DISCONNECTED)
                                ? PipeEndpointConfig.ConnectionMode.NORMAL
                                : PipeEndpointConfig.ConnectionMode.DISCONNECTED;
                    }
                    BlockState state = level.getBlockState(payload.pos());
                    if (state.getBlock() instanceof PipeBlock pb) {
                        level.setBlock(payload.pos(), pb.computeConnections(level, payload.pos(), state), 3);
                    }
                }

                case ACTION_TOGGLE_WHITELIST -> cfg.whitelist = !cfg.whitelist;
                case ACTION_TOGGLE_NBT -> cfg.matchComponents = !cfg.matchComponents;
                case ACTION_TOGGLE_MOD -> cfg.matchMod = !cfg.matchMod;
                case ACTION_CYCLE_REDSTONE -> cfg.redstoneMode = cfg.redstoneMode.next();
                case ACTION_CYCLE_ROUTING -> cfg.routingMode = cfg.routingMode.next();
                case ACTION_PRIORITY_UP -> cfg.priority = Math.min(99, cfg.priority + 1);
                case ACTION_PRIORITY_DOWN -> cfg.priority = Math.max(-99, cfg.priority - 1);
            }

            pipe.syncToClient();
            BlockState state = level.getBlockState(payload.pos()); if (state.getBlock() instanceof PipeBlock pb) { level.setBlock(payload.pos(), pb.computeConnections(level, payload.pos(), state), 3); }
        });
    }
}
