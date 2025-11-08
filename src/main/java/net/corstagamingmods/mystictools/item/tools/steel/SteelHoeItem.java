package net.corstagamingmods.mystictools.item.tools.steel;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.HoeItem;

public class SteelHoeItem extends HoeItem {
    public SteelHoeItem() {
        super(BasicToolTIers.STEEL, new Properties()
                .attributes(HoeItem.createAttributes(BasicToolTIers.STEEL, 5,-3.1f)));
    }
}
