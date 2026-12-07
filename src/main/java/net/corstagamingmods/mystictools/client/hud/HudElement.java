package net.corstagamingmods.mystictools.client.hud;

import net.minecraft.client.gui.GuiGraphics;
import net.neoforged.neoforge.common.ModConfigSpec;

public record HudElement(
        String id,
        String displayName,
        ModConfigSpec.IntValue xConfig,
        ModConfigSpec.IntValue yConfig,
        int defaultX,
        int defaultY,
        int width,
        int height,
        HudRenderer previewRenderer
) {
    @FunctionalInterface
    public interface HudRenderer {
        void render(GuiGraphics graphics, int x, int y, boolean isPreview);
    }
}
