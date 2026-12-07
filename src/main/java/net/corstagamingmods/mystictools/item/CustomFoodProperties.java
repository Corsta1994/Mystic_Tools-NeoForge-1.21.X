package net.corstagamingmods.mystictools.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class CustomFoodProperties {
    public static final FoodProperties CHILLI = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties LETTUCE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties PINEAPPLE = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.5f)
            .build();
    public static final FoodProperties TOMATO = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties BACON = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties BLT_SANDWICH = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties CHEESE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties CHICKEN_PASTA_BAKE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties CHICKEN_SCHNITZEL = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties CHICKEN_SANDWICH = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties CHOCOLATE_BAR = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties FRIES = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties HAM = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties HAMBURGER = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties HAMBURGER_WITH_CHEESE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties HARD_TACO = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties MAYO = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties ORANGE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties COOKED_CHICKEN_BREAST = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties RAW_CHICKEN_BREAST = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties ICED_MOCHA = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties CORN = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties HOT_MOCHA = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties ICED_CHOCOLATE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties RAW_CHICKEN_SCHNITZEL = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties RAW_FRIES = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties SHREDDED_CHEESE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties SOFT_TACO = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties SPAGHETTI = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties TORTILLA = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties TACO_SHELL = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties SPAGHETTI_AND_MEATBALLS = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties MINECRAFT_DEW = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties MANTA = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties HOT_CHOCOLATE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED,1000,0),1)
            .build();
    public static final FoodProperties HOT_COFFEE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties ICED_COFFEE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .build();
    public static final FoodProperties CHILLI_CON_CARNE_WITH_RICE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE,6000,0),1)
            .build();
    public static final FoodProperties COFFEE_BEAN = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .alwaysEdible()
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION,200,3),1)
            .effect(() -> new MobEffectInstance(MobEffects.WEAKNESS,200,2),1)
            .build();
    public static final FoodProperties MYSTIC_APPLE = new FoodProperties.Builder()
            .nutrition(20)
            .saturationModifier(1f)
            .alwaysEdible()
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION,400,2),1)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE,6000,0),1)
            .build();
    public static final FoodProperties MYSTIC_CARROT = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(1f)
            .alwaysEdible()
            .effect(() -> new MobEffectInstance(MobEffects.SATURATION,400,0),1)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION,6000,0),1)
            .build();
    public static final FoodProperties ENCHANTED_MYSTIC_APPLE = new FoodProperties.Builder()
            .nutrition(40)
            .saturationModifier(1f)
            .alwaysEdible()
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION,12000,4),1)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST,12000,2),1)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE,12000,0),1)
            .effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING,12000,0),1)
            .effect(() -> new MobEffectInstance(MobEffects.GLOWING,12000,0),1)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION,12000,9),1)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12000,3),1)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION,12000,0),1)
            .build();
}
