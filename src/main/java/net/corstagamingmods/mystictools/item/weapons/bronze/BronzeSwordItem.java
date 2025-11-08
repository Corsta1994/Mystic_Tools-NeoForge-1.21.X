package net.corstagamingmods.mystictools.item.weapons.bronze;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.SwordItem;

public class BronzeSwordItem extends SwordItem {

    public BronzeSwordItem() {
        super(BasicToolTIers.BRONZE, new Properties()
                .attributes(SwordItem.createAttributes(BasicToolTIers.BRONZE, 3,-2.4f)));
    }
}
