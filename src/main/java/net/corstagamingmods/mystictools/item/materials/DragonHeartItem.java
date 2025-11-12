package net.corstagamingmods.mystictools.item.materials;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class DragonHeartItem extends Item {
    public DragonHeartItem() {
        super(new Properties().rarity(Rarity.EPIC).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE,true));
    }
}
