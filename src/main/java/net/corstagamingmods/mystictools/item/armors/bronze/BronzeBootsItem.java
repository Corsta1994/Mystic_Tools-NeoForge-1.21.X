package net.corstagamingmods.mystictools.item.armors.bronze;

import net.corstagamingmods.mystictools.item.armors.base.Boots;
import net.corstagamingmods.mystictools.util.ArmorTiers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BronzeBootsItem extends Boots {
    public BronzeBootsItem() {
        super(ArmorTiers.BRONZE, new Properties()
                .durability(Type.BOOTS.getDurability(16)));
    }

    @Override
    public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {

    }
}
