package net.corstagamingmods.mystictools.item.materials;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class MysticRodItem extends Item {
    public MysticRodItem() {
        super(new Properties().rarity(Rarity.RARE).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE,true));
    }
}
