package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class ChocolateBarItem extends Item {
    public ChocolateBarItem() {
        super(new Properties().food(CustomFoodProperties.CHOCOLATE_BAR));
    }
}
