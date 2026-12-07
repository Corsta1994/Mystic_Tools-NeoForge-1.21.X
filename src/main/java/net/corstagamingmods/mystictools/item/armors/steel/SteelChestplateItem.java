package net.corstagamingmods.mystictools.item.armors.steel;

import net.corstagamingmods.mystictools.item.armors.base.Chestplate;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class SteelChestplateItem extends Chestplate {
    public SteelChestplateItem() {
        super(ArmorTiers.STEEL, new Properties()
                .durability(Type.CHESTPLATE.getDurability(18)));
    }
}
