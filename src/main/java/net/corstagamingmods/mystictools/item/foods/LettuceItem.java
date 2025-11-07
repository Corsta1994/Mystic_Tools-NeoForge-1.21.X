package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class LettuceItem extends Item {
    public LettuceItem() {
        super(new Properties().food(CustomFoodProperties.LETTUCE));
    }
}
