package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.JukeboxRemoteItem;
import net.corstagamingmods.mystictools.item.custom.WarpLinkerItem;
import net.corstagamingmods.mystictools.item.custom.WirelessRedstoneControllerItem;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record RemoteScrollPayload(boolean mainHand, boolean reverse) implements CustomPacketPayload {

    public static final Type<RemoteScrollPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "remote_scroll"));

    public static final StreamCodec<ByteBuf, RemoteScrollPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, RemoteScrollPayload::mainHand,
            ByteBufCodecs.BOOL, RemoteScrollPayload::reverse,
            RemoteScrollPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(RemoteScrollPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            InteractionHand hand = payload.mainHand() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
            ItemStack stack = player.getItemInHand(hand);

            if (stack.getItem() instanceof WirelessRedstoneControllerItem) {
                WirelessRedstoneControllerItem.cycleChannel(stack, player, payload.reverse());
            } else if (stack.getItem() instanceof JukeboxRemoteItem) {
                JukeboxRemoteItem.cycleAction(stack, player, payload.reverse());
            } else if (stack.getItem() instanceof WarpLinkerItem) {
                WarpLinkerItem.cycleDestination(stack, player, payload.reverse());
            }
        });
    }
}
