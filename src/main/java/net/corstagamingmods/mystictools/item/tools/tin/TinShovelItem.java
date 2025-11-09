package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.ShovelItem;

public class TinShovelItem extends ShovelItem {
    public TinShovelItem() {
        super(MysticBasicToolTIers.TIN, new Properties()
                .attributes(ShovelItem.createAttributes(MysticBasicToolTIers.TIN, 0f,-3f)));
    }
}
