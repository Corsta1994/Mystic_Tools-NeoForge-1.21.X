package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CreativeDrawerScreen extends AbstractContainerScreen<CreativeDrawerMenu> {

    private Button nbtToggleBtn;

    public CreativeDrawerScreen(CreativeDrawerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(Button.builder(
                Component.literal("Reset Item").withStyle(ChatFormatting.RED),
                btn -> {
                    if (this.minecraft != null && this.minecraft.gameMode != null) {
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, 0);
                    }
                }
        ).bounds(this.leftPos + 12, this.topPos + 57, 72, 15).build());

        nbtToggleBtn = addRenderableWidget(Button.builder(
                getNbtLabel(),
                btn -> {
                    if (this.minecraft != null && this.minecraft.gameMode != null) {
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, 1);
                    }
                }
        ).bounds(this.leftPos + 90, this.topPos + 57, 74, 15).build());
    }

    private Component getNbtLabel() {
        return this.menu.blockEntity.isPreserveNbt()
                ? Component.literal("NBT: Keep").withStyle(ChatFormatting.GREEN)
                : Component.literal("NBT: Fresh").withStyle(ChatFormatting.AQUA);
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        if (nbtToggleBtn != null) nbtToggleBtn.setMessage(getNbtLabel());

        int x = this.leftPos;
        int y = this.topPos;

        MachineGuiRenderer.drawMachineBackground(graphics, x, y, this.imageWidth, this.imageHeight, 0xFFE879F9);

        for (var slot : this.menu.slots) {
            if (slot.isActive()) {
                MachineGuiRenderer.drawSlotFrame(graphics, x + slot.x - 1, y + slot.y - 1);
            }
        }
        graphics.renderOutline(x + 79, y + 33, 18, 18, 0xFFE879F9);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 8, 6, 0xE879F9, false);
        var item = this.menu.blockEntity.getCoreItem();
        String status = item.isEmpty() ? "Empty (Click slot with item)" : ("Core: " + item.getHoverName().getString());
        graphics.drawString(this.font, status, 8, 20, item.isEmpty() ? 0x94A3B8 : 0x4ADE80, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, 72, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        if (nbtToggleBtn != null && nbtToggleBtn.isHoveredOrFocused()) {
            graphics.renderTooltip(this.font,
                    Component.literal("Keep: copies item NBT/data | Fresh: strips data (Potions & Enchanted Books bypass)"),
                    mouseX, mouseY);
            return;
        }
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
