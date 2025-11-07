package net.corstagamingmods.mystictools.item.armors.tin;

import net.corstagamingmods.mystictools.item.armors.base.Leggings;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class TinLeggingsItem extends Leggings {
    public TinLeggingsItem() {
        super(ArmorTiers.TIN, new Properties()
                .durability(Type.LEGGINGS.getDurability(12)));
    }
}
