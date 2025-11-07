package net.corstagamingmods.mystictools.item.armors.tin;

import net.corstagamingmods.mystictools.item.armors.base.Helmet;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.item.ArmorItem;

public class TinHelmetItem extends Helmet {
    public TinHelmetItem() {
        super(ArmorTiers.TIN, new Properties()
                .durability(ArmorItem.Type.HELMET.getDurability(12)));
    }
}
