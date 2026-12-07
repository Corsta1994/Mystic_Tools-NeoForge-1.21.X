package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.curios.CelestialFlightCharmItem;
import net.corstagamingmods.mystictools.item.curios.DragonsWrathAmuletItem;
import net.corstagamingmods.mystictools.compat.curios.CuriosSetBonusHandler;
import net.corstagamingmods.mystictools.network.payloads.CurioConfigPayload;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

public class CurioConfigScreen extends Screen {

    private final @org.jetbrains.annotations.Nullable InteractionHand hand;
    private final ItemStack directStack;
    private final boolean isFlightCharm;

    public CurioConfigScreen(InteractionHand hand, boolean isFlightCharm) {
        super(Component.literal(isFlightCharm ? "Celestial Flight Charm" : "Dragon's Wrath Amulet"));
        this.hand = hand;
        this.directStack = ItemStack.EMPTY;
        this.isFlightCharm = isFlightCharm;
    }

    public CurioConfigScreen(ItemStack directStack, boolean isFlightCharm) {
        super(Component.literal(isFlightCharm ? "Celestial Flight Charm" : "Dragon's Wrath Amulet"));
        this.hand = null;
        this.directStack = directStack;
        this.isFlightCharm = isFlightCharm;
    }

    private ItemStack getHeldStack() {
        if (!directStack.isEmpty()) return directStack;
        if (Minecraft.getInstance().player == null || hand == null) return ItemStack.EMPTY;
        return Minecraft.getInstance().player.getItemInHand(hand);
    }


    @Override
    protected void init() {
        super.init();
        rebuildWidgets();
    }

    @Override
    protected void rebuildWidgets() {
        clearWidgets();
        ItemStack stack = getHeldStack();
        int centerX = this.width / 2;
        int startY = this.height / 2 - 64;
        int btnWidth = 230;

        if (isFlightCharm && stack.getItem() instanceof CelestialFlightCharmItem) {
            addRenderableWidget(Button.builder(
                    Component.literal("Flight Speed: " + CelestialFlightCharmItem.FLIGHT_SPEED_LABELS[CelestialFlightCharmItem.getSpeedIndex(stack)]),
                    btn -> {
                        sendAction(0);
                        int next = (CelestialFlightCharmItem.getSpeedIndex(stack) + 1) % CelestialFlightCharmItem.FLIGHT_SPEED_LABELS.length;
                        btn.setMessage(Component.literal("Flight Speed: " + CelestialFlightCharmItem.FLIGHT_SPEED_LABELS[next]));
                    }
            ).bounds(centerX - btnWidth / 2, startY, btnWidth, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Zero Aerial Mining Penalty: " + (CelestialFlightCharmItem.isNoMiningPenalty(stack) ? "ON" : "OFF")),
                    btn -> {
                        boolean next = !CelestialFlightCharmItem.isNoMiningPenalty(stack);
                        sendAction(1);
                        btn.setMessage(Component.literal("Zero Aerial Mining Penalty: " + (next ? "ON" : "OFF")));
                    }
            ).bounds(centerX - btnWidth / 2, startY + 24, btnWidth, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Hover Inertia Brake: " + (CelestialFlightCharmItem.isHoverBrake(stack) ? "ON" : "OFF")),
                    btn -> {
                        boolean next = !CelestialFlightCharmItem.isHoverBrake(stack);
                        sendAction(2);
                        btn.setMessage(Component.literal("Hover Inertia Brake: " + (next ? "ON" : "OFF")));
                    }
            ).bounds(centerX - btnWidth / 2, startY + 48, btnWidth, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Night Vision: " + (CelestialFlightCharmItem.isNightVision(stack) ? "ON" : "OFF")),
                    btn -> {
                        boolean next = !CelestialFlightCharmItem.isNightVision(stack);
                        sendAction(3);
                        btn.setMessage(Component.literal("Night Vision: " + (next ? "ON" : "OFF")));
                    }
            ).bounds(centerX - btnWidth / 2, startY + 72, btnWidth, 20).build());

        } else if (!isFlightCharm && stack.getItem() instanceof DragonsWrathAmuletItem) {
            int hearts = (int) (DragonsWrathAmuletItem.getConfiguredBonusHealth(stack) / 2.0D);
            addRenderableWidget(Button.builder(
                    Component.literal("Bonus Max Health: +" + hearts + " Hearts"),
                    btn -> {
                        sendAction(0);
                        rebuildWidgets();
                    }
            ).bounds(centerX - btnWidth / 2, startY, btnWidth, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Dragon's Wrath Shockwave: " + (DragonsWrathAmuletItem.isShockwaveEnabled(stack) ? "ON" : "OFF")),
                    btn -> {
                        boolean next = !DragonsWrathAmuletItem.isShockwaveEnabled(stack);
                        sendAction(1);
                        btn.setMessage(Component.literal("Dragon's Wrath Shockwave: " + (next ? "ON" : "OFF")));
                    }
            ).bounds(centerX - btnWidth / 2, startY + 24, btnWidth, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Fire & Dragon Breath Immunity: " + (DragonsWrathAmuletItem.isFireImmuneEnabled(stack) ? "ON" : "OFF")),
                    btn -> {
                        boolean next = !DragonsWrathAmuletItem.isFireImmuneEnabled(stack);
                        sendAction(2);
                        btn.setMessage(Component.literal("Fire & Dragon Breath Immunity: " + (next ? "ON" : "OFF")));
                    }
            ).bounds(centerX - btnWidth / 2, startY + 48, btnWidth, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Arcane Soul Shield: " + (DragonsWrathAmuletItem.isSoulShieldEnabled(stack) ? "ON" : "OFF")),
                    btn -> {
                        boolean next = !DragonsWrathAmuletItem.isSoulShieldEnabled(stack);
                        sendAction(3);
                        btn.setMessage(Component.literal("Arcane Soul Shield: " + (next ? "ON" : "OFF")));
                    }
            ).bounds(centerX - btnWidth / 2, startY + 72, btnWidth, 20).build());
        }

        boolean setSpeed = CuriosSetBonusHandler.isSetSpeedEnabled(stack);
        boolean setEffects = CuriosSetBonusHandler.isSetEffectsEnabled(stack);

        addRenderableWidget(Button.builder(
                Component.literal("Set Bonus Speed: " + (setSpeed ? "ON" : "OFF")),
                btn -> {
                    boolean next = !CuriosSetBonusHandler.isSetSpeedEnabled(stack);
                    sendAction(4);
                    btn.setMessage(Component.literal("Set Bonus Speed: " + (next ? "ON" : "OFF")));
                }
        ).bounds(centerX - btnWidth / 2, startY + 100, (btnWidth / 2) - 2, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("Set Bonus Effects: " + (setEffects ? "ON" : "OFF")),
                btn -> {
                    boolean next = !CuriosSetBonusHandler.isSetEffectsEnabled(stack);
                    sendAction(5);
                    btn.setMessage(Component.literal("Set Bonus Effects: " + (next ? "ON" : "OFF")));
                }
        ).bounds(centerX + 2, startY + 100, (btnWidth / 2) - 2, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), btn -> this.onClose())
                .bounds(centerX - 50, startY + 128, 100, 20).build());
    }


    private void sendAction(int actionId) {
        PacketDistributor.sendToServer(new CurioConfigPayload(hand == InteractionHand.OFF_HAND, actionId));
        ItemStack stack = getHeldStack();
        if (isFlightCharm && stack.getItem() instanceof CelestialFlightCharmItem) {
            switch (actionId) {
                case 0 -> CelestialFlightCharmItem.cycleSpeedIndex(stack);
                case 1 -> CelestialFlightCharmItem.toggleNoMiningPenalty(stack);
                case 2 -> CelestialFlightCharmItem.toggleHoverBrake(stack);
                case 3 -> CelestialFlightCharmItem.toggleNightVision(stack);
            }
        } else if (!isFlightCharm && stack.getItem() instanceof DragonsWrathAmuletItem) {
            switch (actionId) {
                case 0 -> DragonsWrathAmuletItem.cycleBonusHealth(stack);
                case 1 -> DragonsWrathAmuletItem.toggleShockwave(stack);
                case 2 -> DragonsWrathAmuletItem.toggleFireImmune(stack);
                case 3 -> DragonsWrathAmuletItem.toggleSoulShield(stack);
            }
        }
        if (actionId == 4 && Minecraft.getInstance().player != null) {
            CuriosSetBonusHandler.syncSetTogglesAcrossPlayer(
                    Minecraft.getInstance().player,
                    !CuriosSetBonusHandler.isSetSpeedEnabled(stack),
                    CuriosSetBonusHandler.isSetEffectsEnabled(stack));
        } else if (actionId == 5 && Minecraft.getInstance().player != null) {
            CuriosSetBonusHandler.syncSetTogglesAcrossPlayer(
                    Minecraft.getInstance().player,
                    CuriosSetBonusHandler.isSetSpeedEnabled(stack),
                    !CuriosSetBonusHandler.isSetEffectsEnabled(stack));
        }
        rebuildWidgets();
    }

    @Override
    protected void renderBlurredBackground(float partialTick) {
        // Disabled blur so the config buttons and world remain crisp
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int centerX = this.width / 2;
        int topY = this.height / 2 - 90;

        graphics.fill(centerX - 125, topY - 8, centerX + 125, topY + 182, 0xE612141D);
        graphics.renderOutline(centerX - 125, topY - 8, 250, 190, isFlightCharm ? 0xFF38BDF8 : 0xFFC026D3);

        graphics.drawCenteredString(this.font, this.title, centerX, topY, isFlightCharm ? 0x38BDF8 : 0xE879F9);

        ItemStack stack = getHeldStack();
        long stored = isFlightCharm ? CelestialFlightCharmItem.getEnergyStored(stack) : DragonsWrathAmuletItem.getEnergyStored(stack);
        long max = isFlightCharm ? CelestialFlightCharmItem.getMaxEnergyStored() : DragonsWrathAmuletItem.getMaxEnergyStored();
        Component energyText = Component.literal(String.format("Stored: %,d / %,d FE", stored, max)).withStyle(ChatFormatting.GRAY);
        graphics.drawCenteredString(this.font, energyText, centerX, topY + 12, 0xAAAAAA);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
