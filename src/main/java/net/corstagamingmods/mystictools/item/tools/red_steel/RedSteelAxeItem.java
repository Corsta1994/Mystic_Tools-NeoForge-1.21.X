package net.corstagamingmods.mystictools.item.tools.red_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.AxeItem;

public class RedSteelAxeItem extends AxeItem {
    public RedSteelAxeItem() {
        super(MysticMythicToolTiers.RED_STEEL, new Properties()
                .attributes(AxeItem.createAttributes(MysticMythicToolTiers.RED_STEEL, 5,-3.1f)));
    }
}
