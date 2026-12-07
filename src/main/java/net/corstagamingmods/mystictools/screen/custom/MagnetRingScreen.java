package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.custom.MagneticAttractionRingItem;
import net.corstagamingmods.mystictools.network.payloads.MagnetRingPayload;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

public class MagnetRingScreen extends AbstractContainerScreen<MagnetRingMenu> {

    private Button modeBtn;
    private Button whitelistBtn;

    public MagnetRingScreen(MagnetRingMenu menu, Inventory playerInventory, Component title) {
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

        ItemStack ring = this.menu.getRingStack();

        modeBtn = addRenderableWidget(Button.builder(
                Component.literal(MagneticAttractionRingItem.getAttractMode(ring).label),
                btn -> sendAction(0)
        ).bounds(x + 8, y + 18, 68, 16).build());

        whitelistBtn = addRenderableWidget(Button.builder(
                Component.literal(MagneticAttractionRingItem.isWhitelist(ring) ? "Whitelist" : "Blacklist"),
                btn -> sendAction(1)
        ).bounds(x + 80, y + 18, 66, 16).build());

        // Item Range (- / +)
        addRenderableWidget(Button.builder(Component.literal("-"), btn -> sendAction(2))
                .bounds(x + 8, y + 38, 14, 16).build());
        addRenderableWidget(Button.builder(Component.literal("+"), btn -> sendAction(3))
                .bounds(x + 62, y + 38, 14, 16).build());

        // XP Range (- / +)
        addRenderableWidget(Button.builder(Component.literal("-"), btn -> sendAction(4))
                .bounds(x + 80, y + 38, 14, 16).build());
        addRenderableWidget(Button.builder(Component.literal("+"), btn -> sendAction(5))
                .bounds(x + 132, y + 38, 14, 16).build());
    }


    private void sendAction(int actionId) {
        PacketDistributor.sendToServer(new MagnetRingPayload(this.menu.hand == InteractionHand.OFF_HAND, actionId));
        ItemStack ring = this.menu.getRingStack();
        switch (actionId) {
            case 0 -> MagneticAttractionRingItem.cycleAttractMode(ring);
            case 1 -> MagneticAttractionRingItem.toggleWhitelist(ring);
            case 2 -> MagneticAttractionRingItem.setItemRange(ring, MagneticAttractionRingItem.getItemRange(ring) - 1);
            case 3 -> MagneticAttractionRingItem.setItemRange(ring, MagneticAttractionRingItem.getItemRange(ring) + 1);
            case 4 -> MagneticAttractionRingItem.setXpRange(ring, MagneticAttractionRingItem.getXpRange(ring) - 1);
            case 5 -> MagneticAttractionRingItem.setXpRange(ring, MagneticAttractionRingItem.getXpRange(ring) + 1);
        }
        modeBtn.setMessage(Component.literal(MagneticAttractionRingItem.getAttractMode(ring).label));
        whitelistBtn.setMessage(Component.literal(MagneticAttractionRingItem.isWhitelist(ring) ? "Whitelist" : "Blacklist"));
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
        // Keep background sharp
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        // Clean dark arcane tech panel
        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFF38BDF8);

        // Draw 2 Upgrade Slots (Top Right)
        for (int i = 0; i < 2; i++) {
            drawSlotBox(graphics, x + 151, y + 21 + i * 20, true);
        }

        // Draw 27 Ghost Filter Slots (unlocked = bright border, locked = darkened)
        int unlocked = MagneticAttractionRingItem.getUnlockedFilterSlots(this.menu.getRingStack());
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                int idx = row * 9 + col;
                drawSlotBox(graphics, x + 7 + col * 18, y + 67 + row * 18, idx < unlocked);
            }
        }

        // Draw Player Inventory & Hotbar Slots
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
        graphics.drawString(this.font, this.title, 8, 6, 0x38BDF8, false);
        graphics.drawString(this.font, "Upg", 150, 10, 0x94A3B8, false);

        ItemStack ring = this.menu.getRingStack();
        graphics.drawCenteredString(this.font, "Item:" + MagneticAttractionRingItem.getItemRange(ring) + "m", 42, 42, 0xE2E8F0);
        graphics.drawCenteredString(this.font, "XP:" + MagneticAttractionRingItem.getXpRange(ring) + "m", 113, 42, 0x4ADE80);

        graphics.drawString(this.font, "Filter (" + MagneticAttractionRingItem.getUnlockedFilterSlots(ring) + "/27)", 8, 57, 0xC084FC, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, this.inventoryLabelY, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
