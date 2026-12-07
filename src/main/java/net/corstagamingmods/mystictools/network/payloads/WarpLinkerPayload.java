package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.WarpLinkerItem;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.List;

public record WarpLinkerPayload(
        boolean mainHand,
        int action, // 0 = rename, 1 = delete, 2 = teleport, 3 = select
        int index,
        String newName
) implements CustomPacketPayload {

    public static final Type<WarpLinkerPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "warp_linker_action"));

    public static final StreamCodec<ByteBuf, WarpLinkerPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, WarpLinkerPayload::mainHand,
            ByteBufCodecs.VAR_INT, WarpLinkerPayload::action,
            ByteBufCodecs.VAR_INT, WarpLinkerPayload::index,
            ByteBufCodecs.STRING_UTF8, WarpLinkerPayload::newName,
            WarpLinkerPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(WarpLinkerPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            InteractionHand hand = payload.mainHand() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
            ItemStack stack = player.getItemInHand(hand);
            if (!(stack.getItem() instanceof WarpLinkerItem)) return;

            List<WarpLinkerItem.WarpEntry> entries = WarpLinkerItem.getEntries(stack);
            int idx = payload.index();
            if (idx < 0 || idx >= entries.size()) return;

            switch (payload.action()) {
                case 0 -> { // Rename
                    WarpLinkerItem.WarpEntry old = entries.get(idx);
                    String clean = payload.newName().isBlank() ? old.name() : payload.newName().trim();
                    entries.set(idx, new WarpLinkerItem.WarpEntry(clean, old.dim(), old.x(), old.y(), old.z()));
                    WarpLinkerItem.saveEntries(stack, entries, WarpLinkerItem.getSelectedIndex(stack));
                }
                case 1 -> { // Delete
                    entries.remove(idx);
                    WarpLinkerItem.saveEntries(stack, entries, Math.max(0, WarpLinkerItem.getSelectedIndex(stack) - 1));
                }
                case 2 -> { // Teleport
                    WarpLinkerItem.saveEntries(stack, entries, idx);
                    WarpLinkerItem.teleportToIndex(player, stack, idx);
                }
                case 3 -> { // Select
                    WarpLinkerItem.saveEntries(stack, entries, idx);
                }
            }
        });
    }
}