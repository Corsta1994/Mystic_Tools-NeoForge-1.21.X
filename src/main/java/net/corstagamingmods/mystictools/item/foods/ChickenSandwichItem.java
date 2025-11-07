package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class ChickenSandwichItem extends Item {
    public ChickenSandwichItem() {
        super(new Properties().food(CustomFoodProperties.CHICKEN_SANDWICH));
    }
}
