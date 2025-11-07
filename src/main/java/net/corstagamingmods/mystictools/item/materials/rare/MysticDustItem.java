package net.corstagamingmods.mystictools.item.materials.rare;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class MysticDustItem extends Item {
    public MysticDustItem() {
        super(new Properties().rarity(Rarity.RARE).fireResistant());
    }
}
