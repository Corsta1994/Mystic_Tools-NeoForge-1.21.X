package net.corstagamingmods.mystictools.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public record AlloySmeltingRecipe(
        List<SizedIngredient> alloyInputs,
        ItemStack result,
        int cookTime,
        long energyCost
) implements Recipe<AlloySmeltingRecipeInput> {

    public record SizedIngredient(Ingredient ingredient, int count) {
        public static final Codec<SizedIngredient> CODEC = RecordCodecBuilder.create(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(SizedIngredient::ingredient),
                Codec.INT.optionalFieldOf("count", 1).forGetter(SizedIngredient::count)
        ).apply(inst, SizedIngredient::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, SizedIngredient> STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, SizedIngredient::ingredient,
                ByteBufCodecs.VAR_INT, SizedIngredient::count,
                SizedIngredient::new
        );
    }

    @Override
    public boolean matches(AlloySmeltingRecipeInput input, Level level) {
        List<ItemStack> remaining = new ArrayList<>();
        for (ItemStack s : input.inputs()) {
            if (!s.isEmpty()) remaining.add(s.copy());
        }
        if (remaining.size() != alloyInputs.size()) return false;

        for (SizedIngredient req : alloyInputs) {
            boolean satisfied = false;
            for (int i = 0; i < remaining.size(); i++) {
                ItemStack candidate = remaining.get(i);
                if (req.ingredient().test(candidate) && candidate.getCount() >= req.count()) {
                    remaining.remove(i);
                    satisfied = true;
                    break;
                }
            }
            if (!satisfied) return false;
        }
        return remaining.isEmpty();
    }

    @Override
    public ItemStack assemble(AlloySmeltingRecipeInput input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) { return true; }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) { return result.copy(); }

    @Override
    public RecipeSerializer<?> getSerializer() { return CustomRecipes.ALLOY_SMELTING_SERIALIZER.get(); }

    @Override
    public RecipeType<?> getType() { return CustomRecipes.ALLOY_SMELTING_TYPE.get(); }

    public static class Serializer implements RecipeSerializer<AlloySmeltingRecipe> {
        public static final MapCodec<AlloySmeltingRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                SizedIngredient.CODEC.listOf().fieldOf("inputs").forGetter(AlloySmeltingRecipe::alloyInputs),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(AlloySmeltingRecipe::result),
                Codec.INT.optionalFieldOf("cook_time", 140).forGetter(AlloySmeltingRecipe::cookTime),
                Codec.LONG.optionalFieldOf("energy_cost", 5600L).forGetter(AlloySmeltingRecipe::energyCost)
        ).apply(inst, AlloySmeltingRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, AlloySmeltingRecipe> STREAM_CODEC = StreamCodec.composite(
                SizedIngredient.STREAM_CODEC.apply(ByteBufCodecs.list()), AlloySmeltingRecipe::alloyInputs,
                ItemStack.STREAM_CODEC, AlloySmeltingRecipe::result,
                ByteBufCodecs.VAR_INT, AlloySmeltingRecipe::cookTime,
                ByteBufCodecs.VAR_LONG, AlloySmeltingRecipe::energyCost,
                AlloySmeltingRecipe::new
        );

        @Override public MapCodec<AlloySmeltingRecipe> codec() { return CODEC; }
        @Override public StreamCodec<RegistryFriendlyByteBuf, AlloySmeltingRecipe> streamCodec() { return STREAM_CODEC; }
    }
}
