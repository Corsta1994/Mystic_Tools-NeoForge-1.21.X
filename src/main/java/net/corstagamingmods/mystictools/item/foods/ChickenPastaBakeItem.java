package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class ChickenPastaBakeItem extends Item {
    public ChickenPastaBakeItem() {
        super(new Properties().food(CustomFoodProperties.CHICKEN_PASTA_BAKE));
    }
}
