package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record CycleWrenchModePayload(boolean reverse) implements CustomPacketPayload {
    public static final Type<CycleWrenchModePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "cycle_wrench_mode"));

    public static final StreamCodec<ByteBuf, CycleWrenchModePayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            CycleWrenchModePayload::reverse,
            CycleWrenchModePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleOnServer(CycleWrenchModePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            var player = context.player();
            ItemStack main = player.getMainHandItem();
            if (main.getItem() instanceof MysticWrenchItem) {
                MysticWrenchItem.cycleMode(main, player, payload.reverse());
                return;
            }
            ItemStack off = player.getOffhandItem();
            if (off.getItem() instanceof MysticWrenchItem) {
                MysticWrenchItem.cycleMode(off, player, payload.reverse());
            }
        });
    }
}
