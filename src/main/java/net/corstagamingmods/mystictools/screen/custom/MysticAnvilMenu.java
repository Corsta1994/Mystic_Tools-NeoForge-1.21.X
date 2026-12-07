package net.corstagamingmods.mystictools.screen.custom;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.CommonHooks;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;

public class MysticAnvilMenu extends AnvilMenu {
    private final BooleanSupplier unbreakable;
    private final DoubleSupplier xpMultiplier;
    private final IntSupplier maxLevelCap;

    // Client-side constructor
    private final BooleanSupplier preserveRepairCost;

    // Client-side constructor receiving the multiplier from CustomMenuTypes
    public MysticAnvilMenu(int containerId, Inventory playerInventory, double clientXpMultiplier) {
        this(containerId, playerInventory, ContainerLevelAccess.NULL, () -> true, () -> clientXpMultiplier, () -> 0, () -> true);
    }

    public MysticAnvilMenu(
            int containerId,
            Inventory playerInventory,
            ContainerLevelAccess access,
            BooleanSupplier unbreakable,
            DoubleSupplier xpMultiplier,
            IntSupplier maxLevelCap,
            BooleanSupplier preserveRepairCost
    ) {
        super(containerId, playerInventory, access);
        this.unbreakable = unbreakable;
        this.xpMultiplier = xpMultiplier;
        this.maxLevelCap = maxLevelCap;
        this.preserveRepairCost = preserveRepairCost;
    }
    private String customItemName = "";

    @Override
    public boolean setItemName(String itemName) {
        this.customItemName = itemName;
        return super.setItemName(itemName);
    }


    @Override
    public MenuType<?> getType() {
        return CustomMenuTypes.MYSTIC_ANVIL_MENU.get();
    }

    @Override
    protected boolean isValidBlock(BlockState state) {
        return state.is(BlockTags.ANVIL);
    }

    @Override
    public void createResult() {
        ItemStack left = this.inputSlots.getItem(0);
        this.setMaximumCost(1);
        int totalCost = 0;
        long repairCostSum = 0L;
        int renameCost = 0;

        if (!left.isEmpty() && EnchantmentHelper.canStoreEnchantments(left)) {
            ItemStack result = left.copy();
            ItemStack right = this.inputSlots.getItem(1);
            ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(EnchantmentHelper.getEnchantmentsForCrafting(result));
            repairCostSum += (long) left.getOrDefault(DataComponents.REPAIR_COST, 0)
                    + (long) (right.isEmpty() ? 0 : right.getOrDefault(DataComponents.REPAIR_COST, 0));
            this.repairItemCountCost = 0;
            boolean isEnchantedBook = false;

            if (!right.isEmpty()) {
                if (!CommonHooks.onAnvilChange(this, left, right, this.resultSlots, this.customItemName, repairCostSum, this.player)) {
                    return;
                }

                isEnchantedBook = right.has(DataComponents.STORED_ENCHANTMENTS);
                if (result.isDamageableItem() && result.getItem().isValidRepairItem(left, right)) {
                    int repairPerItem = Math.min(result.getDamageValue(), result.getMaxDamage() / 4);
                    if (repairPerItem <= 0) {
                        this.resultSlots.setItem(0, ItemStack.EMPTY);
                        this.setMaximumCost(0);
                        return;
                    }

                    int itemsUsed;
                    for (itemsUsed = 0; repairPerItem > 0 && itemsUsed < right.getCount(); itemsUsed++) {
                        result.setDamageValue(result.getDamageValue() - repairPerItem);
                        totalCost++;
                        repairPerItem = Math.min(result.getDamageValue(), result.getMaxDamage() / 4);
                    }
                    this.repairItemCountCost = itemsUsed;
                } else {
                    if (!isEnchantedBook && (!result.is(right.getItem()) || !result.isDamageableItem())) {
                        this.resultSlots.setItem(0, ItemStack.EMPTY);
                        this.setMaximumCost(0);
                        return;
                    }

                    if (result.isDamageableItem() && !isEnchantedBook) {
                        int leftRemaining = left.getMaxDamage() - left.getDamageValue();
                        int rightRemaining = right.getMaxDamage() - right.getDamageValue();
                        int bonus = rightRemaining + result.getMaxDamage() * 12 / 100;
                        int newDamage = Math.max(0, result.getMaxDamage() - (leftRemaining + bonus));
                        if (newDamage < result.getDamageValue()) {
                            result.setDamageValue(newDamage);
                            totalCost += 2;
                        }
                    }

                    ItemEnchantments rightEnchants = EnchantmentHelper.getEnchantmentsForCrafting(right);
                    boolean anyCompatible = false;
                    boolean anyIncompatible = false;

                    for (Object2IntMap.Entry<Holder<Enchantment>> entry : rightEnchants.entrySet()) {
                        Holder<Enchantment> holder = entry.getKey();
                        int leftLevel = enchantments.getLevel(holder);
                        int rightLevel = entry.getIntValue();
                        int combinedLevel = (leftLevel == rightLevel) ? rightLevel + 1 : Math.max(rightLevel, leftLevel);
                        Enchantment ench = holder.value();

                        boolean compatible = left.supportsEnchantment(holder);
                        if (this.player.getAbilities().instabuild || left.is(Items.ENCHANTED_BOOK)) {
                            compatible = true;
                        }

                        for (Holder<Enchantment> existing : enchantments.keySet()) {
                            if (!existing.equals(holder) && !Enchantment.areCompatible(holder, existing)) {
                                compatible = false;
                                totalCost++;
                            }
                        }

                        if (!compatible) {
                            anyIncompatible = true;
                        } else {
                            anyCompatible = true;
                            if (combinedLevel > ench.getMaxLevel()) {
                                combinedLevel = ench.getMaxLevel();
                            }
                            enchantments.set(holder, combinedLevel);
                            int anvilCost = ench.getAnvilCost();
                            if (isEnchantedBook) {
                                anvilCost = Math.max(1, anvilCost / 2);
                            }
                            totalCost += anvilCost * combinedLevel;
                            if (left.getCount() > 1) {
                                totalCost = 40;
                            }
                        }
                    }

                    if (anyIncompatible && !anyCompatible) {
                        this.resultSlots.setItem(0, ItemStack.EMPTY);
                        this.setMaximumCost(0);
                        return;
                    }
                }
            }

            if (this.customItemName != null && !StringUtil.isBlank(this.customItemName)) {
                if (!this.customItemName.equals(left.getHoverName().getString())) {
                    renameCost = 1;
                    totalCost += renameCost;
                    result.set(DataComponents.CUSTOM_NAME, Component.literal(this.customItemName));
                }
            } else if (left.has(DataComponents.CUSTOM_NAME)) {
                renameCost = 1;
                totalCost += renameCost;
                result.remove(DataComponents.CUSTOM_NAME);
            }

            if (isEnchantedBook && !result.isBookEnchantable(right)) {
                result = ItemStack.EMPTY;
            }

            int rawFinalCost = (int) Math.min(Integer.MAX_VALUE, repairCostSum + (long) totalCost);
            if (totalCost <= 0) {
                result = ItemStack.EMPTY;
            }

            // Apply configurable XP multiplier & custom level cap
            double mult = xpMultiplier.getAsDouble();
            int finalCost;
            if (result.isEmpty() || mult <= 0.0) {
                finalCost = 0;
            } else {
                finalCost = Math.max(1, (int) Math.round(rawFinalCost * mult));
            }

            int cap = maxLevelCap.getAsInt();
            // cap == 0 means unlimited (no "Too Expensive!" cap)
            if (cap > 0 && finalCost >= cap && !this.player.getAbilities().instabuild) {
                result = ItemStack.EMPTY;
                finalCost = cap;
            }

            if (!result.isEmpty()) {
                if (preserveRepairCost.getAsBoolean()) {
                    // Keep repair cost at 0 so prior-work penalties never build up
                    result.set(DataComponents.REPAIR_COST, 0);
                } else {
                    int newRepairCost = result.getOrDefault(DataComponents.REPAIR_COST, 0);
                    if (right != null && newRepairCost < right.getOrDefault(DataComponents.REPAIR_COST, 0)) {
                        newRepairCost = right.getOrDefault(DataComponents.REPAIR_COST, 0);
                    }
                    if (renameCost != totalCost || renameCost == 0) {
                        newRepairCost = calculateIncreasedRepairCost(newRepairCost);
                    }
                    result.set(DataComponents.REPAIR_COST, newRepairCost);
                }
                EnchantmentHelper.setEnchantments(result, enchantments.toImmutable());
            }

            this.setMaximumCost(finalCost);
            this.resultSlots.setItem(0, result);
            this.broadcastChanges();
        } else {
            this.resultSlots.setItem(0, ItemStack.EMPTY);
            this.setMaximumCost(0);
        }
    }
    @Override
    protected boolean mayPickup(Player player, boolean hasStack) {
        if (this.getCost() <= 0) {
            return hasStack;
        }
        return super.mayPickup(player, hasStack);
    }
    @Override
    protected void onTake(Player player, ItemStack stack) {
        if (!player.getAbilities().instabuild && this.getCost() > 0) {
            player.giveExperienceLevels(-this.getCost());
        }
        this.inputSlots.setItem(0, ItemStack.EMPTY);
        if (this.repairItemCountCost > 0) {
            ItemStack materialStack = this.inputSlots.getItem(1);
            if (!materialStack.isEmpty() && materialStack.getCount() > this.repairItemCountCost) {
                materialStack.shrink(this.repairItemCountCost);
                this.inputSlots.setItem(1, materialStack);
            } else {
                this.inputSlots.setItem(1, ItemStack.EMPTY);
            }
        } else {
            this.inputSlots.setItem(1, ItemStack.EMPTY);
        }
        this.setMaximumCost(0);
        this.access.execute((level, pos) -> {
            if (!unbreakable.getAsBoolean()) {
                BlockState state = level.getBlockState(pos);
                if (!player.hasInfiniteMaterials() && state.is(BlockTags.ANVIL) && player.getRandom().nextFloat() < 0.12F) {
                    BlockState damaged = AnvilBlock.damage(state);
                    if (damaged == null) {
                        level.removeBlock(pos, false);
                        level.levelEvent(1029, pos, 0);
                    } else {
                        level.setBlock(pos, damaged, 2);
                        level.levelEvent(1030, pos, 0);
                    }
                    return;
                }
            }
            level.levelEvent(1030, pos, 0);
        });
    }
}
