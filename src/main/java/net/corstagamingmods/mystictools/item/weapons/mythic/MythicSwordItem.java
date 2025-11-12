package net.corstagamingmods.mystictools.item.weapons.mythic;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.component.Unbreakable;

public class MythicSwordItem extends SwordItem {

    public MythicSwordItem() {
        super(MysticMythicToolTiers.MYTHIC, new Properties()
                .attributes(SwordItem.createAttributes(MysticMythicToolTiers.MYTHIC, 68,-1.0f)).component(DataComponents.UNBREAKABLE, new Unbreakable(false)).fireResistant().rarity(Rarity.EPIC));
    }
}
