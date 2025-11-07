package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class MysticAppleItem extends Item {
    public MysticAppleItem() {
        super(new Properties().food(CustomFoodProperties.MYSTIC_APPLE).rarity(Rarity.RARE).fireResistant());
    }
}
