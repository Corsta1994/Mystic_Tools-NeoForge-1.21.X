package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.AxeItem;

public class BronzeAxeItem extends AxeItem {
    public BronzeAxeItem() {
        super(BasicToolTIers.BRONZE, new Properties()
                .attributes(AxeItem.createAttributes(BasicToolTIers.BRONZE, 6,-3.1f)));
    }
}
