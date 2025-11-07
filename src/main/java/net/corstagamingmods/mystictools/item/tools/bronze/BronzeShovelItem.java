package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.ShovelItem;

public class BronzeShovelItem extends ShovelItem {
    public BronzeShovelItem() {
        super(ToolTiers.BRONZE, new Properties()
                .attributes(ShovelItem.createAttributes(ToolTiers.BRONZE, 1.5f,-3f)));
    }
}
