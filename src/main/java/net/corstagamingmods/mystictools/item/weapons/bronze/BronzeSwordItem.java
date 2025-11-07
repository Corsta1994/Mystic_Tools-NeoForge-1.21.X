package net.corstagamingmods.mystictools.item.weapons.bronze;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.SwordItem;

public class BronzeSwordItem extends SwordItem {

    public BronzeSwordItem() {
        super(ToolTiers.BRONZE, new Properties()
                .attributes(SwordItem.createAttributes(ToolTiers.BRONZE, 3,-2.4f)));
    }
}
