package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class MysticCarrotItem extends Item {
    public MysticCarrotItem() {
        super(new Properties().food(CustomFoodProperties.MYSTIC_CARROT));
    }
}
