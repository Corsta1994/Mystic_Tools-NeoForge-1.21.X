package net.corstagamingmods.mystictools.client.screen.widget;

import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class MachineGuiRenderer {

    public static final ResourceLocation BG_176 = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/machines/machine_bg_176.png");
    public static final ResourceLocation BG_204 = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/machines/machine_bg_204.png");
    public static final ResourceLocation BG_216 = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/machines/machine_bg_216.png");
    public static final ResourceLocation SLOT_FRAME = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/machines/slot_frame.png");
    public static final ResourceLocation ENERGY_BG = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/machines/energy_bar_bg.png");
    public static final ResourceLocation ENERGY_FILL = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/machines/energy_bar_fill.png");

    public static void drawMachineBackground(GuiGraphics graphics, int x, int y, int width, int height, int accentBorderColor) {
        ResourceLocation bg = switch (width) {
            case 204 -> BG_204;
            case 216 -> BG_216;
            default -> BG_176;
        };
        graphics.blit(bg, x, y, 0, 0, width, height, width, height);
        graphics.renderOutline(x, y, width, height, accentBorderColor);
    }

    public static void drawSlotFrame(GuiGraphics graphics, int sx, int sy) {
        graphics.blit(SLOT_FRAME, sx, sy, 0, 0, 18, 18, 18, 18);
    }

    /** Renders the unified Left-Side Energy Bar at (x + 9, y + 16) with 14x54 frame and 12x52 fill */
    public static void drawEnergyBar(GuiGraphics graphics, int leftPos, int topPos, long stored, long max) {
        int eX = leftPos + 9;
        int eY = topPos + 16;
        graphics.blit(ENERGY_BG, eX, eY, 0, 0, 14, 54, 14, 54);

        long safeMax = Math.max(1L, max);
        int fillH = (int) Math.round(52 * Math.min(1.0, (double) stored / safeMax));
        if (fillH > 0) {
            int srcY = 52 - fillH;
            graphics.blit(ENERGY_FILL, eX + 1, eY + 1 + srcY, 0, srcY, 12, fillH, 12, 52);
        }
    }

    public static boolean isHoveringEnergyBar(int leftPos, int topPos, int mouseX, int mouseY) {
        int eX = leftPos + 9;
        int eY = topPos + 16;
        return mouseX >= eX && mouseX < eX + 14 && mouseY >= eY && mouseY < eY + 54;
    }
}
