package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.network.payloads.WirelessRedstonePayload;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

public class WirelessRedstoneScreen extends AbstractContainerScreen<WirelessRedstoneMenu> {

    private EditBox frequencyBox;
    private Button modeBtn;
    private Button scopeBtn;

    private boolean receiverMode;
    private boolean isPublic;

    public WirelessRedstoneScreen(WirelessRedstoneMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 114;
    }

    @Override
    protected void init() {
        super.init();
        int x = this.leftPos;
        int y = this.topPos;

        this.receiverMode = this.menu.blockEntity.isReceiverMode();
        this.isPublic = this.menu.blockEntity.isPublic();

        frequencyBox = new EditBox(this.font, x + 12, y + 30, 152, 16, Component.literal("Frequency"));
        frequencyBox.setMaxLength(32);
        frequencyBox.setValue(this.menu.blockEntity.getFrequency());
        addRenderableWidget(frequencyBox);
        setInitialFocus(frequencyBox);

        modeBtn = addRenderableWidget(Button.builder(
                Component.literal(getModeLabel()),
                btn -> {
                    receiverMode = !receiverMode;
                    btn.setMessage(Component.literal(getModeLabel()));
                    sendUpdate();
                }
        ).bounds(x + 12, y + 54, 74, 18).build());

        scopeBtn = addRenderableWidget(Button.builder(
                Component.literal(getScopeLabel()),
                btn -> {
                    isPublic = !isPublic;
                    btn.setMessage(Component.literal(getScopeLabel()));
                    sendUpdate();
                }
        ).bounds(x + 90, y + 54, 74, 18).build());

        addRenderableWidget(Button.builder(
                Component.literal("Save Frequency"),
                btn -> {
                    sendUpdate();
                    this.onClose();
                }
        ).bounds(x + 12, y + 78, 152, 18).build());
    }

    private String getModeLabel() {
        return receiverMode ? "Mode: RX (Recv)" : "Mode: TX (Send)";
    }

    private String getScopeLabel() {
        return isPublic ? "Channel: Public" : "Channel: Private";
    }

    private void sendUpdate() {
        PacketDistributor.sendToServer(new WirelessRedstonePayload(
                this.menu.blockEntity.getBlockPos(),
                frequencyBox.getValue(),
                receiverMode,
                isPublic
        ));
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ENTER || keyCode == GLFW.GLFW_KEY_KP_ENTER) {
            sendUpdate();
            this.onClose();
            return true;
        }
        if (frequencyBox.isFocused()) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
                sendUpdate();
                this.onClose();
                return true;
            }
            return frequencyBox.keyPressed(keyCode, scanCode, modifiers);
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;
        int borderColor = this.menu.blockEntity.isDimensional() ? 0xFFA855F7 : 0xFFEF4444;

        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, borderColor);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        int titleColor = this.menu.blockEntity.isDimensional() ? 0xC084FC : 0xF87171;
        graphics.drawString(this.font, this.title, 10, 6, titleColor, false);

        String rangeText = this.menu.blockEntity.isDimensional()
                ? "Range: Infinite (Cross-Dim)"
                : "Range: " + CuriosAndUtilityConfig.WIRELESS_REDSTONE_RANGE.get() + " blocks";
        graphics.drawString(this.font, "Freq: (" + rangeText + ")", 12, 19, 0x94A3B8, false);
    }
}
