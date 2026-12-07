package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.custom.WarpLinkerItem;
import net.corstagamingmods.mystictools.network.payloads.WarpLinkerPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.List;

public class WarpLinkerScreen extends Screen {

    private final @org.jetbrains.annotations.Nullable InteractionHand hand;
    private final ItemStack directStack;
    private int selectedIdx = 0;
    private EditBox nameBox;

    public static void openClient(InteractionHand hand) {
        Minecraft.getInstance().setScreen(new WarpLinkerScreen(hand));
    }

    public static void openClient(ItemStack stack) {
        Minecraft.getInstance().setScreen(new WarpLinkerScreen(stack));
    }
    @Override public boolean isPauseScreen() { return false; }
    public WarpLinkerScreen(InteractionHand hand) {
        super(Component.literal("Warp Linker Destinations"));
        this.hand = hand;
        this.directStack = ItemStack.EMPTY;
    }

    public WarpLinkerScreen(ItemStack directStack) {
        super(Component.literal("Warp Linker Destinations"));
        this.hand = null;
        this.directStack = directStack;
    }

    private ItemStack getLinkerStack() {
        if (!directStack.isEmpty()) return directStack;
        if (this.minecraft == null || this.minecraft.player == null || hand == null) return ItemStack.EMPTY;
        return this.minecraft.player.getItemInHand(hand);
    }


    @Override
    protected void init() {
        super.init();
        this.clearWidgets();

        ItemStack stack = getLinkerStack();
        List<WarpLinkerItem.WarpEntry> entries = WarpLinkerItem.getEntries(stack);
        if (entries.isEmpty()) {
            addRenderableWidget(Button.builder(Component.literal("Close"), btn -> this.onClose())
                    .bounds(this.width / 2 - 50, this.height / 2 + 10, 100, 20).build());
            return;
        }

        if (selectedIdx >= entries.size()) selectedIdx = 0;
        WarpLinkerItem.WarpEntry current = entries.get(selectedIdx);

        int panelW = 280;
        int panelH = 156;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        // Prev / Next Destination Selector
        addRenderableWidget(Button.builder(Component.literal("<"), btn -> {
            selectedIdx = (selectedIdx - 1 + entries.size()) % entries.size();
            PacketDistributor.sendToServer(new WarpLinkerPayload(hand == InteractionHand.MAIN_HAND, 3, selectedIdx, ""));
            this.init();
        }).bounds(left + 12, top + 24, 22, 18).build());

        addRenderableWidget(Button.builder(Component.literal(">"), btn -> {
            selectedIdx = (selectedIdx + 1) % entries.size();
            PacketDistributor.sendToServer(new WarpLinkerPayload(hand == InteractionHand.MAIN_HAND, 3, selectedIdx, ""));
            this.init();
        }).bounds(left + panelW - 34, top + 24, 22, 18).build());

        // Editable Destination Name Box
        nameBox = new EditBox(this.font, left + 12, top + 52, panelW - 76, 18, Component.literal("Destination Name"));
        nameBox.setMaxLength(28);
        nameBox.setValue(current.name());
        addRenderableWidget(nameBox);

        addRenderableWidget(Button.builder(Component.literal("Rename"), btn -> {
            String updatedName = nameBox.getValue().trim();
            if (!updatedName.isEmpty()) {
                List<WarpLinkerItem.WarpEntry> copy = new ArrayList<>(WarpLinkerItem.getEntries(stack));
                copy.set(selectedIdx, new WarpLinkerItem.WarpEntry(updatedName, current.dim(), current.x(), current.y(), current.z()));
                WarpLinkerItem.saveEntries(stack, copy, selectedIdx);
                PacketDistributor.sendToServer(new WarpLinkerPayload(hand == InteractionHand.MAIN_HAND, 0, selectedIdx, updatedName));
            }
        }).bounds(left + panelW - 60, top + 52, 48, 18).build());

        // Warp Now & Delete Buttons
        addRenderableWidget(Button.builder(Component.literal("Warp to Pad"), btn -> {
            PacketDistributor.sendToServer(new WarpLinkerPayload(hand == InteractionHand.MAIN_HAND, 2, selectedIdx, ""));
            this.onClose();
        }).bounds(left + 12, top + 122, 120, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Remove Pad"), btn -> {
            List<WarpLinkerItem.WarpEntry> copy = new ArrayList<>(WarpLinkerItem.getEntries(stack));
            copy.remove(selectedIdx);
            int nextIdx = Math.max(0, selectedIdx - 1);
            WarpLinkerItem.saveEntries(stack, copy, nextIdx);
            PacketDistributor.sendToServer(new WarpLinkerPayload(hand == InteractionHand.MAIN_HAND, 1, selectedIdx, ""));
            selectedIdx = nextIdx;
            this.init();
        }).bounds(left + panelW - 132, top + 122, 120, 20).build());
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
    }


    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        int panelW = 280;
        int panelH = 156;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        graphics.fill(left, top, left + panelW, top + panelH, 0xF0151822);
        graphics.renderOutline(left, top, panelW, panelH, 0xFFA855F7);

        super.render(graphics, mouseX, mouseY, partialTick);

        ItemStack stack = getLinkerStack();
        List<WarpLinkerItem.WarpEntry> entries = WarpLinkerItem.getEntries(stack);

        graphics.drawCenteredString(this.font, "Warp Linker Waypoints", this.width / 2, top + 8, 0xE879F9);

        if (entries.isEmpty()) {
            graphics.drawCenteredString(this.font, "No pads bound! Sneak + Right-Click a Teleporter Pad.", this.width / 2, top + 58, 0x94A3B8);
            return;
        }

        WarpLinkerItem.WarpEntry cur = entries.get(Math.min(selectedIdx, entries.size() - 1));
        graphics.drawCenteredString(this.font,
                "Slot " + (selectedIdx + 1) + " / " + entries.size() + " — " + cur.name(),
                this.width / 2, top + 29, 0x38BDF8);

        graphics.drawString(this.font, "Dimension: " + cur.dim(), left + 14, top + 80, 0xCBD5E1, false);
        graphics.drawString(this.font, "Coordinates: X=" + cur.x() + ", Y=" + cur.y() + ", Z=" + cur.z(), left + 14, top + 95, 0x4ADE80, false);
    }
}
