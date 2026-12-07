package net.corstagamingmods.mystictools.item.armors.mystic_steel;

import net.corstagamingmods.mystictools.item.armors.base.SmithingTemplate;
import net.minecraft.world.item.Rarity;

public class MysticSteelTemplate extends SmithingTemplate {
    public MysticSteelTemplate() {
        super(new Properties().rarity(Rarity.RARE).fireResistant());
    }
}
