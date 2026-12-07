package net.corstagamingmods.mystictools.item.armors.tin;

import net.corstagamingmods.mystictools.item.armors.base.Chestplate;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class TinChestplateItem extends Chestplate {
    public TinChestplateItem() {
        super(ArmorTiers.TIN, new Properties()
                .durability(Type.CHESTPLATE.getDurability(14)));
    }
}
