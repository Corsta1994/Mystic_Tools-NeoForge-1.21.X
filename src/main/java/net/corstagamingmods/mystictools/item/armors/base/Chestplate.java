package net.corstagamingmods.mystictools.item.armors.base;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

public class Chestplate extends ArmorItem{
    public Chestplate(Holder<ArmorMaterial> pMaterial, Properties pProperties) {
        super(pMaterial, Type.CHESTPLATE, pProperties);
    }
}
