package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.ShovelItem;

public class BronzeShovelItem extends ShovelItem {
    public BronzeShovelItem() {
        super(MysticBasicToolTIers.BRONZE, new Properties()
                .attributes(ShovelItem.createAttributes(MysticBasicToolTIers.BRONZE, 0.5f,-3f)));
    }
}
