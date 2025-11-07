package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class OrangeiItem extends Item {
    public OrangeiItem() {
        super(new Properties().food(CustomFoodProperties.ORANGE));
    }
}
