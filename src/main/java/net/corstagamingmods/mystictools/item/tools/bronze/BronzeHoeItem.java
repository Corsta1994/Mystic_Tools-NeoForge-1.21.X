package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.HoeItem;

public class BronzeHoeItem extends HoeItem {
    public BronzeHoeItem() {
        super(MysticBasicToolTIers.BRONZE, new Properties()
                .attributes(HoeItem.createAttributes(MysticBasicToolTIers.BRONZE, -3,-1f)));
    }
}
