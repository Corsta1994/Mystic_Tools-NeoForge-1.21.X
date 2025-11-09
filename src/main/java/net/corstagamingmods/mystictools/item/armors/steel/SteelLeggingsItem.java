package net.corstagamingmods.mystictools.item.armors.steel;

import net.corstagamingmods.mystictools.item.armors.base.Leggings;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class SteelLeggingsItem extends Leggings {
    public SteelLeggingsItem() {
        super(ArmorTiers.STEEL, new Properties()
                .durability(Type.LEGGINGS.getDurability(15)));
    }
}
