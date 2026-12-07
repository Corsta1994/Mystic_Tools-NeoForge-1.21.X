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
import net.corstagamingmods.mystictools.recipe.CatalystReplicationRecipe;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

public class CatalystReplicationCategory implements IRecipeCategory<CatalystReplicationRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "catalyst_replication");
    public static final RecipeType<CatalystReplicationRecipe> TYPE = new RecipeType<>(UID, CatalystReplicationRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawableAnimated arrow;

    public CatalystReplicationCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(176, 80);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(BlocksRegister.CATALYST_REPLICATOR.get()));
        this.slotDrawable = guiHelper.getSlotDrawable();
        this.arrow = guiHelper.drawableBuilder(
                        ResourceLocation.withDefaultNamespace("textures/gui/container/furnace.png"),
                        176, 14, 24, 17
                )
                .buildAnimated(100, IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override
    public RecipeType<CatalystReplicationRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.mystictools.catalyst_replicator");
    }

    @Override
    public int getWidth() {
        return 176;
    }

    @Override
    public int getHeight() {
        return 80;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CatalystReplicationRecipe recipe, IFocusGroup focuses) {
        // 1. Unconsumed CORE Catalyst Slot (Left-Top, x = 22, y = 10)
        builder.addSlot(RecipeIngredientRole.CATALYST, 22, 10)
                .addIngredients(recipe.catalyst())
                .addRichTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.literal("Catalyst is NOT consumed").withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD))
                );

        // 2. Optional Input Fluid Slot (Left-Bottom, x = 22, y = 36)
        FluidStack reqFluid = recipe.fluidRequirement();
        if (!reqFluid.isEmpty()) {
            builder.addSlot(RecipeIngredientRole.INPUT, 22, 36)
                    .addIngredient(NeoForgeTypes.FLUID_STACK, reqFluid)
                    .setFluidRenderer(Math.max(1000, reqFluid.getAmount()), false, 16, 16);
        }

        // 3. 3x3 Ingredient Grid (Center, x = 48..84, y = 4..40)
        var ingredients = recipe.getIngredients();
        for (int i = 0; i != ingredients.size() && i <= 8; i++) {
            int row = i / 3;
            int col = i % 3;
            builder.addSlot(RecipeIngredientRole.INPUT, 48 + col * 18, 4 + row * 18)
                    .addIngredients(ingredients.get(i));
        }

        // 4. Item Output Result Slot (Right-Top, x = 132, y = 10)
        if (!recipe.result().isEmpty()) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 132, 10)
                    .addItemStack(recipe.result());
        }

        // 5. Fluid Output Result Slot (Right-Bottom, x = 132, y = 36)
        FluidStack outFluid = recipe.fluidResult();
        if (!outFluid.isEmpty()) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 132, 36)
                    .addIngredient(NeoForgeTypes.FLUID_STACK, outFluid)
                    .setFluidRenderer(Math.max(1000, outFluid.getAmount()), false, 16, 16);
        }
    }

    @Override
    public void draw(CatalystReplicationRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        // Gold highlight behind CORE slot
        graphics.fill(20, 8, 40, 28, 0xFFDAA520);
        slotDrawable.draw(graphics, 21, 9);

        if (!recipe.fluidRequirement().isEmpty()) {
            slotDrawable.draw(graphics, 21, 35);
        }

        // 3x3 grid slot boxes
        for (int r = 0; r != 3; r++) {
            for (int c = 0; c != 3; c++) {
                slotDrawable.draw(graphics, 47 + c * 18, 3 + r * 18);
            }
        }

        // Item & Fluid Output slot boxes + animated progress arrow
        if (!recipe.result().isEmpty()) {
            slotDrawable.draw(graphics, 131, 9);
        }
        if (!recipe.fluidResult().isEmpty()) {
            slotDrawable.draw(graphics, 131, 35);
        }
        arrow.draw(graphics, 104, 22);

        // Energy, Craft Time, and "Catalyst is NOT consumed" banner
        var font = Minecraft.getInstance().font;
        double seconds = recipe.craftTime() / 20.0;
        String info = String.format("%,d FE  |  %.1fs", recipe.energyCost(), seconds);
        graphics.drawString(font, info, 4, 60, 0xFF404040, false);
        graphics.drawString(font, "Catalyst is NOT consumed", 4, 70, 0xFFB8860B, false);
    }
}
