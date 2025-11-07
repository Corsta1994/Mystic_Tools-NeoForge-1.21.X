package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class IcedChocolateItem extends Item {
    public IcedChocolateItem() {
        super(new Properties().food(CustomFoodProperties.ICED_CHOCOLATE));
    }
}
