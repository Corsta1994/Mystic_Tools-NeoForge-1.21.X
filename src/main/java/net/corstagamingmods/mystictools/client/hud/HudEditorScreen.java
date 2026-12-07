package net.corstagamingmods.mystictools.client.hud;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public class HudEditorScreen extends Screen {
    private @Nullable HudElement draggingElement = null;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;

    public HudEditorScreen() {
        super(Component.literal("Mystic Tools HUD Editor"));
    }

    @Override
    protected void init() {
        super.init();
        this.addRenderableWidget(Button.builder(Component.literal("Reset All"), btn -> {
            for (HudElement el : CrystalLinkHudOverlay.REGISTERED_ELEMENTS) {
                el.xConfig().set(el.defaultX());
                el.yConfig().set(el.defaultY());
            }
        }).bounds(this.width / 2 - 104, this.height - 28, 100, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Save & Close"), btn -> this.onClose())
                .bounds(this.width / 2 + 4, this.height - 28, 100, 20).build());
    }

    @Override
    public void onClose() {
        for (HudElement el : CrystalLinkHudOverlay.REGISTERED_ELEMENTS) {
            el.xConfig().save();
            el.yConfig().save();
        }
        super.onClose();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (int i = CrystalLinkHudOverlay.REGISTERED_ELEMENTS.size() - 1; i >= 0; i--) {
            HudElement el = CrystalLinkHudOverlay.REGISTERED_ELEMENTS.get(i);
            int x = el.xConfig().get();
            int y = el.yConfig().get();
            if (mouseX >= x && mouseX <= x + el.width() && mouseY >= y && mouseY <= y + el.height()) {
                if (button == 0) {
                    draggingElement = el;
                    dragOffsetX = (int) mouseX - x;
                    dragOffsetY = (int) mouseY - y;
                    return true;
                } else if (button == 1) {
                    el.xConfig().set(el.defaultX());
                    el.yConfig().set(el.defaultY());
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
    @Override public boolean isPauseScreen() { return false; }
    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (draggingElement != null && button == 0) {
            int newX = Math.max(0, Math.min(this.width - draggingElement.width(), (int) mouseX - dragOffsetX));
            int newY = Math.max(0, Math.min(this.height - draggingElement.height(), (int) mouseY - dragOffsetY));
            draggingElement.xConfig().set(newX);
            draggingElement.yConfig().set(newY);
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && draggingElement != null) {
            draggingElement = null;
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawCenteredString(this.font,
                Component.literal("Left-Click & Drag HUD elements to move  |  Right-Click an element to reset")
                        .withStyle(ChatFormatting.YELLOW),
                this.width / 2, 10, 0xFFFFFF);

        for (HudElement el : CrystalLinkHudOverlay.REGISTERED_ELEMENTS) {
            int x = el.xConfig().get();
            int y = el.yConfig().get();
            el.previewRenderer().render(graphics, x, y, true);

            boolean hovered = mouseX >= x && mouseX <= x + el.width() && mouseY >= y && mouseY <= y + el.height();
            graphics.renderOutline(x - 1, y - 1, el.width() + 2, el.height() + 2, hovered ? 0xFFFFFF00 : 0x88FFFFFF);
        }
    }
}
