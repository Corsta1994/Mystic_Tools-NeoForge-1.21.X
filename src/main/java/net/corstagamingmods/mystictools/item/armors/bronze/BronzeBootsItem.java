package net.corstagamingmods.mystictools.item.armors.bronze;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class BronzeBootsItem extends Boots {
    public BronzeBootsItem() {
        super(ArmorTiers.BRONZE, new Properties()
                .durability(Type.BOOTS.getDurability(13)));
    }
}
