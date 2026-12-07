package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.AutoTransferWidget;
import net.corstagamingmods.mystictools.client.screen.widget.RedstoneModeWidget;
import net.corstagamingmods.mystictools.client.screen.widget.SideConfigWidget;
import net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class PlayerChargingCrystalScreen extends AbstractContainerScreen<PlayerChargingCrystalMenu> {

    public PlayerChargingCrystalScreen(PlayerChargingCrystalMenu menu, Inventory playerInventory, Component title) {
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
        this.addRenderableWidget(new Button.Builder(Component.literal("Unbind"), btn -> {
            if (this.minecraft != null && this.minecraft.gameMode != null) {
                this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, 0);
            }
        }
        ).bounds(this.leftPos + 48, this.topPos +68, 36,12).build());
    };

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

        // Draw frames for all active slots
        for (var slot : this.menu.slots) {
            if (slot.isActive()) {
                int sx = x + slot.x - 1, sy = y + slot.y - 1;
                graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
                graphics.renderOutline(sx, sy, 18, 18, slot.index == 0 ? 0xFFFACC15 : 0xFF475569);
            }
        }

        // Ghost Icons: Slot 0 = Battery Bind, Slots 1..3 = Capacity, Slot 4 = Chunk Loader, Slot 5 = Cross-Dim
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(0), UpgradeSlotHelper.ICON_BATTERY_BIND);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(1), UpgradeSlotHelper.ICON_CAPACITY);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(2), UpgradeSlotHelper.ICON_CAPACITY);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(3), UpgradeSlotHelper.ICON_CAPACITY);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(4), UpgradeSlotHelper.ICON_CHUNK_LOADER);
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(5), UpgradeSlotHelper.ICON_CROSS_DIM);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 50, 6, 0x38BDF8, false);
        boolean bound = this.menu.isBound();
        String batName = this.menu.blockEntity.getBoundBatteryDisplayName();
        String status = bound
                ? ((batName.isEmpty() ? "Battery" : batName))
                : "Slot a Battery to bind";
        graphics.drawString(this.font, status, 50, 20, bound ? 0x4ADE80 : 0xFACC15, false);
        graphics.drawString(this.font, String.format("%,d FE/t", this.menu.getTransferRate())
                + (this.menu.isChunkLoaded() ? " | Chunk" : "")
                + (this.menu.hasCrossDim() ? " | X-Dim" : ""), 50, 32, 0x94A3B8, false);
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
        if (UpgradeSlotHelper.renderSlotTooltip(graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(0),
                "Battery Bind Slot", "Accepts: Red Steel, Mystic & Mythic Batteries (No Creative)")) return;
        for (int i = 1; i <= 3; i++) {
            if (UpgradeSlotHelper.renderUpgradeTooltip(graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(i),
                    "Capacity Upgrade Slot", "Increases FE buffer & wireless transfer rate")) return;
        }
        if (UpgradeSlotHelper.renderSlotTooltip(graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(4),
                "Chunk Loader Upgrade Slot", "Force-loads this chunk while bound & powered (Max: 1)")) return;
        if (UpgradeSlotHelper.renderSlotTooltip(graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(5),
                "Cross-Dimension Upgrade Slot", "Enables wireless charging across dimensions (Max: 1)")) return;
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}