package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.entity.pipe.PipeEndpointConfig;
import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.corstagamingmods.mystictools.client.screen.widget.UpgradeSlotHelper;
import net.corstagamingmods.mystictools.network.payloads.PipeActionPayload;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;

public class PipeScreen extends AbstractContainerScreen<PipeMenu> {
    private Button connModeBtn;
    private Button whitelistBtn;
    private Button nbtBtn;
    private Button modBtn;
    private Button routingBtn;
    private Button redstoneBtn;

    public PipeScreen(PipeMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 202;
        this.imageHeight = 202;
        this.inventoryLabelX = 20;
        this.inventoryLabelY = 109;
    }

    private void sendAction(int actionId) {
        PacketDistributor.sendToServer(new PipeActionPayload(
                menu.pipe.getBlockPos(),
                menu.side.get3DDataValue(),
                actionId
        ));
    }

    @Override
    protected void init() {
        super.init();
        int x = this.leftPos;
        int y = this.topPos;

        // Mode, Priority & Routing controls
        this.connModeBtn = this.addRenderableWidget(
                Button.builder(Component.empty(), b -> sendAction(PipeActionPayload.ACTION_CYCLE_CONN_MODE))
                        .bounds(x + 8, y + 92, 62, 14).build()
        );

        this.addRenderableWidget(
                Button.builder(Component.literal("-"), b -> sendAction(PipeActionPayload.ACTION_PRIORITY_DOWN))
                        .bounds(x + 74, y + 92, 14, 14).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), b -> sendAction(PipeActionPayload.ACTION_PRIORITY_UP))
                        .bounds(x + 124, y + 92, 14, 14).build()
        );

        this.routingBtn = this.addRenderableWidget(
                Button.builder(Component.empty(), b -> sendAction(PipeActionPayload.ACTION_CYCLE_ROUTING))
                        .bounds(x + 142, y + 92, 52, 14).build()
        );

        // Left-side contextual buttons (Filter & Redstone controls)
        int panelX = x - 58;
        this.whitelistBtn = this.addRenderableWidget(
                Button.builder(Component.empty(), b -> sendAction(PipeActionPayload.ACTION_TOGGLE_WHITELIST))
                        .bounds(panelX, y + 18, 54, 16).build()
        );
        this.nbtBtn = this.addRenderableWidget(
                Button.builder(Component.empty(), b -> sendAction(PipeActionPayload.ACTION_TOGGLE_NBT))
                        .bounds(panelX, y + 36, 54, 16).build()
        );
        this.modBtn = this.addRenderableWidget(
                Button.builder(Component.empty(), b -> sendAction(PipeActionPayload.ACTION_TOGGLE_MOD))
                        .bounds(panelX, y + 54, 54, 16).build()
        );
        this.redstoneBtn = this.addRenderableWidget(
                Button.builder(Component.empty(), b -> sendAction(PipeActionPayload.ACTION_CYCLE_REDSTONE))
                        .bounds(panelX, y + 76, 54, 16).build()
        );
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        PipeEndpointConfig ep = menu.endpoint;

        Component modeLabel = switch (ep.connectionMode) {
            case NORMAL -> Component.literal("Normal").withStyle(ChatFormatting.AQUA);
            case INPUT -> Component.literal("Extract").withStyle(ChatFormatting.GOLD);
            case OUTPUT -> Component.literal("Insert").withStyle(ChatFormatting.BLUE);
            case DISCONNECTED -> Component.literal("Disabled").withStyle(ChatFormatting.RED);
        };
        connModeBtn.setMessage(modeLabel);

        routingBtn.setMessage(Component.literal(ep.routingMode.label));

        boolean hasFilter = ep.hasFilterUpgrade();
        whitelistBtn.visible = hasFilter;
        nbtBtn.visible = hasFilter;
        modBtn.visible = hasFilter;
        if (hasFilter) {
            whitelistBtn.setMessage(Component.literal(ep.whitelist ? "Whitelist" : "Blacklist")
                    .withStyle(ep.whitelist ? ChatFormatting.GREEN : ChatFormatting.RED));
            nbtBtn.setMessage(Component.literal("NBT: " + (ep.matchComponents ? "ON" : "OFF")));
            modBtn.setMessage(Component.literal("Mod: " + (ep.matchMod ? "ON" : "OFF")));
        }

        redstoneBtn.visible = ep.hasRedstoneUpgrade();
        if (ep.hasRedstoneUpgrade()) {
            redstoneBtn.setMessage(Component.literal("RS: " + ep.redstoneMode.name()).withStyle(ChatFormatting.YELLOW));
        }

        int x = this.leftPos;
        int y = this.topPos;

        // Unified Dark Slate Machine Panel
        MachineGuiRenderer.drawMachineBackground(graphics, x, y, imageWidth, imageHeight, 0xFF38BDF8);

        // Draw 4 Pipe Upgrade Slot frames on left (Slots 0..3 at x + 7, y + 17..71) + Ghost Icons
        for (int u = 0; u != 4; u++) {
            MachineGuiRenderer.drawSlotFrame(graphics, x + 7, y + 17 + u * 18);
            if (u < this.menu.slots.size()) {
                UpgradeSlotHelper.renderGhostIcon(graphics, x, y, this.menu.slots.get(u), UpgradeSlotHelper.ICON_SPEED);
            }
        }

        // Draw active Filter Columns (0..9 columns x 4 rows)
        int activeCols = ep.getActiveFilterColumns();
        for (int col = 0; col != 9; col++) {
            for (int row = 0; row != 4; row++) {
                int sx = x + 33 + col * 18;
                int sy = y + 17 + row * 18;
                if (col + 1 <= activeCols) {
                    MachineGuiRenderer.drawSlotFrame(graphics, sx, sy);
                } else {
                    // Dark locked filter slot placeholder
                    graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF0F172A);
                    graphics.renderOutline(sx, sy, 18, 18, 0xFF1E293B);
                }
            }
        }

        // Priority readout between - and + buttons
        String prioText = "P:" + ep.priority;
        int textW = this.font.width(prioText);
        graphics.drawString(this.font, prioText, x + 88 + (36 - textW) / 2, y + 95, 0xFFE2E8F0, false);

        // Player Inventory & Hotbar
        for (int r = 0; r != 3; r++) {
            for (int c = 0; c != 9; c++) {
                MachineGuiRenderer.drawSlotFrame(graphics, x + 19 + c * 18, y + 119 + r * 18);
            }
        }
        for (int c = 0; c != 9; c++) {
            MachineGuiRenderer.drawSlotFrame(graphics, x + 19 + c * 18, y + 177);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, 8, 6, 0x38BDF8, false);
        graphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, 0x94A3B8, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int x = this.leftPos;
        int y = this.topPos;

        // Hover tooltip on the 4 Pipe Upgrade Slots (Slots 0..3)
        for (int u = 0; u != 4 && u < this.menu.slots.size(); u++) {
            if (UpgradeSlotHelper.renderSlotTooltip(graphics, this.font, x, y, mouseX, mouseY, this.menu.slots.get(u),
                    "Pipe Upgrade Slot", "Accepts Pipe Speed, Filter, or Redstone Upgrades")) return;
        }

        renderTooltip(graphics, mouseX, mouseY);
    }
}
