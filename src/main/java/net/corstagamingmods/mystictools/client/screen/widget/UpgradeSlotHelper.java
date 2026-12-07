package net.corstagamingmods.mystictools.client.screen.widget;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.Slot;

import java.util.List;

public class UpgradeSlotHelper {

    public static final ResourceLocation ICON_SPEED = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/upgrade_slots/speed_slot.png");
    public static final ResourceLocation ICON_EFFICIENCY = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/upgrade_slots/efficiency_slot.png");
    public static final ResourceLocation ICON_CAPACITY = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/upgrade_slots/capacity_slot.png");
    public static final ResourceLocation ICON_BATTERY_BIND = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/upgrade_slots/battery_bind_slot.png");
    public static final ResourceLocation ICON_BATTERY_POWER = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/upgrade_slots/battery_power_slot.png");
    public static final ResourceLocation ICON_CROSS_DIM = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/upgrade_slots/cross_dim_slot.png");
    public static final ResourceLocation ICON_CHUNK_LOADER = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/upgrade_slots/chunk_loader_slot.png");

    /** Draws the ghost silhouette icon inside an empty slot */
    public static void renderGhostIcon(GuiGraphics graphics, int leftPos, int topPos, Slot slot, ResourceLocation icon) {
        if (slot != null && slot.isActive() && !slot.hasItem()) {
            graphics.blit(icon, leftPos + slot.x, topPos + slot.y, 0, 0, 16, 16, 16, 16);
        }
    }

    /** Renders a descriptive hover tooltip when hovering over an empty upgrade/battery slot */
    public static boolean renderSlotTooltip(GuiGraphics graphics, Font font, int leftPos, int topPos, int mouseX, int mouseY,
                                            Slot slot, String title, String detail) {
        if (slot == null || !slot.isActive() || slot.hasItem()) return false;
        int sx = leftPos + slot.x;
        int sy = topPos + slot.y;
        if (mouseX >= sx && mouseX < sx + 16 && mouseY >= sy && mouseY < sy + 16) {
            graphics.renderComponentTooltip(font, List.of(
                    Component.literal(title).withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD),
                    Component.literal(detail).withStyle(ChatFormatting.GRAY)
            ), mouseX, mouseY);
            return true;
        }
        return false;
    }
    public static boolean renderUpgradeTooltip(GuiGraphics graphics, Font font, int leftPos, int topPos, int mouseX, int mouseY,
                                               Slot slot, String title, String effectDesc) {
        int max = MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get();
        return renderSlotTooltip(graphics, font, leftPos, topPos, mouseX, mouseY, slot, title, effectDesc + " (Max: " + max + ")");
    }

}
