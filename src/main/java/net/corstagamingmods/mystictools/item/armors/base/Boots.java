package net.corstagamingmods.mystictools.item.armors.base;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public abstract class Boots extends ArmorItem{
    public Boots(Holder<ArmorMaterial> pMaterial, Properties pProperties) {
        super(pMaterial, Type.BOOTS, pProperties);
    }

    public abstract void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected);
}
