package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.AutoTransferWidget;
import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.corstagamingmods.mystictools.client.screen.widget.RedstoneModeWidget;
import net.corstagamingmods.mystictools.client.screen.widget.SideConfigWidget;
import net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper;
import net.corstagamingmods.mystictools.network.payloads.ToggleChargeModePayload;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;
import java.util.Optional;

public class EnergyStorageScreen extends AbstractContainerScreen<EnergyStorageMenu> {
    private Button modeButton;

    public EnergyStorageScreen(EnergyStorageMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        int panelX = this.leftPos - 52;
        this.addRenderableWidget(new SideConfigWidget(panelX, this.topPos + 10, this.menu.blockEntity));
        this.addRenderableWidget(new RedstoneModeWidget(panelX, this.topPos + 62, this.menu.blockEntity));
        this.addRenderableWidget(new AutoTransferWidget(panelX, this.topPos + 82, this.menu.blockEntity));

        // Positioned cleanly to the right of Slot 0 (which sits at x + 44, y + 35)
        int slot0X = this.menu.slots.isEmpty() ? 44 : this.menu.slots.get(0).x;
        int slot0Y = this.menu.slots.isEmpty() ? 35 : this.menu.slots.get(0).y;
        this.modeButton = this.addRenderableWidget(
                Button.builder(getModeButtonLabel(), btn ->
                                PacketDistributor.sendToServer(new ToggleChargeModePayload(this.menu.blockEntity.getBlockPos())))
                        .bounds(this.leftPos + slot0X + 22, this.topPos + slot0Y, 58, 16)
                        .build()
        );
    }

    private Component getModeButtonLabel() {
        return menu.isDischargeMode()
                ? Component.literal("Discharge").withStyle(ChatFormatting.GOLD)
                : Component.literal("Charge").withStyle(ChatFormatting.AQUA);
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        if (this.modeButton != null) {
            this.modeButton.setMessage(getModeButtonLabel());
        }

        int x = this.leftPos;
        int y = this.topPos;

        boolean creative = menu.blockEntity.isCreative();
        MachineGuiRenderer.drawMachineBackground(graphics, x, y, this.imageWidth, this.imageHeight,
                creative ? 0xFFE879F9 : 0xFF38BDF8);

        // Unified Left Energy Bar (full bar when Creative)
        long stored = creative ? 1L : menu.getEnergyStored();
        long max = creative ? 1L : Math.max(1L, menu.getMaxEnergyStored());
        MachineGuiRenderer.drawEnergyBar(graphics, x, y, stored, max);

        // Draw slot frames behind every active slot (Charge/Discharge slot, Upgrade slots, & Player Inventory)
        for (var slot : this.menu.slots) {
            if (slot.isActive()) {
                MachineGuiRenderer.drawSlotFrame(graphics, x + slot.x - 1, y + slot.y - 1);
            }
        }

        // Draw Ghost Icons AFTER slot frames so they stay visible!
        int machineSlotCount = this.menu.slots.size() - 36;
        if (machineSlotCount >= 1) {
            UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(0), UpgradeSlotHelper.ICON_BATTERY_POWER);
        }
        for (int i = 1; i < machineSlotCount; i++) {
            UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(i), UpgradeSlotHelper.ICON_CAPACITY);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        boolean creative = menu.blockEntity.isCreative();
        graphics.drawString(this.font, this.title, 28, 6, creative ? 0xE879F9 : 0x38BDF8, false);
        graphics.drawString(this.font, this.playerInventoryTitle, 8, 72, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int x = this.leftPos;
        int y = this.topPos;

        // Unified Left Energy Bar Tooltip
        if (MachineGuiRenderer.isHoveringEnergyBar(x, y, mouseX, mouseY)) {
            if (menu.blockEntity.isCreative()) {
                graphics.renderTooltip(
                        this.font,
                        List.of(
                                Component.literal("Stored: INFINITE (Creative)").withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD),
                                Component.literal(String.format("Max Output: %,d FE/t", menu.getMaxEnergyStored())).withStyle(ChatFormatting.AQUA)
                        ),
                        Optional.empty(),
                        mouseX,
                        mouseY
                );
            } else {
                long net = menu.getNetFePerTick();
                ChatFormatting netColor = net > 0L ? ChatFormatting.GREEN : (net < 0L ? ChatFormatting.RED : ChatFormatting.GRAY);
                graphics.renderTooltip(
                        this.font,
                        List.of(
                                Component.literal(String.format("Stored: %,d / %,d FE", menu.getEnergyStored(), menu.getMaxEnergyStored()))
                                        .withStyle(ChatFormatting.WHITE),
                                Component.literal(String.format("Net Flow: %+,d FE/t", net))
                                        .withStyle(netColor)
                        ),
                        Optional.empty(),
                        mouseX,
                        mouseY
                );
            }
            return;
        }

        // Slot 0 & Capacity Upgrade Slot Hover Tooltips
        int machineSlotCount = this.menu.slots.size() - 36;
        if (machineSlotCount >= 1 && UpgradeSlotHelper.renderSlotTooltip(graphics, this.font, x, y, mouseX, mouseY,
                this.menu.slots.get(0), "Charge / Discharge Slot", "Accepts FE items & batteries (use button to toggle mode)")) return;
        for (int i = 1; i < machineSlotCount; i++) {
            if (UpgradeSlotHelper.renderUpgradeTooltip(graphics, this.font, x, y, mouseX, mouseY,
                    this.menu.slots.get(i), "Capacity Upgrade Slot", "Increases FE capacity & transfer rate")) return;
        }

        renderTooltip(graphics, mouseX, mouseY);
    }
}
