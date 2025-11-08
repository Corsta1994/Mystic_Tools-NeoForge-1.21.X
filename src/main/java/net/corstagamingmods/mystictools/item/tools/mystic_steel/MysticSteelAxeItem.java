package net.corstagamingmods.mystictools.item.tools.mystic_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.component.Unbreakable;

public class MysticSteelAxeItem extends AxeItem {
    public MysticSteelAxeItem() {
        super(MysticMythicToolTiers.MYSTIC_STEEL, new Properties()
                .attributes(AxeItem.createAttributes(MysticMythicToolTiers.MYSTIC_STEEL, 5,-3.1f)).component(DataComponents.UNBREAKABLE, new Unbreakable(false)));
    }
}
