package net.corstagamingmods.mystictools.item.tools.steel;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.AxeItem;

public class SteelAxeItem extends AxeItem {
    public SteelAxeItem() {
        super(BasicToolTIers.STEEL, new Properties()
                .attributes(AxeItem.createAttributes(BasicToolTIers.STEEL, 5,-3.1f)));
    }
}
