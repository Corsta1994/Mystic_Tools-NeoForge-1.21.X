package net.corstagamingmods.mystictools.item.weapons.steel;

import net.corstagamingmods.mystictools.util.BasicToolTIers;
import net.minecraft.world.item.SwordItem;

public class SteelSwordItem extends SwordItem {

    public SteelSwordItem() {
        super(BasicToolTIers.STEEL, new Properties()
                .attributes(SwordItem.createAttributes(BasicToolTIers.STEEL, 3,-2.4f)));
    }
}
