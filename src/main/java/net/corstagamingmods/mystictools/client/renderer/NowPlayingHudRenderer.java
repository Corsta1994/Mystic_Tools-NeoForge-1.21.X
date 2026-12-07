package net.corstagamingmods.mystictools.client.renderer;

import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity;
import net.corstagamingmods.mystictools.item.custom.SoundLinkerItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxPlayable;
import net.neoforged.fml.ModList;

import java.awt.Color;

public class NowPlayingHudRenderer {

    private static String lastTrackKey = "";
    private static long trackStartMillis = 0L;
    private static double pausedElapsedSec = 0.0;

    public static ItemStack findEquippedOrCarriedLinker(Player player) {
        if (ModList.get().isLoaded("curios")) {
            var opt = top.theillusivec4.curios.api.CuriosApi.getCuriosInventory(player);
            if (opt.isPresent()) {
                var inv = opt.get().getEquippedCurios();
                for (int i = 0; i != inv.getSlots(); i++) {
                    ItemStack s = inv.getStackInSlot(i);
                    if (s.getItem() instanceof SoundLinkerItem && SoundLinkerItem.isBound(s)) return s;
                }
            }
        }
        for (int i = 0; i != player.getInventory().getContainerSize(); i++) {
            ItemStack s = player.getInventory().getItem(i);
            if (s.getItem() instanceof SoundLinkerItem && SoundLinkerItem.isBound(s)) return s;
        }
        return ItemStack.EMPTY;
    }

    public static void renderNowPlayingCard(GuiGraphics graphics, int hudX, int hudY) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.level == null) return;

        ItemStack linker = findEquippedOrCarriedLinker(player);
        if (linker.isEmpty()) return;

        BlockPos pos = SoundLinkerItem.getBoundPos(linker);
        String boundDim = SoundLinkerItem.getBoundDim(linker);
        if (pos == null) return;

        boolean sameDim = mc.level.dimension().location().toString().equals(boundDim);
        boolean playing = false;
        ItemStack activeDisc = ItemStack.EMPTY;
        String songTitle = "No Track Loaded";
        int totalSeconds = 0;

        if (sameDim && mc.level.getBlockEntity(pos) instanceof AutoJukeboxBlockEntity jukebox) {
            playing = jukebox.isPlaying();
            activeDisc = jukebox.inventory.getStackInSlot(jukebox.getCurrentSlot());
            if (!activeDisc.isEmpty()) {
                songTitle = MusicSynthesizerBlockEntity.getDiscSongTitle(activeDisc, mc.level);
                JukeboxPlayable playable = activeDisc.get(DataComponents.JUKEBOX_PLAYABLE);
                if (playable != null) {
                    var songOpt = playable.song().unwrap(mc.level.registryAccess());
                    if (songOpt.isPresent()) {
                        totalSeconds = Math.round(songOpt.get().value().lengthInSeconds());
                    }
                }
            }
        } else if (!sameDim) {
            songTitle = "Out of Dimension";
        } else {
            songTitle = "Jukebox Out of Range";
        }


        // Client-side elapsed playback timer (zero server overhead)
        // Exact elapsed playback timer synced from AutoJukeboxBlockEntity#songTicksRemaining
        int remainingTicks = 0;
        if (sameDim && mc.level.getBlockEntity(pos) instanceof AutoJukeboxBlockEntity jukebox) {
            remainingTicks = jukebox.getSongTicksRemaining();
        }

        long now = System.currentTimeMillis();
        String trackKey = pos.toShortString() + "|" + songTitle + "|" + totalSeconds + "|" + remainingTicks + "|" + playing;
        if (!trackKey.equals(lastTrackKey)) {
            lastTrackKey = trackKey;
            trackStartMillis = now;
            int totalTicks = totalSeconds * 20;
            int elapsedTicks = Math.max(0, totalTicks - remainingTicks);
            pausedElapsedSec = elapsedTicks / 20.0;
        }

        double elapsedSec;
        if (playing && totalSeconds > 0) {
            double subSecond = (now - trackStartMillis) / 1000.0;
            elapsedSec = Math.min(totalSeconds, pausedElapsedSec + subSecond);
        } else {
            elapsedSec = pausedElapsedSec;
        }


        int w = 158;
        int h = 44;

        // Sleek dark card background with rainbow-tinted border when playing
        float baseHue = (now % 6000L) / 6000.0F;
        int borderCol = playing ? (0xFF000000 | (Color.HSBtoRGB(baseHue, 0.75F, 0.95F) & 0x00FFFFFF)) : 0xFF475569;
        graphics.fill(hudX, hudY, hudX + w, hudY + h, 0xD8111622);
        graphics.renderOutline(hudX, hudY, w, h, borderCol);

        // Disc Icon on Left
        if (!activeDisc.isEmpty()) {
            graphics.renderItem(activeDisc, hudX + 5, hudY + 6);
        }

        // Song Title with smooth marquee scrolling when wider than 128px
        int titleBoxX = hudX + 25;
        int titleBoxW = 128;
        int textW = mc.font.width(songTitle);
        graphics.enableScissor(titleBoxX, hudY + 3, titleBoxX + titleBoxW, hudY + 15);
        if (textW <= titleBoxW) {
            graphics.drawString(mc.font, songTitle, titleBoxX, hudY + 5, 0xFFF8FAFC, false);
        } else {
            int overflow = textW - titleBoxW + 12;
            double cycleSec = (now % 8000L) / 1000.0; // 8-second smooth back-and-forth scroll
            double progress = cycleSec < 1.5 ? 0.0 : (cycleSec < 4.0 ? (cycleSec - 1.5) / 2.5 : (cycleSec < 5.5 ? 1.0 : 1.0 - (cycleSec - 5.5) / 2.5));
            int scrollX = titleBoxX - (int) Math.round(overflow * progress);
            graphics.drawString(mc.font, songTitle, scrollX, hudY + 5, 0xFFF8FAFC, false);
        }
        graphics.disableScissor();


        // Status Badge ("PLAYING" vs "STOPPED") + mm:ss / mm:ss Timer
        String statusText = playing ? "PLAYING" : "STOPPED";
        int statusCol = playing ? 0xFF4ADE80 : 0xFFF87171;
        graphics.drawString(mc.font, statusText, hudX + 25, hudY + 16, statusCol, false);

        String timeText = formatMmSs((int) elapsedSec) + " / " + formatMmSs(totalSeconds);
        int timeW = mc.font.width(timeText);
        graphics.drawString(mc.font, timeText, hudX + w - timeW - 6, hudY + 16, 0xFF94A3B8, false);

        // 16-Bar Live Rainbow Visualizer at Bottom of Card (100% Client-Side)
        int bars = 16;
        int barW = 7;
        int gap = 2;
        int startX = hudX + 7;
        int baseY = hudY + h - 4;
        int maxBarH = 12;

        for (int i = 0; i != bars; i++) {
            float barHue = (baseHue + (i / (float) bars) * 0.65F) % 1.0F;
            int barCol = playing
                    ? (0xFF000000 | (Color.HSBtoRGB(barHue, 0.85F, 1.0F) & 0x00FFFFFF))
                    : 0xFF334155;

            int barH = 2;
            if (playing) {
                double t = now / 140.0;
                double wave1 = Math.sin(t + i * 0.65);
                double wave2 = Math.cos(t * 1.7 - i * 0.4);
                double combined = Math.abs(wave1 * 0.6 + wave2 * 0.4);
                barH = 2 + (int) Math.round(combined * (maxBarH - 2));
            }
            int bx = startX + i * (barW + gap);
            graphics.fill(bx, baseY - barH, bx + barW, baseY, barCol);
        }
    }
    public static void renderPreviewCard(GuiGraphics graphics, int hudX, int hudY) {
        Minecraft mc = Minecraft.getInstance();
        long now = System.currentTimeMillis();
        int w = 158, h = 44;
        float baseHue = (now % 6000L) / 6000.0F;
        int borderCol = 0xFF000000 | (Color.HSBtoRGB(baseHue, 0.75F, 0.95F) & 0x00FFFFFF);
        graphics.fill(hudX, hudY, hudX + w, hudY + h, 0xD8111622);
        graphics.renderOutline(hudX, hudY, w, h, borderCol);

        graphics.renderItem(new ItemStack(net.minecraft.world.item.Items.MUSIC_DISC_CAT), hudX + 5, hudY + 6);
        graphics.drawString(mc.font, "Sound Linker (Preview)", hudX + 25, hudY + 5, 0xFFF8FAFC, false);
        graphics.drawString(mc.font, "PLAYING", hudX + 25, hudY + 16, 0xFF4ADE80, false);
        String timeText = "01:24 / 03:05";
        graphics.drawString(mc.font, timeText, hudX + w - mc.font.width(timeText) - 6, hudY + 16, 0xFF94A3B8, false);

        for (int i = 0; i != 16; i++) {
            float barHue = (baseHue + (i / 16.0F) * 0.65F) % 1.0F;
            int barCol = 0xFF000000 | (Color.HSBtoRGB(barHue, 0.85F, 1.0F) & 0x00FFFFFF);
            double t = now / 140.0;
            int barH = 2 + (int) Math.round(Math.abs(Math.sin(t + i * 0.65) * 0.6 + Math.cos(t * 1.7 - i * 0.4) * 0.4) * 10);
            int bx = hudX + 7 + i * 9;
            graphics.fill(bx, hudY + h - 4 - barH, bx + 7, hudY + h - 4, barCol);
        }
    }


    private static String formatMmSs(int totalSec) {
        int safe = Math.max(0, totalSec);
        return String.format("%02d:%02d", safe / 60, safe % 60);
    }
}
