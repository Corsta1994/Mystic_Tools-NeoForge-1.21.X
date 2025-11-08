package net.corstagamingmods.mystictools.item.weapons.red_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.SwordItem;

public class RedSteelSwordItem extends SwordItem {

    public RedSteelSwordItem() {
        super(MysticMythicToolTiers.RED_STEEL, new Properties()
                .attributes(SwordItem.createAttributes(MysticMythicToolTiers.RED_STEEL, 3,-2.4f)));
    }
}
