package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class HotChocolateItem extends Item {
    public HotChocolateItem() {
        super(new Properties().food(CustomFoodProperties.HOT_CHOCOLATE));
    }
}
