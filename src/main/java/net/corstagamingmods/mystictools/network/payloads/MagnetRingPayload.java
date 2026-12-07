package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.MagneticAttractionRingItem;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MagnetRingPayload(boolean isOffhand, int actionId) implements CustomPacketPayload {

    public static final Type<MagnetRingPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "magnet_ring_config"));

    public static final StreamCodec<ByteBuf, MagnetRingPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, MagnetRingPayload::isOffhand,
            ByteBufCodecs.VAR_INT, MagnetRingPayload::actionId,
            MagnetRingPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(MagnetRingPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            ItemStack stack;
            if (player.containerMenu instanceof net.corstagamingmods.mystictools.screen.custom.MagnetRingMenu mrm) {
                stack = mrm.getRingStack();
            } else {
                InteractionHand hand = payload.isOffhand() ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                stack = player.getItemInHand(hand);
            }
            if (!(stack.getItem() instanceof MagneticAttractionRingItem)) return;

            switch (payload.actionId()) {
                case 0 -> MagneticAttractionRingItem.cycleAttractMode(stack);
                case 1 -> MagneticAttractionRingItem.toggleWhitelist(stack);
                case 2 -> MagneticAttractionRingItem.setItemRange(stack, MagneticAttractionRingItem.getItemRange(stack) - 1);
                case 3 -> MagneticAttractionRingItem.setItemRange(stack, MagneticAttractionRingItem.getItemRange(stack) + 1);
                case 4 -> MagneticAttractionRingItem.setXpRange(stack, MagneticAttractionRingItem.getXpRange(stack) - 1);
                case 5 -> MagneticAttractionRingItem.setXpRange(stack, MagneticAttractionRingItem.getXpRange(stack) + 1);
            }
        });
    }
}
