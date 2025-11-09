package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.AxeItem;

public class BronzeAxeItem extends AxeItem {
    public BronzeAxeItem() {
        super(MysticBasicToolTIers.BRONZE, new Properties()
                .attributes(AxeItem.createAttributes(MysticBasicToolTIers.BRONZE, 5,-3.1f)));
    }
}
