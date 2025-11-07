package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class ChickenSchnitzelItem extends Item {
    public ChickenSchnitzelItem() {
        super(new Properties().food(CustomFoodProperties.CHICKEN_SCHNITZEL));
    }
}
