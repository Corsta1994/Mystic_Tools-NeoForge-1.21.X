package net.corstagamingmods.mystictools.client.hud;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.crystal.CrystalTier;
import net.corstagamingmods.mystictools.block.entity.crystal.EnergyCrystalBlockEntity;
import net.corstagamingmods.mystictools.client.renderer.NowPlayingHudRenderer;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.corstagamingmods.mystictools.config.ModClientConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class CrystalLinkHudOverlay {

    public static final List<HudElement> REGISTERED_ELEMENTS = new ArrayList<>();

    public static final HudElement CRYSTAL_LINK_ELEMENT = new HudElement(
            "crystal_link_hud",
            "Bound Crystal Connections",
            ModClientConfig.CRYSTAL_HUD_X,
            ModClientConfig.CRYSTAL_HUD_Y,
            10, 10,
            148, 48,
            CrystalLinkHudOverlay::renderPreviewBox
    );
    public static final HudElement WRENCH_INSPECTOR = new HudElement(
            "wrench_inspector",
            "Wrench Block Inspector",
            ModClientConfig.WRENCH_HUD_X,
            ModClientConfig.WRENCH_HUD_Y,
            180,
            10,
            170,
            44,
            (graphics, x, y, preview) -> {
                if (preview) {
                    net.corstagamingmods.mystictools.client.hud.WrenchInspectorHud.renderPanelAt(
                            graphics,
                            net.minecraft.client.Minecraft.getInstance().font,
                            x,
                            y,
                            "Electric Smelter (Preview)",
                            java.util.List.of("§bFE: §f25,000 / 50,000 FE", "§dSpeed: §f1.50x  §7|  §aEfficiency: §f115%")
                    );
                }
            }
    );
    public static final HudElement SOUND_LINKER_ELEMENT = new HudElement(
            "sound_linker_hud",
            "Sound Linker Now Playing",
            ModClientConfig.SOUND_LINKER_HUD_X,
            ModClientConfig.SOUND_LINKER_HUD_Y,
            10, 66,
            158, 44,
            (graphics, x, y, preview) -> {
                if (preview) {
                    NowPlayingHudRenderer.renderPreviewCard(graphics, x, y);
                } else {
                    NowPlayingHudRenderer.renderNowPlayingCard(graphics, x, y);
                }
            }
    );

    public static final HudElement ARMOR_SHIELD_ELEMENT = new HudElement(
            "armor_shield_hud",
            "Mystic Armor & Energy Shield",
            ModClientConfig.ARMOR_HUD_X,
            ModClientConfig.ARMOR_HUD_Y,
            10, 120,
            132, 42,
            (graphics, x, y, preview) -> {
                if (preview) {
                    MysticArmorHudRenderer.renderPreviewCard(graphics, x, y);
                } else {
                    MysticArmorHudRenderer.renderArmorHud(graphics, x, y);
                }
            }
    );

    static {
        REGISTERED_ELEMENTS.add(CRYSTAL_LINK_ELEMENT);
        REGISTERED_ELEMENTS.add(WRENCH_INSPECTOR);
        REGISTERED_ELEMENTS.add(SOUND_LINKER_ELEMENT);
        REGISTERED_ELEMENTS.add(ARMOR_SHIELD_ELEMENT);
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof HudEditorScreen) return; // Handled directly by HudEditorScreen!

        Player player = mc.player;
        Level level = mc.level;
        if (player == null || level == null || mc.options.hideGui) return;

        // Render Sound Linker Now Playing HUD whenever equipped in Curios or carried in inventory
        NowPlayingHudRenderer.renderNowPlayingCard(
                event.getGuiGraphics(),
                ModClientConfig.SOUND_LINKER_HUD_X.get(),
                ModClientConfig.SOUND_LINKER_HUD_Y.get()
        );

        // Render Mystic Armor & Energy Shield HUD whenever Mystic Armor is worn
        MysticArmorHudRenderer.renderArmorHud(
                event.getGuiGraphics(),
                ModClientConfig.ARMOR_HUD_X.get(),
                ModClientConfig.ARMOR_HUD_Y.get()
        );

        ItemStack held = player.getMainHandItem();
        if (!(held.getItem() instanceof MysticWrenchItem)) {
            held = player.getOffhandItem();
            if (!(held.getItem() instanceof MysticWrenchItem)) return;
        }

        if (MysticWrenchItem.getMode(held) != MysticWrenchItem.WrenchMode.BIND) return;

        BlockPos boundPos = MysticWrenchItem.getBoundCrystalPos(held);
        if (boundPos == null || !level.isLoaded(boundPos)) return;

        if (!(level.getBlockEntity(boundPos) instanceof EnergyCrystalBlockEntity crystal)) return;

        int x = ModClientConfig.CRYSTAL_HUD_X.get();
        int y = ModClientConfig.CRYSTAL_HUD_Y.get();
        renderCard(event.getGuiGraphics(), x, y,
                crystal.getTier() == CrystalTier.MYTHIC ? "Mythic Crystal" : "Mystic Crystal",
                crystal.getStoredEnergy(),
                crystal.getMaxBuffer(),
                crystal.getLinkedCrystalsArray().length,
                crystal.getTier().getMaxCrystalLinks(),
                crystal.getLinkedMachinesArray().length,
                crystal.getTier().getMaxMachineLinks());
    }

    private static void renderPreviewBox(GuiGraphics graphics, int x, int y, boolean isPreview) {
        renderCard(graphics, x, y, "Mythic Crystal (Preview)", 125_000_000L, 2_500_000_000L, 2, 16, 8, 64);
    }

    private static void renderCard(GuiGraphics graphics, int x, int y, String title,
                                   long storedFe, long maxFe,
                                   int crystalLinks, int maxCrystalLinks,
                                   int machineLinks, int maxMachineLinks) {
        var font = Minecraft.getInstance().font;
        int w = 148;
        int h = 48;

        // Translucent dark card with glowing purple border
        graphics.fill(x, y, x + w, y + h, 0xB0141020);
        graphics.renderOutline(x, y, w, h, 0xFFAA44FF);

        graphics.drawString(font, Component.literal(title).withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD), x + 5, y + 4, 0xFFFFFF, true);
        graphics.drawString(font, "Buffer: " + formatCompactFe(storedFe) + " / " + formatCompactFe(maxFe), x + 5, y + 15, 0xFFCCCCCC, false);
        graphics.drawString(font, "Crystals: " + crystalLinks + " / " + maxCrystalLinks, x + 5, y + 26, 0xFF55FF77, false);
        graphics.drawString(font, "Machines: " + machineLinks + " / " + maxMachineLinks, x + 5, y + 36, 0xFF44DDFF, false);
    }
    private static String formatCompactFe(long fe) {
        if (fe >= 1_000_000_000_000L) return String.format("%.2f TFE", fe / 1_000_000_000_000.0);
        if (fe >= 1_000_000_000L) return String.format("%.2f GFE", fe / 1_000_000_000.0);
        if (fe >= 1_000_000L) return String.format("%.2f MFE", fe / 1_000_000.0);
        if (fe >= 10_000L) return String.format("%.1f kFE", fe / 1_000.0);
        return String.format("%,d FE", fe);
    }

}
