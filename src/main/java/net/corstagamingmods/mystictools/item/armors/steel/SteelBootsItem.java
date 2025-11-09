package net.corstagamingmods.mystictools.item.armors.steel;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class SteelBootsItem extends Boots {
    public SteelBootsItem() {
        super(ArmorTiers.STEEL, new Properties()
                .durability(Type.BOOTS.getDurability(15)));
    }
}
