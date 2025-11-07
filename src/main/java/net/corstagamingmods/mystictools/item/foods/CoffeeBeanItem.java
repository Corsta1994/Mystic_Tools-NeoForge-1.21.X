package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class CoffeeBeanItem extends Item {
    public CoffeeBeanItem() {
        super(new Properties().food(CustomFoodProperties.COFFEE_BEAN));
    }
}
