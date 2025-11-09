package net.corstagamingmods.mystictools.item.tools.steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.AxeItem;

public class SteelAxeItem extends AxeItem {
    public SteelAxeItem() {
        super(MysticBasicToolTIers.STEEL, new Properties()
                .attributes(AxeItem.createAttributes(MysticBasicToolTIers.STEEL, 4,-3.0f)));
    }
}
