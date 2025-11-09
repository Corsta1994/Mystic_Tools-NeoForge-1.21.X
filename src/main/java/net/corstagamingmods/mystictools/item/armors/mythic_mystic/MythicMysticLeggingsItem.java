package net.corstagamingmods.mystictools.item.armors.mythic_mystic;

import net.corstagamingmods.mystictools.item.armors.base.Leggings;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class MythicMysticLeggingsItem extends Leggings {
    public MythicMysticLeggingsItem() {
        super(ArmorTiers.MYTHIC_MYSTIC, new Properties()
                .durability(Type.LEGGINGS.getDurability(50)).fireResistant().rarity(Rarity.EPIC));
    }
}
