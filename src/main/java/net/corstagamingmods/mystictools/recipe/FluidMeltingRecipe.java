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
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;

public record FluidMeltingRecipe(
        Ingredient ingredient,
        FluidStack outputFluid,
        int meltTime,
        long energyCost
) implements Recipe<SingleRecipeInput> {

    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        return ingredient.test(input.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInput input, HolderLookup.Provider registries) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return ItemStack.EMPTY;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CustomRecipes.FLUID_MELTING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return CustomRecipes.FLUID_MELTING_TYPE.get();
    }

    public static class Serializer implements RecipeSerializer<FluidMeltingRecipe> {
        public static final MapCodec<FluidMeltingRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(FluidMeltingRecipe::ingredient),
                FluidStack.CODEC.fieldOf("result").forGetter(FluidMeltingRecipe::outputFluid),
                Codec.INT.optionalFieldOf("melt_time", 80).forGetter(FluidMeltingRecipe::meltTime),
                Codec.LONG.optionalFieldOf("energy_cost", 3200L).forGetter(FluidMeltingRecipe::energyCost)
        ).apply(inst, FluidMeltingRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, FluidMeltingRecipe> STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, FluidMeltingRecipe::ingredient,
                FluidStack.STREAM_CODEC, FluidMeltingRecipe::outputFluid,
                ByteBufCodecs.VAR_INT, FluidMeltingRecipe::meltTime,
                ByteBufCodecs.VAR_LONG, FluidMeltingRecipe::energyCost,
                FluidMeltingRecipe::new
        );

        @Override public MapCodec<FluidMeltingRecipe> codec() { return CODEC; }
        @Override public StreamCodec<RegistryFriendlyByteBuf, FluidMeltingRecipe> streamCodec() { return STREAM_CODEC; }
    }
}
