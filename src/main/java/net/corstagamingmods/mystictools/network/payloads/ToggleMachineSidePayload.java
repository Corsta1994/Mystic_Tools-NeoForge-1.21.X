package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.RelativeSide;
import net.corstagamingmods.mystictools.block.entity.machine.SideMode;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ToggleMachineSidePayload(BlockPos pos, RelativeSide side, boolean reset) implements CustomPacketPayload {
    public static final Type<ToggleMachineSidePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "toggle_machine_side"));

    public static final StreamCodec<ByteBuf, ToggleMachineSidePayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            ToggleMachineSidePayload::pos,
            ByteBufCodecs.VAR_INT.map(i -> RelativeSide.values()[i], RelativeSide::ordinal),
            ToggleMachineSidePayload::side,
            ByteBufCodecs.BOOL,
            ToggleMachineSidePayload::reset,
            ToggleMachineSidePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleOnServer(ToggleMachineSidePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player().level().getBlockEntity(payload.pos()) instanceof AbstractMachineBlockEntity machine) {
                if (context.player().distanceToSqr(payload.pos().getCenter()) <= 64.0) {
                    if (payload.reset()) {
                        machine.setSideMode(payload.side(), SideMode.NONE);
                    } else {
                        machine.cycleSideMode(payload.side());
                    }
                }
            }
        });
    }
}
