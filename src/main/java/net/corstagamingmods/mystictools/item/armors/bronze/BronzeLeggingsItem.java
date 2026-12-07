package net.corstagamingmods.mystictools.item.armors.bronze;

import net.corstagamingmods.mystictools.item.armors.base.Leggings;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class BronzeLeggingsItem extends Leggings {
    public BronzeLeggingsItem() {
        super(ArmorTiers.BRONZE, new Properties()
                .durability(Type.LEGGINGS.getDurability(16)));
    }
}
