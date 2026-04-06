package net.corstagamingmods.mystictools.item.tools.mythic;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;

public class MythicHoeItem extends HoeItem {
    public MythicHoeItem() {
        super(MysticMythicToolTiers.MYTHIC, new Properties()
                .attributes(HoeItem.createAttributes(MysticMythicToolTiers.MYTHIC, 19,-1.0f)).component(DataComponents.UNBREAKABLE, new Unbreakable(false)).rarity(Rarity.EPIC).fireResistant());
    }
}
