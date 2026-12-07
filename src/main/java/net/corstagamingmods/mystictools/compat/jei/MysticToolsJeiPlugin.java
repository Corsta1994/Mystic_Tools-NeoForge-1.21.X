package net.corstagamingmods.mystictools.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.datagen.tags.MysticItemTagProvider;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.recipe.CustomRecipes;
import net.corstagamingmods.mystictools.screen.custom.EnergyStorageScreen;
import net.corstagamingmods.mystictools.screen.custom.PoweredMysticCrusherScreen;
import net.corstagamingmods.mystictools.screen.custom.RedCoalGeneratorScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@JeiPlugin
public class MysticToolsJeiPlugin implements IModPlugin {

    // <-- 1. Field stored here at the top of MysticToolsJeiPlugin
    private static IJeiRuntime jeiRuntime;

    // <-- 2. Captures the JEI runtime when JEI finishes loading
    public static mezz.jei.api.runtime.IJeiRuntime runtime;

    @Override
    public void onRuntimeAvailable(mezz.jei.api.runtime.@NotNull IJeiRuntime jeiRuntime) {
        runtime = jeiRuntime;
    }

    @Override
    public void registerRecipeTransferHandlers(mezz.jei.api.registration.IRecipeTransferRegistration registration) {
        // Auto-transfers the 3x3 ingredients (slots 1..9) from player inventory (slots 16..51), leaving CORE slot untouched!
        registration.addRecipeTransferHandler(
                net.corstagamingmods.mystictools.screen.custom.CatalystReplicatorMenu.class,
                net.corstagamingmods.mystictools.screen.CustomMenuTypes.CATALYST_REPLICATOR_MENU.get(),
                CatalystReplicationCategory.TYPE,
                1, 9,
                16, 36
        );
    }

    // <-- 3. Called by PoweredMysticCrusherScreen#mouseClicked when you click the progress bar
    public static void openCrushingRecipes() {
        if (runtime != null) {
            runtime.getRecipesGui().showTypes(List.of(CrushingRecipeCategory.TYPE));
        }
    }
    public static void openReplicatorRecipes() {
        if (runtime != null) {
            runtime.getRecipesGui().showTypes(List.of(CatalystReplicationCategory.TYPE));
        }
    }
    public static void openGeneratorRecipes() {
        if (runtime != null) {
            runtime.getRecipesGui().showTypes(List.of(GeneratorFuelCategory.TYPE));
        }
    }

    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        var guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new CrushingRecipeCategory(guiHelper),
                new GeneratorFuelCategory(guiHelper),
                new CatalystReplicationCategory(guiHelper),
                new AltarInfusionCategory(guiHelper)
        );
    }

    @Override
    public void registerRecipes(@NotNull IRecipeRegistration registration) {
        var level = Minecraft.getInstance().level;
        if (level == null) return;

//        // 1. Register all Mystic Crusher & Powered Mystic Crusher recipes
//        List<MysticCrusherRecipe> crushingRecipes = level.getRecipeManager()
//                .getAllRecipesFor(MysticRecipes.MYSTIC_CRUSHER_TYPE.get())
//                .stream()
//                .map(RecipeHolder::value)
//                .toList();
//        registration.addRecipes(CrushingRecipeCategory.TYPE, crushingRecipes);

        net.minecraft.client.multiplayer.ClientLevel clientLevel = net.minecraft.client.Minecraft.getInstance().level;
//        if (clientLevel != null) {
            var recipes = clientLevel.getRecipeManager()
                    .getAllRecipesFor(net.corstagamingmods.mystictools.recipe.CustomRecipes.CATALYST_REPLICATION_TYPE.get())
                    .stream()
                    .map(net.minecraft.world.item.crafting.RecipeHolder::value)
                    .toList();
            registration.addRecipes(CatalystReplicationCategory.TYPE, recipes);
            var altarRecipes = clientLevel.getRecipeManager()
                    .getAllRecipesFor(CustomRecipes.ALTAR_INFUSION_TYPE.get())
                    .stream()
                    .map(RecipeHolder::value)
                    .toList();
            registration.addRecipes(AltarInfusionCategory.RECIPE_TYPE, altarRecipes);
            var crusherRecipes = level.getRecipeManager()
                    .getAllRecipesFor(net.corstagamingmods.mystictools.recipe.CustomRecipes.MYSTIC_CRUSHER_TYPE.get())
                    .stream()
                    .map(net.minecraft.world.item.crafting.RecipeHolder::value)
                    .toList();
            registration.addRecipes(CrushingRecipeCategory.TYPE, crusherRecipes);

//        }
        // 2. Build Generator Fuel list with live config FE/t and Red Coal bonus calculation
        double redCoalMult = MachinesConfig.GENERATOR_RED_COAL_BONUS.get();
        int fePerTick = MachinesConfig.GENERATOR_BASE_FE_PER_TICK.get();
        List<GeneratorFuelDisplay> fuels = new ArrayList<>();

        for (Item item : BuiltInRegistries.ITEM) {
            ItemStack stack = new ItemStack(item);
            if (stack.isEmpty()) continue;

            boolean isRedCoal = false;
            int burnTicks = 0;

            if (stack.is(BlocksRegister.RED_COAL_BLOCK.asItem())) {
                burnTicks = (int) Math.round(32_000 * redCoalMult);
                isRedCoal = true;
            } else if (stack.is(ItemsRegister.RED_COAL.get()) || stack.is(MysticItemTagProvider.RED_COAL_FUELS)) {
                burnTicks = (int) Math.round(3_200 * redCoalMult);
                isRedCoal = true;
            } else if (stack.is(ItemsRegister.RED_COAL_CHUNK.get()) || stack.is(MysticItemTagProvider.RED_COAL_CHUNK_FUELS)) {
                burnTicks = (int) Math.round(400 * redCoalMult);
                isRedCoal = true;
            } else if (stack.is(ItemsRegister.RED_COAL_NUGGET.get()) || stack.is(MysticItemTagProvider.RED_COAL_NUGGET_FUELS)) {
                burnTicks = (int) Math.round(200 * redCoalMult);
                isRedCoal = true;
            } else {
                burnTicks = stack.getBurnTime(null);
            }

            if (burnTicks > 0) {
                int totalFe = burnTicks * fePerTick;
                fuels.add(new GeneratorFuelDisplay(stack, burnTicks, totalFe, isRedCoal, redCoalMult));
            }
        }

        fuels.sort(Comparator
                .comparing(GeneratorFuelDisplay::isRedCoalBonus).reversed()
                .thenComparing(Comparator.comparingInt(GeneratorFuelDisplay::totalFeGenerated).reversed()));

        registration.addRecipes(GeneratorFuelCategory.TYPE, fuels);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(BlocksRegister.POWERED_MYSTIC_CRUSHER.get()), CrushingRecipeCategory.TYPE);
        registration.addRecipeCatalyst(new ItemStack(BlocksRegister.RED_STEEL_GENERATOR.get()), GeneratorFuelCategory.TYPE);
        registration.addRecipeCatalyst(new ItemStack(BlocksRegister.CATALYST_REPLICATOR.get()), CatalystReplicationCategory.TYPE);
        registration.addRecipeCatalyst(new ItemStack(BlocksRegister.MYSTIC_ALTAR.get()), AltarInfusionCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(BlocksRegister.PEDESTAL.get()), AltarInfusionCategory.RECIPE_TYPE);
    }
    @Override
    public void registerGuiHandlers(mezz.jei.api.registration.IGuiHandlerRegistration registration) {
        registration.addGenericGuiContainerHandler(
                net.minecraft.client.gui.screens.inventory.AbstractContainerScreen.class,
                new mezz.jei.api.gui.handlers.IGuiContainerHandler<>() {
                    @Override
                    public @NotNull List<net.minecraft.client.renderer.Rect2i> getGuiExtraAreas(
                            net.minecraft.client.gui.screens.inventory.@NotNull AbstractContainerScreen<?> screen) {
                        if (screen instanceof RedCoalGeneratorScreen
                                || screen instanceof PoweredMysticCrusherScreen
                                || screen instanceof EnergyStorageScreen) {
                            return List.of(new net.minecraft.client.renderer.Rect2i(
                                    screen.getGuiLeft() - 54,
                                    screen.getGuiTop() + 8,
                                    50,
                                    94
                            ));
                        }
                        return List.of();
                    }
                }
        );
    }
}
