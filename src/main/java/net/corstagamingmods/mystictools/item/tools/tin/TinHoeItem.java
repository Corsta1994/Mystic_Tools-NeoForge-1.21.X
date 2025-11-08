package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.HoeItem;

public class TinHoeItem extends HoeItem {
    public TinHoeItem() {
        super(BasicToolTIers.TIN, new Properties()
                .attributes(HoeItem.createAttributes(BasicToolTIers.TIN, -2,-1f)));
    }
}
