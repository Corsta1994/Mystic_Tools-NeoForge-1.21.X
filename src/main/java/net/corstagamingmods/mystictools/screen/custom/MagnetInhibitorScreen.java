package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.network.payloads.MagnetInhibitorPayload;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;

public class MagnetInhibitorScreen extends AbstractContainerScreen<MagnetInhibitorMenu> {

    private Button whitelistBtn;
    private Button redstoneBtn;

    public MagnetInhibitorScreen(MagnetInhibitorMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 218;
        this.inventoryLabelY = 125;
    }

    @Override
    protected void init() {
        super.init();
        int x = this.leftPos;
        int y = this.topPos;

        whitelistBtn = addRenderableWidget(Button.builder(
                Component.literal(this.menu.isWhitelist() ? "Whitelist" : "Blacklist"),
                btn -> sendAction(0)
        ).bounds(x + 8, y + 18, 66, 16).build());

        redstoneBtn = addRenderableWidget(Button.builder(
                Component.literal(getRedstoneLabel(this.menu.getRedstoneMode())),
                btn -> sendAction(1)
        ).bounds(x + 78, y + 18, 68, 16).build());

        addRenderableWidget(Button.builder(Component.literal("-"), btn -> sendAction(2))
                .bounds(x + 8, y + 38, 18, 16).build());
        addRenderableWidget(Button.builder(Component.literal("+"), btn -> sendAction(3))
                .bounds(x + 128, y + 38, 18, 16).build());
    }

    private void sendAction(int actionId) {
        PacketDistributor.sendToServer(new MagnetInhibitorPayload(this.menu.blockEntity.getBlockPos(), actionId));
    }

    private String getRedstoneLabel(int mode) {
        return switch (mode) {
            case 1 -> "RS: High";
            case 2 -> "RS: Low";
            default -> "Always On";
        };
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

        for (int i = 0; i < 2; i++) {
            drawSlotBox(graphics, x + 151, y + 21 + i * 20, true);
        }

        int unlocked = this.menu.getUnlockedSlots();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                int idx = row * 9 + col;
                drawSlotBox(graphics, x + 7 + col * 18, y + 67 + row * 18, idx < unlocked);
            }
        }

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                drawSlotBox(graphics, x + 7 + col * 18, y + 135 + row * 18, true);
            }
        }
        for (int col = 0; col < 9; col++) {
            drawSlotBox(graphics, x + 7 + col * 18, y + 193, true);
        }
    }

    private void drawSlotBox(GuiGraphics graphics, int sx, int sy, boolean unlocked) {
        graphics.fill(sx, sy, sx + 18, sy + 18, unlocked ? 0xFF232838 : 0xFF0E1017);
        graphics.renderOutline(sx, sy, 18, 18, unlocked ? 0xFF475569 : 0xFF1E293B);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        whitelistBtn.setMessage(Component.literal(this.menu.isWhitelist() ? "Whitelist" : "Blacklist"));
        redstoneBtn.setMessage(Component.literal(getRedstoneLabel(this.menu.getRedstoneMode())));

        graphics.drawString(this.font, this.title, 8, 6, 0xC084FC, false);
        graphics.drawString(this.font, "Upg", 150, 10, 0x94A3B8, false);
        graphics.drawCenteredString(this.font, "Area Radius: " + this.menu.getRadius() + " blocks", 77, 42, 0xE2E8F0);
        graphics.drawString(this.font, "Block Filter (" + this.menu.getUnlockedSlots() + "/27)", 8, 57, 0x38BDF8, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, this.inventoryLabelY, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
