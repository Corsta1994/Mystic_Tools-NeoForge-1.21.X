package net.corstagamingmods.mystictools.item.armors.red_steel;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class RedSteelBootsItem extends Boots {
    public RedSteelBootsItem() {
        super(ArmorTiers.RED_STEEL, new Properties()
                .durability(Type.BOOTS.getDurability(18)).fireResistant().rarity(Rarity.UNCOMMON));
    }
}
