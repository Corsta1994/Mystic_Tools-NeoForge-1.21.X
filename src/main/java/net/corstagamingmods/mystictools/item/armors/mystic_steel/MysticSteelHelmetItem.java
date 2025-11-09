package net.corstagamingmods.mystictools.item.armors.mystic_steel;

import net.corstagamingmods.mystictools.item.armors.base.Helmet;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class MysticSteelHelmetItem extends Helmet {
    public MysticSteelHelmetItem() {
        super(ArmorTiers.MYSTIC_STEEL, new Properties()
                .durability(Type.HELMET.getDurability(24)).fireResistant().rarity(Rarity.RARE));
    }
}
