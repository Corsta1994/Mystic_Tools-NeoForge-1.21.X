package net.corstagamingmods.mystictools.recipe;

import com.mojang.serialization.Codec;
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

import java.util.ArrayList;
import java.util.List;

public record AltarInfusionRecipe(
        Ingredient center,
        NonNullList<Ingredient> pedestals,
        List<FluidStack> fluids,
        long energyCost,
        int craftTime,
        boolean requireCrystal,
        ItemStack result
) implements Recipe<AltarInfusionRecipeInput> {

    @Override
    public boolean matches(AltarInfusionRecipeInput input, Level level) {
        if (input.centerItem().isEmpty() || !center.test(input.centerItem())) {
            return false;
        }
        if (requireCrystal && !input.hasCrystalLink()) {
            return false;
        }

        // Match every pedestal ingredient against surrounding occupied pedestals (order-independent)
        ItemStack[] available = input.pedestalItems();
        boolean[] used = new boolean[available.length];

        for (Ingredient req : pedestals) {
            boolean matched = false;
            for (int i = 0; i != available.length; i++) {
                if (!used[i] && !available[i].isEmpty() && req.test(available[i])) {
                    used[i] = true;
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                return false;
            }
        }

        // Check if surrounding Fluid Tanks contain enough of each required fluid
        if (!fluids.isEmpty()) {
            FluidStack[] tankFluids = input.availableFluids();
            for (FluidStack reqFluid : fluids) {
                if (reqFluid.isEmpty()) continue;
                long totalAvailable = 0L;
                for (FluidStack tf : tankFluids) {
                    if (!tf.isEmpty() && FluidStack.isSameFluidSameComponents(tf, reqFluid)) {
                        totalAvailable += tf.getAmount();
                    }
                }
                if (totalAvailable <= (long) reqFluid.getAmount() - 1L) {
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public ItemStack assemble(AltarInfusionRecipeInput input, HolderLookup.Provider registries) {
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
        return pedestals;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CustomRecipes.ALTAR_INFUSION_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return CustomRecipes.ALTAR_INFUSION_TYPE.get();
    }

    public static class Serializer implements RecipeSerializer<AltarInfusionRecipe> {
        public static final MapCodec<AltarInfusionRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("center").forGetter(AltarInfusionRecipe::center),
                Ingredient.CODEC_NONEMPTY.listOf().optionalFieldOf("pedestals", List.of()).xmap(list -> {
                    NonNullList<Ingredient> nnList = NonNullList.create();
                    nnList.addAll(list);
                    return nnList;
                }, list -> list).forGetter(AltarInfusionRecipe::pedestals),
                FluidStack.CODEC.listOf().optionalFieldOf("fluids", List.of()).forGetter(AltarInfusionRecipe::fluids),
                Codec.LONG.optionalFieldOf("energy", 25000L).forGetter(AltarInfusionRecipe::energyCost),
                Codec.INT.optionalFieldOf("time", 100).forGetter(AltarInfusionRecipe::craftTime),
                Codec.BOOL.optionalFieldOf("require_crystal", false).forGetter(AltarInfusionRecipe::requireCrystal),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(AltarInfusionRecipe::result)
        ).apply(inst, AltarInfusionRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, AltarInfusionRecipe> STREAM_CODEC = StreamCodec.of(
                Serializer::toNetwork,
                Serializer::fromNetwork
        );

        private static AltarInfusionRecipe fromNetwork(RegistryFriendlyByteBuf buf) {
            Ingredient center = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
            int pedCount = buf.readVarInt();
            NonNullList<Ingredient> pedestals = NonNullList.withSize(pedCount, Ingredient.EMPTY);
            for (int i = 0; i != pedCount; i++) {
                pedestals.set(i, Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
            }
            int fluidCount = buf.readVarInt();
            List<FluidStack> fluids = new ArrayList<>();
            for (int i = 0; i != fluidCount; i++) {
                fluids.add(FluidStack.STREAM_CODEC.decode(buf));
            }
            long energy = buf.readVarLong();
            int time = buf.readVarInt();
            boolean reqCrystal = buf.readBoolean();
            ItemStack result = ItemStack.STREAM_CODEC.decode(buf);
            return new AltarInfusionRecipe(center, pedestals, fluids, energy, time, reqCrystal, result);
        }

        private static void toNetwork(RegistryFriendlyByteBuf buf, AltarInfusionRecipe recipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.center);
            buf.writeVarInt(recipe.pedestals.size());
            for (Ingredient ing : recipe.pedestals) {
                Ingredient.CONTENTS_STREAM_CODEC.encode(buf, ing);
            }
            buf.writeVarInt(recipe.fluids.size());
            for (FluidStack fs : recipe.fluids) {
                FluidStack.STREAM_CODEC.encode(buf, fs);
            }
            buf.writeVarLong(recipe.energyCost);
            buf.writeVarInt(recipe.craftTime);
            buf.writeBoolean(recipe.requireCrystal);
            ItemStack.STREAM_CODEC.encode(buf, recipe.result);
        }

        @Override
        public MapCodec<AltarInfusionRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, AltarInfusionRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
