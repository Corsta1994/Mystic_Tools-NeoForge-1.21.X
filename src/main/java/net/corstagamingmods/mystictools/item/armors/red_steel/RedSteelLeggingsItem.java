package net.corstagamingmods.mystictools.item.armors.red_steel;

import net.corstagamingmods.mystictools.item.armors.base.Leggings;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class RedSteelLeggingsItem extends Leggings {
    public RedSteelLeggingsItem() {
        super(ArmorTiers.RED_STEEL, new Properties()
                .durability(Type.LEGGINGS.getDurability(18)).fireResistant().rarity(Rarity.UNCOMMON));
    }
}
