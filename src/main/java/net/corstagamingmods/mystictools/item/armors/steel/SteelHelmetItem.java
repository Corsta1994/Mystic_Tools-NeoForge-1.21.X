package net.corstagamingmods.mystictools.item.armors.steel;

import net.corstagamingmods.mystictools.item.armors.base.Helmet;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class SteelHelmetItem extends Helmet {
    public SteelHelmetItem() {
        super(ArmorTiers.STEEL, new Properties()
                .durability(Type.HELMET.getDurability(15)));
    }
}
