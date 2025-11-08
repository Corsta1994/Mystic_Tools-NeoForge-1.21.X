package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.AxeItem;

public class TinAxeItem extends AxeItem {
    public TinAxeItem() {
        super(BasicToolTIers.TIN, new Properties()
                .attributes(AxeItem.createAttributes(BasicToolTIers.TIN, 5,-3.1f)));
    }
}
