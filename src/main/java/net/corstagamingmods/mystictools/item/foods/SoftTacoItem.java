package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class SoftTacoItem extends Item {
    public SoftTacoItem() {
        super(new Properties().food(CustomFoodProperties.SOFT_TACO));
    }
}
