package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.custom.BatteryItem;
import net.corstagamingmods.mystictools.network.payloads.ToggleBatteryPayload;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;
import java.util.Optional;

public class BatteryScreen extends AbstractContainerScreen<BatteryMenu> {
    private Button toggleButton;

    public BatteryScreen(BatteryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        int extraY = (menu.upgradeRows - 1) * 20;
        this.imageHeight = 166 + extraY;
        this.inventoryLabelY = 72 + extraY;
    }

    @Override
    protected void init() {
        super.init();
        int extraY = (menu.upgradeRows - 1) * 20;
        this.toggleButton = this.addRenderableWidget(
                Button.builder(getButtonLabel(), btn ->
                                PacketDistributor.sendToServer(new ToggleBatteryPayload(this.menu.batterySlotIndex)))
                        .bounds(this.leftPos + 48, this.topPos + 56 + extraY, 80, 15)
                        .build()
        );
    }

    private Component getButtonLabel() {
        boolean enabled = this.menu.isBatteryEnabled();
        return enabled
                ? Component.literal("Charging: ON").withStyle(ChatFormatting.AQUA)
                : Component.literal("Charging: OFF").withStyle(ChatFormatting.GRAY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        if (this.toggleButton != null) {
            this.toggleButton.setMessage(getButtonLabel());
        }

        int x = this.leftPos;
        int y = this.topPos;
        int extraY = (menu.upgradeRows - 1) * 20;

        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFFC6C6C6);
        graphics.fill(x + 2, y + 2, x + imageWidth - 2, y + imageHeight - 2, 0xFF8B8B8B);

        // Draw dynamic 4-column upgrade slot boxes (1 to 16 slots)
        int slotCount = menu.upgradeSlotCount;
        for (int i = 0; i != slotCount; i++) {
            int row = i / 4;
            int col = i % 4;
            int colsInThisRow = Math.min(4, slotCount - row * 4);
            int rowWidth = colsInThisRow * 18 + (colsInThisRow - 1) * 4;
            int startX = (176 - rowWidth) / 2;

            drawSlotBox(graphics, x + startX + col * 22 - 1, y + 33 + row * 20);
        }

        // Overflow-safe 64-bit long Energy Progress Bar at top (y + 18)
        ItemStack stack = menu.getBatteryStack();
        long stored = BatteryItem.getStoredEnergy(stack);
        long maxCap = stack.getItem() instanceof BatteryItem b
                ? Math.max(1L, b.getEffectiveCapacity(stack, null))
                : 1L;
        double ratio = (double) stored / (double) maxCap;
        int barWidth = (int) Math.round(140.0 * Math.max(0.0, Math.min(1.0, ratio)));

        graphics.fill(x + 18, y + 18, x + 158, y + 26, 0xFF222222);
        if (barWidth > 0) {
            graphics.fill(x + 18, y + 18, x + 18 + barWidth, y + 26, 0xFF22AA44);
        }

        // Player Inventory & Hotbar
        for (int r = 0; r != 3; r++) {
            for (int c = 0; c != 9; c++) {
                drawSlotBox(graphics, x + 7 + c * 18, y + 83 + extraY + r * 18);
            }
        }
        for (int c = 0; c != 9; c++) {
            drawSlotBox(graphics, x + 7 + c * 18, y + 141 + extraY);
        }
    }

    private void drawSlotBox(GuiGraphics graphics, int x, int y) {
        graphics.fill(x, y, x + 18, y + 18, 0xFF373737);
        graphics.fill(x + 1, y + 1, x + 18, y + 18, 0xFFFFFFFF);
        graphics.fill(x + 1, y + 1, x + 17, y + 17, 0xFF8B8B8B);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);

        int barX = this.leftPos + 18;
        int barY = this.topPos + 18;
        ItemStack stack = menu.getBatteryStack();
        if (mouseX >= barX && mouseX != barX + 140 && mouseX - barX >= 0 && mouseX - barX <= 140
                && mouseY - barY >= 0 && mouseY - barY <= 8
                && stack.getItem() instanceof BatteryItem b) {
            long stored = BatteryItem.getStoredEnergy(stack);
            long maxCap = b.getEffectiveCapacity(stack, null);
            long transfer = b.getEffectiveTransfer(stack, null);
            graphics.renderTooltip(
                    this.font,
                    List.of(
                            Component.literal(String.format("Stored: %,d / %,d FE", stored, maxCap)).withStyle(ChatFormatting.GREEN),
                            Component.literal(String.format("Max I/O: %,d FE/t", transfer)).withStyle(ChatFormatting.AQUA)
                    ),
                    Optional.empty(),
                    mouseX,
                    mouseY
            );
        }
    }
}
