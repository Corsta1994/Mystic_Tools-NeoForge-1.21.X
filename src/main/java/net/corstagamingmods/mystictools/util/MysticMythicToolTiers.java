package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.datagen.tags.MysticItemTagProvider;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;


public class MysticMythicToolTiers implements Tier {
        private float attackBonus;
        private int enchantmentValue;
        private TagKey<Block> incorrectBlocksForDrops;
        private Supplier<Ingredient> repairIngredient;
        private float speed;
        private int uses;

    public static final MysticMythicToolTiers RED_STEEL = createTier(MysticTagRegister.INCORRECT_FOR_RED_STEEL_TOOL, 10.0F, 4062,  0.0F, 18, () -> Ingredient.of(MysticItemTagProvider.RED_STEEL_INGOT));
    public static final MysticMythicToolTiers MYSTIC_STEEL = createTier(MysticTagRegister.INCORRECT_FOR_MYSTIC_STEEL_TOOL, 15.0F, 9001,  0.0F, 50, () -> Ingredient.of(MysticItemTagProvider.MYSTIC_STEEL_INGOT));
    public static final MysticMythicToolTiers MYTHIC = createTier(MysticTagRegister.INCORRECT_FOR_MYTHIC_TOOL, 20.0F, 9001,  0.0F, 100, () -> Ingredient.of(MysticItemTagProvider.MYSTIC_GEM));
    public static final MysticMythicToolTiers CELESTIAL = createTier(
            MysticTagRegister.INCORRECT_FOR_CELESTIAL_TOOL,
            28.0F, 99999, 0.0F, 200,
            () -> Ingredient.EMPTY
    );

    public MysticMythicToolTiers(TagKey<Block> incorrectBlocksForDrops, float speed, int uses, float attackBonus, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        this.attackBonus = attackBonus;
        this.enchantmentValue = enchantmentValue;
        this.incorrectBlocksForDrops = incorrectBlocksForDrops;
        this.repairIngredient = repairIngredient;
        this.speed = speed;
        this.uses = uses;
    }

    public static MysticMythicToolTiers createTier(TagKey<Block> incorrectBlocksForDrops, float speed, int uses, float attackBonus, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        return new MysticMythicToolTiers(incorrectBlocksForDrops, speed, uses, attackBonus, enchantmentValue, repairIngredient);
    }
    @Override
    public float getAttackDamageBonus() {
        return this.attackBonus;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public TagKey<Block> getIncorrectBlocksForDrops() {
        return this.incorrectBlocksForDrops;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public float getSpeed() {
        return this.speed;
    }

    @Override
    public int getUses() {
        return this.uses;
    }
}
