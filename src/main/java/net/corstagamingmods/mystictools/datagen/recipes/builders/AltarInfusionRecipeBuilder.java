package net.corstagamingmods.mystictools.datagen.recipes.builders;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.recipe.AltarInfusionRecipe;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.NonNullList;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AltarInfusionRecipeBuilder implements RecipeBuilder {
    private final Ingredient center;
    private final ItemStack result;
    private final NonNullList<Ingredient> pedestals = NonNullList.create();
    private final List<FluidStack> fluids = new ArrayList<>();
    private long energyCost = 25000L;
    private int craftTime = 100;
    private boolean requireCrystal = false;
    private final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    private AltarInfusionRecipeBuilder(Ingredient center, ItemStack result) {
        this.center = center;
        this.result = result;
    }

    public static AltarInfusionRecipeBuilder infuse(ItemLike centerItem, ItemLike resultItem) {
        return new AltarInfusionRecipeBuilder(Ingredient.of(centerItem), new ItemStack(resultItem, 1));
    }

    public static AltarInfusionRecipeBuilder infuse(ItemLike centerItem, ItemStack resultStack) {
        return new AltarInfusionRecipeBuilder(Ingredient.of(centerItem), resultStack);
    }

    public AltarInfusionRecipeBuilder pedestal(ItemLike item) {
        this.pedestals.add(Ingredient.of(item));
        return this;
    }

    public AltarInfusionRecipeBuilder pedestal(ItemLike item, int count) {
        for (int i = 0; i != count; i++) {
            this.pedestals.add(Ingredient.of(item));
        }
        return this;
    }

    public AltarInfusionRecipeBuilder pedestal(TagKey<Item> tag) {
        this.pedestals.add(Ingredient.of(tag));
        return this;
    }

    public AltarInfusionRecipeBuilder fluid(Fluid fluid, int amountMb) {
        this.fluids.add(new FluidStack(fluid, amountMb));
        return this;
    }

    public AltarInfusionRecipeBuilder energy(long feCost) {
        this.energyCost = feCost;
        return this;
    }

    public AltarInfusionRecipeBuilder time(int craftTimeTicks) {
        this.craftTime = craftTimeTicks;
        return this;
    }

    public AltarInfusionRecipeBuilder requireCrystal(boolean requireCrystal) {
        this.requireCrystal = requireCrystal;
        return this;
    }

    @Override
    public AltarInfusionRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    @Override
    public AltarInfusionRecipeBuilder group(@Nullable String groupName) {
        return this;
    }

    @Override
    public Item getResult() {
        return this.result.getItem();
    }

    public void save(RecipeOutput output, String name) {
        save(output, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "altar_infusion/" + name));
    }

    @Override
    public void save(RecipeOutput output, ResourceLocation id) {
        Advancement.Builder advancement = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);
        this.criteria.forEach(advancement::addCriterion);

        AltarInfusionRecipe recipe = new AltarInfusionRecipe(
                this.center,
                this.pedestals,
                this.fluids,
                this.energyCost,
                this.craftTime,
                this.requireCrystal,
                this.result
        );
        output.accept(id, recipe, advancement.build(id.withPrefix("recipes/")));
    }
}
