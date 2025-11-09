package net.corstagamingmods.mystictools.item.armors.mythic_mystic;

import net.corstagamingmods.mystictools.item.armors.base.Helmet;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class MythicMysticHelmetItem extends Helmet {
    public MythicMysticHelmetItem() {
        super(ArmorTiers.MYTHIC_MYSTIC, new Properties()
                .durability(Type.HELMET.getDurability(50)).fireResistant().rarity(Rarity.EPIC));
    }
}
