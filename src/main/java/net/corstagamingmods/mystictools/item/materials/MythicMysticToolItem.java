package net.corstagamingmods.mystictools.item.materials;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class MythicMysticToolItem extends Item {
    public MythicMysticToolItem() {
        super(new Properties().rarity(Rarity.EPIC).fireResistant());
    }
}
