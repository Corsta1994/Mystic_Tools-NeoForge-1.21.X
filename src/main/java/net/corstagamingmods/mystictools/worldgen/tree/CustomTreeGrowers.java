package net.corstagamingmods.mystictools.worldgen.tree;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.worldgen.ModConfiguredFeatures;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class CustomTreeGrowers {
    public static final TreeGrower BLOODWOOD = new TreeGrower(MysticTools.MOD_ID + ":bloodwood",
            Optional.empty(), Optional.of(ModConfiguredFeatures.BLOODWOOD_KEY), Optional.empty());
    public static final TreeGrower BOW_ELDER = new TreeGrower(MysticTools.MOD_ID + ":bow_elder",
            Optional.empty(), Optional.of(ModConfiguredFeatures.BOW_ELDER_KEY), Optional.empty());
    public static final TreeGrower PURPLE_HEART = new TreeGrower(MysticTools.MOD_ID + ":purple_heart",
            Optional.empty(), Optional.of(ModConfiguredFeatures.PURPLE_HEART_KEY), Optional.empty());
    public static final TreeGrower ENCHANTED_MYSTIC = new TreeGrower(MysticTools.MOD_ID + ":enchanted_mystic",
            Optional.empty(), Optional.of(ModConfiguredFeatures.ENCHANTED_MYSTIC_KEY), Optional.empty());
}
