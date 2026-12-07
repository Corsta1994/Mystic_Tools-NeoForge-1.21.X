package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity;
import net.corstagamingmods.mystictools.client.screen.widget.AutoTransferWidget;
import net.corstagamingmods.mystictools.client.screen.widget.RedstoneModeWidget;
import net.corstagamingmods.mystictools.client.screen.widget.SideConfigWidget;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class MusicSynthesizerScreen extends AbstractContainerScreen<MusicSynthesizerMenu> {

    private static final int COLS = 6;
    private static final int ROWS = 3;
    private int scrollRowOffset = 0;

    public MusicSynthesizerScreen(MusicSynthesizerMenu menu, Inventory playerInventory, Component title) {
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

        // Input Slot (28, 20), Vertical Progress Bar, & Output Slot (28, 52)
        for (var slot : this.menu.slots) {
            if (slot.isActive()) {
                drawSlot(graphics, x + slot.x - 1, y + slot.y - 1);
            }
        }
        int pX = x + 33, pY = y + 39, pW = 6, pH = 10;
        graphics.fill(pX, pY, pX + pW, pY + pH, 0xFF1E293B);
        int progH = (int) Math.round(pH * ((double) this.menu.getProgress() / Math.max(1, this.menu.getMaxProgress())));
        if (progH != 0) {
            graphics.fill(pX, pY, pX + pW, pY + progH, 0xFFE879F9);
        }

        // Expanded 6x3 Disc Preview Grid on the Right (18 discs visible per page!)
        List<Item> discs = MusicSynthesizerBlockEntity.getAllSynthesizableDiscs();
        String selectedId = this.menu.blockEntity.getSelectedDiscId();

        for (int r = 0; r != ROWS; r++) {
            for (int c = 0; c != COLS; c++) {
                int idx = (scrollRowOffset + r) * COLS + c;
                int bx = x + 52 + c * 19;
                int by = y + 17 + r * 18;
                boolean isSel = idx >= 0 && idx < discs.size()
                        && BuiltInRegistries.ITEM.getKey(discs.get(idx)).toString().equals(selectedId);
                graphics.fill(bx, by, bx + 18, by + 17, isSel ? 0xFF3B0764 : 0xFF1E293B);
                graphics.renderOutline(bx, by, 18, 17, isSel ? 0xFFFACC15 : 0xFF475569);

                if (idx >= 0 && idx < discs.size()) {
                    graphics.renderItem(new ItemStack(discs.get(idx)), bx + 1, by);
                }
            }
        }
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
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            List<Item> discs = MusicSynthesizerBlockEntity.getAllSynthesizableDiscs();
            for (int r = 0; r != ROWS; r++) {
                for (int c = 0; c != COLS; c++) {
                    int idx = (scrollRowOffset + r) * COLS + c;
                    if (idx < 0 || idx >= discs.size()) continue;
                    int bx = this.leftPos + 52 + c * 19;
                    int by = this.topPos + 17 + r * 18;
                    if (mouseX >= bx && mouseX < bx + 18 && mouseY >= by && mouseY < by + 17) {
                        if (this.minecraft != null && this.minecraft.gameMode != null) {
                            this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, idx);
                        }
                        return true;
                    }
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        List<Item> discs = MusicSynthesizerBlockEntity.getAllSynthesizableDiscs();
        int totalRows = (int) Math.ceil(discs.size() / (double) COLS);
        int maxScroll = Math.max(0, totalRows - ROWS);
        if (scrollY < 0 && scrollRowOffset < maxScroll) scrollRowOffset++;
        else if (scrollY > 0 && scrollRowOffset > 0) scrollRowOffset--;
        return true;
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
        List<Item> discs = MusicSynthesizerBlockEntity.getAllSynthesizableDiscs();
        for (int r = 0; r != ROWS; r++) {
            for (int c = 0; c != COLS; c++) {
                int idx = (scrollRowOffset + r) * COLS + c;
                if (idx < 0 || idx >= discs.size()) continue;
                int bx = x + 52 + c * 19;
                int by = y + 17 + r * 18;
                if (mouseX >= bx && mouseX < bx + 18 && mouseY >= by && mouseY < by + 17) {
                    graphics.renderTooltip(this.font, new ItemStack(discs.get(idx)), mouseX, mouseY);
                    return;
                }
            }
        }
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
