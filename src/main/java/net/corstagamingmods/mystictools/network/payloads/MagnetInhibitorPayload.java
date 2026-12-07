package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.ArcaneMagnetInhibitorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MagnetInhibitorPayload(BlockPos pos, int actionId) implements CustomPacketPayload {

    public static final Type<MagnetInhibitorPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "magnet_inhibitor_config"));

    public static final StreamCodec<ByteBuf, MagnetInhibitorPayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, MagnetInhibitorPayload::pos,
            ByteBufCodecs.VAR_INT, MagnetInhibitorPayload::actionId,
            MagnetInhibitorPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(MagnetInhibitorPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            if (player.distanceToSqr(payload.pos().getX() + 0.5, payload.pos().getY() + 0.5, payload.pos().getZ() + 0.5) > 64.0) return;

            if (player.level().getBlockEntity(payload.pos()) instanceof ArcaneMagnetInhibitorBlockEntity inhibitor) {
                switch (payload.actionId()) {
                    case 0 -> inhibitor.toggleWhitelist();
                    case 1 -> inhibitor.cycleRedstoneMode();
                    case 2 -> inhibitor.setRadius(inhibitor.getRadius() - 1);
                    case 3 -> inhibitor.setRadius(inhibitor.getRadius() + 1);
                }
            }
        });
    }
}
