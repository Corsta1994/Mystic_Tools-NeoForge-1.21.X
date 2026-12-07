package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.WirelessRedstoneBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record WirelessRedstonePayload(
        BlockPos pos,
        String frequency,
        boolean receiverMode,
        boolean isPublic
) implements CustomPacketPayload {

    public static final Type<WirelessRedstonePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "wireless_redstone_config"));

    public static final StreamCodec<ByteBuf, WirelessRedstonePayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, WirelessRedstonePayload::pos,
            ByteBufCodecs.STRING_UTF8, WirelessRedstonePayload::frequency,
            ByteBufCodecs.BOOL, WirelessRedstonePayload::receiverMode,
            ByteBufCodecs.BOOL, WirelessRedstonePayload::isPublic,
            WirelessRedstonePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(WirelessRedstonePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            if (player.distanceToSqr(payload.pos().getX() + 0.5, payload.pos().getY() + 0.5, payload.pos().getZ() + 0.5) > 64.0) return;

            if (player.level().getBlockEntity(payload.pos()) instanceof WirelessRedstoneBlockEntity be) {
                be.updateSettings(payload.frequency(), payload.receiverMode(), payload.isPublic());
            }
        });
    }
}
