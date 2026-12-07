package net.corstagamingmods.mystictools.client.screen.widget;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;

public class AutoTransferWidget extends AbstractWidget {

    private static final ResourceLocation IN_OFF = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/auto_in_off.png");
    private static final ResourceLocation IN_ON = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/auto_in_on.png");
    private static final ResourceLocation OUT_OFF = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/auto_out_off.png");
    private static final ResourceLocation OUT_ON = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "textures/gui/side_buttons/auto_out_on.png");

    private final AbstractMachineBlockEntity machine;

    public AutoTransferWidget(int x, int y, AbstractMachineBlockEntity machine) {
        super(x, y, 48, 16, Component.literal("Auto Transfer"));
        this.machine = machine;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        boolean inOn = machine.isAutoInput();
        boolean outOn = machine.isAutoOutput();

        int inX = getX();
        int outX = getX() + 26;
        int by = getY();

        graphics.blit(inOn ? IN_ON : IN_OFF, inX, by, 0, 0, 22, 16, 22, 16);
        graphics.blit(outOn ? OUT_ON : OUT_OFF, outX, by, 0, 0, 22, 16, 22, 16);

        var font = Minecraft.getInstance().font;
        if (mouseX >= inX && mouseX < inX + 22 && mouseY >= by && mouseY < by + 16) {
            graphics.renderOutline(inX - 1, by - 1, 24, 18, 0xFFFFFFFF);
            graphics.renderTooltip(font, Component.literal("Auto-Import: " + (inOn ? "ON" : "OFF")), mouseX, mouseY);
        } else if (mouseX >= outX && mouseX < outX + 22 && mouseY >= by && mouseY < by + 16) {
            graphics.renderOutline(outX - 1, by - 1, 24, 18, 0xFFFFFFFF);
            graphics.renderTooltip(font, Component.literal("Auto-Export: " + (outOn ? "ON" : "OFF")), mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!this.active || !this.visible) return false;
        int inX = getX();
        int outX = getX() + 26;
        int by = getY();
        if (mouseX >= inX && mouseX < inX + 22 && mouseY >= by && mouseY < by + 16) {
            PacketDistributor.sendToServer(new net.corstagamingmods.mystictools.network.payloads.ToggleAutoTransferPayload(machine.getBlockPos(), true));
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            return true;
        } else if (mouseX >= outX && mouseX < outX + 22 && mouseY >= by && mouseY < by + 16) {
            PacketDistributor.sendToServer(new net.corstagamingmods.mystictools.network.payloads.ToggleAutoTransferPayload(machine.getBlockPos(), false));
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            return true;
        }

        return false;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }
}
