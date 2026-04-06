package net.corstagamingmods.mystictools.item.tools.mystic_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;

public class MysticSteelHoeItem extends HoeItem {
    public MysticSteelHoeItem() {
        super(MysticMythicToolTiers.MYSTIC_STEEL, new Properties()
                .attributes(HoeItem.createAttributes(MysticMythicToolTiers.MYSTIC_STEEL, 12,-1.0f)).rarity(Rarity.RARE).fireResistant());
    }
}
