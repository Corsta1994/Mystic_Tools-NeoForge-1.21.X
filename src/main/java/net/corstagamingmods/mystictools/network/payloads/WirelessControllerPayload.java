package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.WirelessRedstoneControllerItem;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.List;

public record WirelessControllerPayload(
        boolean mainHand,
        int index,
        String label,
        String frequency,
        boolean isPublic,
        boolean toggleMode,
        int pulseTicks
) implements CustomPacketPayload {

    public static final Type<WirelessControllerPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "wireless_controller_save"));

    public static final StreamCodec<ByteBuf, WirelessControllerPayload> STREAM_CODEC = StreamCodec.of(
            (buf, p) -> {
                buf.writeBoolean(p.mainHand());
                ByteBufCodecs.VAR_INT.encode(buf, p.index());
                ByteBufCodecs.STRING_UTF8.encode(buf, p.label());
                ByteBufCodecs.STRING_UTF8.encode(buf, p.frequency());
                buf.writeBoolean(p.isPublic());
                buf.writeBoolean(p.toggleMode());
                ByteBufCodecs.VAR_INT.encode(buf, p.pulseTicks());
            },
            buf -> new WirelessControllerPayload(
                    buf.readBoolean(),
                    ByteBufCodecs.VAR_INT.decode(buf),
                    ByteBufCodecs.STRING_UTF8.decode(buf),
                    ByteBufCodecs.STRING_UTF8.decode(buf),
                    buf.readBoolean(),
                    buf.readBoolean(),
                    ByteBufCodecs.VAR_INT.decode(buf)
            )
    );


    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(WirelessControllerPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            InteractionHand hand = payload.mainHand() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
            ItemStack stack = player.getItemInHand(hand);
            if (!(stack.getItem() instanceof WirelessRedstoneControllerItem)) return;

            int idx = Mth.clamp(payload.index(), 0, WirelessRedstoneControllerItem.MAX_CHANNELS - 1);
            List<WirelessRedstoneControllerItem.ChannelEntry> list = WirelessRedstoneControllerItem.getChannels(stack);
            String cleanLabel = payload.label().isBlank() ? ("Channel " + (idx + 1)) : payload.label().trim();
            String cleanFreq = payload.frequency().isBlank() ? "default" : payload.frequency().trim();
            int ticks = Mth.clamp(payload.pulseTicks(), 1, 1200);

            list.set(idx, new WirelessRedstoneControllerItem.ChannelEntry(
                    cleanLabel, cleanFreq, payload.isPublic(), payload.toggleMode(), ticks));
            WirelessRedstoneControllerItem.saveChannels(stack, list, idx);
        });
    }
}
