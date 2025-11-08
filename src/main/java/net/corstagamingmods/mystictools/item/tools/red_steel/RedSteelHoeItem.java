package net.corstagamingmods.mystictools.item.tools.red_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.HoeItem;

public class RedSteelHoeItem extends HoeItem {
    public RedSteelHoeItem() {
        super(MysticMythicToolTiers.RED_STEEL, new Properties()
                .attributes(HoeItem.createAttributes(MysticMythicToolTiers.RED_STEEL, 5,-3.1f)));
    }
}
