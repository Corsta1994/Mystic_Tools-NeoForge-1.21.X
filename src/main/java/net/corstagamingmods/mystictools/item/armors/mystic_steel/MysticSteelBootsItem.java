package net.corstagamingmods.mystictools.item.armors.mystic_steel;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class MysticSteelBootsItem extends Boots {
    public MysticSteelBootsItem() {
        super(ArmorTiers.MYSTIC_STEEL, new Properties()
                .durability(Type.BOOTS.getDurability(24)).fireResistant().rarity(Rarity.RARE));
    }
}
