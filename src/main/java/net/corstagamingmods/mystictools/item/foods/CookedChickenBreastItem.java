package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class CookedChickenBreastItem extends Item {
    public CookedChickenBreastItem() {
        super(new Properties().food(CustomFoodProperties.COOKED_CHICKEN_BREAST));
    }
}
