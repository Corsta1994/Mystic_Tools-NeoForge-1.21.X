package net.corstagamingmods.mystictools.compat.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class GeneratorFuelCategory implements IRecipeCategory<GeneratorFuelDisplay> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "generator_fuels");
    public static final RecipeType<GeneratorFuelDisplay> TYPE = new RecipeType<>(UID, GeneratorFuelDisplay.class);

    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawableAnimated animatedFlame;

    public GeneratorFuelCategory(IGuiHelper guiHelper) {
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(BlocksRegister.RED_STEEL_GENERATOR.get()));
        this.slotDrawable = guiHelper.getSlotDrawable();

        ResourceLocation flameTex = ResourceLocation.withDefaultNamespace("textures/gui/sprites/container/furnace/lit_progress.png");
        this.animatedFlame = guiHelper.drawableBuilder(flameTex, 0, 0, 14, 14)
                .setTextureSize(14, 14)
                .buildAnimated(200, IDrawableAnimated.StartDirection.TOP, true);
    }

    @Override
    public RecipeType<GeneratorFuelDisplay> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.mystictools.red_steel_generator");
    }

    @Override
    public int getWidth() {
        return 180;
    }

    @Override
    public int getHeight() {
        return 44;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, GeneratorFuelDisplay recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 10, 14)
                .setBackground(slotDrawable, -1, -1)
                .addItemStack(recipe.fuelStack());
    }

    @Override
    public void draw(GeneratorFuelDisplay fuel, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        animatedFlame.draw(graphics, 32, 14);

        var font = Minecraft.getInstance().font;
        double seconds = fuel.burnTicks() / 20.0;

        String feText = String.format("Generates: %,d FE", fuel.totalFeGenerated());
        String timeText = String.format("Burn: %.1fs (%,dt)", seconds, fuel.burnTicks());

        graphics.drawString(font, feText, 50, 6, 0xFF226622, false);
        graphics.drawString(font, timeText, 50, 18, 0xFF404040, false);

        if (fuel.isRedCoalBonus() && fuel.bonusMultiplier() > 1.0) {
            int bonusPct = (int) Math.round((fuel.bonusMultiplier() - 1.0) * 100);
            String bonusText = "Red Coal: +" + bonusPct + "% Burn";
            graphics.drawString(font, bonusText, 50, 30, 0xFFAA1111, false);
        }
    }
}
