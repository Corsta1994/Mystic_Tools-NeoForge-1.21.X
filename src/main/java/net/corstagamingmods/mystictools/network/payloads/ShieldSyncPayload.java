package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.armor.MysticShieldHelper;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ShieldSyncPayload(
        float currentShield,
        float maxShield,
        float rechargePerSec,
        int hitFlashTicks
) implements CustomPacketPayload {

    public static final Type<ShieldSyncPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "shield_sync"));

    public static final StreamCodec<ByteBuf, ShieldSyncPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT, ShieldSyncPayload::currentShield,
            ByteBufCodecs.FLOAT, ShieldSyncPayload::maxShield,
            ByteBufCodecs.FLOAT, ShieldSyncPayload::rechargePerSec,
            ByteBufCodecs.VAR_INT, ShieldSyncPayload::hitFlashTicks,
            ShieldSyncPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleClient(ShieldSyncPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> MysticShieldHelper.updateClientShield(
                payload.currentShield,
                payload.maxShield,
                payload.rechargePerSec,
                payload.hitFlashTicks
        ));
    }
}
