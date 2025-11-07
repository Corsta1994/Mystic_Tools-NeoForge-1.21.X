package net.corstagamingmods.mystictools.item.armors.tin;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class TinBootsItem extends Boots {
    public TinBootsItem() {
        super(ArmorTiers.TIN, new Properties()
                .durability(Type.BOOTS.getDurability(12)));
    }
}
