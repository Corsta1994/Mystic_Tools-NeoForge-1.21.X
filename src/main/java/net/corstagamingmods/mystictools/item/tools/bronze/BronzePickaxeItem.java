package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.PickaxeItem;

public class BronzePickaxeItem extends PickaxeItem {
    public BronzePickaxeItem() {
        super(BasicToolTIers.BRONZE, new Properties()
                .attributes(PickaxeItem.createAttributes(BasicToolTIers.BRONZE, 1,-2.8f)));

    }
}
