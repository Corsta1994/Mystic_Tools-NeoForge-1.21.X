package net.corstagamingmods.mystictools.item.tool;

import net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.item.custom.IMysticConfigurableItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.energy.IEnergyStorage;

import java.util.List;

public class MysticToolHelper {

    public interface IMysticPoweredTool extends IMysticConfigurableItem {
        int getToolTier();
        long getBaseCapacity();
        long getMaxTransfer();
        int getBaseUpgradeSlots();

        @Override
        default int getModuleSlotCount(ItemStack stack) {
            return getBaseUpgradeSlots();
        }
    }

    public static long getMaxEnergy(ItemStack stack) {
        if (!(stack.getItem() instanceof IMysticPoweredTool tool)) return 250_000L;
        int capModules = MysticArmorItem.countInstalledModule(stack, ArmorUpgradeItem.ModuleType.ENERGY_CAPACITY);
        long mult = 1L << Math.min(8, capModules);
        return tool.getBaseCapacity() * mult;
    }

    public static long getMaxTransfer(ItemStack stack) {
        if (!(stack.getItem() instanceof IMysticPoweredTool tool)) return 10_000L;
        int capModules = MysticArmorItem.countInstalledModule(stack, ArmorUpgradeItem.ModuleType.ENERGY_CAPACITY);
        long mult = 1L << Math.min(8, capModules);
        return tool.getMaxTransfer() * mult;
    }

    public static long getStoredEnergy(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? Math.max(0L, data.copyTag().getLong(MysticArmorItem.KEY_ENERGY)) : 0L;
    }

    public static void setStoredEnergy(ItemStack stack, long fe) {
        long max = Math.max(1L, getMaxEnergy(stack));
        long clamped = Math.max(0L, Math.min(max, fe));
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putLong(MysticArmorItem.KEY_ENERGY, clamped);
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

    public static IEnergyStorage createEnergyCapability(ItemStack stack) {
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

            @Override public int extractEnergy(int toExtract, boolean simulate) { return 0; }
            @Override public int getEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, MysticToolHelper.getStoredEnergy(stack)); }
            @Override public int getMaxEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, MysticToolHelper.getMaxEnergy(stack)); }
            @Override public boolean canExtract() { return false; }
            @Override public boolean canReceive() { return true; }
        };
    }

    public static NonNullList<ItemStack> loadModules(ItemStack toolStack, HolderLookup.Provider registries) {
        int slots = (toolStack.getItem() instanceof IMysticPoweredTool t) ? t.getBaseUpgradeSlots() : 6;
        NonNullList<ItemStack> list = NonNullList.withSize(slots, ItemStack.EMPTY);
        CustomData data = toolStack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return list;

        CompoundTag tag = data.copyTag();
        if (tag.contains(MysticArmorItem.KEY_MODULES, Tag.TAG_LIST)) {
            ListTag listTag = tag.getList(MysticArmorItem.KEY_MODULES, Tag.TAG_COMPOUND);
            for (int i = 0; i < Math.min(slots, listTag.size()); i++) {
                CompoundTag itemTag = listTag.getCompound(i);
                if (!itemTag.isEmpty()) {
                    list.set(i, ItemStack.parseOptional(registries, itemTag));
                }
            }
        }
        return list;
    }

    public static void saveModules(ItemStack toolStack, NonNullList<ItemStack> modules, HolderLookup.Provider registries) {
        CustomData existing = toolStack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        ListTag listTag = new ListTag();
        for (ItemStack module : modules) {
            if (!module.isEmpty()) {
                listTag.add(module.copyWithCount(1).save(registries, new CompoundTag()));
            } else {
                listTag.add(new CompoundTag());
            }
        }
        tag.put(MysticArmorItem.KEY_MODULES, listTag);
        CustomData.set(DataComponents.CUSTOM_DATA, toolStack, tag);
    }

    public static boolean hasModule(ItemStack toolStack, ToolUpgradeItem.ToolModuleType type) {
        return countModule(toolStack, type) > 0;
    }

    public static int countModule(ItemStack toolStack, ToolUpgradeItem.ToolModuleType type) {
        CustomData data = toolStack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return 0;
        CompoundTag tag = data.copyTag();
        if (!tag.contains(MysticArmorItem.KEY_MODULES, Tag.TAG_LIST)) return 0;

        int count = 0;
        ListTag listTag = tag.getList(MysticArmorItem.KEY_MODULES, Tag.TAG_COMPOUND);
        for (int i = 0; i < listTag.size(); i++) {
            if (listTag.getCompound(i).getString("id").endsWith("module_" + type.id)) {
                count++;
            }
        }
        return count;
    }

    public static int getBarWidth(ItemStack stack) {
        long max = Math.max(1L, getMaxEnergy(stack));
        long cur = getStoredEnergy(stack);
        return (int) Math.round(13.0 * Math.min(1.0, (double) cur / max));
    }

    public static int getBarColor(int tier) {
        return switch (tier) {
            case 4 -> 0xE879F9; // Celestial Magenta-Rainbow
            case 3 -> 0xC084FC; // Mythic Purple
            case 2 -> 0x38BDF8; // Mystic Cyan
            default -> 0xF87171; // Red-Steel Crimson
        };
    }

    public static void appendToolTooltip(ItemStack stack, int tier, List<Component> tooltip) {
        long cur = getStoredEnergy(stack);
        long max = getMaxEnergy(stack);
        tooltip.add(Component.literal(String.format("Energy: %,d / %,d FE", cur, max))
                .withStyle(cur > 0 ? ChatFormatting.AQUA : ChatFormatting.RED));
        if (cur <= 0L) {
            tooltip.add(Component.literal("DEPLETED — Recharge to restore full speed & modules").withStyle(ChatFormatting.RED));
        }
        tooltip.add(Component.literal("Configure modules & modes in Mystic Gear Hub").withStyle(ChatFormatting.DARK_GRAY));
    }
}
