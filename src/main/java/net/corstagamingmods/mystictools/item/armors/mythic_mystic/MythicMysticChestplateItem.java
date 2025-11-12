package net.corstagamingmods.mystictools.item.armors.mythic_mystic;

import net.corstagamingmods.mystictools.item.armors.base.Chestplate;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;

public class MythicMysticChestplateItem extends Chestplate {
    public MythicMysticChestplateItem() {
        super(ArmorTiers.MYTHIC_MYSTIC, new Properties()
                .durability(Type.CHESTPLATE.getDurability(50)).fireResistant().rarity(Rarity.EPIC).component(DataComponents.UNBREAKABLE, new Unbreakable(false)));
    }
}
