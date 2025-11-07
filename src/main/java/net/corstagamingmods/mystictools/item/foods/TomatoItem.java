package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class TomatoItem extends Item {
    public TomatoItem() {
        super(new Properties().food(CustomFoodProperties.TOMATO));
    }
}
