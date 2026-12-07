package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record JukeboxRemoteStatusPayload(
        BlockPos pos,
        String currentSong,
        boolean playing,
        int playMode,
        boolean openScreen
) implements CustomPacketPayload {

    public static final Type<JukeboxRemoteStatusPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "jukebox_remote_status"));

    public static final StreamCodec<ByteBuf, JukeboxRemoteStatusPayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, JukeboxRemoteStatusPayload::pos,
            ByteBufCodecs.STRING_UTF8, JukeboxRemoteStatusPayload::currentSong,
            ByteBufCodecs.BOOL, JukeboxRemoteStatusPayload::playing,
            ByteBufCodecs.VAR_INT, JukeboxRemoteStatusPayload::playMode,
            ByteBufCodecs.BOOL, JukeboxRemoteStatusPayload::openScreen,
            JukeboxRemoteStatusPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleClient(JukeboxRemoteStatusPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> net.corstagamingmods.mystictools.screen.custom.JukeboxRemoteScreen.onStatusReceived(payload));
    }
}
