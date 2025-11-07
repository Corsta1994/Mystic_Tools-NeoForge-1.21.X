package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class IcedMochaItem extends Item {
    public IcedMochaItem() {
        super(new Properties().food(CustomFoodProperties.ICED_MOCHA));
    }
}
