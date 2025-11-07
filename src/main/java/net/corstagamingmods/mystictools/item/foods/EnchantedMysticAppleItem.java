package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class EnchantedMysticAppleItem extends Item {
    public EnchantedMysticAppleItem() {
        super(new Properties().food(CustomFoodProperties.ENCHANTED_MYSTIC_APPLE).rarity(Rarity.EPIC)
                .fireResistant().component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
    }
}
