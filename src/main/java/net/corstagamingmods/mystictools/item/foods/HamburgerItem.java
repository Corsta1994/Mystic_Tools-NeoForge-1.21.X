package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class HamburgerItem extends Item {
    public HamburgerItem() {
        super(new Properties().food(CustomFoodProperties.HAMBURGER));
    }
}
