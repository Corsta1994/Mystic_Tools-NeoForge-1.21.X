package net.corstagamingmods.mystictools.item.tools.red_steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Rarity;

public class RedSteelHoeItem extends HoeItem {
    public RedSteelHoeItem() {
        super(MysticBasicToolTIers.RED_STEEL, new Properties()
                .attributes(HoeItem.createAttributes(MysticBasicToolTIers.RED_STEEL, 2,-1.0f)).rarity(Rarity.UNCOMMON));
    }
}
