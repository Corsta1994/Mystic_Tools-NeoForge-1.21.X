package net.corstagamingmods.mystictools.item.armors.tin;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TinBootsItem extends Boots {
    public TinBootsItem() {
        super(ArmorTiers.TIN, new Properties()
                .durability(Type.BOOTS.getDurability(14)));
    }

    @Override
    public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {

    }
}
