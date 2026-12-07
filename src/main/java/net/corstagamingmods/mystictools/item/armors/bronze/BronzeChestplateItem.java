package net.corstagamingmods.mystictools.item.armors.bronze;

import net.corstagamingmods.mystictools.item.armors.base.Chestplate;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class BronzeChestplateItem extends Chestplate {
    public BronzeChestplateItem() {
        super(ArmorTiers.BRONZE, new Properties()
                .durability(Type.CHESTPLATE.getDurability(16)));
    }
}
