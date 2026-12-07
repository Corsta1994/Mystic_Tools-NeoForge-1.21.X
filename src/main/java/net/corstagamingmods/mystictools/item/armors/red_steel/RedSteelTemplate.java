package net.corstagamingmods.mystictools.item.armors.red_steel;

import net.corstagamingmods.mystictools.item.armors.base.SmithingTemplate;
import net.minecraft.world.item.Rarity;

public class RedSteelTemplate extends SmithingTemplate {
    public RedSteelTemplate() {
        super(new Properties().rarity(Rarity.UNCOMMON).fireResistant());
    }
}
