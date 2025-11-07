package net.corstagamingmods.mystictools.item.materials.ingots;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class MysticSteelIngotItem extends Item {
    public MysticSteelIngotItem() {
            super(new Properties().rarity(Rarity.EPIC).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true).fireResistant());
    }
}
