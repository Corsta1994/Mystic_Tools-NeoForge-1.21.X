package net.corstagamingmods.mystictools.item.curios;

import net.corstagamingmods.mystictools.client.curios.CurioConfigScreenOpener;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.energy.IEnergyStorage;

import java.util.List;

public class DragonsWrathAmuletItem extends Item {

    public DragonsWrathAmuletItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private static CompoundTag readTag(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? data.copyTag() : new CompoundTag();
    }

    private static void writeTag(ItemStack stack, CompoundTag tag) {
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    // --- Configurable Settings ---
    public static double getConfiguredBonusHealth(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        double max = CuriosAndUtilityConfig.DRAGONS_WRATH_MAX_BONUS_HEALTH.get();
        double val = tag.contains("BonusHealth") ? tag.getDouble("BonusHealth") : Math.min(20.0D, max);
        return Math.max(2.0D, Math.min(max, val));
    }

    public static void cycleBonusHealth(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        double max = CuriosAndUtilityConfig.DRAGONS_WRATH_MAX_BONUS_HEALTH.get();
        double current = getConfiguredBonusHealth(stack);
        double next = current + 10.0D;
        if (next > max) next = 10.0D;
        tag.putDouble("BonusHealth", Math.min(max, next));
        writeTag(stack, tag);
    }

    public static boolean isShockwaveEnabled(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        return !tag.contains("Shockwave") || tag.getBoolean("Shockwave");
    }

    public static void toggleShockwave(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        tag.putBoolean("Shockwave", !isShockwaveEnabled(stack));
        writeTag(stack, tag);
    }

    public static boolean isFireImmuneEnabled(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        return !tag.contains("FireImmune") || tag.getBoolean("FireImmune");
    }

    public static void toggleFireImmune(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        tag.putBoolean("FireImmune", !isFireImmuneEnabled(stack));
        writeTag(stack, tag);
    }

    public static boolean isSoulShieldEnabled(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        return !tag.contains("SoulShield") || tag.getBoolean("SoulShield");
    }

    public static void toggleSoulShield(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        tag.putBoolean("SoulShield", !isSoulShieldEnabled(stack));
        writeTag(stack, tag);
    }

    // --- Energy Storage ---
    public static long getEnergyStored(ItemStack stack) {
        return readTag(stack).getLong("Energy");
    }

    public static long getMaxEnergyStored() {
        return CuriosAndUtilityConfig.DRAGONS_WRATH_CAPACITY.get();
    }

    public static void setEnergyStored(ItemStack stack, long energy) {
        CompoundTag tag = readTag(stack);
        long clamped = Math.max(0L, Math.min(getMaxEnergyStored(), energy));
        tag.putLong("Energy", clamped);
        writeTag(stack, tag);
    }

    public IEnergyStorage getEnergyCapability(ItemStack stack) {
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int toReceive, boolean simulate) {
                if (toReceive <= 0) return 0;
                long stored = DragonsWrathAmuletItem.getEnergyStored(stack);
                long max = DragonsWrathAmuletItem.getMaxEnergyStored();
                long maxIn = CuriosAndUtilityConfig.DRAGONS_WRATH_MAX_TRANSFER.get();
                long accepted = Math.min(max - stored, Math.min(maxIn, (long) toReceive));
                if (!simulate && accepted > 0L) {
                    DragonsWrathAmuletItem.setEnergyStored(stack, stored + accepted);
                }
                return (int) Math.min(Integer.MAX_VALUE, accepted);
            }

            @Override
            public int extractEnergy(int maxExtract, boolean simulate) {
                if (maxExtract <= 0) return 0;
                long stored = DragonsWrathAmuletItem.getEnergyStored(stack);
                long maxOut = CuriosAndUtilityConfig.DRAGONS_WRATH_MAX_TRANSFER.get();
                long extracted = Math.min(stored, Math.min(maxOut, (long) maxExtract));
                if (!simulate && extracted > 0L) {
                    DragonsWrathAmuletItem.setEnergyStored(stack, stored - extracted);
                }
                return (int) Math.min(Integer.MAX_VALUE, extracted);
            }

            @Override
            public int getEnergyStored() {
                return (int) Math.min(Integer.MAX_VALUE, DragonsWrathAmuletItem.getEnergyStored(stack));
            }

            @Override
            public int getMaxEnergyStored() {
                return (int) Math.min(Integer.MAX_VALUE, DragonsWrathAmuletItem.getMaxEnergyStored());
            }

            @Override
            public boolean canExtract() {
                return true;
            }

            @Override
            public boolean canReceive() {
                return true;
            }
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
        return 0xC026D3;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide()) {
            CurioConfigScreenOpener.openDragonsWrathScreen(hand);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        int hearts = (int) (getConfiguredBonusHealth(stack) / 2.0D);
        tooltip.add(Component.literal("Energy: " + String.format("%,d / %,d FE", getEnergyStored(stack), getMaxEnergyStored()))
                .withStyle(ChatFormatting.LIGHT_PURPLE));
        tooltip.add(Component.literal("Bonus Max Health: +" + hearts + " Hearts")
                .withStyle(ChatFormatting.RED));
        tooltip.add(Component.literal("Upgraded Passive Regeneration")
                .withStyle(ChatFormatting.LIGHT_PURPLE));
        tooltip.add(Component.literal("Dragon Shockwave: " + (isShockwaveEnabled(stack) ? "ON" : "OFF")
                        + " | Soul Shield: " + (isSoulShieldEnabled(stack) ? "ON" : "OFF"))
                .withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("Fire Immunity: " + (isFireImmuneEnabled(stack) ? "ON" : "OFF"))
                .withStyle(isFireImmuneEnabled(stack) ? ChatFormatting.GOLD : ChatFormatting.DARK_GRAY));
        tooltip.add(Component.literal("Right-click to customize | Shift + Right-click to equip").withStyle(ChatFormatting.YELLOW, ChatFormatting.ITALIC));
    }
}
