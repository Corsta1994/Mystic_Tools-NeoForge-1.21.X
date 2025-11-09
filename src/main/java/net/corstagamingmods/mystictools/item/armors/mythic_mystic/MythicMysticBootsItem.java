package net.corstagamingmods.mystictools.item.armors.mythic_mystic;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class MythicMysticBootsItem extends Boots {
    public MythicMysticBootsItem() {
        super(ArmorTiers.MYTHIC_MYSTIC, new Properties()
                .durability(Type.BOOTS.getDurability(50)).fireResistant().rarity(Rarity.EPIC));
    }
}
