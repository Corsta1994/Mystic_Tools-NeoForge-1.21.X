package net.corstagamingmods.mystictools.item.armors.mythic_mystic;

import net.corstagamingmods.mystictools.item.armors.base.Chestplate;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class MythicMysticChestplateItem extends Chestplate {
    public MythicMysticChestplateItem() {
        super(ArmorTiers.MYTHIC_MYSTIC, new Properties()
                .durability(Type.CHESTPLATE.getDurability(50)).fireResistant().rarity(Rarity.EPIC));
    }
}
