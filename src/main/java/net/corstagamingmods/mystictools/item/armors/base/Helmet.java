package net.corstagamingmods.mystictools.item.armors.base;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

import java.util.Properties;

public class Helmet extends ArmorItem{
    public Helmet(Holder<ArmorMaterial> pMaterial, Properties pProperties) {
        super(pMaterial, Type.HELMET, pProperties);
    }
}
