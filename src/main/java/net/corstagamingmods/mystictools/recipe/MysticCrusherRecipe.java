package net.corstagamingmods.mystictools.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public record MysticCrusherRecipe(Ingredient inputItem, ItemStack output, int crushingTime) implements Recipe<MysticCrusherRecipeInput> {

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(inputItem);
        return list;
    }

    @Override
    public boolean matches(MysticCrusherRecipeInput input, Level level) {
        if (level.isClientSide()) return false;
        return inputItem.test(input.getItem(0));
    }

    @Override
    public ItemStack assemble(MysticCrusherRecipeInput input, HolderLookup.Provider registries) {
        return output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return output;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CustomRecipes.MYSTIC_CRUSHER_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return CustomRecipes.MYSTIC_CRUSHER_TYPE.get();
    }

    public static class Serializer implements RecipeSerializer<MysticCrusherRecipe> {
        public static final MapCodec<MysticCrusherRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(MysticCrusherRecipe::inputItem),
                ItemStack.CODEC.fieldOf("result").forGetter(MysticCrusherRecipe::output),
                Codec.INT.optionalFieldOf("crushing_time", 100).forGetter(MysticCrusherRecipe::crushingTime)
        ).apply(inst, MysticCrusherRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, MysticCrusherRecipe> STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, MysticCrusherRecipe::inputItem,
                ItemStack.STREAM_CODEC, MysticCrusherRecipe::output,
                ByteBufCodecs.VAR_INT, MysticCrusherRecipe::crushingTime,
                MysticCrusherRecipe::new
        );

        @Override
        public MapCodec<MysticCrusherRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, MysticCrusherRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
