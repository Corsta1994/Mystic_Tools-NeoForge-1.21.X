package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record JukeboxRemotePayload(
        BlockPos jukeboxPos,
        int action // -1 = request status for GUI, 0 = Play/Stop, 1 = Prev, 2 = Next, 3 = CycleMode
) implements CustomPacketPayload {

    public static final Type<JukeboxRemotePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "jukebox_remote_cmd"));

    public static final StreamCodec<ByteBuf, JukeboxRemotePayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, JukeboxRemotePayload::jukeboxPos,
            ByteBufCodecs.VAR_INT, JukeboxRemotePayload::action,
            JukeboxRemotePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(JukeboxRemotePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            executeActionOnServer(player, payload.jukeboxPos(), payload.action());
        });
    }

    public static void executeActionOnServer(ServerPlayer player, BlockPos pos, int action) {
        ServerLevel level = player.serverLevel();
        if (!level.isLoaded(pos) || !(level.getBlockEntity(pos) instanceof AutoJukeboxBlockEntity jukebox)) {
            player.displayClientMessage(Component.literal("Bound Auto Jukebox is unloaded or missing!").withStyle(ChatFormatting.RED), true);
            return;
        }

        switch (action) {
            case 0 -> {
                jukebox.togglePlaying();
                player.displayClientMessage(Component.literal("Auto Jukebox: " + (jukebox.isPlaying() ? "PLAYING" : "STOPPED"))
                        .withStyle(ChatFormatting.AQUA), true);
            }
            case 1 -> {
                jukebox.previousTrack();
                player.displayClientMessage(Component.literal("Auto Jukebox: Previous Track").withStyle(ChatFormatting.AQUA), true);
            }
            case 2 -> {
                jukebox.nextTrack();
                player.displayClientMessage(Component.literal("Auto Jukebox: Next Track").withStyle(ChatFormatting.AQUA), true);
            }
            case 3 -> {
                jukebox.cyclePlayMode();
                String modeName = switch (jukebox.getPlayMode()) {
                    case AutoJukeboxBlockEntity.MODE_SHUFFLE -> "Shuffle";
                    case AutoJukeboxBlockEntity.MODE_REPEAT_ONE -> "Repeat 1";
                    default -> "Order";
                };
                player.displayClientMessage(Component.literal("Auto Jukebox Mode: " + modeName).withStyle(ChatFormatting.GOLD), true);
            }
        }

        ItemStack activeDisc = jukebox.inventory.getStackInSlot(jukebox.getCurrentSlot());
        String songName = net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity.getDiscSongTitle(activeDisc, level);
        PacketDistributor.sendToPlayer(player, new JukeboxRemoteStatusPayload(
                pos, songName, jukebox.isPlaying(), jukebox.getPlayMode(), action == -1));
    }
}
