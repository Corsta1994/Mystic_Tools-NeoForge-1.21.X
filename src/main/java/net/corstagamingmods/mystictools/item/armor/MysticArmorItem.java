package net.corstagamingmods.mystictools.item.armor;

import net.corstagamingmods.mystictools.item.custom.IMysticConfigurableItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.energy.IEnergyStorage;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class MysticArmorItem extends ArmorItem implements IMysticConfigurableItem {

    public static final String KEY_ENERGY = "StoredFE";
    public static final String KEY_MODULES = "InstalledModules";
    public static final String KEY_HIDE_MODEL = "HideArmorModel";

    private final int tier; // 1 = Red-Steel, 2 = Mystic Steel, 3 = Mythic Mystic, 4 = Celestial
    private final LongSupplier baseCapacitySupplier;
    private final LongSupplier maxTransferSupplier;
    private final IntSupplier slotCountSupplier;

    public MysticArmorItem(Holder<ArmorMaterial> material, Type type, int tier,
                           LongSupplier baseCapacity, LongSupplier maxTransfer, IntSupplier slotCount,
                           Properties properties) {
        super(material, type, properties.stacksTo(1).fireResistant());
        this.tier = tier;
        this.baseCapacitySupplier = baseCapacity;
        this.maxTransferSupplier = maxTransfer;
        this.slotCountSupplier = slotCount;
    }

    public int getTier() {
        return tier;
    }

    public int getUpgradeSlotCount() {
        return Math.max(0, Math.min(8, slotCountSupplier.getAsInt()));
    }

    @Override
    public int getModuleSlotCount(ItemStack stack) {
        return getUpgradeSlotCount();
    }

    // --- Zero Durability Damage: Armor runs purely on FE ---
    @Override public boolean isDamageable(ItemStack stack) { return false; }
    @Override public boolean isBarVisible(ItemStack stack) { return true; }

    @Override
    public int getBarWidth(ItemStack stack) {
        long max = Math.max(1L, getMaxEnergy(stack));
        long cur = getStoredEnergy(stack);
        return (int) Math.round(13.0 * Math.min(1.0, (double) cur / max));
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return switch (tier) {
            case 4 -> 0xE879F9; // Celestial Magenta-Rainbow
            case 3 -> 0xC084FC; // Mythic Purple
            case 2 -> 0x38BDF8; // Mystic Cyan
            default -> 0xF87171; // Red-Steel Crimson
        };
    }

    // --- Energy Storage Helpers ---
    public long getMaxEnergy(ItemStack stack) {
        int capModules = countInstalledModule(stack, ArmorUpgradeItem.ModuleType.ENERGY_CAPACITY);
        long mult = 1L << Math.min(8, capModules); // Each Energy Capacity Module doubles piece capacity!
        return baseCapacitySupplier.getAsLong() * mult;
    }

    public long getMaxTransfer(ItemStack stack) {
        int capModules = countInstalledModule(stack, ArmorUpgradeItem.ModuleType.ENERGY_CAPACITY);
        long mult = 1L << Math.min(8, capModules);
        return maxTransferSupplier.getAsLong() * mult;
    }

    public static long getStoredEnergy(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? Math.max(0L, data.copyTag().getLong(KEY_ENERGY)) : 0L;
    }

    public static void setStoredEnergy(ItemStack stack, long fe) {
        long max = (stack.getItem() instanceof MysticArmorItem armor) ? armor.getMaxEnergy(stack) : Long.MAX_VALUE;
        long clamped = Math.max(0L, Math.min(max, fe));
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putLong(KEY_ENERGY, clamped);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static boolean hasPower(ItemStack stack) {
        return getStoredEnergy(stack) > 0L;
    }

    public static boolean consumeEnergy(ItemStack stack, long amount) {
        if (amount <= 0L) return true;
        long cur = getStoredEnergy(stack);
        if (cur < amount) return false;
        setStoredEnergy(stack, cur - amount);
        return true;
    }

    public IEnergyStorage createEnergyCapability(ItemStack stack) {
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int toReceive, boolean simulate) {
                if (toReceive <= 0) return 0;
                long cur = getStoredEnergy(stack);
                long max = getMaxEnergy(stack);
                long accepted = Math.min(toReceive, Math.min(getMaxTransfer(stack), max - cur));
                if (accepted > 0 && !simulate) {
                    setStoredEnergy(stack, cur + accepted);
                }
                return (int) Math.min(Integer.MAX_VALUE, accepted);
            }

            @Override
            public int extractEnergy(int toExtract, boolean simulate) {
                return 0; // Armor doesn't drain into external machines
            }

            @Override
            public int getEnergyStored() {
                return (int) Math.min(Integer.MAX_VALUE, MysticArmorItem.getStoredEnergy(stack));
            }

            @Override
            public int getMaxEnergyStored() {
                return (int) Math.min(Integer.MAX_VALUE, getMaxEnergy(stack));
            }

            @Override public boolean canExtract() { return false; }
            @Override public boolean canReceive() { return true; }
        };
    }

    // --- Elytra Flight Support when Elytra & FE Jet-Boost Module is Installed & Powered ---
    @Override
    public boolean canElytraFly(ItemStack stack, LivingEntity entity) {
        return hasPower(stack)
                && hasInstalledModule(stack, ArmorUpgradeItem.ModuleType.ELYTRA_JET_BOOST)
                && isModuleSettingEnabled(stack, "elytra_enabled", true);
    }

    @Override
    public boolean elytraFlightTick(ItemStack stack, LivingEntity entity, int flightTicks) {
        if (!entity.level().isClientSide() && flightTicks % 20 == 0) {
            consumeEnergy(stack, 50L);
        }
        return canElytraFly(stack, entity);
    }

    // --- Slotted Modules & Per-Piece Settings Persistence ---
    public static NonNullList<ItemStack> loadModules(ItemStack armorStack, HolderLookup.Provider registries) {
        int slots = (armorStack.getItem() instanceof MysticArmorItem a) ? a.getUpgradeSlotCount() : 6;
        NonNullList<ItemStack> list = NonNullList.withSize(slots, ItemStack.EMPTY);
        CustomData data = armorStack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return list;

        CompoundTag tag = data.copyTag();
        if (tag.contains(KEY_MODULES, Tag.TAG_LIST)) {
            ListTag listTag = tag.getList(KEY_MODULES, Tag.TAG_COMPOUND);
            for (int i = 0; i < Math.min(slots, listTag.size()); i++) {
                CompoundTag itemTag = listTag.getCompound(i);
                if (!itemTag.isEmpty()) {
                    list.set(i, ItemStack.parseOptional(registries, itemTag));
                }
            }
        }
        return list;
    }

    public static void saveModules(ItemStack armorStack, NonNullList<ItemStack> modules, HolderLookup.Provider registries) {
        CustomData existing = armorStack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        ListTag listTag = new ListTag();
        for (ItemStack module : modules) {
            if (!module.isEmpty()) {
                listTag.add(module.copyWithCount(1).save(registries, new CompoundTag()));
            } else {
                listTag.add(new CompoundTag());
            }
        }
        tag.put(KEY_MODULES, listTag);
        CustomData.set(DataComponents.CUSTOM_DATA, armorStack, tag);
    }

    public static boolean hasInstalledModule(ItemStack armorStack, ArmorUpgradeItem.ModuleType type) {
        return countInstalledModule(armorStack, type) > 0;
    }

    public static int countInstalledModule(ItemStack armorStack, ArmorUpgradeItem.ModuleType type) {
        CustomData data = armorStack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return 0;
        CompoundTag tag = data.copyTag();
        if (!tag.contains(KEY_MODULES, Tag.TAG_LIST)) return 0;

        int count = 0;
        ListTag listTag = tag.getList(KEY_MODULES, Tag.TAG_COMPOUND);
        for (int i = 0; i < listTag.size(); i++) {
            String itemId = listTag.getCompound(i).getString("id");
            if (itemId.endsWith("module_" + type.id)) {
                count++;
            }
        }
        return count;
    }

    public static boolean isModuleSettingEnabled(ItemStack stack, String key, boolean defVal) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || !data.copyTag().contains("Opt_" + key)) return defVal;
        return data.copyTag().getBoolean("Opt_" + key);
    }

    public static void setModuleSettingEnabled(ItemStack stack, String key, boolean val) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putBoolean("Opt_" + key, val);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static int getModuleSettingInt(ItemStack stack, String key, int defVal) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || !data.copyTag().contains("Int_" + key)) return defVal;
        return data.copyTag().getInt("Int_" + key);
    }
    public static void setModuleSettingInt(ItemStack stack, String key, int val) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putInt("Int_" + key, val);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }
    public static boolean isArmorModelHidden(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.copyTag().getBoolean(KEY_HIDE_MODEL);
    }
    public static void setArmorModelHidden(ItemStack stack, boolean hidden) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putBoolean(KEY_HIDE_MODEL, hidden);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }
    /** Transfers all slotted modules, Gear Hub settings, enchantments, custom name & FE when upgraded in the Infusion Altar! */
    public static ItemStack copyUpgradeDataFromCatalyst(ItemStack catalyst, ItemStack upgradedResult) {
        if (catalyst.isEmpty() || upgradedResult.isEmpty()) return upgradedResult;
        CustomData catData = catalyst.get(DataComponents.CUSTOM_DATA);
        if (catData != null) {
            CustomData.set(DataComponents.CUSTOM_DATA, upgradedResult, catData.copyTag());
        }
        var enchants = catalyst.get(DataComponents.ENCHANTMENTS);
        if (enchants != null && !enchants.isEmpty()) {
            upgradedResult.set(DataComponents.ENCHANTMENTS, enchants);
        }
        var customName = catalyst.get(DataComponents.CUSTOM_NAME);
        if (customName != null) {
            upgradedResult.set(DataComponents.CUSTOM_NAME, customName);
        }
        return upgradedResult;
    }
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        long cur = getStoredEnergy(stack);
        long max = getMaxEnergy(stack);
        tooltip.add(Component.literal(String.format("Energy: %,d / %,d FE", cur, max))
                .withStyle(cur > 0 ? ChatFormatting.AQUA : ChatFormatting.RED));
        if (cur <= 0L) {
            tooltip.add(Component.literal("DEPLETED — Recharge to restore protection & modules").withStyle(ChatFormatting.RED));
        } else if (tier == 4) {
            tooltip.add(Component.literal("Cosmic Invulnerability: Redirects damage to FE").withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD));
        }
        tooltip.add(Component.literal("Configure modules & visibility in Mystic Gear Hub").withStyle(ChatFormatting.DARK_GRAY));
    }
}