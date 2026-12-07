package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.event.TomeEvents;
import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.corstagamingmods.mystictools.screen.custom.TomeMenu;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record TomeActionPayload(
        int action, // 0 = openTomeKeybind, 1 = toggleMaster, 2 = toggleSlot, 3 = toggleAbility
        int slotIndex,
        String abilityKey
) implements CustomPacketPayload {

    public static final Type<TomeActionPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "tome_action"));

    public static final StreamCodec<ByteBuf, TomeActionPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, TomeActionPayload::action,
            ByteBufCodecs.VAR_INT, TomeActionPayload::slotIndex,
            ByteBufCodecs.STRING_UTF8, TomeActionPayload::abilityKey,
            TomeActionPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(TomeActionPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;

            ItemStack tome = (player.containerMenu instanceof TomeMenu tm)
                    ? tm.tomeStack
                    : TomeEvents.findActiveTome(player);
            if (tome.isEmpty() || !(tome.getItem() instanceof MysticTomeItem)) return;


            switch (payload.action()) {
                case 0 -> MysticTomeItem.openTomeMenu(player, tome, 2);
                case 1 -> MysticTomeItem.setMasterEnabled(tome, !MysticTomeItem.isMasterEnabled(tome));
                case 2 -> {
                    if (payload.slotIndex() >= 0 && payload.slotIndex() < MysticTomeItem.TOTAL_SLOTS) {
                        MysticTomeItem.toggleSlotEnabled(tome, payload.slotIndex());
                    }
                }
                case 3 -> MysticTomeItem.toggleAbilityFlag(tome, payload.abilityKey(), true);
                case 4 -> { if (player.containerMenu instanceof TomeMenu tm) tm.setPageMode(payload.slotIndex() == 1); }
            }
        });
    }
}
