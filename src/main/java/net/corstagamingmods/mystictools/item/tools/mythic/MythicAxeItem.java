package net.corstagamingmods.mystictools.item.tools.mythic;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;

public class MythicAxeItem extends AxeItem {
    public MythicAxeItem() {
        super(MysticMythicToolTiers.MYTHIC, new Properties()
                .attributes(AxeItem.createAttributes(MysticMythicToolTiers.MYTHIC, 73,-1.5f)).component(DataComponents.UNBREAKABLE, new Unbreakable(false)).rarity(Rarity.EPIC).fireResistant());
    }
}
