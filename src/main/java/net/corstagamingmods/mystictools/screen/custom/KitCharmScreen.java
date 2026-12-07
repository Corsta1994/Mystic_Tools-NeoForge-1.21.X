package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.corstagamingmods.mystictools.item.custom.KitCharmItem;
import net.corstagamingmods.mystictools.network.payloads.KitCharmActionPayload;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

public class KitCharmScreen extends Screen {

    private static final int[] NAME_COLORS = {
            0x38BDF8, // Sky Blue
            0xF472B6, // Cute Pink
            0xFACC15, // Golden Amber
            0x4ADE80, // Mint Green
            0xC084FC, // Mystic Purple
            0xFB923C, // Fox Orange
            0xFFFFFF  // Pure White
    };

    private final ItemStack charmStack;
    private final boolean mainHand;
    private final int panelW = 196;
    private final int panelH = 172;

    public KitCharmScreen(ItemStack charmStack, InteractionHand hand) {
        super(Component.literal("Kit's Fox Charm"));
        this.charmStack = charmStack;
        this.mainHand = (hand == InteractionHand.MAIN_HAND);
    }

    @Override
    protected void init() {
        super.init();
        this.clearWidgets();
        int x = (this.width - panelW) / 2;
        int y = (this.height - panelH) / 2;

        // 1. Fox Variant Selector Button
        int curVar = KitCharmItem.getVariant(charmStack);
        addRenderableWidget(Button.builder(
                Component.literal("Form: " + KitCharmItem.VARIANT_NAMES[curVar]).withStyle(ChatFormatting.AQUA),
                btn -> {
                    int next = (KitCharmItem.getVariant(charmStack) + 1) % 4;
                    KitCharmItem.setVariant(charmStack, next);
                    PacketDistributor.sendToServer(new KitCharmActionPayload(0, next, mainHand));
                    this.init();
                }
        ).bounds(x + 14, y + 24, 168, 18).build());

        // 2. Toggleable Perks
        addPerkToggle(x + 14, y + 48, "Fox's Keen Instincts", KitCharmItem.KEY_KEEN_INSTINCTS, 1);
        addPerkToggle(x + 14, y + 68, "Lucky Pounce", KitCharmItem.KEY_LUCKY_POUNCE, 2);
        addPerkToggle(x + 14, y + 88, "Swift Tail", KitCharmItem.KEY_SWIFT_TAIL, 3);
        // Mute / Unmute Kit Sounds Toggle
        boolean muted = KitCharmItem.isMuted(charmStack);
        addRenderableWidget(Button.builder(
                Component.literal("Kit Sounds: " + (muted ? "MUTED" : "ON"))
                        .withStyle(muted ? ChatFormatting.RED : ChatFormatting.GREEN),
                btn -> {
                    KitCharmItem.setMuted(charmStack, !muted);
                    PacketDistributor.sendToServer(new KitCharmActionPayload(5, 0, mainHand));
                    this.init();
                }
        ).bounds(x + 14, y + 108, 168, 17).build());

        // 3. Name Color Swatch Buttons
        for (int i = 0; i != NAME_COLORS.length; i++) {
            final int col = NAME_COLORS[i];
            addRenderableWidget(Button.builder(
                    Component.literal("■").withStyle(s -> s.withColor(col).withBold(true)),
                    btn -> {
                        KitCharmItem.setNameColor(charmStack, col);
                        PacketDistributor.sendToServer(new KitCharmActionPayload(4, col, mainHand));
                        this.init();
                    }
            ).bounds(x + 14 + i * 24, y + 142, 22, 18).build());
        }
    }
    @Override
    protected void renderBlurredBackground(float partialTick) {
    }

    private void addPerkToggle(int bx, int by, String label, String key, int actionId) {
        boolean on = KitCharmItem.isPerkEnabled(charmStack, key);
        addRenderableWidget(Button.builder(
                Component.literal(label + ": " + (on ? "ON" : "OFF"))
                        .withStyle(on ? ChatFormatting.GREEN : ChatFormatting.RED),
                btn -> {
                    KitCharmItem.setPerkEnabled(charmStack, key, !on);
                    PacketDistributor.sendToServer(new KitCharmActionPayload(actionId, 0, mainHand));
                    this.init();
                }
        ).bounds(bx, by, 168, 17).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        int x = (this.width - panelW) / 2;
        int y = (this.height - panelH) / 2;

        MachineGuiRenderer.drawMachineBackground(graphics, x, y, panelW, panelH, 0xFFF472B6);

        int nameCol = KitCharmItem.getNameColor(charmStack);
        graphics.drawCenteredString(this.font,
                Component.literal("Kit").withStyle(s -> s.withColor(nameCol).withBold(true))
                        .append(Component.literal("'s Fox Charm").withStyle(ChatFormatting.WHITE)),
                this.width / 2, y + 8, 0xFFFFFF);

        graphics.drawString(this.font, Component.literal("Kit's Name Color:").withStyle(ChatFormatting.GRAY),
                x + 14, y + 131, 0x94A3B8, false);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
