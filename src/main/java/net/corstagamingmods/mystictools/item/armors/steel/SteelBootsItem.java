package net.corstagamingmods.mystictools.item.armors.steel;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SteelBootsItem extends Boots {
    public SteelBootsItem() {
        super(ArmorTiers.STEEL, new Properties()
                .durability(Type.BOOTS.getDurability(18)));
    }

    @Override
    public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {

    }
}
