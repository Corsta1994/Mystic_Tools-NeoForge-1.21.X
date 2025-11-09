package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.AxeItem;

public class TinAxeItem extends AxeItem {
    public TinAxeItem() {
        super(MysticBasicToolTIers.TIN, new Properties()
                .attributes(AxeItem.createAttributes(MysticBasicToolTIers.TIN, 5.5f,-3.1f)));
    }
}
