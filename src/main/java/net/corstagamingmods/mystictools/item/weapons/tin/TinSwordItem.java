package net.corstagamingmods.mystictools.item.weapons.tin;

import net.corstagamingmods.mystictools.util.ToolTiers;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
public class TinSwordItem extends SwordItem {

    public TinSwordItem() {
        super(ToolTiers.TIN, new Item.Properties()
                .attributes(SwordItem.createAttributes(ToolTiers.TIN, 3,-2.4f)));
    }
}
