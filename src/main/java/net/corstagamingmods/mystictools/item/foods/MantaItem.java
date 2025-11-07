package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class MantaItem extends Item {
    public MantaItem() {
        super(new Properties().food(CustomFoodProperties.MANTA));
    }
}
