package net.corstagamingmods.mystictools.item.armors.bronze;

import net.corstagamingmods.mystictools.item.armors.base.Helmet;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class BronzeHelmetItem extends Helmet {
    public BronzeHelmetItem() {
        super(ArmorTiers.BRONZE, new Properties()
                .durability(Type.HELMET.getDurability(16)));
    }
}
