package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.corstagamingmods.mystictools.network.payloads.TomeActionPayload;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;

public class TomeScreen extends AbstractContainerScreen<TomeMenu> {

    private boolean pageTwo = false;

    public TomeScreen(TomeMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 190;
    }

    @Override
    protected void init() {
        super.init();
        this.clearWidgets();
        this.menu.setPageMode(pageTwo);

        int x = this.leftPos;
        int y = this.topPos;

        boolean active = MysticTomeItem.isMasterEnabled(this.menu.tomeStack);
        addRenderableWidget(Button.builder(
                Component.literal(active ? "Power: ON" : "Power: OFF"),
                btn -> {
                    PacketDistributor.sendToServer(new TomeActionPayload(1, 0, ""));
                    MysticTomeItem.setMasterEnabled(this.menu.tomeStack, !MysticTomeItem.isMasterEnabled(this.menu.tomeStack));
                    this.init();
                }
        ).bounds(x + 92, y + 4, 58, 14).build());

        if (this.menu.tier >= 3) {
            addRenderableWidget(Button.builder(
                    Component.literal(pageTwo ? "<" : ">"),
                    btn -> {
                        pageTwo = !pageTwo;
                        if (this.minecraft != null && this.minecraft.gameMode != null) {
                            this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, 100);
                        }
                        this.init();
                    }
            ).bounds(x + 153, y + 4, 16, 14).build());
        }

        if (!pageTwo) {
            int unlocked = this.menu.tier == 1 ? 9 : 18;
            for (int i = 0; i != unlocked; i++) {
                final int idx = i;
                int row = i / 9;
                int col = i % 9;
                boolean slotOn = MysticTomeItem.isSlotEnabled(this.menu.tomeStack, idx);
                addRenderableWidget(Button.builder(
                        Component.literal(slotOn ? "●" : "○"),
                        btn -> {
                            PacketDistributor.sendToServer(new TomeActionPayload(2, idx, ""));
                            MysticTomeItem.toggleSlotEnabled(this.menu.tomeStack, idx);
                            this.init();
                        }
                ).bounds(x + 8 + col * 18, y + 40 + row * 28, 16, 9).build());
            }
        } else {
            addAbilityButton(x + 8, y + 22, 78, "Vein-Mine", "AbilityVeinMine");
            addAbilityButton(x + 90, y + 22, 78, "Auto-Smelt", "AbilityAutoSmelt");
            addAbilityButton(x + 8, y + 40, 78, "Fortune", "AbilityFortune");
            addAbilityButton(x + 90, y + 40, 78, "Backpack", "AbilityBackpack");
            addAbilityButton(x + 8, y + 58, 78, "Step-Assist", "AbilityStep");
            addAbilityButton(x + 90, y + 58, 78, "No Fall Dmg", "AbilityNoFall");
            addAbilityButton(x + 8, y + 76, 78, "+50% XP", "AbilityXpBoost");
        }
    }

    private void addAbilityButton(int bx, int by, int bw, String label, String key) {
        boolean on = MysticTomeItem.getAbilityFlag(this.menu.tomeStack, key, true);
        addRenderableWidget(Button.builder(
                Component.literal(label + ": " + (on ? "ON" : "OFF")),
                btn -> {
                    PacketDistributor.sendToServer(new TomeActionPayload(3, 0, key));
                    MysticTomeItem.toggleAbilityFlag(this.menu.tomeStack, key, true);
                    this.init();
                }
        ).bounds(bx, by, bw, 15).build());
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        int borderCol = switch (this.menu.tier) {
            case 3 -> 0xFFFACC15;
            case 2 -> 0xFFE879F9;
            default -> 0xFF38BDF8;
        };
        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF0151822);
        graphics.renderOutline(x, y, this.imageWidth, this.imageHeight, borderCol);

        if (!pageTwo) {
            int unlocked = this.menu.tier == 1 ? 9 : 18;
            for (int i = 0; i != unlocked; i++) {
                int sx = x + 7 + (i % 9) * 18;
                int sy = y + 21 + (i / 9) * 28;
                boolean on = MysticTomeItem.isSlotEnabled(this.menu.tomeStack, i);
                graphics.fill(sx, sy, sx + 18, sy + 18, on ? 0xFF232838 : 0xFF14161F);
                graphics.renderOutline(sx, sy, 18, 18, on ? 0xFF4ADE80 : 0xFFEF4444);
            }
        } else {
            graphics.fill(x + 147, y + 75, x + 165, y + 93, 0xFF232838);
            graphics.renderOutline(x + 147, y + 75, 18, 18, 0xFFFACC15);
        }

        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                int sx = x + 7 + col * 18, sy = y + 107 + row * 18;
                graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
                graphics.renderOutline(sx, sy, 18, 18, 0xFF475569);
            }
        }
        for (int col = 0; col != 9; col++) {
            int sx = x + 7 + col * 18, sy = y + 165;
            graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF232838);
            graphics.renderOutline(sx, sy, 18, 18, 0xFF475569);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 8, 6, 0xE879F9, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, 96, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
