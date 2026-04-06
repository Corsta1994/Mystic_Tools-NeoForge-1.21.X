package net.corstagamingmods.mystictools.item.tools.mythic;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;

public class MythicPickaxeItem extends PickaxeItem {
    public MythicPickaxeItem() {
        super(MysticMythicToolTiers.MYTHIC, new Properties()
                .attributes(PickaxeItem.createAttributes(MysticMythicToolTiers.MYTHIC, 50,-1.8f)).component(DataComponents.UNBREAKABLE, new Unbreakable(false)).rarity(Rarity.EPIC).fireResistant());
    }
}
