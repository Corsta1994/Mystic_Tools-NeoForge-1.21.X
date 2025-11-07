package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class HardTacoItem extends Item {
    public HardTacoItem() {
        super(new Properties().food(CustomFoodProperties.HARD_TACO));
    }
}
