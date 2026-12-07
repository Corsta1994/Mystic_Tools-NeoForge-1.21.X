package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.FluidTankRenderer;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;

public class FluidBottlerScreen extends AbstractContainerScreen<FluidBottlerMenu> {

    private Button modeBtn;

    public FluidBottlerScreen(FluidBottlerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        modeBtn = addRenderableWidget(Button.builder(
                Component.literal("Mode: Fill Item"),
                btn -> {
                    if (this.minecraft != null && this.minecraft.gameMode != null) {
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, 0);
                    }
                }
        ).bounds(this.leftPos + 62, this.topPos + 50, 82, 18).build());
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
        int eX = x + 10, eY = y + 17, eW = 12, eH = 52;
        graphics.fill(eX, eY, eX + eW, eY + eH, 0xFF0F172A);
        graphics.renderOutline(eX, eY, eW, eH, 0xFF475569);
        long maxE = Math.max(1L, this.menu.getMaxEnergyStored());
        int fillH = (int) Math.round((eH - 2) * Math.min(1.0, (double) this.menu.getEnergyStored() / maxE));
        if (fillH != 0) {
            graphics.fill(eX + 1, eY + eH - 1 - fillH, eX + eW - 1, eY + eH - 1, 0xFF38BDF8);
        }

        // Fluid Tank Gauge (Next to Energy Bar)
        int tX = x + 28, tY = y + 17, tW = 18, tH = 52;
        graphics.fill(tX, tY, tX + tW, tY + tH, 0xFF0F172A);
        graphics.renderOutline(tX, tY, tW, tH, 0xFF475569);
        int fAmt = this.menu.getFluidAmount();
        if (fAmt != 0) {
            FluidStack stack = FluidTankRenderer.renderFluidTank(graphics, this.menu.blockEntity.tank.getFluid(), this.menu.blockEntity.tank.getCapacity(), x + 28, y + 17, 18, 52);
        }

        // Input Slot, Output Slot, & 3 Upgrade Slots
        drawSlot(graphics, x + 67, y + 25);
        drawSlot(graphics, x + 117, y + 25);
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

        // Direction Indicator between Input & Output
        String arrow = this.menu.isDrainMode() ? "<-" : "->";
        graphics.drawString(this.font, arrow, x + 87, y + 30, this.menu.isDrainMode() ? 0xFACC15 : 0x4ADE80, false);

        // Player Inventory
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
        modeBtn.setMessage(Component.literal(this.menu.isDrainMode() ? "Mode: Drain -> Tank" : "Mode: Tank -> Fill"));
        graphics.drawString(this.font, this.title, 36, 6, 0x38BDF8, false);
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
        } else if (mouseX >= x + 28 && mouseX <= x + 46 && mouseY >= y + 17 && mouseY <= y + 69) {
            FluidStack fs = this.menu.blockEntity.tank.getFluid();
            String fluidName = fs.isEmpty() ? "Empty" : fs.getHoverName().getString();
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("%s: %,d / %,d mB", fluidName, this.menu.getFluidAmount(), this.menu.getFluidCapacity())),
                    mouseX, mouseY);
        } else {
            this.renderTooltip(graphics, mouseX, mouseY);
        }
        super.render(graphics, mouseX, mouseY, partialTick);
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
