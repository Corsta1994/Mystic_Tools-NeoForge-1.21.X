package net.corstagamingmods.mystictools.item.tools.red_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.ShovelItem;

public class RedSteelShovelItem extends ShovelItem {
    public RedSteelShovelItem() {
        super(MysticMythicToolTiers.RED_STEEL, new Properties()
                .attributes(ShovelItem.createAttributes(MysticMythicToolTiers.RED_STEEL, 5,-3.1f)));
    }
}
