package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.energy.IEnergyStorage;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class MysticTomeItem extends Item {

    public static final int TOTAL_SLOTS = 18;

    private final int tier; // 1 = Mystic, 2 = Mythic, 3 = Celestial
    private final LongSupplier maxCapacity;
    private final LongSupplier maxReceive;
    private final IntSupplier scanRange;

    public MysticTomeItem(int tier, LongSupplier maxCapacity, LongSupplier maxReceive, IntSupplier scanRange, Properties props) {
        super(props.stacksTo(1));
        this.tier = tier;
        this.maxCapacity = maxCapacity;
        this.maxReceive = maxReceive;
        this.scanRange = scanRange;
    }

    public int getTier() { return tier; }
    public int getUnlockedSlots() { return tier == 1 ? 9 : 18; }
    public long getMaxCapacity() { return maxCapacity.getAsLong(); }
    public long getMaxReceive() { return maxReceive.getAsLong(); }
    public int getScanRange() { return scanRange.getAsInt(); }

    public static long getEnergy(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? 0L : data.copyTag().getLong("Energy");
    }

    public static void setEnergy(ItemStack stack, long energy) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putLong("Energy", Math.max(0L, energy));
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static boolean isMasterEnabled(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null || !data.copyTag().contains("MasterEnabled") || data.copyTag().getBoolean("MasterEnabled");
    }

    public static void setMasterEnabled(ItemStack stack, boolean enabled) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putBoolean("MasterEnabled", enabled);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static boolean isSlotEnabled(ItemStack stack, int slot) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return true;
        int mask = data.copyTag().contains("SlotMask") ? data.copyTag().getInt("SlotMask") : 0x3FFFF;
        return ((mask >> slot) & 1) == 1;
    }

    public static void toggleSlotEnabled(ItemStack stack, int slot) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        int mask = tag.contains("SlotMask") ? tag.getInt("SlotMask") : 0x3FFFF;
        mask ^= (1 << slot);
        tag.putInt("SlotMask", mask);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    // Celestial Tome Page 2 Ability Toggles & Celestial Page Count
    public static int getCelestialPages(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? 0 : Math.min(CuriosAndUtilityConfig.CELESTIAL_MAX_PAGES.get(), data.copyTag().getInt("CelestialPages"));
    }

    public static void setCelestialPages(ItemStack stack, int count) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putInt("CelestialPages", Math.max(0, Math.min(CuriosAndUtilityConfig.CELESTIAL_MAX_PAGES.get(), count)));
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static boolean getAbilityFlag(ItemStack stack, String key, boolean defaultVal) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || !data.copyTag().contains(key)) return defaultVal;
        return data.copyTag().getBoolean(key);
    }

    public static void toggleAbilityFlag(ItemStack stack, String key, boolean defaultVal) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putBoolean(key, !getAbilityFlag(stack, key, defaultVal));
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static int getEffectiveFortuneLevel(ItemStack stack) {
        if (!(stack.getItem() instanceof MysticTomeItem tome) || tome.getTier() < 3) return 0;
        if (!getAbilityFlag(stack, "AbilityFortune", true)) return 0;
        return CuriosAndUtilityConfig.CELESTIAL_BASE_FORTUNE.get() + (getCelestialPages(stack) * CuriosAndUtilityConfig.CELESTIAL_FORTUNE_PER_PAGE.get());
    }

    public static NonNullList<ItemStack> loadContents(ItemStack tomeStack, net.minecraft.core.HolderLookup.Provider registries) {
        NonNullList<ItemStack> items = NonNullList.withSize(TOTAL_SLOTS, ItemStack.EMPTY);
        CustomData data = tomeStack.get(DataComponents.CUSTOM_DATA);
        if (data != null && data.copyTag().contains("Items")) {
            ContainerHelper.loadAllItems(data.copyTag().getCompound("Items"), items, registries);
        }
        return items;
    }

    public static void saveContents(ItemStack tomeStack, NonNullList<ItemStack> items, net.minecraft.core.HolderLookup.Provider registries) {
        CustomData existing = tomeStack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        CompoundTag invTag = new CompoundTag();
        ContainerHelper.saveAllItems(invTag, items, registries);
        tag.put("Items", invTag);
        CustomData.set(DataComponents.CUSTOM_DATA, tomeStack, tag);
    }

    public boolean canAcceptItem(int slot, ItemStack candidate) {
        if (slot < 0 || slot >= getUnlockedSlots() || candidate.isEmpty()) return false;
        if (candidate.getItem() instanceof BlockItem) return true;
        if (tier >= 2 && (candidate.getItem() instanceof PotionItem || candidate.has(DataComponents.POTION_CONTENTS))) {
            return true;
        }
        return false;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Sneak + Right-Click -> Open Tome UI
        if (player.isShiftKeyDown()) {
            if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
                openTomeMenu(serverPlayer, stack, hand == InteractionHand.MAIN_HAND ? 0 : 1);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        // Normal Right-Click -> Master Toggle ON/OFF
        if (!level.isClientSide()) {
            boolean next = !isMasterEnabled(stack);
            setMasterEnabled(stack, next);
            level.playSound(null, player.blockPosition(), SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 0.6F, next ? 1.4F : 0.8F);
            player.displayClientMessage(
                    Component.literal(stack.getHoverName().getString() + ": ")
                            .withStyle(ChatFormatting.LIGHT_PURPLE)
                            .append(Component.literal(next ? "ENABLED" : "DISABLED")
                                    .withStyle(next ? ChatFormatting.GREEN : ChatFormatting.RED, ChatFormatting.BOLD)),
                    true
            );
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public static void openTomeMenu(ServerPlayer player, ItemStack tomeStack, int sourceSlotType) {
        player.openMenu(
                new SimpleMenuProvider(
                        (id, inv, p) -> new net.corstagamingmods.mystictools.screen.custom.TomeMenu(id, inv, tomeStack, sourceSlotType),
                        tomeStack.getHoverName()
                ),
                buf -> buf.writeVarInt(sourceSlotType)
        );
    }

    @Override
    public boolean isBarVisible(ItemStack stack) { return true; }

    @Override
    public int getBarWidth(ItemStack stack) {
        return (int) Math.round(13.0 * Math.min(1.0, (double) getEnergy(stack) / Math.max(1L, getMaxCapacity())));
    }

    @Override
    public int getBarColor(ItemStack stack) { return 0xE879F9; }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        boolean active = isMasterEnabled(stack);
        tooltip.add(Component.literal("Status: " + (active ? "ACTIVE" : "DISABLED"))
                .withStyle(active ? ChatFormatting.GREEN : ChatFormatting.RED));
        tooltip.add(Component.literal(String.format("Energy: %,d / %,d FE", getEnergy(stack), getMaxCapacity()))
                .withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.literal("Ore Sight Range: " + getScanRange() + " blocks (" + getUnlockedSlots() + " slots)")
                .withStyle(ChatFormatting.GOLD));
        if (tier >= 2) {
            tooltip.add(Component.literal("Potion Infusion: Enabled" + (tier >= 3 ? " (+1 Amplifier)" : ""))
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
        }
        if (tier >= 3) {
            int pages = getCelestialPages(stack);
            int fortune = getEffectiveFortuneLevel(stack);
            tooltip.add(Component.literal("Celestial Pages: " + pages + "/" + CuriosAndUtilityConfig.CELESTIAL_MAX_PAGES.get() + " (Fortune " + fortune + ")")
                    .withStyle(ChatFormatting.YELLOW));
        }
        tooltip.add(Component.literal("Right-Click to Toggle | Sneak + Right-Click or Keybind to Open")
                .withStyle(ChatFormatting.GRAY));
    }
    public static IEnergyStorage getItemEnergy(ItemStack stack) {
        if (!(stack.getItem() instanceof MysticTomeItem tome)) return null;
        return new IEnergyStorage() {
            @Override public int receiveEnergy(int maxReceive, boolean simulate) {
                long cur = getEnergy(stack);
                long max = tome.getMaxCapacity();
                int accepted = (int) Math.min(Math.min(maxReceive, tome.getMaxReceive()), Math.max(0L, max - cur));
                if (!simulate && accepted > 0) setEnergy(stack, cur + accepted);
                return accepted;
            }
            @Override public int extractEnergy(int maxExtract, boolean simulate) { return 0; }
            @Override public int getEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, getEnergy(stack)); }
            @Override public int getMaxEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, tome.getMaxCapacity()); }
            @Override public boolean canExtract() { return false; }
            @Override public boolean canReceive() { return true; }
        };
    }
}