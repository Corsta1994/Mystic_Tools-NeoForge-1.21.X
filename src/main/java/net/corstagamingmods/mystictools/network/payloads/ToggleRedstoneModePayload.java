package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ToggleRedstoneModePayload(BlockPos pos) implements CustomPacketPayload {
    public static final Type<ToggleRedstoneModePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "toggle_redstone_mode"));

    public static final StreamCodec<ByteBuf, ToggleRedstoneModePayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            ToggleRedstoneModePayload::pos,
            ToggleRedstoneModePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleOnServer(ToggleRedstoneModePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player().level().getBlockEntity(payload.pos()) instanceof AbstractMachineBlockEntity machine) {
                // Verify player is within 8 blocks before cycling redstone mode
                if (context.player().distanceToSqr(payload.pos().getCenter()) <= 64.0) {
                    machine.cycleRedstoneMode();
                }
            }
        });
    }
}
