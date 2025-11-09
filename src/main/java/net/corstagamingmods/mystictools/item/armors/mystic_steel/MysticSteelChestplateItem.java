package net.corstagamingmods.mystictools.item.armors.mystic_steel;

import net.corstagamingmods.mystictools.item.armors.base.Chestplate;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.Rarity;

public class MysticSteelChestplateItem extends Chestplate {
    public MysticSteelChestplateItem() {
        super(ArmorTiers.MYSTIC_STEEL, new Properties()
                .durability(Type.CHESTPLATE.getDurability(24)).fireResistant().rarity(Rarity.RARE));
    }
}
