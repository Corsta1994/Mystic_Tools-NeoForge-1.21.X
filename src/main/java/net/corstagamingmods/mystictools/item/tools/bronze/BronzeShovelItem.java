package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.ShovelItem;

public class BronzeShovelItem extends ShovelItem {
    public BronzeShovelItem() {
        super(BasicToolTIers.BRONZE, new Properties()
                .attributes(ShovelItem.createAttributes(BasicToolTIers.BRONZE, 1.5f,-3f)));
    }
}
