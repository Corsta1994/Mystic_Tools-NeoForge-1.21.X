package net.corstagamingmods.mystictools.compat.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.neoforge.NeoForgeTypes;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.recipe.AltarInfusionRecipe;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

public class AltarInfusionCategory implements IRecipeCategory<AltarInfusionRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "altar_infusion");
    public static final RecipeType<AltarInfusionRecipe> RECIPE_TYPE = new RecipeType<>(UID, AltarInfusionRecipe.class);

    private static final int CENTER_X = 68;
    private static final int CENTER_Y = 38;
    private static final double RING_RADIUS = 30.0;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawableAnimated arrow;

    public AltarInfusionCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(176, 102);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(BlocksRegister.MYSTIC_ALTAR.get()));
        this.slotDrawable = guiHelper.getSlotDrawable();
        this.arrow = guiHelper.drawableBuilder(
                        ResourceLocation.withDefaultNamespace("textures/gui/container/furnace.png"),
                        176, 14, 24, 17
                )
                .buildAnimated(100, IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override
    public RecipeType<AltarInfusionRecipe> getRecipeType() { return RECIPE_TYPE; }

    @Override
    public Component getTitle() { return Component.translatable("block.mystictools.mystic_altar"); }

    @Override
    public int getWidth() { return 176; }

    @Override
    public int getHeight() { return 102; }

    @Override
    public IDrawable getIcon() { return icon; }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, AltarInfusionRecipe recipe, IFocusGroup focuses) {
        // 1. Center Altar Catalyst Slot
        builder.addSlot(RecipeIngredientRole.INPUT, CENTER_X, CENTER_Y)
                .addIngredients(recipe.center())
                .addRichTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.literal("Place on Mystic Altar Center").withStyle(ChatFormatting.LIGHT_PURPLE))
                );

        // 2. Surrounding Pedestal Slots arranged in a circle
        var peds = recipe.getIngredients();
        int count = peds.size();
        for (int i = 0; i != count; i++) {
            double angle = (2.0 * Math.PI * i / count) - (Math.PI / 2.0);
            int px = (int) Math.round(CENTER_X + Math.cos(angle) * RING_RADIUS);
            int py = (int) Math.round(CENTER_Y + Math.sin(angle) * RING_RADIUS);

            builder.addSlot(RecipeIngredientRole.INPUT, px, py)
                    .addIngredients(peds.get(i))
                    .addRichTooltipCallback((view, tooltip) ->
                            tooltip.add(Component.literal("Place on Surrounding Pedestal").withStyle(ChatFormatting.AQUA))
                    );
        }

        // 3. Optional Fluid Tank Slots stacked on the left
        var fluids = recipe.fluids();
        for (int f = 0; f != fluids.size() && f <= 3; f++) {
            FluidStack fs = fluids.get(f);
            builder.addSlot(RecipeIngredientRole.INPUT, 6, 8 + f * 20)
                    .addIngredient(NeoForgeTypes.FLUID_STACK, fs)
                    .setFluidRenderer(Math.max(1000, fs.getAmount()), false, 16, 16);
        }

        // 4. Output Result Slot on the right
        builder.addSlot(RecipeIngredientRole.OUTPUT, 150, CENTER_Y)
                .addItemStack(recipe.result());
    }

    @Override
    public void draw(AltarInfusionRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        // Purple accent behind Center Altar slot
        graphics.fill(CENTER_X - 2, CENTER_Y - 2, CENTER_X + 18, CENTER_Y + 18, 0xFF8A2BE2);
        slotDrawable.draw(graphics, CENTER_X - 1, CENTER_Y - 1);

        // Pedestal circle slot boxes
        int count = recipe.getIngredients().size();
        for (int i = 0; i != count; i++) {
            double angle = (2.0 * Math.PI * i / count) - (Math.PI / 2.0);
            int px = (int) Math.round(CENTER_X + Math.cos(angle) * RING_RADIUS);
            int py = (int) Math.round(CENTER_Y + Math.sin(angle) * RING_RADIUS);
            slotDrawable.draw(graphics, px - 1, py - 1);
        }

        // Fluid slot boxes
        for (int f = 0; f != recipe.fluids().size() && f <= 3; f++) {
            slotDrawable.draw(graphics, 5, 7 + f * 20);
        }

        // Output slot box & arrow
        slotDrawable.draw(graphics, 149, CENTER_Y - 1);
        arrow.draw(graphics, 118, CENTER_Y);

        // Energy & Time info at bottom
        var font = Minecraft.getInstance().font;
        double seconds = recipe.craftTime() / 20.0;
        String info = String.format("%,d FE  |  %.1fs", recipe.energyCost(), seconds);
        graphics.drawString(font, info, 4, 84, 0xFF404040, false);

        if (recipe.requireCrystal()) {
            graphics.drawString(font, "Requires Wireless Energy Crystal", 4, 93, 0xFF9932CC, false);
        }
    }
}
