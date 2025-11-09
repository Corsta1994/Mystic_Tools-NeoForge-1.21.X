package net.corstagamingmods.mystictools.item.weapons.steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.SwordItem;

public class SteelSwordItem extends SwordItem {

    public SteelSwordItem() {
        super(MysticBasicToolTIers.STEEL, new Properties()
                .attributes(SwordItem.createAttributes(MysticBasicToolTIers.STEEL, 2,-2.4f)));
    }
}
