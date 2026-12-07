package net.corstagamingmods.mystictools.datagen.recipes.builders;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.recipe.AlloySmeltingRecipe;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AlloySmeltingRecipeBuilder implements RecipeBuilder {

    private final ItemStack result;
    private final List<AlloySmeltingRecipe.SizedIngredient> inputs = new ArrayList<>();
    private int cookTime = 140;
    private long energyCost = 5600L;
    private final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    private AlloySmeltingRecipeBuilder(ItemStack result) {
        this.result = result;
    }

    public static AlloySmeltingRecipeBuilder alloying(ItemLike result, int count) {
        return new AlloySmeltingRecipeBuilder(new ItemStack(result, count));
    }

    public static AlloySmeltingRecipeBuilder alloying(ItemLike result) {
        return alloying(result, 1);
    }

    public AlloySmeltingRecipeBuilder requires(ItemLike item, int count) {
        this.inputs.add(new AlloySmeltingRecipe.SizedIngredient(Ingredient.of(item), count));
        return this;
    }

    public AlloySmeltingRecipeBuilder requires(ItemLike item) {
        return requires(item, 1);
    }

    public AlloySmeltingRecipeBuilder requires(TagKey<Item> tag, int count) {
        this.inputs.add(new AlloySmeltingRecipe.SizedIngredient(Ingredient.of(tag), count));
        return this;
    }

    public AlloySmeltingRecipeBuilder cookTime(int ticks) {
        this.cookTime = ticks;
        return this;
    }

    public AlloySmeltingRecipeBuilder energyCost(long fe) {
        this.energyCost = fe;
        return this;
    }

    @Override
    public AlloySmeltingRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    @Override
    public AlloySmeltingRecipeBuilder group(@Nullable String groupName) {
        return this;
    }

    @Override
    public Item getResult() {
        return this.result.getItem();
    }

    @Override
    public void save(RecipeOutput output, ResourceLocation id) {
        Advancement.Builder advancement = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);
        this.criteria.forEach(advancement::addCriterion);

        AlloySmeltingRecipe recipe = new AlloySmeltingRecipe(this.inputs, this.result, this.cookTime, this.energyCost);
        output.accept(id, recipe, advancement.build(id.withPrefix("recipes/alloy_smelting/")));
    }

    public void save(RecipeOutput output, String name) {
        save(output, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "alloy_smelting/" + name));
    }
}
