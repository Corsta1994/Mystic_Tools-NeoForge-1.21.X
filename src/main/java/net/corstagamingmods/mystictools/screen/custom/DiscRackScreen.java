package net.corstagamingmods.mystictools.screen.custom;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class DiscRackScreen extends AbstractContainerScreen<DiscRackMenu> {

    public DiscRackScreen(DiscRackMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 154;
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFFD97706);

        for (int row = 0; row != 2; row++) {
            for (int col = 0; col != 8; col++) {
                drawSlot(graphics, x + 16 + col * 18, y + 19 + row * 20);
            }
        }

        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) drawSlot(graphics, x + 7 + col * 18, y + 71 + row * 18);
        }
        for (int col = 0; col != 9; col++) drawSlot(graphics, x + 7 + col * 18, y + 129);
    }

    private void drawSlot(GuiGraphics graphics, int sx, int sy) {
        graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
        graphics.renderOutline(sx, sy, 18, 18, 0xFF475569);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 8, 6, 0xFBBF24, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, 60, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
