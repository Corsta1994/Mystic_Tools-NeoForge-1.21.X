package net.corstagamingmods.mystictools.enchantment.custom.effects;

import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.level.Level;

public class ExperienceOrbEffect extends ExperienceOrb {
    public ExperienceOrbEffect(Level level, double x, double y, double z, int value) {
        super(level, x, y, z, 10);
    }
}
