package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.PickaxeItem;

public class TinPickaxeItem extends PickaxeItem {
    public TinPickaxeItem() {
        super(ToolTiers.TIN, new Properties()
                .attributes(PickaxeItem.createAttributes(ToolTiers.TIN, 1,-2.8f)));

    }
}
