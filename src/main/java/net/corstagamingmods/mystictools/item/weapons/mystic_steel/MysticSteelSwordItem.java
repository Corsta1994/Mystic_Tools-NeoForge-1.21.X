package net.corstagamingmods.mystictools.item.weapons.mystic_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.component.Unbreakable;

public class MysticSteelSwordItem extends SwordItem {

    public MysticSteelSwordItem() {
        super(MysticMythicToolTiers.MYSTIC_STEEL, new Properties()
                .attributes(SwordItem.createAttributes(MysticMythicToolTiers.MYSTIC_STEEL, 3,-2.4f)).component(DataComponents.UNBREAKABLE, new Unbreakable(false)));
    }
}
