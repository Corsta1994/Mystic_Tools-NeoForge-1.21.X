package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.HoeItem;

public class BronzeHoeItem extends HoeItem {
    public BronzeHoeItem() {
        super(ToolTiers.BRONZE, new Properties()
                .attributes(HoeItem.createAttributes(ToolTiers.BRONZE, -2,-1f)));
    }
}
