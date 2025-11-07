package net.corstagamingmods.mystictools.util;

import net.minecraft.tags.TagKey;
import net.minecraft.util.LazyLoadedValue;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

import static net.corstagamingmods.mystictools.item.ItemsRegister.*;
import static net.minecraft.tags.BlockTags.*;

public enum ToolTiers implements Tier {
        TIN(INCORRECT_FOR_IRON_TOOL, 200, 5.0F, 1F, 15, () -> Ingredient.of(TIN_INGOT.get())),
        BRONZE(INCORRECT_FOR_IRON_TOOL, 250, 7.0F, 2.0F, 17, () -> Ingredient.of(BRONZE_INGOT.get())),
        STEEL(INCORRECT_FOR_DIAMOND_TOOL, 512, 10.0F, 4.0F, 18, () -> Ingredient.of(STEEL_INGOT.get())),
        RED_STEEL(INCORRECT_FOR_DIAMOND_TOOL, 2561, 16.0F, 5.0F, 25, () -> Ingredient.of(RED_STEEL_INGOT.get())),
        MYSTIC(NEEDS_DIAMOND_TOOL, 5132, 16.0F, 7.0F, 50, () -> Ingredient.of(MYSTIC_DUST.get()));

        private final TagKey<Block> incorrectBlocksForDrops;
        private final int uses;
        private final float speed;
        private final float damage;
        private final int enchantmentValue;
        private final LazyLoadedValue<Ingredient> repairIngredient;

        ToolTiers(TagKey<Block> incorrectBlocksForDrops, int pUses, float pSpeed, float pDamage, int pEnchantmentValue, Supplier<Ingredient> pRepairIngredient) {
            this.incorrectBlocksForDrops = incorrectBlocksForDrops;
            this.uses = pUses;
            this.speed = pSpeed;
            this.damage = pDamage;
            this.enchantmentValue = pEnchantmentValue;
            this.repairIngredient = new LazyLoadedValue<>(pRepairIngredient);
        }

    @Override
        public int getUses() {
            return this.uses;
        }

        @Override
        public float getSpeed() {
            return this.speed;
        }

        @Override
        public float getAttackDamageBonus() {
            return this.damage;
        }

        @Override
        public TagKey<Block> getIncorrectBlocksForDrops() {
            return incorrectBlocksForDrops;
        }

        @Override
        public int getEnchantmentValue() {
            return this.enchantmentValue;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return this.repairIngredient.get();
        }
}
