package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.hud.HudEditorScreen;
import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.network.payloads.ArmorOptionPayload;
import net.corstagamingmods.mystictools.config.ModClientConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.awt.Color;

public class ArmorConfigScreen extends AbstractContainerScreen<ArmorConfigMenu> {

    private int lastModuleSignature = -1;

    public ArmorConfigScreen(ArmorConfigMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 216;
        this.imageHeight = 210;
        this.inventoryLabelX = 28;
        this.inventoryLabelY = 117;
    }

    private int computeModuleSignature() {
        ItemStack armor = this.menu.getArmorStack();
        int sig = armor.hashCode();
        for (int i = 0; i < 6; i++) {
            sig = 31 * sig + this.menu.slots.get(i).getItem().getItem().hashCode();
        }
        return sig;
    }

    @Override
    protected void init() {
        super.init();
        rebuildOptions();
    }

    private void rebuildOptions() {
        this.clearWidgets();
        lastModuleSignature = computeModuleSignature();

        int x = this.leftPos;
        int y = this.topPos;
        ItemStack armor = this.menu.getArmorStack();
        if (!(armor.getItem() instanceof MysticArmorItem armorItem)) return;

        // Top-Right Utility Button: Move Armor & Shield HUD
        addRenderableWidget(Button.builder(
                Component.literal("Move HUD").withStyle(ChatFormatting.AQUA),
                btn -> Minecraft.getInstance().setScreen(new HudEditorScreen())
        ).bounds(x + 152, y + 5, 56, 14).build());

        // Row 1 (y + 44): Per-Piece Hide Armor Model + Global Energy Shield Render Toggle
        boolean hidden = MysticArmorItem.isArmorModelHidden(armor);
        addRenderableWidget(Button.builder(
                Component.literal("Show Armor: " + (hidden ? "OFF" : "ON"))
                        .withStyle(hidden ? ChatFormatting.RED : ChatFormatting.GREEN),
                btn -> {
                    boolean nextHidden = !MysticArmorItem.isArmorModelHidden(armor);
                    MysticArmorItem.setArmorModelHidden(armor, nextHidden);
                    PacketDistributor.sendToServer(new ArmorOptionPayload(MysticArmorItem.KEY_HIDE_MODEL, false, nextHidden, 0));
                    btn.setMessage(Component.literal("Show Armor: " + (nextHidden ? "OFF" : "ON"))
                            .withStyle(nextHidden ? ChatFormatting.RED : ChatFormatting.GREEN));
                }
        ).bounds(x + 8, y + 44, 98, 15).build());

        boolean shieldVis = ModClientConfig.SHOW_ENERGY_SHIELD.get();
        addRenderableWidget(Button.builder(
                Component.literal("3D Shield: " + (shieldVis ? "ON" : "OFF"))
                        .withStyle(shieldVis ? ChatFormatting.AQUA : ChatFormatting.GRAY),
                btn -> {
                    boolean nextVis = !ModClientConfig.SHOW_ENERGY_SHIELD.get();
                    ModClientConfig.SHOW_ENERGY_SHIELD.set(nextVis);
                    ModClientConfig.SHOW_ENERGY_SHIELD.save();
                    btn.setMessage(Component.literal("3D Shield: " + (nextVis ? "ON" : "OFF"))
                            .withStyle(nextVis ? ChatFormatting.AQUA : ChatFormatting.GRAY));
                }
        ).bounds(x + 110, y + 44, 98, 15).build());

        // Row 2 (y + 61): Synced Shield Hit Sound Volume (0% = Muted -> 100%)
        int curVol = ModClientConfig.SHIELD_HIT_VOLUME.get();
        addRenderableWidget(Button.builder(
                Component.literal("Shield Hit Volume: " + (curVol == 0 ? "MUTED" : curVol + "%"))
                        .withStyle(curVol == 0 ? ChatFormatting.RED : ChatFormatting.YELLOW),
                btn -> {
                    int nextVol = (ModClientConfig.SHIELD_HIT_VOLUME.get() + 20) % 120;
                    ModClientConfig.SHIELD_HIT_VOLUME.set(nextVol);
                    ModClientConfig.SHIELD_HIT_VOLUME.save();
                    btn.setMessage(Component.literal("Shield Hit Volume: " + (nextVol == 0 ? "MUTED" : nextVol + "%"))
                            .withStyle(nextVol == 0 ? ChatFormatting.RED : ChatFormatting.YELLOW));
                }
        ).bounds(x + 8, y + 61, 200, 15).build());

        // Rows 3 & 4 (y + 79 & y + 96): Dynamic Module & Built-In Ability Toggles
        int btnIdx = 0;
        if (armorItem.getTier() >= 4 && armorItem.getEquipmentSlot() == net.minecraft.world.entity.EquipmentSlot.HEAD) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Celestial Saturation", "celestial_saturation", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.OPTICS_ABYSSAL)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Night Vision", "night_vision", true);
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Water Breathing", "water_breathing", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.PURIFICATION_VITALITY)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Purify & Regen", "purification", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.AUTO_FEED)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Auto-Feed", "auto_feed", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.ELYTRA_JET_BOOST)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Elytra Glide", "elytra_enabled", true);
            btnIdx = addCycleIntBtn(x, y, btnIdx, armor, "Jet Boost", "elytra_boost", 2, 1, 3);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.CREATIVE_FLIGHT)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Creative Flight", "flight_enabled", true);
            btnIdx = addCycleIntBtn(x, y, btnIdx, armor, "Fly Speed", "flight_speed", 1, 1, 4);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.THERMAL_WITHER_CORE)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Thermal/Wither", "thermal_core", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.MAGNETISM_FORTUNE)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Magnet & Luck", "magnet_aura", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.KINETIC_STRIDE)) {
            btnIdx = addCycleIntBtn(x, y, btnIdx, armor, "Stride Speed", "speed_level", 2, 1, 5);
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Step Assist", "step_enabled", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.COMBAT_POWER)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Combat Power", "combat_power", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.SHOCK_ABSORBER)) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "No Fall Dmg", "no_fall", true);
            btnIdx = addCycleIntBtn(x, y, btnIdx, armor, "Jump Boost", "jump_level", 1, 0, 3);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.ELEMENTAL_STRIDER)) {
            addToggleBtn(x, y, btnIdx, armor, "Liquid Walker", "liquid_walk", true);
        }
        if (MysticArmorItem.hasInstalledModule(armor, ModuleType.CELESTIAL_PHASE)
                && net.corstagamingmods.mystictools.config.ArmorConfig.ENABLE_CELESTIAL_PHASE_MODULE.get()) {
            btnIdx = addToggleBtn(x, y, btnIdx, armor, "Phase Mode", "celestial_phase", false);
        }
    }

    private int addToggleBtn(int x, int y, int idx, ItemStack armor, String label, String key, boolean def) {
        if (idx >= 4) return idx;
        int col = idx % 2;
        int row = idx / 2;
        int bx = x + 8 + col * 102;
        int by = y + 79 + row * 17;
        boolean on = MysticArmorItem.isModuleSettingEnabled(armor, key, def);
        addRenderableWidget(Button.builder(
                Component.literal(label + ": " + (on ? "ON" : "OFF")).withStyle(on ? ChatFormatting.GREEN : ChatFormatting.RED),
                btn -> {
                    boolean next = !MysticArmorItem.isModuleSettingEnabled(armor, key, def);
                    MysticArmorItem.setModuleSettingEnabled(armor, key, next);
                    PacketDistributor.sendToServer(new ArmorOptionPayload(key, false, next, 0));
                    btn.setMessage(Component.literal(label + ": " + (next ? "ON" : "OFF")).withStyle(next ? ChatFormatting.GREEN : ChatFormatting.RED));
                }
        ).bounds(bx, by, 98, 15).build());
        return idx + 1;
    }

    private int addCycleIntBtn(int x, int y, int idx, ItemStack armor, String label, String key, int def, int min, int max) {
        if (idx >= 4) return idx;
        int col = idx % 2;
        int row = idx / 2;
        int bx = x + 8 + col * 102;
        int by = y + 79 + row * 17;
        int cur = MysticArmorItem.getModuleSettingInt(armor, key, def);
        addRenderableWidget(Button.builder(
                Component.literal(label + ": " + cur + "x").withStyle(ChatFormatting.AQUA),
                btn -> {
                    int c = MysticArmorItem.getModuleSettingInt(armor, key, def);
                    int next = c + 1 > max ? min : c + 1;
                    MysticArmorItem.setModuleSettingInt(armor, key, next);
                    PacketDistributor.sendToServer(new ArmorOptionPayload(key, true, false, next));
                    btn.setMessage(Component.literal(label + ": " + next + "x").withStyle(ChatFormatting.AQUA));
                }
        ).bounds(bx, by, 98, 15).build());
        return idx + 1;
    }
    @Override
    protected void renderBlurredBackground(float partialTick) {
    }
    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        if (computeModuleSignature() != lastModuleSignature) {
            rebuildOptions();
        }
        int x = this.leftPos;
        int y = this.topPos;
        ItemStack armor = this.menu.getArmorStack();
        int tier = (armor.getItem() instanceof MysticArmorItem a) ? a.getTier() : 1;
        int borderCol = switch (tier) {
            case 4 -> (0xFF000000 | (Color.HSBtoRGB((System.currentTimeMillis() % 6000L) / 6000.0F, 0.80F, 0.98F) & 0x00FFFFFF));
            case 3 -> 0xFFC084FC;
            case 2 -> 0xFF38BDF8;
            default -> 0xFFF87171;
        };
        MachineGuiRenderer.drawMachineBackground(graphics, x, y, this.imageWidth, this.imageHeight, borderCol);
// Draw active Module Slot frames & Player Inventory frames
        for (var slot : this.menu.slots) {
            if (slot.isActive()) {
                MachineGuiRenderer.drawSlotFrame(graphics, x + slot.x - 1, y + slot.y - 1);
            }
        }
    }
    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 8, 7, 0xFFF8FAFC, false);
        graphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, 0x94A3B8, false);
    }
    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}