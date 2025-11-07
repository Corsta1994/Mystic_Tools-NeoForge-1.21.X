package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class RawFriesItem extends Item {
    public RawFriesItem() {
        super(new Properties().food(CustomFoodProperties.RAW_FRIES));
    }
}
