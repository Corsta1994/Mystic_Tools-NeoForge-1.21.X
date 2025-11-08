package net.corstagamingmods.mystictools.item.weapons.tin;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.SwordItem;

public class TinSwordItem extends SwordItem {

    public TinSwordItem() {
        super(BasicToolTIers.TIN, new Properties()
                .attributes(SwordItem.createAttributes(BasicToolTIers.TIN, 3,-2.4f)));
    }
}
