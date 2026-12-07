package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.corstagamingmods.mystictools.network.payloads.JukeboxRemotePayload;
import net.corstagamingmods.mystictools.network.payloads.JukeboxRemoteStatusPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

public class JukeboxRemoteScreen extends Screen {

    private static JukeboxRemoteStatusPayload lastStatus = null;
    private final BlockPos jukeboxPos;

    public static void onStatusReceived(JukeboxRemoteStatusPayload payload) {
        lastStatus = payload;
        Minecraft mc = Minecraft.getInstance();
        if (payload.openScreen()) {
            mc.setScreen(new JukeboxRemoteScreen(payload.pos()));
        } else if (mc.screen instanceof JukeboxRemoteScreen) {
            mc.screen.init(mc, mc.getWindow().getGuiScaledWidth(), mc.getWindow().getGuiScaledHeight());
        }
    }

    public JukeboxRemoteScreen(BlockPos jukeboxPos) {
        super(Component.literal("Auto Jukebox Remote"));
        this.jukeboxPos = jukeboxPos;
    }

    private int getPanelWidth() {
        String song = lastStatus != null ? lastStatus.currentSong() : "Unknown";
        int textW = this.font.width("Now Playing: " + song) + 32;
        return Math.max(280, textW);
    }
    @Override public boolean isPauseScreen() { return false; }
    @Override
    protected void init() {
        super.init();
        this.clearWidgets();

        int panelW = getPanelWidth();
        int panelH = 104;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        boolean playing = lastStatus != null && lastStatus.playing();
        int mode = lastStatus != null ? lastStatus.playMode() : 0;
        String modeLabel = switch (mode) {
            case AutoJukeboxBlockEntity.MODE_SHUFFLE -> "Mode: Shuffle";
            case AutoJukeboxBlockEntity.MODE_REPEAT_ONE -> "Mode: Repeat 1";
            default -> "Mode: Order";
        };

        int btnW = (panelW - 40) / 3;
        addRenderableWidget(Button.builder(Component.literal(playing ? "Stop" : "Play"), btn -> {
                    boolean nowPlaying = !"Stop".equals(btn.getMessage().getString());
                    btn.setMessage(Component.literal(nowPlaying ? "Stop" : "Play"));
                    PacketDistributor.sendToServer(new JukeboxRemotePayload(jukeboxPos, 0));
                })
                .bounds(left + 14, top + 52, btnW, 18).build());

        addRenderableWidget(Button.builder(Component.literal("Prev"), btn ->
                        PacketDistributor.sendToServer(new JukeboxRemotePayload(jukeboxPos, 1)))
                .bounds(left + 20 + btnW, top + 52, btnW, 18).build());

        addRenderableWidget(Button.builder(Component.literal("Next"), btn ->
                        PacketDistributor.sendToServer(new JukeboxRemotePayload(jukeboxPos, 2)))
                .bounds(left + 26 + btnW * 2, top + 52, btnW, 18).build());

        addRenderableWidget(Button.builder(Component.literal(modeLabel), btn -> {
                    String cur = btn.getMessage().getString();
                    String nextLabel = cur.contains("Order") ? "Mode: Shuffle"
                            : (cur.contains("Shuffle") ? "Mode: Repeat 1" : "Mode: Order");
                    btn.setMessage(Component.literal(nextLabel));
                    PacketDistributor.sendToServer(new JukeboxRemotePayload(jukeboxPos, 3));
                })
                .bounds(left + 14, top + 76, panelW - 28, 18).build());
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        int panelW = getPanelWidth();
        int panelH = 104;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        graphics.fill(left, top, left + panelW, top + panelH, 0xF0151822);
        graphics.renderOutline(left, top, panelW, panelH, 0xFFE879F9);

        super.render(graphics, mouseX, mouseY, partialTick);

        String song = lastStatus != null ? lastStatus.currentSong() : "Unknown";
        graphics.drawCenteredString(this.font, "Auto Jukebox Remote", this.width / 2, top + 8, 0xE879F9);
        graphics.drawCenteredString(this.font, "Now Playing: " + song, this.width / 2, top + 28, 0x38BDF8);
    }
}
