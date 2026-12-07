package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.corstagamingmods.mystictools.client.screen.widget.RedstoneModeWidget;
import net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class SolarPanelScreen extends AbstractContainerScreen<SolarPanelMenu> {

    public SolarPanelScreen(SolarPanelMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        int panelX = this.leftPos - 22;
        this.addRenderableWidget(new RedstoneModeWidget(panelX, this.topPos + 10, this.menu.blockEntity));
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFFFACC15);

        // Unified Left Energy Bar
        int eX = x + 10, eY = y + 17, eW = 12, eH = 52;
        graphics.fill(eX, eY, eX + eW, eY + eH, 0xFF0F172A);
        graphics.renderOutline(eX, eY, eW, eH, 0xFF475569);
        long maxE = Math.max(1L, this.menu.getMaxEnergyStored());
        int fillH = (int) Math.round((eH - 2) * Math.min(1.0, (double) this.menu.getEnergyStored() / maxE));
        if (fillH != 0) {
            graphics.fill(eX + 1, eY + eH - 1 - fillH, eX + eW - 1, eY + eH - 1, 0xFF38BDF8);
        }

        // 3 Locked Upgrade Slots + Ghost Icons
        for (int i = 0; i != 3; i++) drawSlot(graphics, x + 151, y + 16 + i * 18);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(0), UpgradeSlotHelper.ICON_SPEED);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(1), UpgradeSlotHelper.ICON_EFFICIENCY);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(2), UpgradeSlotHelper.ICON_CAPACITY);

        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) drawSlot(graphics, x + 7 + col * 18, y + 83 + row * 18);
        }
        for (int col = 0; col != 9; col++) drawSlot(graphics, x + 7 + col * 18, y + 141);
    }

    private void drawSlot(GuiGraphics graphics, int sx, int sy) {
        graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
        graphics.renderOutline(sx, sy, 18, 18, 0xFF475569);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 28, 6, 0xFACC15, false);
        long gen = this.menu.getGeneratingPerTick();
        int sky = this.menu.getSkyPercent();
        graphics.drawString(this.font, "Output: " + String.format("%,d", gen) + " FE/t", 34, 28, gen > 0 ? 0x4ADE80 : 0x94A3B8, false);
        graphics.drawString(this.font, "Sky Exposure: " + sky + "%", 34, 42, sky > 0 ? 0x38BDF8 : 0x64748B, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, 72, 0x94A3B8, false);
    }


    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int x = this.leftPos;
        int y = this.topPos;
        if (mouseX >= x + 10 && mouseX <= x + 22 && mouseY >= y + 17 && mouseY <= y + 69) {
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("%,d / %,d FE", this.menu.getEnergyStored(), this.menu.getMaxEnergyStored())),
                    mouseX, mouseY);
            return;
        }
        int max = MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get();
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(0),
                "Speed Upgrade Slot", "Increases processing speed (Max: " + max + ")")) return;
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(1),
                "Efficiency Upgrade Slot", "Reduces energy usage (Max: " + max + ")")) return;
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(2),
                "Capacity Upgrade Slot", "Increases FE buffer (Max: " + max + ")")) return;
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
