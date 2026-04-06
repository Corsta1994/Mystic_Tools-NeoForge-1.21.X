package net.corstagamingmods.mystictools.item.tools.mystic_steel;

import net.corstagamingmods.mystictools.util.MysticMythicToolTiers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.component.Unbreakable;

public class MysticSteelShovelItem extends ShovelItem {
    public MysticSteelShovelItem() {
        super(MysticMythicToolTiers.MYSTIC_STEEL, new Properties()
                .attributes(ShovelItem.createAttributes(MysticMythicToolTiers.MYSTIC_STEEL, 20.5f,-3.0f)).rarity(Rarity.RARE).fireResistant());
    }
}
