package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.KitCharmItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record KitCharmActionPayload(int actionType, int value, boolean mainHand) implements CustomPacketPayload {

    public static final Type<KitCharmActionPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "kit_charm_action"));

    public static final StreamCodec<ByteBuf, KitCharmActionPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, KitCharmActionPayload::actionType,
            ByteBufCodecs.INT, KitCharmActionPayload::value,
            ByteBufCodecs.BOOL, KitCharmActionPayload::mainHand,
            KitCharmActionPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(KitCharmActionPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            Player player = context.player();
            if (player == null) return;
            InteractionHand hand = payload.mainHand ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
            boolean isInHand = player.getItemInHand(hand).getItem() instanceof KitCharmItem;
            ItemStack stack = isInHand ? player.getItemInHand(hand) : KitCharmItem.findEquippedCharm(player);
            if (!(stack.getItem() instanceof KitCharmItem)) return;


            switch (payload.actionType) {
                case 0 -> { // Cycle or set variant
                    int next = payload.value < 0 ? (KitCharmItem.getVariant(stack) + 1) % 4 : payload.value;
                    KitCharmItem.setVariant(stack, next);
                    player.level().playSound(null, player.blockPosition(), SoundEvents.FOX_AMBIENT, SoundSource.PLAYERS, 0.7F, 1.3F);
                    player.displayClientMessage(Component.literal("Kit Form: " + KitCharmItem.VARIANT_NAMES[KitCharmItem.getVariant(stack)])
                            .withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD), true);
                }
                case 1 -> { // Toggle Keen Instincts
                    boolean cur = KitCharmItem.isPerkEnabled(stack, KitCharmItem.KEY_KEEN_INSTINCTS);
                    KitCharmItem.setPerkEnabled(stack, KitCharmItem.KEY_KEEN_INSTINCTS, !cur);
                }
                case 2 -> { // Toggle Lucky Pounce
                    boolean cur = KitCharmItem.isPerkEnabled(stack, KitCharmItem.KEY_LUCKY_POUNCE);
                    KitCharmItem.setPerkEnabled(stack, KitCharmItem.KEY_LUCKY_POUNCE, !cur);
                }
                case 3 -> { // Toggle Swift Tail
                    boolean cur = KitCharmItem.isPerkEnabled(stack, KitCharmItem.KEY_SWIFT_TAIL);
                    KitCharmItem.setPerkEnabled(stack, KitCharmItem.KEY_SWIFT_TAIL, !cur);
                }
                case 4 -> { // Set Name Color RGB
                    KitCharmItem.setNameColor(stack, payload.value);
                }
                case 5 -> { // Toggle Kit Mute
                    boolean cur = KitCharmItem.isMuted(stack);
                    KitCharmItem.setMuted(stack, !cur);
                }
            }
        });
    }
}
