package net.corstagamingmods.mystictools.datagen.recipes.builders;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.recipe.CatalystReplicationRecipe;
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

import java.util.LinkedHashMap;
import java.util.Map;

public class CatalystReplicationRecipeBuilder implements RecipeBuilder {
    private final Ingredient catalyst;
    private final ItemStack result;
    private final NonNullList<Ingredient> ingredients = NonNullList.create();
    private FluidStack fluidRequirement = FluidStack.EMPTY;
    private int energyCost = 10000;
    private int craftTime = 100;
    private final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    private CatalystReplicationRecipeBuilder(Ingredient catalyst, ItemStack result) {
        this.catalyst = catalyst;
        this.result = result;
    }

    /** Replicates 1 copy of the catalyst item by default */
    public static CatalystReplicationRecipeBuilder replicate(ItemLike catalystItem) {
        return new CatalystReplicationRecipeBuilder(Ingredient.of(catalystItem), new ItemStack(catalystItem, 1));
    }

    /** Replicates a custom output stack using the given catalyst item */
    public static CatalystReplicationRecipeBuilder replicate(ItemLike catalystItem, ItemStack result) {
        return new CatalystReplicationRecipeBuilder(Ingredient.of(catalystItem), result);
    }

    public CatalystReplicationRecipeBuilder requires(ItemLike item) {
        return requires(item, 1);
    }

    public CatalystReplicationRecipeBuilder requires(ItemLike item, int count) {
        for (int i = 0; i != count; i++) {
            this.ingredients.add(Ingredient.of(item));
        }
        return this;
    }

    public CatalystReplicationRecipeBuilder requires(TagKey<Item> tag, int count) {
        for (int i = 0; i != count; i++) {
            this.ingredients.add(Ingredient.of(tag));
        }
        return this;
    }

    public CatalystReplicationRecipeBuilder requires(Ingredient ingredient) {
        this.ingredients.add(ingredient);
        return this;
    }

    public CatalystReplicationRecipeBuilder fluid(Fluid fluid, int amountMb) {
        this.fluidRequirement = new FluidStack(fluid, amountMb);
        return this;
    }

    public CatalystReplicationRecipeBuilder energy(int energyCost) {
        this.energyCost = energyCost;
        return this;
    }

    public CatalystReplicationRecipeBuilder time(int craftTimeTicks) {
        this.craftTime = craftTimeTicks;
        return this;
    }

    @Override
    public CatalystReplicationRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    @Override
    public CatalystReplicationRecipeBuilder group(@Nullable String groupName) {
        return this;
    }

    @Override
    public Item getResult() {
        return this.result.getItem();
    }

    public void save(RecipeOutput output, String name) {
        save(output, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "catalyst_replication/" + name));
    }
    // Add inside CatalystReplicationRecipeBuilder.java:
    private FluidStack fluidResult = FluidStack.EMPTY;

    /** Replicates a Fluid using a catalyst bucket/item in the CORE slot */
    public static CatalystReplicationRecipeBuilder replicateFluid(ItemLike catalystItem, Fluid outputFluid, int amountMb) {
        CatalystReplicationRecipeBuilder b = new CatalystReplicationRecipeBuilder(Ingredient.of(catalystItem), ItemStack.EMPTY);
        b.fluidResult = new FluidStack(outputFluid, amountMb);
        return b;
    }

    public CatalystReplicationRecipeBuilder fluidResult(Fluid fluid, int amountMb) {
        this.fluidResult = new FluidStack(fluid, amountMb);
        return this;
    }

    @Override
    public void save(RecipeOutput output, ResourceLocation id) {
        Advancement.Builder advancement = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);
        this.criteria.forEach(advancement::addCriterion);

        CatalystReplicationRecipe recipe = new CatalystReplicationRecipe(
                this.catalyst,
                this.ingredients,
                this.fluidRequirement,
                this.energyCost,
                this.craftTime,
                this.result,
                this.fluidResult
        );
        output.accept(id, recipe, advancement.build(id.withPrefix("recipes/")));
    }
}
