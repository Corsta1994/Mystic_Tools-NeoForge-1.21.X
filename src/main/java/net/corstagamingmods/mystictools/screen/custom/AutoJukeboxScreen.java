package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.corstagamingmods.mystictools.client.screen.widget.AutoTransferWidget;
import net.corstagamingmods.mystictools.client.screen.widget.RedstoneModeWidget;
import net.corstagamingmods.mystictools.client.screen.widget.SideConfigWidget;
import net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class AutoJukeboxScreen extends AbstractContainerScreen<AutoJukeboxMenu> {

    private Button playBtn;
    private Button modeBtn;

    public AutoJukeboxScreen(AutoJukeboxMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 216;
        this.imageHeight = 184;
    }

    @Override
    protected void init() {
        super.init();
        int panelX = this.leftPos - 52;
        this.addRenderableWidget(new SideConfigWidget(panelX, this.topPos + 10, this.menu.blockEntity));
        this.addRenderableWidget(new RedstoneModeWidget(panelX, this.topPos + 62, this.menu.blockEntity));
        this.addRenderableWidget(new AutoTransferWidget(panelX, this.topPos + 82, this.menu.blockEntity));

        int bx = this.leftPos + 25;
        int by = this.topPos + 75;
        addControlBtn(bx, by, 22, "<<", 0);
        playBtn = addControlBtn(bx + 24, by, 34, this.menu.isPlaying() ? "Pause" : "Play", 1);
        addControlBtn(bx + 60, by, 22, ">>", 2);
        modeBtn = addControlBtn(bx + 84, by, 38, getModeLabel(this.menu.getPlayMode()), 3);
        addControlBtn(bx + 126, by, 16, "-", 4);
        addControlBtn(bx + 172, by, 16, "+", 5);
    }

    private static String getModeLabel(int mode) {
        return switch (mode) {
            case AutoJukeboxBlockEntity.MODE_SHUFFLE -> "Shuf";
            case AutoJukeboxBlockEntity.MODE_REPEAT_ONE -> "Loop1";
            default -> "Seq";
        };
    }

    private Button addControlBtn(int x, int y, int w, String label, int buttonId) {
        return addRenderableWidget(Button.builder(Component.literal(label), btn -> {
            if (this.minecraft != null && this.minecraft.gameMode != null) {
                this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, buttonId);
            }
        }).bounds(x, y, w, 14).build());
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        if (playBtn != null) playBtn.setMessage(Component.literal(this.menu.isPlaying() ? "Pause" : "Play"));
        if (modeBtn != null) modeBtn.setMessage(Component.literal(getModeLabel(this.menu.getPlayMode())));

        int x = this.leftPos;
        int y = this.topPos;

        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFFE879F9);

        // Unified Left Energy Bar
        int eX = x + 10, eY = y + 18, eW = 12, eH = 54;
        graphics.fill(eX, eY, eX + eW, eY + eH, 0xFF0F172A);
        graphics.renderOutline(eX, eY, eW, eH, 0xFF475569);
        long maxE = Math.max(1L, this.menu.getMaxEnergyStored());
        int fillH = (int) Math.round((eH - 2) * Math.min(1.0, (double) this.menu.getEnergyStored() / maxE));
        if (fillH != 0) {
            graphics.fill(eX + 1, eY + eH - 1 - fillH, eX + eW - 1, eY + eH - 1, 0xFF38BDF8);
        }

        // Draw frames behind all active slots (27 Disc Slots + Slot 27 Battery Slot + Player Inventory)
        int activeDisc = this.menu.getCurrentSlot();
        for (var slot : this.menu.slots) {
            if (!slot.isActive()) continue;
            int sx = x + slot.x - 1;
            int sy = y + slot.y - 1;
            graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
            int outline = (slot.index == activeDisc && this.menu.isPlaying())
                    ? 0xFF4ADE80
                    : (slot.index == 27 ? 0xFFE879F9 : 0xFF475569);
            graphics.renderOutline(sx, sy, 18, 18, outline);
        }

        // Ghost Battery Icon inside Slot 27
        UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(27), UpgradeSlotHelper.ICON_BATTERY_POWER);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 26, 6, 0xE879F9, false);
        String speakers = "Speakers: " + this.menu.getSpeakerCount();
        graphics.drawString(this.font, speakers, this.imageWidth - this.font.width(speakers) - 10, 6, 0x38BDF8, false);
        graphics.drawString(this.font, this.menu.getVolumePercent() + "%", 169, 78, 0xFACC15, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 28, 91, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int x = this.leftPos;
        int y = this.topPos;
        if (mouseX >= x + 10 && mouseX <= x + 22 && mouseY >= y + 18 && mouseY <= y + 72) {
            graphics.renderTooltip(this.font,
                    Component.literal(String.format("%,d / %,d FE", this.menu.getEnergyStored(), this.menu.getMaxEnergyStored())),
                    mouseX, mouseY);
            return;
        }
        if (UpgradeSlotHelper.renderSlotTooltip(graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(27),
                "Battery Power Slot", "Accepts any Mystic Tools Battery (including Creative)")) return;
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
