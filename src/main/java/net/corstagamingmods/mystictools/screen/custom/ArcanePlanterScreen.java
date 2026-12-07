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

public class ArcanePlanterScreen extends AbstractContainerScreen<ArcanePlanterMenu> {

    private Button areaBtn;
    private Button previewBtn;

    public ArcanePlanterScreen(ArcanePlanterMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 188;
        this.inventoryLabelY = 94;
    }

    @Override
    protected void init() {
        super.init();
        int x = this.leftPos;
        int y = this.topPos;
        int panelX = this.leftPos - 52;

        this.addRenderableWidget(new SideConfigWidget(panelX, this.topPos + 10, this.menu.blockEntity));
        this.addRenderableWidget(new RedstoneModeWidget(panelX, this.topPos + 62, this.menu.blockEntity));
        this.addRenderableWidget(new AutoTransferWidget(panelX, this.topPos + 82, this.menu.blockEntity));

        areaBtn = addRenderableWidget(Button.builder(Component.literal("Area: 9x9"), btn -> clickBtn(0))
                .bounds(x + 44, y + 78, 66, 15).build());
        previewBtn = addRenderableWidget(Button.builder(Component.literal("Box: OFF"), btn -> clickBtn(1))
                .bounds(x + 114, y + 78, 54, 15).build());
    }

    private void clickBtn(int id) {
        if (this.minecraft != null && this.minecraft.gameMode != null) {
            this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, id);
        }
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFF38BDF8);

        // Energy Bar (Far Left)
        int eX = x + 8, eY = y + 21, eW = 10, eH = 52;
        graphics.fill(eX, eY, eX + eW, eY + eH, 0xFF0F172A);
        graphics.renderOutline(eX, eY, eW, eH, 0xFF475569);
        long maxE = Math.max(1L, this.menu.getMaxEnergyStored());
        int fillH = (int) Math.round((eH - 2) * Math.min(1.0, (double) this.menu.getEnergyStored() / maxE));
        if (fillH > 0) {
            graphics.fill(eX + 1, eY + eH - 1 - fillH, eX + eW - 1, eY + eH - 1, 0xFF38BDF8);
        }

        // Water Tank Bar (Next to Energy Bar)
        int wX = x + 22, wY = y + 21, wW = 10, wH = 52;
        graphics.fill(wX, wY, wX + wW, wY + wH, 0xFF0F172A);
        graphics.renderOutline(wX, wY, wW, wH, 0xFF475569);
        net.neoforged.neoforge.fluids.FluidStack fs = this.menu.blockEntity.waterTank.getFluid();
        int cap = this.menu.blockEntity.waterTank.getCapacity();
        net.corstagamingmods.mystictools.client.screen.widget.FluidTankRenderer.renderFluidTank(
                graphics, fs, cap, x + 22, y + 21, 10, 52
        );


        // 3x3 Seed Slots, 3 Fertilizer Slots, 3 Upgrade Slots
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) drawSlot(graphics, x + 43 + col * 18, y + 21 + row * 18);
        }
        for (int i = 0; i < 3; i++) drawSlot(graphics, x + 115, y + 21 + i * 18);
        // 3 Locked Upgrade Slots + Ghost Icons
        for (int i = 0; i != 3; i++) {
            drawSlot(graphics, x + 151, y + 16 + i * 18);
        }
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(12), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_SPEED);
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(13), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_EFFICIENCY);
        net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderGhostIcon(
                graphics, x, y, this.menu.slots.get(14), net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.ICON_CAPACITY);

        // Player Inventory
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) drawSlot(graphics, x + 7 + col * 18, y + 105 + row * 18);
        }
        for (int col = 0; col < 9; col++) drawSlot(graphics, x + 7 + col * 18, y + 163);
    }

    private void drawSlot(GuiGraphics graphics, int sx, int sy) {
        graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
        graphics.renderOutline(sx, sy, 18, 18, 0xFF475569);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        int size = this.menu.getRadius() * 2 + 1;
        areaBtn.setMessage(Component.literal("Area: " + size + "x" + size));
        previewBtn.setMessage(Component.literal(this.menu.isShowPreview() ? "Box: ON" : "Box: OFF"));

        graphics.drawString(this.font, this.title, 8, 6, 0x38BDF8, false);
        graphics.drawString(this.font, "Fert", 113, 10, 0x4ADE80, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, this.inventoryLabelY, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int x = this.leftPos;
        int y = this.topPos;
        if (mouseX >= x + 8 && mouseX <= x + 18 && mouseY >= y + 21 && mouseY <= y + 73) {
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("%,d / %,d FE", this.menu.getEnergyStored(), this.menu.getMaxEnergyStored())),
                    mouseX, mouseY);
        } else if (mouseX >= x + 22 && mouseX <= x + 32 && mouseY >= y + 21 && mouseY <= y + 73) {
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("Water: %,d / %,d mB", this.menu.getWaterAmount(), this.menu.getWaterCapacity())),
                    mouseX, mouseY);
        } else {
            this.renderTooltip(graphics, mouseX, mouseY);
        }
        super.render(graphics, mouseX, mouseY, partialTick);
        int max = MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get();
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(12),
                "Speed Upgrade Slot", "Increases processing speed (Max: " + max + ")")) return;
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(13),
                "Efficiency Upgrade Slot", "Reduces energy usage (Max: " + max + ")")) return;
        if (net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper.renderSlotTooltip(
                graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(14),
                "Capacity Upgrade Slot", "Increases FE buffer (Max: " + max + ")")) return;
        this.renderTooltip(graphics, mouseX, mouseY);

    }
}
