package net.corstagamingmods.mystictools.item.foods;

import net.corstagamingmods.mystictools.item.CustomFoodProperties;
import net.minecraft.world.item.Item;

public class MinecraftDewItem extends Item {
    public MinecraftDewItem() {
        super(new Properties().food(CustomFoodProperties.MINECRAFT_DEW));
    }
}
