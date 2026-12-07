package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.EnergyStorageBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ToggleChargeModePayload(BlockPos pos) implements CustomPacketPayload {
    public static final Type<ToggleChargeModePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "toggle_charge_mode"));

    public static final StreamCodec<ByteBuf, ToggleChargeModePayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            ToggleChargeModePayload::pos,
            ToggleChargeModePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleOnServer(ToggleChargeModePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player().level().getBlockEntity(payload.pos()) instanceof EnergyStorageBlockEntity cell) {
                if (context.player().distanceToSqr(payload.pos().getCenter()) <= 64.0) {
                    cell.toggleDischargeMode();
                }
            }
        });
    }
}
