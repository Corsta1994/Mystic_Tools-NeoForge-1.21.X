package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class IcedCoffeeItem extends Item {
    public IcedCoffeeItem() {
        super(new Properties().food(CustomFoodProperties.ICED_COFFEE));
    }
}
