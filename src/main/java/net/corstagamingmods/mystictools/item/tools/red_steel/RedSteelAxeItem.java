package net.corstagamingmods.mystictools.item.tools.red_steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Rarity;

public class RedSteelAxeItem extends AxeItem {
    public RedSteelAxeItem() {
        super(MysticBasicToolTIers.RED_STEEL, new Properties()
                .attributes(AxeItem.createAttributes(MysticBasicToolTIers.RED_STEEL, 10,-2.8f)).rarity(Rarity.UNCOMMON));
    }
}
