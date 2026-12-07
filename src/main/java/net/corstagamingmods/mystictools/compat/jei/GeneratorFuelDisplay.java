package net.corstagamingmods.mystictools.compat.jei;

import net.minecraft.world.item.ItemStack;

public record GeneratorFuelDisplay(
        ItemStack fuelStack,
        int burnTicks,
        int totalFeGenerated,
        boolean isRedCoalBonus,
        double bonusMultiplier
) {}
