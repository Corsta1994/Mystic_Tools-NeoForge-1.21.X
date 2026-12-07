package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MusicSynthesizerPayload(BlockPos pos, String discId) implements CustomPacketPayload {

    public static final Type<MusicSynthesizerPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "select_music_disc"));

    public static final StreamCodec<ByteBuf, MusicSynthesizerPayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, MusicSynthesizerPayload::pos,
            ByteBufCodecs.STRING_UTF8, MusicSynthesizerPayload::discId,
            MusicSynthesizerPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(MusicSynthesizerPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            if (player.distanceToSqr(payload.pos().getX() + 0.5, payload.pos().getY() + 0.5, payload.pos().getZ() + 0.5) > 64.0) return;

            if (player.level().getBlockEntity(payload.pos()) instanceof MusicSynthesizerBlockEntity synth) {
                synth.setSelectedDiscId(payload.discId());
            }
        });
    }
}
