package net.corstagamingmods.mystictools.item.weapons.red_steel;

import net.corstagamingmods.mystictools.util.MysticBasicToolTIers;
import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;

public class RedSteelSwordItem extends SwordItem {

    public RedSteelSwordItem() {
        super(MysticBasicToolTIers.RED_STEEL, new Properties()
                .attributes(SwordItem.createAttributes(MysticBasicToolTIers.RED_STEEL, 7,-2.2f)).fireResistant().rarity(Rarity.UNCOMMON));
    }
}
