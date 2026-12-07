package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.AutoTransferWidget;
import net.corstagamingmods.mystictools.client.screen.widget.RedstoneModeWidget;
import net.corstagamingmods.mystictools.client.screen.widget.SideConfigWidget;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class ElectricSmelterScreen extends AbstractContainerScreen<ElectricSmelterMenu> {

    private Button xpButton;

    public ElectricSmelterScreen(ElectricSmelterMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }


    @Override
    protected void init() {
        super.init();
        int panelX = this.leftPos - 52;

        this.addRenderableWidget(new SideConfigWidget(panelX, this.topPos + 10, this.menu.blockEntity));
        this.addRenderableWidget(new RedstoneModeWidget(panelX, this.topPos + 62, this.menu.blockEntity));
        this.addRenderableWidget(new AutoTransferWidget(panelX, this.topPos + 82, this.menu.blockEntity));
        xpButton = addRenderableWidget(Button.builder(
                Component.literal("XP: " + this.menu.getStoredXp()),
                btn -> {
                    if (this.minecraft != null && this.minecraft.gameMode != null) {
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, 0);
                    }
                }
        ).bounds(this.leftPos + 76, this.topPos + 57, 62, 16).build());
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFFF97316);

        // Vertical Energy Bar (Left)
        int eX = x + 10, eY = y + 17, eW = 12, eH = 52;
        graphics.fill(eX, eY, eX + eW, eY + eH, 0xFF0F172A);
        graphics.renderOutline(eX, eY, eW, eH, 0xFF475569);
        long maxE = Math.max(1L, this.menu.getMaxEnergyStored());
        int fillH = (int) Math.round((eH - 2) * Math.min(1.0, (double) this.menu.getEnergyStored() / maxE));
        if (fillH > 0) {
            graphics.fill(eX + 1, eY + eH - 1 - fillH, eX + eW - 1, eY + eH - 1, 0xFF38BDF8);
        }

        // Slots (Input, Output, 3 Upgrades)
        drawSlot(graphics, x + 55, y + 34);
        drawSlot(graphics, x + 115, y + 34);
        // 3 Locked Upgrade Slots + Ghost Icons
        for (int i = 0; i != 3; i++) {
            drawSlot(graphics, x + 151, y + 16 + i * 18);
        }
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(2), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_SPEED);
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(3), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_EFFICIENCY);
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(4), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_CAPACITY);

        // Progress Arrow
        int pX = x + 79, pY = y + 37, pW = 28, pH = 10;
        graphics.fill(pX, pY, pX + pW, pY + pH, 0xFF1E293B);
        int progW = (int) Math.round(pW * ((double) this.menu.getProgress() / this.menu.getMaxProgress()));
        if (progW > 0) {
            graphics.fill(pX, pY, pX + progW, pY + pH, 0xFFF97316);
        }

        // Player Inventory
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) drawSlot(graphics, x + 7 + col * 18, y + 83 + row * 18);
        }
        for (int col = 0; col < 9; col++) drawSlot(graphics, x + 7 + col * 18, y + 141);
    }

    private void drawSlot(GuiGraphics graphics, int sx, int sy) {
        graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
        graphics.renderOutline(sx, sy, 18, 18, 0xFF475569);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        xpButton.setMessage(Component.literal("XP: " + this.menu.getStoredXp()));
        graphics.drawString(this.font, this.title, 28, 6, 0xFB923C, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, 72, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        if (mouseX >= this.leftPos + 10 && mouseX <= this.leftPos + 22 && mouseY >= this.topPos + 17 && mouseY <= this.topPos + 69) {
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("%,d / %,d FE", this.menu.getEnergyStored(), this.menu.getMaxEnergyStored())),
                    mouseX, mouseY);
        } else {
            this.renderTooltip(graphics, mouseX, mouseY);
        }
        super.render(graphics, mouseX, mouseY, partialTick);
        int x = this.leftPos;
        int y = this.topPos;
        int max = MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get();
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(2),
                "Speed Upgrade Slot", "Increases processing speed (Max: " + max + ")")) return;
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(3),
                "Efficiency Upgrade Slot", "Reduces energy usage (Max: " + max + ")")) return;
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(4),
                "Capacity Upgrade Slot", "Increases FE buffer (Max: " + max + ")")) return;
        this.renderTooltip(graphics, mouseX, mouseY);

    }
}