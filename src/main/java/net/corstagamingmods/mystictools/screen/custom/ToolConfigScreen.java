package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.item.tool.MysticToolHelper;
import net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool;
import net.corstagamingmods.mystictools.item.tool.MysticUtilityTools.ChromaticShearsItem;
import net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType;
import net.corstagamingmods.mystictools.network.payloads.ArmorOptionPayload;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.awt.Color;

public class ToolConfigScreen extends AbstractContainerScreen<ToolConfigMenu> {

    private static final String[] AOE_LABELS = {"1x1", "3x3", "5x5", "7x7"};
    private int lastModuleSignature = -1;

    public ToolConfigScreen(ToolConfigMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 216;
        this.imageHeight = 210;
        this.inventoryLabelX = 28;
        this.inventoryLabelY = 117;
    }

    private int computeModuleSignature() {
        ItemStack tool = this.menu.getToolStack();
        int sig = tool.hashCode();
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
        ItemStack tool = this.menu.getToolStack();
        if (!(tool.getItem() instanceof IMysticPoweredTool)) return;

        int btnIdx = 0;

        // Chromatic Shears built-in random wool toggle
        if (tool.getItem() instanceof ChromaticShearsItem) {
            btnIdx = addToggleBtn(x, y, btnIdx, tool, "Chromatic Wool", "chromatic_wool", true);
        }

        // Area Excavation Module (1x1 -> 3x3 -> 5x5 -> 7x7)
        if (MysticToolHelper.hasModule(tool, ToolModuleType.AREA_EXCAVATION)) {
            btnIdx = addAoeRadiusBtn(x, y, btnIdx, tool);
        }

        // Vein-Miner & Timber Module
        if (MysticToolHelper.hasModule(tool, ToolModuleType.VEIN_TIMBER)) {
            btnIdx = addToggleBtn(x, y, btnIdx, tool, "Vein & Timber", "vein_enabled", true);
        }

        // Auto-Smelt & Fortune Module
        if (MysticToolHelper.hasModule(tool, ToolModuleType.SMELT_FORTUNE)) {
            btnIdx = addToggleBtn(x, y, btnIdx, tool, "Auto-Smelt", "auto_smelt", true);
        }

        // Magnet & Void Junk Module
        if (MysticToolHelper.hasModule(tool, ToolModuleType.MAGNET_VOID)) {
            btnIdx = addToggleBtn(x, y, btnIdx, tool, "Magnet Drops", "magnet_drops", true);
            btnIdx = addToggleBtn(x, y, btnIdx, tool, "Void Junk", "void_junk", false);
        }
    }

    private int addToggleBtn(int x, int y, int idx, ItemStack tool, String label, String key, boolean def) {
        if (idx >= 8) return idx;
        int col = idx % 2;
        int row = idx / 2;
        int bx = x + 8 + col * 102;
        int by = y + 44 + row * 17;
        boolean on = MysticArmorItem.isModuleSettingEnabled(tool, key, def);
        addRenderableWidget(Button.builder(
                Component.literal(label + ": " + (on ? "ON" : "OFF")).withStyle(on ? ChatFormatting.GREEN : ChatFormatting.RED),
                btn -> {
                    boolean next = !MysticArmorItem.isModuleSettingEnabled(tool, key, def);
                    MysticArmorItem.setModuleSettingEnabled(tool, key, next);
                    PacketDistributor.sendToServer(new ArmorOptionPayload(key, false, next, 0));
                    btn.setMessage(Component.literal(label + ": " + (next ? "ON" : "OFF")).withStyle(next ? ChatFormatting.GREEN : ChatFormatting.RED));
                }
        ).bounds(bx, by, 98, 15).build());
        return idx + 1;
    }

    private int addAoeRadiusBtn(int x, int y, int idx, ItemStack tool) {
        if (idx >= 8) return idx;
        int col = idx % 2;
        int row = idx / 2;
        int bx = x + 8 + col * 102;
        int by = y + 44 + row * 17;
        int cur = Math.max(0, Math.min(3, MysticArmorItem.getModuleSettingInt(tool, "aoe_radius", 1)));
        addRenderableWidget(Button.builder(
                Component.literal("Excavate: " + AOE_LABELS[cur]).withStyle(ChatFormatting.AQUA),
                btn -> {
                    int c = Math.max(0, Math.min(3, MysticArmorItem.getModuleSettingInt(tool, "aoe_radius", 1)));
                    int next = (c + 1) % 4;
                    MysticArmorItem.setModuleSettingInt(tool, "aoe_radius", next);
                    PacketDistributor.sendToServer(new ArmorOptionPayload("aoe_radius", true, false, next));
                    btn.setMessage(Component.literal("Excavate: " + AOE_LABELS[next]).withStyle(ChatFormatting.AQUA));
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
        ItemStack tool = this.menu.getToolStack();
        int tier = (tool.getItem() instanceof IMysticPoweredTool t) ? t.getToolTier() : 1;

        int borderCol = switch (tier) {
            case 4 -> (0xFF000000 | (Color.HSBtoRGB((System.currentTimeMillis() % 6000L) / 6000.0F, 0.80F, 0.98F) & 0x00FFFFFF));
            case 3 -> 0xFFC084FC;
            case 2 -> 0xFF38BDF8;
            default -> 0xFFF87171;
        };

        MachineGuiRenderer.drawMachineBackground(graphics, x, y, this.imageWidth, this.imageHeight, borderCol);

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
