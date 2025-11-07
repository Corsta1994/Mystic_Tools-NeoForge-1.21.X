package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class HamItem extends Item {
    public HamItem() {
        super(new Properties().food(CustomFoodProperties.HAM));
    }
}
