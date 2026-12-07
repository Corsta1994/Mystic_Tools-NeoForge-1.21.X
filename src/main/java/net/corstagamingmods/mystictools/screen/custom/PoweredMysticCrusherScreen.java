package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.AutoTransferWidget;
import net.corstagamingmods.mystictools.client.screen.widget.RedstoneModeWidget;
import net.corstagamingmods.mystictools.client.screen.widget.SideConfigWidget;
import net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class PoweredMysticCrusherScreen extends AbstractContainerScreen<PoweredMysticCrusherMenu> {

    public PoweredMysticCrusherScreen(PoweredMysticCrusherMenu menu, Inventory playerInventory, Component title) {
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
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFFA855F7);

        // Unified Left Energy Bar
        int eX = x + 10, eY = y + 17, eW = 12, eH = 52;
        graphics.fill(eX, eY, eX + eW, eY + eH, 0xFF0F172A);
        graphics.renderOutline(eX, eY, eW, eH, 0xFF475569);
        long maxE = Math.max(1L, this.menu.getMaxEnergyStored());
        int fillH = (int) Math.round((eH - 2) * Math.min(1.0, (double) this.menu.getEnergyStored() / maxE));
        if (fillH != 0) {
            graphics.fill(eX + 1, eY + eH - 1 - fillH, eX + eW - 1, eY + eH - 1, 0xFF38BDF8);
        }

        // Input (56, 35), Progress Arrow, & Output (116, 35)
        drawSlot(graphics, x + 51, y + 34);
        drawSlot(graphics, x + 115, y + 34);

        int pX = x + 80, pY = y + 39, pW = 24, pH = 8;
        graphics.fill(pX, pY, pX + pW, pY + pH, 0xFF1E293B);
        int progW = (int) Math.round(pW * ((double) this.menu.getProgress() / Math.max(1, this.menu.getMaxProgress())));
        if (progW != 0) {
            graphics.fill(pX, pY, pX + progW, pY + pH, 0xFFE879F9);
        }

        // 3 Locked Upgrade Slots (Slots 2, 3, 4) + Ghost Icons
        for (int i = 0; i != 3; i++) drawSlot(graphics, x + 151, y + 16 + i * 18);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(2), UpgradeSlotHelper.ICON_SPEED);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(3), UpgradeSlotHelper.ICON_EFFICIENCY);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(4), UpgradeSlotHelper.ICON_CAPACITY);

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
        graphics.drawString(this.font, this.title, 28, 6, 0xE879F9, false);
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
        int pX = x + 80;
        int pY = y + 39;
        int pW = 24;
        int pH = 8;

        if (mouseX >= pX && mouseX <= pX + pW && mouseY >= pY && mouseY <= pY + pH)
        {
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("Show Recipes", this.menu.getRemainingTicks())),
                    mouseX, mouseY);
            return;
        }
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
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        net.neoforged.fml.ModList.get().isLoaded("jei");
        if (button == 0) {
            int pX = this.leftPos  + 80;
            int pY = this.topPos + 39;
            int pW = 24;
            int pH = 8;

            if (mouseX >= pX && mouseX <= pX + pW && mouseY >= pY && mouseY <= pY + pH) {
                net.corstagamingmods.mystictools.compat.jei.MysticToolsJeiPlugin.openCrushingRecipes();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
