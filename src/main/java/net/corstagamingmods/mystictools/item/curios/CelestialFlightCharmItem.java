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

public class CelestialFlightCharmItem extends Item {

    public static final float[] FLIGHT_SPEED_PRESETS = {0.05F, 0.075F, 0.10F, 0.135F};
    public static final String[] FLIGHT_SPEED_LABELS = {"1.0x (Standard)", "1.5x (Swift)", "2.0x (Ascended)", "2.7x (Mach)"};

    public CelestialFlightCharmItem(Properties properties) {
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
    public static int getSpeedIndex(ItemStack stack) {
        int idx = readTag(stack).getInt("FlightSpeedIdx");
        return Math.max(0, Math.min(FLIGHT_SPEED_PRESETS.length - 1, idx));
    }

    public static void cycleSpeedIndex(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        int next = (getSpeedIndex(stack) + 1) % FLIGHT_SPEED_PRESETS.length;
        tag.putInt("FlightSpeedIdx", next);
        writeTag(stack, tag);
    }

    public static boolean isNoMiningPenalty(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        return !tag.contains("NoMiningPenalty") || tag.getBoolean("NoMiningPenalty");
    }

    public static void toggleNoMiningPenalty(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        tag.putBoolean("NoMiningPenalty", !isNoMiningPenalty(stack));
        writeTag(stack, tag);
    }

    public static boolean isHoverBrake(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        return !tag.contains("HoverBrake") || tag.getBoolean("HoverBrake");
    }

    public static void toggleHoverBrake(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        tag.putBoolean("HoverBrake", !isHoverBrake(stack));
        writeTag(stack, tag);
    }

    public static boolean isNightVision(ItemStack stack) {
        return readTag(stack).getBoolean("NightVision");
    }

    public static void toggleNightVision(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        tag.putBoolean("NightVision", !isNightVision(stack));
        writeTag(stack, tag);
    }

    // --- Energy Storage ---
    public static long getEnergyStored(ItemStack stack) {
        return readTag(stack).getLong("Energy");
    }

    public static long getMaxEnergyStored() {
        return CuriosAndUtilityConfig.CELESTIAL_CHARM_CAPACITY.get();
    }

    public static void setEnergyStored(ItemStack stack, long energy) {
        CompoundTag tag = readTag(stack);
        long clamped = Math.max(0L, Math.min(getMaxEnergyStored(), energy));
        tag.putLong("Energy", clamped);
        writeTag(stack, tag);
    }

    public static boolean isPowered(Player player, ItemStack stack) {
        if (player.isCreative() || player.isSpectator()) return true;
        int baseDrain = CuriosAndUtilityConfig.CELESTIAL_CHARM_FLIGHT_FE_PER_TICK.get();
        return getEnergyStored(stack) >= Math.max(1, baseDrain);
    }

    public IEnergyStorage getEnergyCapability(ItemStack stack) {
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int toReceive, boolean simulate) {
                if (toReceive <= 0) return 0;
                long stored = CelestialFlightCharmItem.getEnergyStored(stack);
                long max = CelestialFlightCharmItem.getMaxEnergyStored();
                long maxIn = CuriosAndUtilityConfig.CELESTIAL_CHARM_MAX_TRANSFER.get();
                long accepted = Math.min(max - stored, Math.min(maxIn, (long) toReceive));
                if (!simulate && accepted > 0L) {
                    CelestialFlightCharmItem.setEnergyStored(stack, stored + accepted);
                }
                return (int) Math.min(Integer.MAX_VALUE, accepted);
            }

            @Override
            public int extractEnergy(int maxExtract, boolean simulate) {
                if (maxExtract <= 0) return 0;
                long stored = CelestialFlightCharmItem.getEnergyStored(stack);
                long maxOut = CuriosAndUtilityConfig.CELESTIAL_CHARM_MAX_TRANSFER.get();
                long extracted = Math.min(stored, Math.min(maxOut, (long) maxExtract));
                if (!simulate && extracted > 0L) {
                    CelestialFlightCharmItem.setEnergyStored(stack, stored - extracted);
                }
                return (int) Math.min(Integer.MAX_VALUE, extracted);
            }

            @Override
            public int getEnergyStored() {
                return (int) Math.min(Integer.MAX_VALUE, CelestialFlightCharmItem.getEnergyStored(stack));
            }

            @Override
            public int getMaxEnergyStored() {
                return (int) Math.min(Integer.MAX_VALUE, CelestialFlightCharmItem.getMaxEnergyStored());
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
        return 0x38BDF8;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide()) {
            CurioConfigScreenOpener.openFlightCharmScreen(hand);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Energy: " + String.format("%,d / %,d FE", getEnergyStored(stack), getMaxEnergyStored()))
                .withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.literal("Flight Speed: " + FLIGHT_SPEED_LABELS[getSpeedIndex(stack)])
                .withStyle(ChatFormatting.LIGHT_PURPLE));
        tooltip.add(Component.literal("Zero Aerial Mining Penalty: " + (isNoMiningPenalty(stack) ? "ON" : "OFF"))
                .withStyle(isNoMiningPenalty(stack) ? ChatFormatting.GREEN : ChatFormatting.DARK_GRAY));
        tooltip.add(Component.literal("Hover Brake: " + (isHoverBrake(stack) ? "ON" : "OFF") + " | Night Vision: " + (isNightVision(stack) ? "ON" : "OFF"))
                .withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("Right-click to customize | Shift + Right-click to equip").withStyle(ChatFormatting.YELLOW, ChatFormatting.ITALIC));
    }
}
