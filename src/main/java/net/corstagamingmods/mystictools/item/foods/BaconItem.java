package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class BaconItem extends Item {
    public BaconItem() {
        super(new Properties().food(CustomFoodProperties.BACON));
    }
}
