package net.corstagamingmods.mystictools.item.weapons.tin;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.SwordItem;

public class TinSwordItem extends SwordItem {

    public TinSwordItem() {
        super(MysticBasicToolTIers.TIN, new Properties()
                .attributes(SwordItem.createAttributes(MysticBasicToolTIers.TIN, 2,-2.4f)));
    }
}
