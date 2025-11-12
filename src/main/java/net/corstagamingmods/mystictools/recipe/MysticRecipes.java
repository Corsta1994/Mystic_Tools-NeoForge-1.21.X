package net.corstagamingmods.mystictools.recipe;

import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MysticRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, MysticTools.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, MysticTools.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<MysticCrusherRecipe>> MYSTIC_CURSHER_SERIALIZER =
            SERIALIZERS.register("mystic_crusher", MysticCrusherRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<MysticCrusherRecipe>> MYSTIC_CRUSHER_TYPE =
            TYPES.register("mystic_crusher", () -> new RecipeType<MysticCrusherRecipe>() {
                @Override
                public String toString() {
                    return "mystic_crusher";
                }
            });

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }

}
