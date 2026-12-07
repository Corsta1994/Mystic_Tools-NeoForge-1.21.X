package net.corstagamingmods.mystictools.datagen.recipes.builders;

import net.corstagamingmods.mystictools.recipe.MysticCrusherRecipe;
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

import java.util.LinkedHashMap;
import java.util.Map;

public class MysticCrusherRecipeBuilder implements RecipeBuilder {
    private final Ingredient input;
    private final ItemStack output;
    private int crushingTime = 100;
    private final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    private MysticCrusherRecipeBuilder(Ingredient input, ItemStack output) {
        this.input = input;
        this.output = output;
    }

    public static MysticCrusherRecipeBuilder crushing(ItemLike input, ItemLike output, int count) {
        return new MysticCrusherRecipeBuilder(Ingredient.of(input), new ItemStack(output, count));
    }

    public static MysticCrusherRecipeBuilder crushing(TagKey<Item> inputTag, ItemLike output, int count) {
        return new MysticCrusherRecipeBuilder(Ingredient.of(inputTag), new ItemStack(output, count));
    }

    public MysticCrusherRecipeBuilder crushingTime(int ticks) {
        this.crushingTime = Math.max(1, ticks);
        return this;
    }

    @Override
    public MysticCrusherRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    @Override
    public RecipeBuilder group(@Nullable String groupName) {
        return this;
    }

    @Override
    public Item getResult() {
        return this.output.getItem();
    }

    @Override
    public void save(RecipeOutput recipeOutput, ResourceLocation id) {
        Advancement.Builder advancement = recipeOutput.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);

        this.criteria.forEach(advancement::addCriterion);

        MysticCrusherRecipe recipe = new MysticCrusherRecipe(this.input, this.output, this.crushingTime);
        recipeOutput.accept(id, recipe, advancement.build(id.withPrefix("recipes/crushing/")));
    }
}
