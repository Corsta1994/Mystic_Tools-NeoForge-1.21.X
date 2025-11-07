package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class ChilliItem extends Item {
    public ChilliItem() {
        super(new Properties().food(CustomFoodProperties.CHILLI));
    }
}
