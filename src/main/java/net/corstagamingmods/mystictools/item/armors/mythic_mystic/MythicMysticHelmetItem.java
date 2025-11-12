package net.corstagamingmods.mystictools.item.armors.mythic_mystic;

import net.corstagamingmods.mystictools.item.armors.base.Helmet;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;

public class MythicMysticHelmetItem extends Helmet {
    public MythicMysticHelmetItem() {
        super(ArmorTiers.MYTHIC_MYSTIC, new Properties()
                .durability(Type.HELMET.getDurability(50)).fireResistant().rarity(Rarity.EPIC).component(DataComponents.UNBREAKABLE, new Unbreakable(false)));
    }
}
