package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class FriesItem extends Item {
    public FriesItem() {
        super(new Properties().food(CustomFoodProperties.FRIES));
    }
}
