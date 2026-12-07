package net.corstagamingmods.mystictools.item.materials;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class MythicMysticArmorItem extends Item {
    public MythicMysticArmorItem() {
            super(new Properties().rarity(Rarity.EPIC).fireResistant());
    }
}
