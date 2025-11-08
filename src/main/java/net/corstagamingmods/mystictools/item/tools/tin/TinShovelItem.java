package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.ShovelItem;

public class TinShovelItem extends ShovelItem {
    public TinShovelItem() {
        super(BasicToolTIers.TIN, new Properties()
                .attributes(ShovelItem.createAttributes(BasicToolTIers.TIN, 1.5f,-3f)));
    }
}
