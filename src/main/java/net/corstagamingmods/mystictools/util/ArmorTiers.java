package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class ArmorTiers {
    public static final Holder<ArmorMaterial> TIN = register("tin",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute -> {
                attribute.put(ArmorItem.Type.HELMET, 2);
                attribute.put(ArmorItem.Type.CHESTPLATE, 5);
                attribute.put(ArmorItem.Type.LEGGINGS, 4);
                attribute.put(ArmorItem.Type.BOOTS, 1);
                attribute.put(ArmorItem.Type.BODY, 4); //Animal Armor
            }),13, 0f, 0.0f, () -> ItemsRegister.TIN_INGOT.get());
    public static final Holder<ArmorMaterial> BRONZE = register("bronze",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute -> {
                attribute.put(ArmorItem.Type.HELMET, 2);
                attribute.put(ArmorItem.Type.CHESTPLATE, 6);
                attribute.put(ArmorItem.Type.LEGGINGS, 5);
                attribute.put(ArmorItem.Type.BOOTS, 2);
                attribute.put(ArmorItem.Type.BODY, 5); //Animal Armor
            }),11, 0f, 0.0f, () -> ItemsRegister.BRONZE_INGOT.get());
    public static final Holder<ArmorMaterial> STEEL = register("steel",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute -> {
                attribute.put(ArmorItem.Type.HELMET, 3);
                attribute.put(ArmorItem.Type.CHESTPLATE, 8);
                attribute.put(ArmorItem.Type.LEGGINGS, 6);
                attribute.put(ArmorItem.Type.BOOTS, 3);
                attribute.put(ArmorItem.Type.BODY, 11); //Animal Armor
            }),11, 2f, 0.0f, () -> ItemsRegister.STEEL_INGOT.get());
//    public static final Holder<ArmorMaterial> RED_STEEL = register("red_steel",
//            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute -> {
//                attribute.put(ArmorItem.Type.HELMET, 5);
//                attribute.put(ArmorItem.Type.CHESTPLATE, 10);
//                attribute.put(ArmorItem.Type.LEGGINGS, 8);
//                attribute.put(ArmorItem.Type.BOOTS, 5);
//                attribute.put(ArmorItem.Type.BODY, 20); //Animal Armor
//            }),25, 6f, 0.15f, () -> ItemsRegister.RED_STEEL_INGOT.get());
//    public static final Holder<ArmorMaterial> MYSTIC_STEEL = register("mystic_steel",
//            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute -> {
//                attribute.put(ArmorItem.Type.HELMET, 10);
//                attribute.put(ArmorItem.Type.CHESTPLATE, 16);
//                attribute.put(ArmorItem.Type.LEGGINGS, 15);
//                attribute.put(ArmorItem.Type.BOOTS, 10);
//                attribute.put(ArmorItem.Type.BODY, 25); //Animal Armor
//            }),100, 15f, 0.5f, () -> ItemsRegister.MYSTIC_STEEL_INGOT.get());
//    public static final Holder<ArmorMaterial> MYTHIC_MYSTIC = register("mythic_mystic",
//            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute -> {
//                attribute.put(ArmorItem.Type.HELMET, 16);
//                attribute.put(ArmorItem.Type.CHESTPLATE, 24);
//                attribute.put(ArmorItem.Type.LEGGINGS, 20);
//                attribute.put(ArmorItem.Type.BOOTS, 16);
//                attribute.put(ArmorItem.Type.BODY, 35); //Animal Armor
//            }),200, 25f, 1.0f, () -> ItemsRegister.MYSTIC_GEM.get());

    private static Holder<ArmorMaterial> register(String name, EnumMap<ArmorItem.Type, Integer> typeProtection,
                                                  int enchantability, float toughness, float knockbackResistance,
                                                  Supplier<Item> ingredientItem) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, name);
        Holder<SoundEvent> equipSound = SoundEvents.ARMOR_EQUIP_IRON;
        Supplier<Ingredient> ingredient = () -> Ingredient.of(ingredientItem.get());
        List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(location));

        EnumMap<ArmorItem.Type, Integer> typeMap = new EnumMap<>(ArmorItem.Type.class);
        for (ArmorItem.Type type : ArmorItem.Type.values()) {
            typeMap.put(type, typeProtection.get(type));
        }
        return Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL, location,
                new ArmorMaterial(typeProtection, enchantability, equipSound, ingredient, layers, toughness, knockbackResistance));
    }
}
