package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;

public class TinHoeItem extends HoeItem {
    public TinHoeItem() {
        super(ToolTiers.TIN, new Item.Properties()
                .attributes(HoeItem.createAttributes(ToolTiers.TIN, -2,-1f)));
    }
}
