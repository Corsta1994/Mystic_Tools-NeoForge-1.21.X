package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record AutoJukeboxControlPayload(
        BlockPos pos,
        int action, // 0 = togglePlay, 1 = skip, 2 = cycleMode, 3 = setVolume
        int value
) implements CustomPacketPayload {

    public static final Type<AutoJukeboxControlPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "auto_jukebox_ctrl"));

    public static final StreamCodec<ByteBuf, AutoJukeboxControlPayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, AutoJukeboxControlPayload::pos,
            ByteBufCodecs.VAR_INT, AutoJukeboxControlPayload::action,
            ByteBufCodecs.VAR_INT, AutoJukeboxControlPayload::value,
            AutoJukeboxControlPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(AutoJukeboxControlPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            if (player.distanceToSqr(payload.pos().getX() + 0.5, payload.pos().getY() + 0.5, payload.pos().getZ() + 0.5) > 64.0) return;

            if (player.level().getBlockEntity(payload.pos()) instanceof AutoJukeboxBlockEntity jukebox) {
                switch (payload.action()) {
                    case 0 -> jukebox.togglePlaying();
                    case 1 -> jukebox.nextTrack();
                    case 2 -> jukebox.cyclePlayMode();
                    case 3 -> jukebox.setVolumePercent(payload.value());
                    case 4 -> jukebox.previousTrack();
                }
            }
        });
    }
}
