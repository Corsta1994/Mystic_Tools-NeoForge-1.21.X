package net.corstagamingmods.mystictools.client.screen.widget;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;

public class FluidTankRenderer {

    public static FluidStack renderFluidTank(GuiGraphics graphics, FluidStack fluidStack, int capacity, int x, int y, int width, int height) {
        // Dark tank frame
        graphics.fill(x, y, x + width, y + height, 0xFF0F172A);
        graphics.renderOutline(x, y, width, height, 0xFF475569);

        if (fluidStack.isEmpty() || capacity <= 0) return fluidStack;

        Fluid fluid = fluidStack.getFluid();
        IClientFluidTypeExtensions ext = IClientFluidTypeExtensions.of(fluid);
        ResourceLocation stillTex = ext.getStillTexture(fluidStack);
        if (stillTex == null) return fluidStack;

        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                .apply(stillTex);

        int tint = ext.getTintColor(fluidStack);
        float a = ((tint >> 24) & 0xFF) / 255.0F;
        if (a <= 0.01F) a = 1.0F;
        float r = ((tint >> 16) & 0xFF) / 255.0F;
        float g = ((tint >> 8) & 0xFF) / 255.0F;
        float b = (tint & 0xFF) / 255.0F;

        int innerW = width - 2;
        int innerH = height - 2;
        int fillH = Math.max(1, (int) Math.round(innerH * Math.min(1.0, (double) fluidStack.getAmount() / capacity)));
        int drawTop = y + height - 1 - fillH;

        RenderSystem.enableBlend();
        graphics.setColor(r, g, b, a);

        // Tile the 16x16 fluid sprite vertically inside the tank
        int remaining = fillH;
        int curY = drawTop;
        while (remaining > 0) {
            int sliceH = Math.min(16, remaining);
            graphics.blit(x + 1, curY, 0, innerW, sliceH, sprite);
            curY += sliceH;
            remaining -= sliceH;
        }

        graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        return fluidStack;
    }
}
