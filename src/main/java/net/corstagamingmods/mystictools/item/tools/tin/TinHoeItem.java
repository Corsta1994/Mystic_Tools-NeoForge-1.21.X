package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.HoeItem;

public class TinHoeItem extends HoeItem {
    public TinHoeItem() {
        super(MysticBasicToolTIers.TIN, new Properties()
                .attributes(HoeItem.createAttributes(MysticBasicToolTIers.TIN, -2.5f,-1f)));
    }
}
