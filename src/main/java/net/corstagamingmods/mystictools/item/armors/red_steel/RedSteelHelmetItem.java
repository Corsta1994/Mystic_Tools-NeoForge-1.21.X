package net.corstagamingmods.mystictools.item.armors.red_steel;

import net.corstagamingmods.mystictools.item.armors.base.Helmet;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class RedSteelHelmetItem extends Helmet {
    public RedSteelHelmetItem() {
        super(ArmorTiers.RED_STEEL, new Properties()
                .durability(Type.HELMET.getDurability(18)).fireResistant().rarity(Rarity.UNCOMMON));
    }
}
