package net.corstagamingmods.mystictools.item.tools.tin;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.minecraft.world.item.PickaxeItem;

public class TinPickaxeItem extends PickaxeItem {
    public TinPickaxeItem() {
        super(MysticBasicToolTIers.TIN, new Properties()
                .attributes(PickaxeItem.createAttributes(MysticBasicToolTIers.TIN, -0.5f,-2.8f)));

    }
}
