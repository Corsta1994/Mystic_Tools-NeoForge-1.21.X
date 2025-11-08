package net.corstagamingmods.mystictools.item.tools.steel;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.ShovelItem;

public class SteelShovelItem extends ShovelItem {
    public SteelShovelItem() {
        super(BasicToolTIers.STEEL, new Properties()
                .attributes(ShovelItem.createAttributes(BasicToolTIers.STEEL, 5,-3.1f)));
    }
}
