package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class CheeseItem extends Item {
    public CheeseItem() {
        super(new Properties().food(CustomFoodProperties.CHEESE));
    }
}
