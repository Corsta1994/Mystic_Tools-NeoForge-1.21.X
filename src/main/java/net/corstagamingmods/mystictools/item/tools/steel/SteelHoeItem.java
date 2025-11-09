package net.corstagamingmods.mystictools.item.tools.steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.HoeItem;

public class SteelHoeItem extends HoeItem {
    public SteelHoeItem() {
        super(MysticBasicToolTIers.STEEL, new Properties()
                .attributes(HoeItem.createAttributes(MysticBasicToolTIers.STEEL, -4,-1.0f)));
    }
}
