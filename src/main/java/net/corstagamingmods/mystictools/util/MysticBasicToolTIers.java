package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.tags.TagKey;
import net.minecraft.util.LazyLoadedValue;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

import static net.minecraft.tags.BlockTags.*;

public enum MysticBasicToolTIers implements Tier {
    TIN(INCORRECT_FOR_STONE_TOOL, 500, 7.0F, 2.5F, 15, () -> Ingredient.of(ItemsRegister.TIN_INGOT.get())),
    BRONZE(INCORRECT_FOR_IRON_TOOL, 1440, 12.0F, 3.0F, 22, () -> Ingredient.of(ItemsRegister.BRONZE_INGOT.get())),
    STEEL(INCORRECT_FOR_DIAMOND_TOOL, 1561, 10.0F, 4.0F, 18, () -> Ingredient.of(ItemsRegister.STEEL_INGOT.get())),
    RED_STEEL(INCORRECT_FOR_NETHERITE_TOOL, 1561, 10.0F, 5.0F, 18, () -> Ingredient.of(ItemsRegister.RED_STEEL_INGOT.get()));

    private final TagKey<Block> incorrectBlocksForDrops;
    private final int uses;
    private final float speed;
    private final float damage;
    private final int enchantmentValue;
    private final LazyLoadedValue<Ingredient> repairIngredient;

    MysticBasicToolTIers(TagKey<Block> incorrectBlocksForDrops, int pUses, float pSpeed, float pDamage, int pEnchantmentValue, Supplier<Ingredient> pRepairIngredient) {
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
    public @NotNull TagKey<Block> getIncorrectBlocksForDrops() {
        return incorrectBlocksForDrops;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public @NotNull Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }
}
