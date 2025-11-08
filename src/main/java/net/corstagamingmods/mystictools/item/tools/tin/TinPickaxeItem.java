package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.PickaxeItem;

public class TinPickaxeItem extends PickaxeItem {
    public TinPickaxeItem() {
        super(BasicToolTIers.TIN, new Properties()
                .attributes(PickaxeItem.createAttributes(BasicToolTIers.TIN, 1,-2.8f)));

    }
}
