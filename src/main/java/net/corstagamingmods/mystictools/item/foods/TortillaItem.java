package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class TortillaItem extends Item {
    public TortillaItem() {
        super(new Properties().food(CustomFoodProperties.TORTILLA));
    }
}
