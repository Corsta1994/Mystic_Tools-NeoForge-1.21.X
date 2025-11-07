package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;

public class TinAxeItem extends AxeItem {
    public TinAxeItem() {
        super(ToolTiers.TIN, new Item.Properties()
                .attributes(AxeItem.createAttributes(ToolTiers.TIN, 5,-3.1f)));
    }
}
