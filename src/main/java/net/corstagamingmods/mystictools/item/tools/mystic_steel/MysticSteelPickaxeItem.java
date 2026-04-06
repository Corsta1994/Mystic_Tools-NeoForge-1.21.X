package net.corstagamingmods.mystictools.item.tools.mystic_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;

public class MysticSteelPickaxeItem extends PickaxeItem {
    public MysticSteelPickaxeItem() {
        super(MysticMythicToolTiers.MYSTIC_STEEL, new Properties()
                .attributes(PickaxeItem.createAttributes(MysticMythicToolTiers.MYSTIC_STEEL, 23,-2.4f)).rarity(Rarity.RARE).fireResistant());
    }
}
