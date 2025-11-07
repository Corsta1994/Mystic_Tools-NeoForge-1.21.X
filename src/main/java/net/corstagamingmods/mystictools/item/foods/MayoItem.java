package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class MayoItem extends Item {
    public MayoItem() {
        super(new Properties().food(CustomFoodProperties.MAYO));
    }
}
