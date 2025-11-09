package net.corstagamingmods.mystictools.item.weapons.ranged;

import net.corstagamingmods.mystictools.item.weapons.base.MysticBaseBow;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;

public class MythicBowItem extends MysticBaseBow {

    public MythicBowItem() {
        super(new Properties().durability(1024).fireResistant().rarity(Rarity.EPIC).component(DataComponents.UNBREAKABLE, new Unbreakable(false)));
    }
}
