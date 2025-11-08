package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.HoeItem;

public class BronzeHoeItem extends HoeItem {
    public BronzeHoeItem() {
        super(BasicToolTIers.BRONZE, new Properties()
                .attributes(HoeItem.createAttributes(BasicToolTIers.BRONZE, -2,-1f)));
    }
}
