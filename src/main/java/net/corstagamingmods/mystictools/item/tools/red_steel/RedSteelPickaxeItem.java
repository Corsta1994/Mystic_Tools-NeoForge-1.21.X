package net.corstagamingmods.mystictools.item.tools.red_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.PickaxeItem;

public class RedSteelPickaxeItem extends PickaxeItem {
    public RedSteelPickaxeItem() {
        super(MysticMythicToolTiers.RED_STEEL, new Properties()
                .attributes(PickaxeItem.createAttributes(MysticMythicToolTiers.RED_STEEL, 5,-3.1f)));
    }
}
