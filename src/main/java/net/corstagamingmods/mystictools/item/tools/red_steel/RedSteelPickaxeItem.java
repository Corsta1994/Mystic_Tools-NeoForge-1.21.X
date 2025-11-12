package net.corstagamingmods.mystictools.item.tools.red_steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;

public class RedSteelPickaxeItem extends PickaxeItem {
    public RedSteelPickaxeItem() {
        super(MysticMythicToolTiers.RED_STEEL, new Properties()
                .attributes(PickaxeItem.createAttributes(MysticMythicToolTiers.RED_STEEL, 10,-2.8f)).rarity(Rarity.UNCOMMON));
    }
}
