package net.corstagamingmods.mystictools.recipe;

import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CustomRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, MysticTools.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, MysticTools.MOD_ID);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<AltarInfusionRecipe>> ALTAR_INFUSION_SERIALIZER =
            SERIALIZERS.register("altar_infusion", AltarInfusionRecipe.Serializer::new);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CatalystReplicationRecipe>> CATALYST_REPLICATION_SERIALIZER =
            SERIALIZERS.register("catalyst_replication", CatalystReplicationRecipe.Serializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<CatalystReplicationRecipe>> CATALYST_REPLICATION_TYPE =
            TYPES.register("catalyst_replication", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "mystictools:catalyst_replication";
                }
            });
    public static final DeferredHolder<RecipeType<?>, RecipeType<AltarInfusionRecipe>> ALTAR_INFUSION_TYPE =
            TYPES.register("altar_infusion", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "mystictools:altar_infusion";
                }
            });
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<AlloySmeltingRecipe>> ALLOY_SMELTING_SERIALIZER =
            SERIALIZERS.register("alloy_smelting", AlloySmeltingRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<AlloySmeltingRecipe>> ALLOY_SMELTING_TYPE =
            TYPES.register("alloy_smelting", () -> new RecipeType<>() {
                @Override public String toString() { return "mystictools:alloy_smelting"; }
            });
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<FluidMeltingRecipe>> FLUID_MELTING_SERIALIZER =
            SERIALIZERS.register("fluid_melting", FluidMeltingRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<FluidMeltingRecipe>> FLUID_MELTING_TYPE =
            TYPES.register("fluid_melting", () -> new RecipeType<>() {
                @Override public String toString() { return "mystictools:fluid_melting"; }
            });
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<FlightRingChargeRecipe>> FLIGHT_RING_CHARGE =
            SERIALIZERS.register("flight_ring_charge", () -> FlightRingChargeRecipe.SERIALIZER);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<MysticCrusherRecipe>> MYSTIC_CRUSHER_SERIALIZER =
            SERIALIZERS.register("mystic_crusher", MysticCrusherRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<MysticCrusherRecipe>> MYSTIC_CRUSHER_TYPE =
            TYPES.register("mystic_crusher", () -> RecipeType.simple(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_crusher")));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<net.corstagamingmods.mystictools.recipe.BatteryUpgradeRecipe>> BATTERY_UPGRADE_SERIALIZER =
            SERIALIZERS.register("battery_upgrade", net.corstagamingmods.mystictools.recipe.BatteryUpgradeRecipe.Serializer::new);


    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
