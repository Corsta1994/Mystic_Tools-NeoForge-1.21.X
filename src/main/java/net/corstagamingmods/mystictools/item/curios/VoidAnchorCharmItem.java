package net.corstagamingmods.mystictools.item.curios;

import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.energy.IEnergyStorage;

import java.util.List;

public class VoidAnchorCharmItem extends Item {

    public VoidAnchorCharmItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private static CompoundTag readTag(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? data.copyTag() : new CompoundTag();
    }

    private static void writeTag(ItemStack stack, CompoundTag tag) {
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static long getEnergyStored(ItemStack stack) {
        return readTag(stack).getLong("Energy");
    }

    public static long getMaxEnergyStored() {
        return CuriosAndUtilityConfig.VOID_ANCHOR_CAPACITY.get();
    }

    public static void setEnergyStored(ItemStack stack, long energy) {
        CompoundTag tag = readTag(stack);
        long clamped = Math.max(0L, Math.min(getMaxEnergyStored(), energy));
        tag.putLong("Energy", clamped);
        writeTag(stack, tag);
    }

    public static void saveSafePosition(ItemStack stack, String dimensionId, BlockPos pos) {
        CompoundTag tag = readTag(stack);
        tag.putString("SafeDim", dimensionId);
        tag.putInt("SafeX", pos.getX());
        tag.putInt("SafeY", pos.getY());
        tag.putInt("SafeZ", pos.getZ());
        writeTag(stack, tag);
    }

    public static BlockPos getSafePosition(ItemStack stack, String currentDimensionId) {
        CompoundTag tag = readTag(stack);
        if (!tag.contains("SafeDim") || !tag.getString("SafeDim").equals(currentDimensionId)) {
            return null;
        }
        return new BlockPos(tag.getInt("SafeX"), tag.getInt("SafeY"), tag.getInt("SafeZ"));
    }

    public IEnergyStorage getEnergyCapability(ItemStack stack) {
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int toReceive, boolean simulate) {
                if (toReceive <= 0) return 0;
                long stored = VoidAnchorCharmItem.getEnergyStored(stack);
                long max = VoidAnchorCharmItem.getMaxEnergyStored();
                long maxIn = CuriosAndUtilityConfig.VOID_ANCHOR_MAX_TRANSFER.get();
                long accepted = Math.min(max - stored, Math.min(maxIn, (long) toReceive));
                if (!simulate && accepted > 0L) {
                    VoidAnchorCharmItem.setEnergyStored(stack, stored + accepted);
                }
                return (int) Math.min(Integer.MAX_VALUE, accepted);
            }

            @Override
            public int extractEnergy(int maxExtract, boolean simulate) {
                if (maxExtract <= 0) return 0;
                long stored = VoidAnchorCharmItem.getEnergyStored(stack);
                long maxOut = CuriosAndUtilityConfig.VOID_ANCHOR_MAX_TRANSFER.get();
                long extracted = Math.min(stored, Math.min(maxOut, (long) maxExtract));
                if (!simulate && extracted > 0L) {
                    VoidAnchorCharmItem.setEnergyStored(stack, stored - extracted);
                }
                return (int) Math.min(Integer.MAX_VALUE, extracted);
            }

            @Override public int getEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, VoidAnchorCharmItem.getEnergyStored(stack)); }
            @Override public int getMaxEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, VoidAnchorCharmItem.getMaxEnergyStored()); }
            @Override public boolean canExtract() { return true; }
            @Override public boolean canReceive() { return true; }
        };
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        long max = Math.max(1L, getMaxEnergyStored());
        return (int) Math.round(13.0 * getEnergyStored(stack) / max);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0xA855F7;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Energy: " + String.format("%,d / %,d FE", getEnergyStored(stack), getMaxEnergyStored()))
                .withStyle(ChatFormatting.LIGHT_PURPLE));
        tooltip.add(Component.literal("Void Salvation: Teleports you out of the Void")
                .withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.literal("Cost: " + String.format("%,d FE", CuriosAndUtilityConfig.VOID_ANCHOR_RESCUE_FE_COST.get()) + " per rescue")
                .withStyle(ChatFormatting.GRAY));
    }
}
