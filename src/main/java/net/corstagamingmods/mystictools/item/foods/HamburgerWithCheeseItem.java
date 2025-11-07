package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class HamburgerWithCheeseItem extends Item {
    public HamburgerWithCheeseItem() {
        super(new Properties().food(CustomFoodProperties.HAMBURGER_WITH_CHEESE));
    }
}
