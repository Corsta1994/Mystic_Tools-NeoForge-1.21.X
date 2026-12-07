package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ToggleAutoTransferPayload(BlockPos pos, boolean isOutput) implements CustomPacketPayload {
    public static final Type<ToggleAutoTransferPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "toggle_auto_transfer"));

    public static final StreamCodec<ByteBuf, ToggleAutoTransferPayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            ToggleAutoTransferPayload::pos,
            ByteBufCodecs.BOOL,
            ToggleAutoTransferPayload::isOutput,
            ToggleAutoTransferPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleOnServer(ToggleAutoTransferPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player().level().getBlockEntity(payload.pos()) instanceof AbstractMachineBlockEntity machine) {
                if (context.player().distanceToSqr(payload.pos().getCenter()) <= 64.0) {
                    if (payload.isOutput()) {
                        machine.toggleAutoOutput();
                    } else {
                        machine.toggleAutoInput();
                    }
                }
            }
        });
    }
}
