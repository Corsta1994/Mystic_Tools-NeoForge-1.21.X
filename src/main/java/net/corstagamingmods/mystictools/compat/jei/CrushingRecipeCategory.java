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
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.recipe.MysticCrusherRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class CrushingRecipeCategory implements IRecipeCategory<MysticCrusherRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "crushing");
    public static final RecipeType<MysticCrusherRecipe> TYPE = new RecipeType<>(UID, MysticCrusherRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawableAnimated animatedArrow;

    public CrushingRecipeCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(140, 46);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(BlocksRegister.POWERED_MYSTIC_CRUSHER.get()));
        this.slotDrawable = guiHelper.getSlotDrawable();

        // Vanilla furnace arrow UV from gui sprites, animated left-to-right
        ResourceLocation arrowTex = ResourceLocation.withDefaultNamespace("textures/gui/sprites/container/furnace/burn_progress.png");
        this.animatedArrow = guiHelper.drawableBuilder(arrowTex, 0, 0, 24, 16)
                .setTextureSize(24, 16)
                .buildAnimated(80, IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override
    public RecipeType<MysticCrusherRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.mystictools.powered_mystic_crusher");
    }

    @Override
    public int getWidth() {
        return 140;
    }

    @Override
    public int getHeight() {
        return 46;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, MysticCrusherRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 20, 8)
                .setBackground(slotDrawable, -1, -1)
                .addIngredients(recipe.inputItem());

        builder.addSlot(RecipeIngredientRole.OUTPUT, 102, 8)
                .setBackground(slotDrawable, -1, -1)
                .addItemStack(recipe.output());
    }

    @Override
    public void draw(MysticCrusherRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        animatedArrow.draw(graphics, 57, 8);

        var font = Minecraft.getInstance().font;
        double configScale = MachinesConfig.CRUSHER_BASE_PROCESS_TICKS.get() / 100.0;
        int scaledTicks = Math.max(1, (int) Math.round(recipe.crushingTime() * configScale));
        int totalFe = scaledTicks * MachinesConfig.CRUSHER_BASE_FE_PER_TICK.get();
        double seconds = scaledTicks / 20.0;

        String info = String.format("%.1fs (%dt) • %,d FE", seconds, scaledTicks, totalFe);
        int textX = (getWidth() - font.width(info)) / 2;
        graphics.drawString(font, info, textX, 32, 0xFF404040, false);
    }
}
