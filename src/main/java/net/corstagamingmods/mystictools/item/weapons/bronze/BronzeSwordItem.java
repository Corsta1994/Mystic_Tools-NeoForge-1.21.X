package net.corstagamingmods.mystictools.item.weapons.bronze;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.SwordItem;

public class BronzeSwordItem extends SwordItem {

    public BronzeSwordItem() {
        super(MysticBasicToolTIers.BRONZE, new Properties()
                .attributes(SwordItem.createAttributes(MysticBasicToolTIers.BRONZE, 2,-2.4f)));
    }
}
