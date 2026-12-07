package net.corstagamingmods.mystictools.client.screen;

import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.MusicSynthesizerBlockEntity;
import net.corstagamingmods.mystictools.client.hud.HudEditorScreen;
import net.corstagamingmods.mystictools.client.screen.widget.MachineGuiRenderer;
import net.corstagamingmods.mystictools.item.custom.*;
import net.corstagamingmods.mystictools.network.payloads.KitCharmActionPayload;
import net.corstagamingmods.mystictools.network.payloads.OpenItemConfigPayload;
import net.corstagamingmods.mystictools.screen.custom.WarpLinkerScreen;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.network.PacketDistributor;
import top.theillusivec4.curios.api.CuriosApi;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class MysticGearConfigScreen extends Screen {

    public record GearEntry(boolean isCurio, int slotIndex, String category, ItemStack stack) {}

    private static final int[] KIT_NAME_COLORS = {
            0x38BDF8, 0xF472B6, 0xFACC15, 0x4ADE80, 0xC084FC, 0xFB923C, 0xFFFFFF
    };

    private static final int SIDEBAR_COLS = 2;
    private static final int SIDEBAR_ROWS = 8;

    private final List<GearEntry> entries = new ArrayList<>();
    private int selectedEntryIdx = 0;
    private int scrollRowOffset = 0;

    private final int winW = 248;
    private final int winH = 196;

    public MysticGearConfigScreen() {
        super(Component.literal("Mystic Gear & Curio Configurator"));
    }

    public static boolean isConfigurableMysticItem(ItemStack stack) {
        if (stack.isEmpty()) return false;
        Item item = stack.getItem();
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
        if (!"mystictools".equals(id.getNamespace())) return false;

        return item instanceof IMysticConfigurableItem
                || item instanceof KitCharmItem
                || item instanceof SoundLinkerItem
                || item instanceof MysticTomeItem
                || item instanceof BatteryItem
                || item instanceof WarpLinkerItem
                || item instanceof WirelessRedstoneControllerItem
                || item instanceof JukeboxRemoteItem
                || item instanceof MysticWrenchItem
                || id.getPath().contains("celestial_flight_charm")
                || id.getPath().contains("dragons_wrath_amulet")
                || id.getPath().contains("magnetic_attraction_ring");
    }

    private void refreshEntries() {
        entries.clear();
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) return;

        if (ModList.get().isLoaded("curios")) {
            CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
                var equipped = inv.getEquippedCurios();
                for (int i = 0; i != equipped.getSlots(); i++) {
                    ItemStack s = equipped.getStackInSlot(i);
                    if (isConfigurableMysticItem(s)) {
                        entries.add(new GearEntry(true, i, "Curio", s));
                    }
                }
            });
        }

        for (int i = 39; i >= 36; i--) {
            ItemStack s = player.getInventory().getItem(i);
            if (isConfigurableMysticItem(s)) {
                entries.add(new GearEntry(false, i, "Armor", s));
            }
        }

        ItemStack offhand = player.getInventory().getItem(40);
        if (isConfigurableMysticItem(offhand)) {
            entries.add(new GearEntry(false, 40, "Offhand", offhand));
        }
        for (int i = 0; i != 36; i++) {
            ItemStack s = player.getInventory().getItem(i);
            if (isConfigurableMysticItem(s)) {
                entries.add(new GearEntry(false, i, i < 9 ? "Hotbar" : "Bag", s));
            }
        }

        if (selectedEntryIdx >= entries.size()) {
            selectedEntryIdx = Math.max(0, entries.size() - 1);
        }
        int totalRows = (int) Math.ceil(entries.size() / (double) SIDEBAR_COLS);
        int maxScroll = Math.max(0, totalRows - SIDEBAR_ROWS);
        scrollRowOffset = Math.max(0, Math.min(maxScroll, scrollRowOffset));
    }

    @Override
    protected void init() {
        super.init();
        this.clearWidgets();
        refreshEntries();

        int x = (this.width - winW) / 2;
        int y = (this.height - winH) / 2;

        // Top-Bar Utility Buttons: HUD Editor & Teams
        addRenderableWidget(Button.builder(
                Component.literal("HUD Editor").withStyle(ChatFormatting.AQUA),
                btn -> Minecraft.getInstance().setScreen(new HudEditorScreen())
        ).bounds(x + winW - 118, y + 6, 62, 14).build());

        addRenderableWidget(Button.builder(
                Component.literal("Teams").withStyle(ChatFormatting.LIGHT_PURPLE),
                btn -> Minecraft.getInstance().setScreen(new MysticTeamsPlaceholderScreen(this))
        ).bounds(x + winW - 52, y + 6, 44, 14).build());

        if (entries.isEmpty()) return;

        GearEntry sel = entries.get(selectedEntryIdx);
        ItemStack stack = sel.stack();
        Item item = stack.getItem();
        String itemPath = BuiltInRegistries.ITEM.getKey(item).getPath();
        int panelX = x + 68;
        int panelW = winW - 76;

        if (item instanceof KitCharmItem) {
            int curVar = KitCharmItem.getVariant(stack);
            addRenderableWidget(Button.builder(
                    Component.literal("Form: " + KitCharmItem.VARIANT_NAMES[curVar]).withStyle(ChatFormatting.AQUA),
                    btn -> {
                        int next = (KitCharmItem.getVariant(stack) + 1) % 4;
                        KitCharmItem.setVariant(stack, next);
                        btn.setMessage(Component.literal("Form: " + KitCharmItem.VARIANT_NAMES[next]).withStyle(ChatFormatting.AQUA));
                        PacketDistributor.sendToServer(new KitCharmActionPayload(0, next, true));
                    }
            ).bounds(panelX, y + 48, panelW, 16).build());

            addKitToggle(panelX, y + 67, panelW, "Keen Instincts", KitCharmItem.KEY_KEEN_INSTINCTS, 1, stack);
            addKitToggle(panelX, y + 85, panelW, "Lucky Pounce", KitCharmItem.KEY_LUCKY_POUNCE, 2, stack);
            addKitToggle(panelX, y + 103, panelW, "Swift Tail", KitCharmItem.KEY_SWIFT_TAIL, 3, stack);

            boolean muted = KitCharmItem.isMuted(stack);
            addRenderableWidget(Button.builder(
                    Component.literal("Kit Sounds: " + (muted ? "MUTED" : "ON"))
                            .withStyle(muted ? ChatFormatting.RED : ChatFormatting.GREEN),
                    btn -> {
                        boolean newMuted = !KitCharmItem.isMuted(stack);
                        KitCharmItem.setMuted(stack, newMuted);
                        btn.setMessage(Component.literal("Kit Sounds: " + (newMuted ? "MUTED" : "ON"))
                                .withStyle(newMuted ? ChatFormatting.RED : ChatFormatting.GREEN));
                        PacketDistributor.sendToServer(new KitCharmActionPayload(5, newMuted ? 1 : 0, true));
                    }
            ).bounds(panelX, y + 121, panelW, 16).build());


            for (int i = 0; i != KIT_NAME_COLORS.length; i++) {
                final int col = KIT_NAME_COLORS[i];
                addRenderableWidget(Button.builder(
                        Component.literal("■").withStyle(s -> s.withColor(col).withBold(true)),
                        btn -> {
                            KitCharmItem.setNameColor(stack, col);
                            PacketDistributor.sendToServer(new KitCharmActionPayload(4, col, true));
                            this.init();
                        }
                ).bounds(panelX + i * 24, y + 154, 22, 16).build());
            }
        } else if (item instanceof MysticWrenchItem) {
            MysticWrenchItem.WrenchMode mode = MysticWrenchItem.getMode(stack);
            addRenderableWidget(Button.builder(
                    Component.literal("Wrench Mode: " + mode.name()).withStyle(ChatFormatting.GOLD),
                    btn -> {
                        MysticWrenchItem.WrenchMode[] modes = MysticWrenchItem.WrenchMode.values();
                        MysticWrenchItem.WrenchMode next = modes[(MysticWrenchItem.getMode(stack).ordinal() + 1) % modes.length];
                        MysticWrenchItem.setMode(stack, next);
                        btn.setMessage(Component.literal("Wrench Mode: " + next.name()).withStyle(ChatFormatting.GOLD));
                        PacketDistributor.sendToServer(new OpenItemConfigPayload(sel.isCurio(), sel.slotIndex(), 1));
                    }
            ).bounds(panelX, y + 54, panelW, 18).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Edit HUD Elements").withStyle(ChatFormatting.AQUA),
                    btn -> Minecraft.getInstance().setScreen(new HudEditorScreen())
            ).bounds(panelX, y + 78, panelW, 18).build());
        } else if (item instanceof SoundLinkerItem) {
            addRenderableWidget(Button.builder(
                    Component.literal("Edit HUD Elements").withStyle(ChatFormatting.AQUA),
                    btn -> Minecraft.getInstance().setScreen(new HudEditorScreen())
            ).bounds(panelX, y + 84, panelW, 18).build());
        } else if (item instanceof WarpLinkerItem) {
            addRenderableWidget(Button.builder(
                    Component.literal("Open Warp Linker Destinations").withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD),
                    btn -> {
                        Minecraft mc = Minecraft.getInstance();
                        if (mc.player != null && !sel.isCurio() && sel.slotIndex() >= 0 && sel.slotIndex() < 9) {
                            mc.player.getInventory().selected = sel.slotIndex();
                            WarpLinkerScreen.openClient(net.minecraft.world.InteractionHand.MAIN_HAND);
                        } else {
                            WarpLinkerScreen.openClient(stack);
                        }
                    }
            ).bounds(panelX, y + 82, panelW, 20).build());
        } else if (item instanceof WirelessRedstoneControllerItem) {
            addRenderableWidget(Button.builder(
                    Component.literal("Open Wireless Channels").withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD),
                    btn -> net.corstagamingmods.mystictools.screen.custom.WirelessControllerScreen.openClient(stack)
            ).bounds(panelX, y + 82, panelW, 20).build());
        } else if (item instanceof JukeboxRemoteItem) {
            addRenderableWidget(Button.builder(
                    Component.literal("Open Jukebox Remote").withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD),
                    btn -> {
                        BlockPos boundPos = JukeboxRemoteItem.getBoundJukeboxPos(stack);
                        if (boundPos != null) {
                            PacketDistributor.sendToServer(new net.corstagamingmods.mystictools.network.payloads.JukeboxRemotePayload(boundPos, -1));
                        } else if (Minecraft.getInstance().player != null) {
                            Minecraft.getInstance().player.displayClientMessage(
                                    Component.literal("Sneak + Right-Click an Auto Jukebox first to bind this remote!")
                                            .withStyle(ChatFormatting.YELLOW), true);
                        }
                    }
            ).bounds(panelX, y + 66, panelW, 18).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Edit HUD Elements").withStyle(ChatFormatting.AQUA),
                    btn -> Minecraft.getInstance().setScreen(new HudEditorScreen())
            ).bounds(panelX, y + 90, panelW, 18).build());

            addRenderableWidget(Button.builder(
                    Component.literal("Edit HUD Elements").withStyle(ChatFormatting.AQUA),
                    btn -> Minecraft.getInstance().setScreen(new HudEditorScreen())
            ).bounds(panelX, y + 90, panelW, 18).build());
        } else if (item instanceof BatteryItem && itemPath.contains("creative")) {
            addRenderableWidget(Button.builder(
                    Component.literal("Toggle On/Off").withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD),
                    btn -> {
                        PacketDistributor.sendToServer(new OpenItemConfigPayload(sel.isCurio(), sel.slotIndex(), 2));
                        this.init();
                    }
            ).bounds(panelX, y + 78, panelW, 20).build());
        } else if (itemPath.contains("celestial_flight_charm")) {
            addRenderableWidget(Button.builder(
                    Component.literal("Open Flight Charm Settings").withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD),
                    btn -> net.corstagamingmods.mystictools.client.curios.CurioConfigScreenOpener.openFlightCharmScreen(stack)
            ).bounds(panelX, y + 82, panelW, 20).build());
        } else if (itemPath.contains("dragons_wrath_amulet")) {
            addRenderableWidget(Button.builder(
                    Component.literal("Open Dragon's Wrath Settings").withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD),
                    btn -> net.corstagamingmods.mystictools.client.curios.CurioConfigScreenOpener.openDragonsWrathScreen(stack)
            ).bounds(panelX, y + 82, panelW, 20).build());

        } else {
            addRenderableWidget(Button.builder(
                    Component.literal("Open Settings & Upgrades").withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD),
                    btn -> PacketDistributor.sendToServer(new OpenItemConfigPayload(sel.isCurio(), sel.slotIndex(), 0))
            ).bounds(panelX, y + 82, panelW, 20).build());
        }

    }
    private void addKitToggle(int bx, int by, int bw, String label, String key, int actionId, ItemStack stack) {
        boolean on = KitCharmItem.isPerkEnabled(stack, key);
        addRenderableWidget(Button.builder(
                Component.literal(label + ": " + (on ? "ON" : "OFF")).withStyle(on ? ChatFormatting.GREEN : ChatFormatting.RED),
                btn -> {
                    boolean next = !KitCharmItem.isPerkEnabled(stack, key);
                    KitCharmItem.setPerkEnabled(stack, key, next);
                    btn.setMessage(Component.literal(label + ": " + (next ? "ON" : "OFF")).withStyle(next ? ChatFormatting.GREEN : ChatFormatting.RED));
                    PacketDistributor.sendToServer(new KitCharmActionPayload(actionId, next ? 1 : 0, true));
                }
        ).bounds(bx, by, bw, 16).build());
    }
    @Override
    protected void renderBlurredBackground(float partialTick) {
    }
    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        int x = (this.width - winW) / 2;
        int y = (this.height - winH) / 2;
        float baseHue = (System.currentTimeMillis() % 6000L) / 6000.0F;
        int rainbowBorder = 0xFF000000 | (Color.HSBtoRGB(baseHue, 0.75F, 0.95F) & 0x00FFFFFF);
        MachineGuiRenderer.drawMachineBackground(graphics, x, y, winW, winH, rainbowBorder);
        graphics.drawString(this.font, Component.literal("Mystic Gear Hub").withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD),
                x + 8, y + 9, 0xFFFFFF, false);
        int gridX = x + 8;
        int gridY = y + 26;
        int boxW = 50;
        int boxH = winH - 32;
        graphics.fill(gridX - 2, gridY - 2, gridX - 2 + boxW, gridY - 2 + boxH, 0xFF0F172A);
        graphics.renderOutline(gridX - 2, gridY - 2, boxW, boxH, 0xFF334155);
        int startIdx = scrollRowOffset * SIDEBAR_COLS;
        for (int vis = 0; vis < SIDEBAR_COLS * SIDEBAR_ROWS; vis++) {
            int entryIdx = startIdx + vis;
            if (entryIdx >= entries.size()) break;
            int col = vis % SIDEBAR_COLS;
            int row = vis / SIDEBAR_COLS;
            int sx = gridX + 2 + col * 20;
            int sy = gridY + 2 + row * 20;
            boolean isSel = (entryIdx == selectedEntryIdx);
            MachineGuiRenderer.drawSlotFrame(graphics, sx, sy);
            if (isSel) {
                graphics.renderOutline(sx, sy, 18, 18, 0xFFFACC15);
            }
            graphics.renderItem(entries.get(entryIdx).stack(), sx + 1, sy + 1);
        }
        int totalRows = (int) Math.ceil(entries.size() / (double) SIDEBAR_COLS);
        if (totalRows > SIDEBAR_ROWS) {
            int trackX = gridX + boxW - 5;
            int trackY = gridY + 2;
            int trackH = boxH - 6;
            graphics.fill(trackX, trackY, trackX + 2, trackY + trackH, 0xFF1E293B);
            int thumbH = Math.max(12, (int) Math.round(trackH * (SIDEBAR_ROWS / (double) totalRows)));
            int maxScroll = totalRows - SIDEBAR_ROWS;
            int thumbY = trackY + (int) Math.round((trackH - thumbH) * (scrollRowOffset / (double) maxScroll));
            graphics.fill(trackX, thumbY, trackX + 2, thumbY + thumbH, rainbowBorder);
        }
        int panelX = x + 68;
        if (entries.isEmpty()) {
            graphics.drawString(this.font, "No Mystic Gear or Curios found.", panelX, y + 40, 0x94A3B8, false);
            graphics.drawString(this.font, "Equip or carry any Mystic item!", panelX, y + 54, 0x64748B, false);
        } else {
            GearEntry sel = entries.get(selectedEntryIdx);
            ItemStack stack = sel.stack();
            graphics.renderItem(stack, panelX, y + 26);
            graphics.drawString(this.font, stack.getHoverName(), panelX + 20, y + 27, 0xFFFFFF, false);
            graphics.drawString(this.font, Component.literal("Slot: " + sel.category()
                            + (entries.size() > 16 ? "  (Scroll list)" : "")).withStyle(ChatFormatting.GRAY),
                    panelX + 20, y + 37, 0x94A3B8, false);
            if (stack.getItem() instanceof KitCharmItem) {
                graphics.drawString(this.font, Component.literal("Kit's Name Color:").withStyle(ChatFormatting.GRAY),
                        panelX, y + 143, 0x94A3B8, false);
            } else if (stack.getItem() instanceof SoundLinkerItem) {
                renderSoundLinkerSummary(graphics, panelX, y + 52, stack);
            } else if (stack.getItem() instanceof BatteryItem) {
                var energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
                if (energy != null) {
                    String feText = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath().contains("creative")
                            ? "Charge: INFINITE (Creative)"
                            : String.format("Charge: %,d / %,d FE", energy.getEnergyStored(), energy.getMaxEnergyStored());
                    graphics.drawString(this.font, feText, panelX, y + 54, 0x38BDF8, false);
                }
            }
        }
        super.render(graphics, mouseX, mouseY, partialTick);
        for (int vis = 0; vis < SIDEBAR_COLS * SIDEBAR_ROWS; vis++) {
            int entryIdx = startIdx + vis;
            if (entryIdx >= entries.size()) break;
            int col = vis % SIDEBAR_COLS;
            int row = vis / SIDEBAR_COLS;
            int sx = gridX + 2 + col * 20;
            int sy = gridY + 2 + row * 20;
            if (mouseX >= sx && mouseX < sx + 18 && mouseY >= sy && mouseY < sy + 18) {
                graphics.renderTooltip(this.font, entries.get(entryIdx).stack(), mouseX, mouseY);
                break;
            }
        }
    }
    private void renderSoundLinkerSummary(GuiGraphics graphics, int px, int py, ItemStack stack) {
        if (!SoundLinkerItem.isBound(stack)) {
            graphics.drawString(this.font, "Status: Unbound", px, py, 0xFACC15, false);
            return;
        }
        BlockPos pos = SoundLinkerItem.getBoundPos(stack);
        if (pos != null) {
            graphics.drawString(this.font, "Jukebox: [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]", px, py, 0x4ADE80, false);
            Minecraft mc = Minecraft.getInstance();
            if (mc.level != null && mc.level.getBlockEntity(pos) instanceof AutoJukeboxBlockEntity jukebox) {
                ItemStack disc = jukebox.inventory.getStackInSlot(jukebox.getCurrentSlot());
                String title = disc.isEmpty() ? "None" : MusicSynthesizerBlockEntity.getDiscSongTitle(disc, mc.level);
                String fullText = "Track: " + title;
                int boxW = 168;
                int textW = this.font.width(fullText);
                graphics.enableScissor(px, py + 11, px + boxW, py + 23);
                if (textW <= boxW) {
                    graphics.drawString(this.font, fullText, px, py + 12, 0xE879F9, false);
                } else {
                    int overflow = textW - boxW + 12;
                    double cycleSec = (System.currentTimeMillis() % 8000L) / 1000.0;
                    double prog = cycleSec < 1.5 ? 0.0 : (cycleSec < 4.0 ? (cycleSec - 1.5) / 2.5 : (cycleSec < 5.5 ? 1.0 : 1.0 - (cycleSec - 5.5) / 2.5));
                    int scrollX = px - (int) Math.round(overflow * prog);
                    graphics.drawString(this.font, fullText, scrollX, py + 12, 0xE879F9, false);
                }
                graphics.disableScissor();
            }
        }
    }
    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int totalRows = (int) Math.ceil(entries.size() / (double) SIDEBAR_COLS);
        int maxScroll = Math.max(0, totalRows - SIDEBAR_ROWS);
        if (maxScroll > 0) {
            if (scrollY < 0 && scrollRowOffset < maxScroll) {
                scrollRowOffset++;
                return true;
            } else if (scrollY > 0 && scrollRowOffset > 0) {
                scrollRowOffset--;
                return true;
            }
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int x = (this.width - winW) / 2;
            int y = (this.height - winH) / 2;
            int gridX = x + 8;
            int gridY = y + 26;
            int startIdx = scrollRowOffset * SIDEBAR_COLS;
            for (int vis = 0; vis < SIDEBAR_COLS * SIDEBAR_ROWS; vis++) {
                int entryIdx = startIdx + vis;
                if (entryIdx >= entries.size()) break;
                int col = vis % SIDEBAR_COLS;
                int row = vis / SIDEBAR_COLS;
                int sx = gridX + 2 + col * 20;
                int sy = gridY + 2 + row * 20;
                if (mouseX >= sx && mouseX < sx + 18 && mouseY >= sy && mouseY < sy + 18) {
                    selectedEntryIdx = entryIdx;
                    this.init();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
    @Override
    public boolean isPauseScreen() {
        return false;
    }
    public static class MysticTeamsPlaceholderScreen extends Screen {
        private final Screen parent;
        public MysticTeamsPlaceholderScreen(Screen parent) {
            super(Component.literal("Mystic Teams"));
            this.parent = parent;
        }
        @Override
        protected void init() {
            super.init();
            int x = (this.width - 190) / 2;
            int y = (this.height - 110) / 2;
            addRenderableWidget(Button.builder(Component.literal("Back to Gear Hub"), btn -> Minecraft.getInstance().setScreen(parent))
                    .bounds(x + 35, y + 82, 120, 18).build());
        }
        @Override
        public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
            this.renderBackground(graphics, mouseX, mouseY, partialTick);
            int x = (this.width - 190) / 2;
            int y = (this.height - 110) / 2;
            float baseHue = (System.currentTimeMillis() % 6000L) / 6000.0F;
            int rainbowBorder = 0xFF000000 | (Color.HSBtoRGB(baseHue, 0.75F, 0.95F) & 0x00FFFFFF);
            MachineGuiRenderer.drawMachineBackground(graphics, x, y, 190, 110, rainbowBorder);
            graphics.drawCenteredString(this.font, Component.literal("Mystic Teams").withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD),
                    this.width / 2, y + 12, 0xFFFFFF);
            graphics.drawCenteredString(this.font, Component.literal("Coming in Stage 6:").withStyle(ChatFormatting.AQUA),
                    this.width / 2, y + 32, 0xFFFFFF);
            graphics.drawCenteredString(this.font, Component.literal("• Player Face Invites & Roles").withStyle(ChatFormatting.GRAY),
                    this.width / 2, y + 46, 0xCCCCCC);
            graphics.drawCenteredString(this.font, Component.literal("• Team Telepads & Redstone").withStyle(ChatFormatting.GRAY),
                    this.width / 2, y + 58, 0xCCCCCC);
            super.render(graphics, mouseX, mouseY, partialTick);
        }
        @Override
        public boolean isPauseScreen() {
            return false;
        }
    }
}