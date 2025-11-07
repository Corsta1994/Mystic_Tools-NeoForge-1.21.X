package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class BltSandwichItem extends Item {
    public BltSandwichItem() {
        super(new Properties().food(CustomFoodProperties.BLT_SANDWICH));
    }
}
