package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.custom.WirelessRedstoneControllerItem;
import net.corstagamingmods.mystictools.network.payloads.WirelessControllerPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class WirelessControllerScreen extends Screen {

    private final @org.jetbrains.annotations.Nullable InteractionHand hand;
    private final ItemStack directStack;
    private int selectedIdx;
    private EditBox labelBox;
    private EditBox freqBox;
    private EditBox pulseBox;
    private boolean isPublic;
    private boolean toggleMode;

    public static void openClient(InteractionHand hand) {
        Minecraft.getInstance().setScreen(new WirelessControllerScreen(hand));
    }

    public static void openClient(ItemStack stack) {
        Minecraft.getInstance().setScreen(new WirelessControllerScreen(stack));
    }
    @Override public boolean isPauseScreen() { return false; }
    public WirelessControllerScreen(InteractionHand hand) {
        super(Component.literal("Wireless Redstone Controller"));
        this.hand = hand;
        this.directStack = ItemStack.EMPTY;
    }

    public WirelessControllerScreen(ItemStack directStack) {
        super(Component.literal("Wireless Redstone Controller"));
        this.hand = null;
        this.directStack = directStack;
    }

    private ItemStack getStack() {
        if (!directStack.isEmpty()) return directStack;
        if (this.minecraft == null || this.minecraft.player == null || hand == null) return ItemStack.EMPTY;
        return this.minecraft.player.getItemInHand(hand);
    }



    @Override
    protected void init() {
        super.init();
        this.clearWidgets();

        ItemStack stack = getStack();
        List<WirelessRedstoneControllerItem.ChannelEntry> channels = WirelessRedstoneControllerItem.getChannels(stack);
        if (selectedIdx < 0 || selectedIdx >= channels.size()) {
            selectedIdx = WirelessRedstoneControllerItem.getSelectedIndex(stack);
        }
        WirelessRedstoneControllerItem.ChannelEntry cur = channels.get(selectedIdx);
        this.isPublic = cur.isPublic();
        this.toggleMode = cur.toggleMode();

        int panelW = 248;
        int panelH = 182;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        // Channel Selector (< / >)
        addRenderableWidget(Button.builder(Component.literal("<"), btn -> {
            selectedIdx = (selectedIdx - 1 + 8) % 8;
            this.init();
        }).bounds(left + 12, top + 22, 22, 18).build());

        addRenderableWidget(Button.builder(Component.literal(">"), btn -> {
            selectedIdx = (selectedIdx + 1) % 8;
            this.init();
        }).bounds(left + panelW - 34, top + 22, 22, 18).build());

        // Custom Display Name Box (e.g. "Jukebox")
        labelBox = new EditBox(this.font, left + 12, top + 56, panelW - 24, 16, Component.literal("Display Name"));
        labelBox.setMaxLength(28);
        labelBox.setValue(cur.label());
        addRenderableWidget(labelBox);

        // Frequency Identifier Box (e.g. "music")
        freqBox = new EditBox(this.font, left + 12, top + 88, panelW - 24, 16, Component.literal("Frequency ID"));
        freqBox.setMaxLength(32);
        freqBox.setValue(cur.frequency());
        addRenderableWidget(freqBox);

        // Public/Private & Pulse/Toggle Buttons
        addRenderableWidget(Button.builder(Component.literal(isPublic ? "Scope: Public" : "Scope: Private"), btn -> {
            isPublic = !isPublic;
            btn.setMessage(Component.literal(isPublic ? "Scope: Public" : "Scope: Private"));
        }).bounds(left + 12, top + 112, 108, 18).build());

        addRenderableWidget(Button.builder(Component.literal(toggleMode ? "Mode: Toggle" : "Mode: Pulse"), btn -> {
            toggleMode = !toggleMode;
            btn.setMessage(Component.literal(toggleMode ? "Mode: Toggle" : "Mode: Pulse"));
        }).bounds(left + 128, top + 112, 108, 18).build());

        // Custom Pulse Length Input (Ticks: 1..1200)
        pulseBox = new EditBox(this.font, left + 128, top + 135, 108, 16, Component.literal("Pulse Ticks"));
        pulseBox.setMaxLength(4);
        pulseBox.setValue(String.valueOf(cur.pulseTicks()));
        addRenderableWidget(pulseBox);

        // Save Channel Button
        addRenderableWidget(Button.builder(Component.literal("Save Channel"), btn -> {
            int parsedTicks = 10;
            try {
                parsedTicks = Mth.clamp(Integer.parseInt(pulseBox.getValue().trim()), 1, 1200);
            } catch (NumberFormatException ignored) {}

            List<WirelessRedstoneControllerItem.ChannelEntry> updated = WirelessRedstoneControllerItem.getChannels(stack);
            updated.set(selectedIdx, new WirelessRedstoneControllerItem.ChannelEntry(
                    labelBox.getValue(), freqBox.getValue(), isPublic, toggleMode, parsedTicks));
            WirelessRedstoneControllerItem.saveChannels(stack, updated, selectedIdx);

            PacketDistributor.sendToServer(new WirelessControllerPayload(
                    hand == InteractionHand.MAIN_HAND,
                    selectedIdx,
                    labelBox.getValue(),
                    freqBox.getValue(),
                    isPublic,
                    toggleMode,
                    parsedTicks
            ));
            this.onClose();
        }).bounds(left + 12, top + 156, panelW - 24, 18).build());
    }
    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        int panelW = 248;
        int panelH = 182;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        graphics.fill(left, top, left + panelW, top + panelH, 0xF0151822);
        graphics.renderOutline(left, top, panelW, panelH, 0xFFEF4444);

        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawCenteredString(this.font, "Wireless Redstone Controller", this.width / 2, top + 8, 0xF87171);
        graphics.drawCenteredString(this.font, "Channel " + (selectedIdx + 1) + " / 8", this.width / 2, top + 27, 0x38BDF8);
        graphics.drawString(this.font, "Custom Display Name:", left + 12, top + 45, 0xCBD5E1, false);
        graphics.drawString(this.font, "Frequency Identifier:", left + 12, top + 77, 0xCBD5E1, false);
        graphics.drawString(this.font, "Pulse Length (ticks):", left + 12, top + 139, 0x94A3B8, false);
    }
}
