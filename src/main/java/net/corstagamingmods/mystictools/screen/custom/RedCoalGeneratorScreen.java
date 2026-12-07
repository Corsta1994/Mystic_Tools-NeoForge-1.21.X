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

public class RedCoalGeneratorScreen extends AbstractContainerScreen<RedCoalGeneratorMenu> {
    public RedCoalGeneratorScreen(RedCoalGeneratorMenu menu, Inventory playerInventory, Component title) {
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
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFFEF4444);

        for (var slot : this.menu.slots) {
            if (slot.isActive()) {
                drawSlot(graphics, x + slot.x - 1, y + slot.y - 1);
            }
        }
        // Unified Left Energy Bar
        int eX = x + 10, eY = y + 17, eW = 12, eH = 52;
        graphics.fill(eX, eY, eX + eW, eY + eH, 0xFF0F172A);
        graphics.renderOutline(eX, eY, eW, eH, 0xFF475569);
        long maxE = Math.max(1L, this.menu.getMaxEnergyStored());
        int fillH = (int) Math.round((eH - 2) * Math.min(1.0, (double) this.menu.getEnergyStored() / maxE));
        if (fillH != 0) {
            graphics.fill(eX + 1, eY + eH - 1 - fillH, eX + eW - 1, eY + eH - 1, 0xFF38BDF8);
        }
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(4), UpgradeSlotHelper.ICON_BATTERY_POWER);
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(1), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_SPEED);
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(2), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_EFFICIENCY);
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(3), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_CAPACITY);

        // Flame Burn Bar positioned directly above Fuel Slot (Slot 0)
        var fuelSlot = this.menu.slots.get(0);
        int bX = x + fuelSlot.x + 2, bY = y + fuelSlot.y - 18, bW = 12, bH = 14;
        graphics.fill(bX, bY, bX + bW, bY + bH, 0xFF1E293B);
            int burnH = Math.max(2, (int) Math.round(bH * ((double) this.menu.getProgress() / Math.max(1, this.menu.getMaxProgress()))));
            graphics.fill(bX, bY + bH - burnH, bX + bW, bY + bH, 0xFFFB923C);
    }

    private void drawSlot(GuiGraphics graphics, int sx, int sy) {
        graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
        graphics.renderOutline(sx, sy, 18, 18, 0xFF475569);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 28, 6, 0xF87171, false);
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
        var fuelSlot = this.menu.slots.get(0);
        int bX = x + fuelSlot.x + 2, bY = y + fuelSlot.y - 18, bW = 12, bH = 14;
        if (mouseX >= bX && mouseX <= bX + bW && mouseY >= bY && mouseY <= bY + bH)
        {
            graphics.renderTooltip(this.font,
                    Component.literal("Show Fuels"),
                    mouseX, mouseY);
            return;
        }
        if (UpgradeSlotHelper.renderSlotTooltip(graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(4),
                "Charge Slot", "Accepts any item that stores FE")) return;
        int max = MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get();
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(1),
                "Speed Upgrade Slot", "Increases processing speed (Max: " + max + ")")) return;
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(2),
                "Efficiency Upgrade Slot", "Reduces energy usage (Max: " + max + ")")) return;
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(3),
                "Capacity Upgrade Slot", "Increases FE buffer (Max: " + max + ")")) return;
        this.renderTooltip(graphics, mouseX, mouseY);
    }
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        net.neoforged.fml.ModList.get().isLoaded("jei");
        if (button == 0) {
            int x = this.leftPos;
            int y = this.topPos;
            var fuelSlot = this.menu.slots.get(0);
            int bX = x + fuelSlot.x + 2, bY = y + fuelSlot.y - 18, bW = 12, bH = 14;
            if (mouseX >= bX && mouseX <= bX + bW && mouseY >= bY && mouseY <= bY + bH) {
                net.corstagamingmods.mystictools.compat.jei.MysticToolsJeiPlugin.openGeneratorRecipes();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
