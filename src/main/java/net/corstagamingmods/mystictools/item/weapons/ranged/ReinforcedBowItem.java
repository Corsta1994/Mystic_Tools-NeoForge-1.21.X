package net.corstagamingmods.mystictools.item.weapons.ranged;

import net.corstagamingmods.mystictools.item.weapons.base.ReinforcedBaseBow;
import net.minecraft.world.item.*;

public class ReinforcedBowItem extends ReinforcedBaseBow {

    public ReinforcedBowItem() {
        super(new Properties().durability(1024).fireResistant().rarity(Rarity.UNCOMMON));
    }
}
