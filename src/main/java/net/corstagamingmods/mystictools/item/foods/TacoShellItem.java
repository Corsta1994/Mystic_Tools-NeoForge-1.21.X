package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class TacoShellItem extends Item {
    public TacoShellItem() {
        super(new Properties().food(CustomFoodProperties.TACO_SHELL));
    }
}
