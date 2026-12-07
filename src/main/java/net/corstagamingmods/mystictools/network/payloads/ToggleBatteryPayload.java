package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.BatteryItem;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ToggleBatteryPayload(int inventorySlot) implements CustomPacketPayload {
    public static final Type<ToggleBatteryPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "toggle_battery"));

    public static final StreamCodec<ByteBuf, ToggleBatteryPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT,
            ToggleBatteryPayload::inventorySlot,
            ToggleBatteryPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleOnServer(ToggleBatteryPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            var player = context.player();
            ItemStack stack = player.getInventory().getItem(payload.inventorySlot());
            if (stack.getItem() instanceof BatteryItem) {
                BatteryItem.setEnabled(stack, !BatteryItem.isEnabled(stack));
                player.getInventory().setChanged();
                player.containerMenu.broadcastChanges();
            }
        });
    }
}