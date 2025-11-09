package net.corstagamingmods.mystictools.item.armors.red_steel;

import net.corstagamingmods.mystictools.item.armors.base.Chestplate;
import net.corstagamingmods.mystictools.util.ArmorTiers;

public class RedSteelChestplateItem extends Chestplate {
    public RedSteelChestplateItem() {
        super(ArmorTiers.RED_STEEL, new Properties()
                .durability(Type.CHESTPLATE.getDurability(18)).fireResistant());
    }
}
