package net.corstagamingmods.mystictools.item.tools.mythic;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.component.Unbreakable;

public class MythicShovelItem extends ShovelItem {
    public MythicShovelItem() {
        super(MysticMythicToolTiers.MYTHIC, new Properties()
                .attributes(ShovelItem.createAttributes(MysticMythicToolTiers.MYTHIC, 48,-3.0f)).component(DataComponents.UNBREAKABLE, new Unbreakable(false)).rarity(Rarity.EPIC).fireResistant());
    }
}
