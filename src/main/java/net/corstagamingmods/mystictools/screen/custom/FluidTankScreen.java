package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.AutoTransferWidget;
import net.corstagamingmods.mystictools.client.screen.widget.FluidTankRenderer;
import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.corstagamingmods.mystictools.client.screen.widget.RedstoneModeWidget;
import net.corstagamingmods.mystictools.client.screen.widget.SideConfigWidget;
import net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.fluids.FluidStack;

public class FluidTankScreen extends AbstractContainerScreen<FluidTankMenu> {

    public FluidTankScreen(FluidTankMenu menu, Inventory playerInventory, Component title) {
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

        MachineGuiRenderer.drawMachineBackground(graphics, x, y, this.imageWidth, this.imageHeight, 0xFF38BDF8);

        // Render Real Animated Fluid Texture inside Center Tank
        FluidStack fs = this.menu.blockEntity.getClientFluid();
        int cap = this.menu.blockEntity.getClientCapacity();
        FluidTankRenderer.renderFluidTank(graphics, fs, cap, x + 79, y + 16, 18, 54);


        // Draw slot frames behind all active slots
        for (var slot : this.menu.slots) {
            if (slot.isActive()) {
                MachineGuiRenderer.drawSlotFrame(graphics, x + slot.x - 1, y + slot.y - 1);
            }
        }

        // Capacity Upgrade Ghost Icons on Upgrade Slots (after Bucket In/Out slots 0 & 1)
        int machineSlotCount = this.menu.slots.size() - 36;
        for (int i = 2; i < machineSlotCount; i++) {
            UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(i), UpgradeSlotHelper.ICON_CAPACITY);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 8, 6, 0x38BDF8, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, 72, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int x = this.leftPos;
        int y = this.topPos;

        // Tank Hover Tooltip
        if (mouseX >= x + 79 && mouseX <= x + 97 && mouseY >= y + 16 && mouseY <= y + 70) {
            FluidStack fs = this.menu.blockEntity.getClientFluid();
            String fluidName = fs.isEmpty() ? "Empty" : fs.getHoverName().getString();
            graphics.renderTooltip(this.font,
                    Component.literal(fluidName + ": " + String.format("%,d / %,d mB", fs.getAmount(), this.menu.blockEntity.getClientCapacity())),
                    mouseX, mouseY);
            return;
        }

        int machineSlotCount = this.menu.slots.size() - 36;
        for (int i = 2; i < machineSlotCount; i++) {
            if (UpgradeSlotHelper.renderUpgradeTooltip(graphics, this.font, x, y, mouseX, mouseY,
                    this.menu.slots.get(i), "Capacity Upgrade Slot", "Increases fluid tank capacity")) return;
        }

        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
