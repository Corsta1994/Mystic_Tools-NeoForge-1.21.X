package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class CornItem extends Item {
    public CornItem() {
        super(new Properties().food(CustomFoodProperties.CORN));
    }
}
