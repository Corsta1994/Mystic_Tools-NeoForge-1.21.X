package net.corstagamingmods.mystictools.item.armors.mystic_steel;

import net.corstagamingmods.mystictools.item.armors.base.Leggings;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class MysticSteelLeggingsItem extends Leggings {
    public MysticSteelLeggingsItem() {
        super(ArmorTiers.MYSTIC_STEEL, new Properties()
                .durability(Type.LEGGINGS.getDurability(24)).fireResistant().rarity(Rarity.RARE));
    }
}
