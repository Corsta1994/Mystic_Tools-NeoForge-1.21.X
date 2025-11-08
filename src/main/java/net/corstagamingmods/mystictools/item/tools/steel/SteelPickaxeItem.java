package net.corstagamingmods.mystictools.item.tools.steel;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.PickaxeItem;

public class SteelPickaxeItem extends PickaxeItem {
    public SteelPickaxeItem() {
        super(BasicToolTIers.STEEL, new Properties()
                .attributes(PickaxeItem.createAttributes(BasicToolTIers.STEEL, 5,-3.1f)));
    }
}
