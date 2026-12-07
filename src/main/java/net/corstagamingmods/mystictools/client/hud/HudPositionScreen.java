package net.corstagamingmods.mystictools.client.hud;

import net.corstagamingmods.mystictools.config.ModClientConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class HudPositionScreen extends Screen {

    private boolean dragging = false;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;

    private int boxX;
    private int boxY;
    private int boxW;
    private int boxH;

    public HudPositionScreen() {
        super(Component.literal("Mystic Tools HUD Position"));
    }

    @Override
    protected void init() {
        super.init();
        int[] dims = WrenchInspectorHud.measurePreviewBox(this.font,
                "Electric Smelter (Preview)",
                List.of("§bFE: §f25,000 / 50,000 FE", "§dSpeed: §f1.50x  §7|  §aEfficiency: §f115%"));
        this.boxW = dims[0];
        this.boxH = dims[1];

        this.boxX = WrenchInspectorHud.resolveHudX(this.width, this.boxW);
        this.boxY = WrenchInspectorHud.resolveHudY(this.height, this.boxH);

        addRenderableWidget(Button.builder(Component.literal("Reset Top-Center"), btn -> {
            this.boxX = (this.width - this.boxW) / 2;
            this.boxY = 8;
            savePosition();
        }).bounds(this.width / 2 - 115, this.height - 32, 110, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Save & Close"), btn -> {
            savePosition();
            this.onClose();
        }).bounds(this.width / 2 + 5, this.height - 32, 110, 20).build());
    }

    private void savePosition() {
        int maxX = Math.max(1, this.width - this.boxW);
        int maxY = Math.max(1, this.height - this.boxH);
        double xRatio = Math.max(0.0, Math.min(1.0, (double) this.boxX / maxX));
        double yRatio = Math.max(0.0, Math.min(1.0, (double) this.boxY / maxY));
        ModClientConfig.WRENCH_HUD_X_RATIO.set(xRatio);
        ModClientConfig.WRENCH_HUD_Y_RATIO.set(yRatio);
        ModClientConfig.WRENCH_HUD_X_RATIO.save();
        ModClientConfig.WRENCH_HUD_Y_RATIO.save();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && mouseX >= boxX && mouseX <= boxX + boxW && mouseY >= boxY && mouseY <= boxY + boxH) {
            dragging = true;
            dragOffsetX = (int) mouseX - boxX;
            dragOffsetY = (int) mouseY - boxY;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (dragging && button == 0) {
            this.boxX = Math.max(0, Math.min(this.width - this.boxW, (int) mouseX - dragOffsetX));
            this.boxY = Math.max(0, Math.min(this.height - this.boxH, (int) mouseY - dragOffsetY));
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (dragging && button == 0) {
            dragging = false;
            savePosition();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        int step = hasShiftDown() ? 5 : 1;
        switch (keyCode) {
            case GLFW.GLFW_KEY_LEFT -> { boxX = Math.max(0, boxX - step); savePosition(); return true; }
            case GLFW.GLFW_KEY_RIGHT -> { boxX = Math.min(this.width - boxW, boxX + step); savePosition(); return true; }
            case GLFW.GLFW_KEY_UP -> { boxY = Math.max(0, boxY - step); savePosition(); return true; }
            case GLFW.GLFW_KEY_DOWN -> { boxY = Math.min(this.height - boxH, boxY + step); savePosition(); return true; }
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawCenteredString(this.font,
                "Drag the Wrench HUD box below (or use Arrow Keys) to position it",
                this.width / 2, this.height - 48, 0xFFE2E8F0);

        WrenchInspectorHud.renderPanelAt(
                graphics,
                this.font,
                boxX,
                boxY,
                "Electric Smelter (Preview)",
                List.of("§bFE: §f25,000 / 50,000 FE", "§dSpeed: §f1.50x  §7|  §aEfficiency: §f115%")
        );
    }
}
