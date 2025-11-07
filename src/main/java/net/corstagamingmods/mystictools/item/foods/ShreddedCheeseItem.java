package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class ShreddedCheeseItem extends Item {
    public ShreddedCheeseItem() {
        super(new Properties().food(CustomFoodProperties.SHREDDED_CHEESE));
    }
}
