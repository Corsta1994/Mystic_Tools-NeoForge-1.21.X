package net.corstagamingmods.mystictools.item.weapons.ranged;

import net.corstagamingmods.mystictools.item.weapons.base.MysticBaseBow;
import net.minecraft.world.item.*;

public class MysticBowItem extends MysticBaseBow {

    public MysticBowItem() {
        super(new Properties().durability(1024).fireResistant().rarity(Rarity.EPIC));
    }
}
