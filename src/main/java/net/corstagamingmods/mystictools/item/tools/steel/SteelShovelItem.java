package net.corstagamingmods.mystictools.item.tools.steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.ShovelItem;

public class SteelShovelItem extends ShovelItem {
    public SteelShovelItem() {
        super(MysticBasicToolTIers.STEEL, new Properties()
                .attributes(ShovelItem.createAttributes(MysticBasicToolTIers.STEEL, 0.5f,-3.0f)));
    }
}
