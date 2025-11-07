package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.ShovelItem;

public class TinShovelItem extends ShovelItem {
    public TinShovelItem() {
        super(ToolTiers.TIN, new Properties()
                .attributes(ShovelItem.createAttributes(ToolTiers.TIN, 1.5f,-3f)));
    }
}
