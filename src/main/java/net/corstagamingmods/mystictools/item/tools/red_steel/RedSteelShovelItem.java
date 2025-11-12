package net.corstagamingmods.mystictools.item.tools.red_steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;

public class RedSteelShovelItem extends ShovelItem {
    public RedSteelShovelItem() {
        super(MysticBasicToolTIers.RED_STEEL, new Properties()
                .attributes(ShovelItem.createAttributes(MysticBasicToolTIers.RED_STEEL, 6,-3.0f)).rarity(Rarity.UNCOMMON));
    }
}
