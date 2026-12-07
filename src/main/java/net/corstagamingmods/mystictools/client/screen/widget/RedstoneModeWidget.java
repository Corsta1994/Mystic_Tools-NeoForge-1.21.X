package net.corstagamingmods.mystictools.client.screen.widget;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.RedstoneMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;

public class RedstoneModeWidget extends AbstractWidget {

    private static final ResourceLocation TEX_IGNORED = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/redstone_ignored.png");
    private static final ResourceLocation TEX_HIGH = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/redstone_high.png");
    private static final ResourceLocation TEX_LOW = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/redstone_low.png");

    private final AbstractMachineBlockEntity machine;

    public RedstoneModeWidget(int x, int y, AbstractMachineBlockEntity machine) {
        super(x, y, 16, 16, Component.literal("Redstone Mode"));
        this.machine = machine;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        RedstoneMode mode = machine.getRedstoneMode();
        ResourceLocation tex = switch (mode) {
            case HIGH -> TEX_HIGH;
            case LOW -> TEX_LOW;
            default -> TEX_IGNORED;
        };
        graphics.blit(tex, getX(), getY(), 0, 0, 16, 16, 16, 16);

        if (this.isHoveredOrFocused()) {
            graphics.renderOutline(getX() - 1, getY() - 1, 18, 18, 0xFFFFFFFF);
            String label = switch (mode) {
                case HIGH -> "Redstone: Active on High Signal";
                case LOW -> "Redstone: Active on Low Signal";
                default -> "Redstone: Ignored";
            };
            graphics.renderTooltip(Minecraft.getInstance().font, Component.literal(label), mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.clicked(mouseX, mouseY)) {
            PacketDistributor.sendToServer(new net.corstagamingmods.mystictools.network.payloads.ToggleRedstoneModePayload(machine.getBlockPos()));
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            return true;
        }
        return false;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }
}
