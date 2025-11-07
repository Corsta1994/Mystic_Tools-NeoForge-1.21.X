package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class HotMochaItem extends Item {
    public HotMochaItem() {
        super(new Properties().food(CustomFoodProperties.HOT_MOCHA));
    }
}
