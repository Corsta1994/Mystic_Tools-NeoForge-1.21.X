package net.corstagamingmods.mystictools.client.hud;

import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.item.armor.MysticShieldHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.awt.Color;

public class MysticArmorHudRenderer {

    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    public static int getTierShieldRgb(int chestTier, long timeMs) {
        return switch (chestTier) {
            case 4 -> (0xFF000000 | (Color.HSBtoRGB((timeMs % 5000L) / 5000.0F, 0.80F, 0.98F) & 0x00FFFFFF)); // Celestial Rainbow
            case 3 -> 0xFFD946EF; // Mythic Mystic: Deep Magenta
            case 2 -> 0xFFC084FC; // Mystic Steel: Light Purple
            default -> 0xFFEF4444; // Red-Steel: Crimson Red
        };
    }

    public static void renderArmorHud(GuiGraphics graphics, int hudX, int hudY) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) return;

        boolean hasAnyMysticArmor = false;
        int chestTier = 1;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack s = player.getItemBySlot(slot);
            if (s.getItem() instanceof MysticArmorItem armor) {
                hasAnyMysticArmor = true;
                if (slot == EquipmentSlot.CHEST) chestTier = armor.getTier();
            }
        }
        if (!hasAnyMysticArmor && MysticShieldHelper.clientMaxShield <= 0.0F) return;

        long now = System.currentTimeMillis();
        int accentCol = getTierShieldRgb(chestTier, now);
        int w = 132;
        int h = 42;

        graphics.fill(hudX, hudY, hudX + w, hudY + h, 0xD4111622);
        graphics.renderOutline(hudX, hudY, w, h, accentCol);

        // 4 Armor Piece Mini-Icons + Vertical FE Charge Bars
        for (int i = 0; i < 4; i++) {
            ItemStack s = player.getItemBySlot(ARMOR_SLOTS[i]);
            int cellX = hudX + 5 + i * 31;
            int cellY = hudY + 4;
            if (s.getItem() instanceof MysticArmorItem armor) {
                graphics.renderItem(s, cellX, cellY);
                long cur = MysticArmorItem.getStoredEnergy(s);
                long max = Math.max(1L, armor.getMaxEnergy(s));
                double ratio = Math.max(0.0, Math.min(1.0, (double) cur / max));
                int barH = (int) Math.round(14.0 * ratio);
                graphics.fill(cellX + 18, cellY + 1, cellX + 22, cellY + 15, 0xFF1E293B);
                if (barH > 0) {
                    graphics.fill(cellX + 18, cellY + 15 - barH, cellX + 22, cellY + 15, armor.getBarColor(s) | 0xFF000000);
                }
            } else {
                graphics.fill(cellX + 2, cellY + 2, cellX + 14, cellY + 14, 0x441E293B);
            }
        }

        // Energy Shield Bar & Capacity/Recharge Readout
        float curShield = MysticShieldHelper.clientCurrentShield;
        float maxShield = MysticShieldHelper.clientMaxShield;
        float rate = MysticShieldHelper.clientRechargePerSec;

        int barX = hudX + 6;
        int barY = hudY + 23;
        int barW = w - 12;
        int barH = 6;
        graphics.fill(barX, barY, barX + barW, barY + barH, 0xFF0F172A);
        if (maxShield > 0.0F && curShield > 0.0F) {
            int fillW = (int) Math.round(barW * Math.min(1.0, curShield / maxShield));
            graphics.fill(barX, barY, barX + fillW, barY + barH, accentCol);
        }
        graphics.renderOutline(barX, barY, barW, barH, 0xFF334155);

        String shieldText = maxShield > 0.0F
                ? String.format("Shield: %.0f/%.0f (+%.1f/s)", curShield, maxShield, rate)
                : "Shield: None";
        graphics.drawString(mc.font, shieldText, hudX + 6, hudY + 31, 0xFFE2E8F0, false);
    }

    public static void renderPreviewCard(GuiGraphics graphics, int hudX, int hudY) {
        Minecraft mc = Minecraft.getInstance();
        int accentCol = getTierShieldRgb(4, System.currentTimeMillis());
        int w = 132;
        int h = 42;
        graphics.fill(hudX, hudY, hudX + w, hudY + h, 0xD4111622);
        graphics.renderOutline(hudX, hudY, w, h, accentCol);

        ItemStack[] preview = {
                new ItemStack(ItemsRegister.CELESTIAL_HELMET.get()),
                new ItemStack(ItemsRegister.CELESTIAL_CHESTPLATE.get()),
                new ItemStack(ItemsRegister.CELESTIAL_LEGGINGS.get()),
                new ItemStack(ItemsRegister.CELESTIAL_BOOTS.get())
        };
        for (int i = 0; i < 4; i++) {
            int cellX = hudX + 5 + i * 31;
            int cellY = hudY + 4;
            graphics.renderItem(preview[i], cellX, cellY);
            graphics.fill(cellX + 18, cellY + 1, cellX + 22, cellY + 15, 0xFFE879F9);
        }
        graphics.fill(hudX + 6, hudY + 23, hudX + w - 6, hudY + 29, accentCol);
        graphics.drawString(mc.font, "Shield: 240/240 (+12.0/s)", hudX + 6, hudY + 31, 0xFFE2E8F0, false);
    }
}
