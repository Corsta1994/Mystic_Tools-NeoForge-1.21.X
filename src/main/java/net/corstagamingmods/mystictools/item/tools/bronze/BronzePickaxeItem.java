package net.corstagamingmods.mystictools.item.tools.bronze;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.PickaxeItem;

public class BronzePickaxeItem extends PickaxeItem {
    public BronzePickaxeItem() {
        super(ToolTiers.BRONZE, new Properties()
                .attributes(PickaxeItem.createAttributes(ToolTiers.BRONZE, 1,-2.8f)));

    }
}
