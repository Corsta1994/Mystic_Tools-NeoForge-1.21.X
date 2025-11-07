package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.AxeItem;

public class BronzeAxeItem extends AxeItem {
    public BronzeAxeItem() {
        super(ToolTiers.BRONZE, new Properties()
                .attributes(AxeItem.createAttributes(ToolTiers.BRONZE, 6,-3.1f)));
    }
}
