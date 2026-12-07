package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.curios.CelestialFlightCharmItem;
import net.corstagamingmods.mystictools.item.curios.DragonsWrathAmuletItem;
import net.corstagamingmods.mystictools.compat.curios.CuriosSetBonusHandler;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record CurioConfigPayload(boolean isOffhand, int actionId) implements CustomPacketPayload {

    public static final Type<CurioConfigPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "curio_config"));

    public static final StreamCodec<ByteBuf, CurioConfigPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, CurioConfigPayload::isOffhand,
            ByteBufCodecs.VAR_INT, CurioConfigPayload::actionId,
            CurioConfigPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(CurioConfigPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            InteractionHand hand = payload.isOffhand() ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            ItemStack stack = player.getItemInHand(hand);

            if (stack.getItem() instanceof CelestialFlightCharmItem) {
                switch (payload.actionId()) {
                    case 0 -> CelestialFlightCharmItem.cycleSpeedIndex(stack);
                    case 1 -> CelestialFlightCharmItem.toggleNoMiningPenalty(stack);
                    case 2 -> CelestialFlightCharmItem.toggleHoverBrake(stack);
                    case 3 -> CelestialFlightCharmItem.toggleNightVision(stack);
                    case 4 -> CuriosSetBonusHandler.syncSetTogglesAcrossPlayer(
                            player, !CuriosSetBonusHandler.isSetSpeedEnabled(stack), CuriosSetBonusHandler.isSetEffectsEnabled(stack));
                    case 5 -> CuriosSetBonusHandler.syncSetTogglesAcrossPlayer(
                            player, CuriosSetBonusHandler.isSetSpeedEnabled(stack), !CuriosSetBonusHandler.isSetEffectsEnabled(stack));
                }
            } else if (stack.getItem() instanceof DragonsWrathAmuletItem) {
                switch (payload.actionId()) {
                    case 0 -> DragonsWrathAmuletItem.cycleBonusHealth(stack);
                    case 1 -> DragonsWrathAmuletItem.toggleShockwave(stack);
                    case 2 -> DragonsWrathAmuletItem.toggleFireImmune(stack);
                    case 3 -> DragonsWrathAmuletItem.toggleSoulShield(stack);
                    case 4 -> CuriosSetBonusHandler.syncSetTogglesAcrossPlayer(
                            player, !CuriosSetBonusHandler.isSetSpeedEnabled(stack), CuriosSetBonusHandler.isSetEffectsEnabled(stack));
                    case 5 -> CuriosSetBonusHandler.syncSetTogglesAcrossPlayer(
                            player, CuriosSetBonusHandler.isSetSpeedEnabled(stack), !CuriosSetBonusHandler.isSetEffectsEnabled(stack));
                }
            }
        });
    }
}
