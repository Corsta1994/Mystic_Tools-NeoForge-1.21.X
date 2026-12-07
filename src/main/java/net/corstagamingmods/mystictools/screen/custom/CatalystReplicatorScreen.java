package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.*;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.fluids.FluidStack;

public class CatalystReplicatorScreen extends AbstractContainerScreen<CatalystReplicatorMenu> {

    public CatalystReplicatorScreen(CatalystReplicatorMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 204;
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
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFF38BDF8);

        // Unified Left Energy Bar
        int eX = x + 10, eY = y + 17, eW = 12, eH = 52;
        graphics.fill(eX, eY, eX + eW, eY + eH, 0xFF0F172A);
        graphics.renderOutline(eX, eY, eW, eH, 0xFF475569);
        long maxE = Math.max(1L, this.menu.getMaxEnergyStored());
        int fillH = (int) Math.round((eH - 2) * Math.min(1.0, (double) this.menu.getEnergyStored() / maxE));
        if (fillH != 0) {
            graphics.fill(eX + 1, eY + eH - 1 - fillH, eX + eW - 1, eY + eH - 1, 0xFF38BDF8);
        }
        // Input Fluid Tank Gauge
        int iX = x + 26, iY = y + 17, iW = 12, iH = 52;
        graphics.fill(iX, iY, iX + iW, iY + iH, 0xFF0F172A);
        graphics.renderOutline(iX, iY, iW,iH, 0xFF475569);
        int iAmt = this.menu.getInputFluidAmount();
        if (iAmt != 0) {
            FluidStack stack = FluidTankRenderer.renderFluidTank(graphics, this.menu.blockEntity.inputFluidTank.getFluid(), this.menu.blockEntity.inputFluidTank.getCapacity(), x + 26, y + 17, 12, 52);
        }
        // Output Fluid Tank Gauge
        int oX = x + 128, oY = y + 38, oW = 12, oH = 32;
        graphics.fill(oX, oY, oX + oW, oY + oH, 0xFF0F172A);
        graphics.renderOutline(oX, oY, oW, oH, 0xFF475569);
        int oAmt = this.menu.getOutputFluidAmount();
        if (oAmt != 0) {
            FluidStack stack = FluidTankRenderer.renderFluidTank(graphics, this.menu.blockEntity.outputFluidTank.getFluid(), this.menu.blockEntity.outputFluidTank.getCapacity(), x + 128, y + 38, 12, 32);
        }

        // Catalyst Slot (0), Matter Slot (1), Progress Bar, & Output Slot (2)
        drawSlot(graphics, x + this.menu.slots.get(0).x - 1, y + this.menu.slots.get(0).y - 1);
        drawSlot(graphics, x + this.menu.slots.get(1).x - 1, y + this.menu.slots.get(1).y - 1);
        drawSlot(graphics, x + this.menu.slots.get(2).x - 1, y + this.menu.slots.get(2).y - 1);

        for (var slot : this.menu.slots) {
            if (slot.isActive()) {
                drawSlot(graphics, x + slot.x - 1, y + slot.y - 1);
            }
        }

        // Progress bar centered between Matter Slot (Slot 1) and Output Slot (Slot 2)
        var matterSlot = this.menu.slots.get(1);
        int pX = x + matterSlot.x + 58, pY = y + matterSlot.y + 4, pW = 24, pH = 8;
        graphics.fill(pX, pY, pX + pW, pY + pH, 0xFF1E293B);
        int progW = (int) Math.round(pW * ((double) this.menu.getProgress() / Math.max(1, this.menu.getMaxProgress())));
        if (progW != 0) {
            graphics.fill(pX, pY, pX + progW, pY + pH, 0xFF38BDF8);
        }


        // 3 Locked Upgrade Slots (Slots 3, 4, 5) + Ghost Icons
        for (int i = 0; i != 3; i++) drawSlot(graphics, x + 181, y + 16 + i * 18);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(12), UpgradeSlotHelper.ICON_SPEED);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(13), UpgradeSlotHelper.ICON_EFFICIENCY);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(14), UpgradeSlotHelper.ICON_CAPACITY);


    }

    private void drawSlot(GuiGraphics graphics, int sx, int sy) {
        graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
        graphics.renderOutline(sx, sy, 18, 18, 0xFF475569);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 28, 6, 0x38BDF8, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, 72, 0x94A3B8, false);
    }
//    int iX = x + 26, iY = y + 17, iW = 12, iH = 52;

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int x = this.leftPos;
        int y = this.topPos;
        int iX = x + 26;
        int iY = y + 17;
        int iW = 12;
        int iH = 52;
        int oX = x + 128;
        int oY = y + 38;
        int oW = 12;
        int oH = 32;
        if (mouseX >= x + 10 && mouseX <= x + 22 && mouseY >= y + 17 && mouseY <= y + 69) {
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("%,d / %,d FE", this.menu.getEnergyStored(), this.menu.getMaxEnergyStored())),
                    mouseX, mouseY);
        } else if (mouseX >= iX && mouseX <= iX + iW && mouseY >= iY && mouseY <= iY + iH) {
            FluidStack fs = this.menu.blockEntity.inputFluidTank.getFluid();
            String fluidName = fs.isEmpty() ? "Empty" : fs.getHoverName().getString();
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("%s: %,d / %,d mB", fluidName, this.menu.getInputFluidAmount(), this.menu.getInputFluidCapacity())),
                    mouseX, mouseY);
        } else if (mouseX >= oX && mouseX <= oX + oW && mouseY >= oY && mouseY <= oY + oH) {
            FluidStack fs = this.menu.blockEntity.outputFluidTank.getFluid();
            String fluidName = fs.isEmpty() ? "Empty" : fs.getHoverName().getString();
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("%s: %,d / %,d mB", fluidName, this.menu.getOutputFluidAmount(), this.menu.getOutputFluidCapacity())),
                    mouseX, mouseY);
        } else {
            this.renderTooltip(graphics, mouseX, mouseY);
        }
        var matterSlot = this.menu.slots.get(1);
        int pX = x + matterSlot.x + 58, pY = y + matterSlot.y + 4, pW = 24, pH = 8;
        if (mouseX >= pX && mouseX <= pX + pW && mouseY >= pY && mouseY <= pY + pH)
        {
            graphics.renderTooltip(this.font,
                    Component.literal("Show Recipes"),
                    mouseX, mouseY);
            return;
        }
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
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        net.neoforged.fml.ModList.get().isLoaded("jei");
        if (button == 0) {
            int x = this.leftPos;
            int y = this.topPos;
            var matterSlot = this.menu.slots.get(1);
            int pX = x + matterSlot.x + 58, pY = y + matterSlot.y + 4, pW = 24, pH = 8;
            if (mouseX >= pX && mouseX <= pX + pW && mouseY >= pY && mouseY <= pY + pH) {
            net.corstagamingmods.mystictools.compat.jei.MysticToolsJeiPlugin.openReplicatorRecipes();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
