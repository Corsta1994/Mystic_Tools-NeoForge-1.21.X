package net.corstagamingmods.mystictools.client.screen.widget;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.RelativeSide;
import net.corstagamingmods.mystictools.block.entity.machine.SideMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Map;

public class SideConfigWidget extends AbstractWidget {

    private static final ResourceLocation TEX_NONE = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/side_none.png");
    private static final ResourceLocation TEX_INPUT = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/side_input.png");
    private static final ResourceLocation TEX_OUTPUT = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/side_output.png");
    private static final ResourceLocation TEX_BOTH = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/side_both.png");

    private final AbstractMachineBlockEntity machine;

    private static final Map<RelativeSide, int[]> LAYOUT = Map.of(
            RelativeSide.TOP,    new int[]{18, 4},
            RelativeSide.LEFT,   new int[]{4, 18},
            RelativeSide.FRONT,  new int[]{18, 18},
            RelativeSide.RIGHT,  new int[]{32, 18},
            RelativeSide.BOTTOM, new int[]{18, 32},
            RelativeSide.BACK,   new int[]{32, 32}
    );

    public SideConfigWidget(int x, int y, AbstractMachineBlockEntity machine) {
        super(x, y, 48, 48, Component.literal("Side Config"));
        this.machine = machine;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(getX(), getY(), getX() + width, getY() + height, 0xE6151822);
        graphics.renderOutline(getX(), getY(), width, height, 0xFF475569);

        var font = Minecraft.getInstance().font;
        for (var entry : LAYOUT.entrySet()) {
            RelativeSide side = entry.getKey();
            int bx = getX() + entry.getValue()[0];
            int by = getY() + entry.getValue()[1];
            SideMode mode = machine.getSideMode(side);

            ResourceLocation tex = switch (mode) {
                case INPUT -> TEX_INPUT;
                case OUTPUT -> TEX_OUTPUT;
                case BOTH -> TEX_BOTH;
                default -> TEX_NONE;
            };
            graphics.blit(tex, bx, by, 0, 0, 12, 12, 12, 12);

            if (mouseX >= bx && mouseX < bx + 12 && mouseY >= by && mouseY < by + 12) {
                graphics.renderOutline(bx - 1, by - 1, 14, 14, 0xFFFFFFFF);
                graphics.renderTooltip(font, Component.literal(side.name() + ": " + mode.name()), mouseX, mouseY);
            }
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!this.active || !this.visible) return false;
        for (var entry : LAYOUT.entrySet()) {
            int bx = getX() + entry.getValue()[0];
            int by = getY() + entry.getValue()[1];
            if (mouseX >= bx && mouseX < bx + 12 && mouseY >= by && mouseY < by + 12) {
                PacketDistributor.sendToServer(new net.corstagamingmods.mystictools.network.payloads.ToggleMachineSidePayload(machine.getBlockPos(), entry.getKey(), button == 1));
                this.playDownSound(Minecraft.getInstance().getSoundManager());
                return true;
            }
        }
        return false;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }
}
