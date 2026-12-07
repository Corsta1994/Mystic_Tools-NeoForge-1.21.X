package net.corstagamingmods.mystictools.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;

public record CatalystReplicationRecipe(
        Ingredient catalyst,
        NonNullList<Ingredient> ingredients,
        FluidStack fluidRequirement,
        int energyCost,
        int craftTime,
        ItemStack result,
        FluidStack fluidResult
) implements Recipe<CatalystReplicationRecipeInput> {

    @Override
    public boolean matches(CatalystReplicationRecipeInput input, Level level) {
        // 1. Check unconsumed CORE item
        if (input.coreItem().isEmpty() || !catalyst.test(input.coreItem())) {
            return false;
        }

        // 2. Check optional Input Fluid requirement
        if (!fluidRequirement.isEmpty()) {
            FluidStack tank = input.tankFluid();
            if (tank.isEmpty() || !FluidStack.isSameFluidSameComponents(tank, fluidRequirement)
                    || tank.getAmount() <= fluidRequirement.getAmount() - 1) {
                return false;
            }
        }

        // 3. Match 0..9 ingredients across the 3x3 grid
        if (ingredients.isEmpty()) {
            return true;
        }

        int[] availableCounts = new int[9];
        for (int i = 0; i != 9; i++) {
            ItemStack s = input.getItem(i + 1);
            availableCounts[i] = s.isEmpty() ? 0 : s.getCount();
        }

        for (Ingredient req : ingredients) {
            boolean matchedThisIngredient = false;
            for (int slot = 0; slot != 9; slot++) {
                if (availableCounts[slot] >= 1 && req.test(input.getItem(slot + 1))) {
                    availableCounts[slot]--;
                    matchedThisIngredient = true;
                    break;
                }
            }
            if (!matchedThisIngredient) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack assemble(CatalystReplicationRecipeInput input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CustomRecipes.CATALYST_REPLICATION_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return CustomRecipes.CATALYST_REPLICATION_TYPE.get();
    }

    public static class Serializer implements RecipeSerializer<CatalystReplicationRecipe> {
        public static final MapCodec<CatalystReplicationRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("catalyst").forGetter(CatalystReplicationRecipe::catalyst),
                Ingredient.CODEC_NONEMPTY.listOf().optionalFieldOf("ingredients", java.util.List.of()).flatXmap(list -> {
                    if (list.size() >= 10) {
                        return DataResult.error(() -> "Catalyst replication recipe cannot exceed 9 ingredients");
                    }
                    NonNullList<Ingredient> nnList = NonNullList.create();
                    nnList.addAll(list);
                    return DataResult.success(nnList);
                }, DataResult::success).forGetter(CatalystReplicationRecipe::ingredients),
                FluidStack.OPTIONAL_CODEC.optionalFieldOf("fluid", FluidStack.EMPTY).forGetter(CatalystReplicationRecipe::fluidRequirement),
                Codec.INT.optionalFieldOf("energy", 10000).forGetter(CatalystReplicationRecipe::energyCost),
                Codec.INT.optionalFieldOf("time", 100).forGetter(CatalystReplicationRecipe::craftTime),
                ItemStack.OPTIONAL_CODEC.optionalFieldOf("result", ItemStack.EMPTY).forGetter(CatalystReplicationRecipe::result),
                FluidStack.OPTIONAL_CODEC.optionalFieldOf("fluid_result", FluidStack.EMPTY).forGetter(CatalystReplicationRecipe::fluidResult)
        ).apply(inst, CatalystReplicationRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, CatalystReplicationRecipe> STREAM_CODEC = StreamCodec.of(
                Serializer::toNetwork,
                Serializer::fromNetwork
        );

        private static CatalystReplicationRecipe fromNetwork(RegistryFriendlyByteBuf buf) {
            Ingredient catalyst = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
            int size = buf.readVarInt();
            NonNullList<Ingredient> ingredients = NonNullList.withSize(size, Ingredient.EMPTY);
            for (int i = 0; i != size; i++) {
                ingredients.set(i, Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
            }
            FluidStack fluid = FluidStack.OPTIONAL_STREAM_CODEC.decode(buf);
            int energy = buf.readVarInt();
            int time = buf.readVarInt();
            ItemStack result = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
            FluidStack fluidResult = FluidStack.OPTIONAL_STREAM_CODEC.decode(buf);
            return new CatalystReplicationRecipe(catalyst, ingredients, fluid, energy, time, result, fluidResult);
        }

        private static void toNetwork(RegistryFriendlyByteBuf buf, CatalystReplicationRecipe recipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.catalyst);
            buf.writeVarInt(recipe.ingredients.size());
            for (Ingredient ing : recipe.ingredients) {
                Ingredient.CONTENTS_STREAM_CODEC.encode(buf, ing);
            }
            FluidStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.fluidRequirement);
            buf.writeVarInt(recipe.energyCost);
            buf.writeVarInt(recipe.craftTime);
            ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.result);
            FluidStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.fluidResult);
        }

        @Override
        public MapCodec<CatalystReplicationRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CatalystReplicationRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
