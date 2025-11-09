package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.PickaxeItem;

public class BronzePickaxeItem extends PickaxeItem {
    public BronzePickaxeItem() {
        super(MysticBasicToolTIers.BRONZE, new Properties()
                .attributes(PickaxeItem.createAttributes(MysticBasicToolTIers.BRONZE, 0,-2.8f)));

    }
}
