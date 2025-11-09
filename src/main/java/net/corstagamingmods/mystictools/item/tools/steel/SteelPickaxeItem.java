package net.corstagamingmods.mystictools.item.tools.steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.PickaxeItem;

public class SteelPickaxeItem extends PickaxeItem {
    public SteelPickaxeItem() {
        super(MysticBasicToolTIers.STEEL, new Properties()
                .attributes(PickaxeItem.createAttributes(MysticBasicToolTIers.STEEL, 0,-2.8f)));
    }
}
