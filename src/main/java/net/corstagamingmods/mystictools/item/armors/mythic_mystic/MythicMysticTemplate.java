package net.corstagamingmods.mystictools.item.armors.mythic_mystic;

import net.corstagamingmods.mystictools.item.armors.base.SmithingTemplate;
import net.minecraft.world.item.Rarity;

public class MythicMysticTemplate extends SmithingTemplate {
    public MythicMysticTemplate() {
        super(new Properties().rarity(Rarity.EPIC).fireResistant());
    }
}
