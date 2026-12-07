package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MagneticAttractionRingItem extends Item {

    public enum AttractMode {
        BOTH("Items + XP"),
        ITEMS_ONLY("Items Only"),
        XP_ONLY("XP Only");

        public final String label;
        AttractMode(String label) { this.label = label; }
    }

    /** Hook for future Anti-Magnet / Demagnetizer Block (radius + whitelist/blacklist filter) */
    @FunctionalInterface
    public interface MagnetInhibitorHook {
        boolean isBlocked(Level level, BlockPos itemPos, ItemStack stack);
    }

    private static final List<MagnetInhibitorHook> INHIBITOR_HOOKS = new CopyOnWriteArrayList<>();

    public static void registerInhibitorHook(MagnetInhibitorHook hook) {
        INHIBITOR_HOOKS.add(hook);
    }

    public static boolean isBlockedByInhibitor(Level level, BlockPos itemPos, ItemStack stack) {
        for (MagnetInhibitorHook hook : INHIBITOR_HOOKS) {
            if (hook.isBlocked(level, itemPos, stack)) {
                return true;
            }
        }
        return false;
    }

    public MagneticAttractionRingItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private static CompoundTag readTag(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? data.copyTag() : new CompoundTag();
    }

    private static void writeTag(ItemStack stack, CompoundTag tag) {
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    // --- Configurable Attraction Mode & Ranges ---
    public static AttractMode getAttractMode(ItemStack stack) {
        int idx = readTag(stack).getInt("AttractMode");
        AttractMode[] vals = AttractMode.values();
        return vals[Math.max(0, Math.min(vals.length - 1, idx))];
    }

    public static void cycleAttractMode(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        int next = (getAttractMode(stack).ordinal() + 1) % AttractMode.values().length;
        tag.putInt("AttractMode", next);
        writeTag(stack, tag);
    }

    public static int getItemRange(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        int max = (int) Math.round(CuriosAndUtilityConfig.MAGNET_RING_RADIUS.get());
        int val = tag.contains("ItemRange") ? tag.getInt("ItemRange") : Math.min(10, max);
        return Math.max(1, Math.min(max, val));
    }

    public static void setItemRange(ItemStack stack, int range) {
        CompoundTag tag = readTag(stack);
        int max = (int) Math.round(CuriosAndUtilityConfig.MAGNET_RING_RADIUS.get());
        tag.putInt("ItemRange", Math.max(1, Math.min(max, range)));
        writeTag(stack, tag);
    }

    public static int getXpRange(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        int max = (int) Math.round(CuriosAndUtilityConfig.MAGNET_RING_RADIUS.get());
        int val = tag.contains("XpRange") ? tag.getInt("XpRange") : Math.min(10, max);
        return Math.max(1, Math.min(max, val));
    }

    public static void setXpRange(ItemStack stack, int range) {
        CompoundTag tag = readTag(stack);
        int max = (int) Math.round(CuriosAndUtilityConfig.MAGNET_RING_RADIUS.get());
        tag.putInt("XpRange", Math.max(1, Math.min(max, range)));
        writeTag(stack, tag);
    }

    // --- Whitelist / Blacklist & Filter Expansion Upgrades (9 -> 18 -> 27 slots) ---
    public static boolean isWhitelist(ItemStack stack) {
        return readTag(stack).getBoolean("Whitelist");
    }

    public static void toggleWhitelist(ItemStack stack) {
        CompoundTag tag = readTag(stack);
        tag.putBoolean("Whitelist", !isWhitelist(stack));
        writeTag(stack, tag);
    }

    public static int getExpansionUpgradeCount(ItemStack stack) {
        return Math.max(0, Math.min(2, readTag(stack).getInt("ExpansionCount")));
    }

    public static void setExpansionUpgradeCount(ItemStack stack, int count) {
        CompoundTag tag = readTag(stack);
        tag.putInt("ExpansionCount", Math.max(0, Math.min(2, count)));
        writeTag(stack, tag);
    }

    public static int getUnlockedFilterSlots(ItemStack stack) {
        return 9 + (getExpansionUpgradeCount(stack) * 9); // 9 base, 18 with 1 expansion, 27 with 2 expansions
    }

    public static List<ItemStack> getFilterItems(ItemStack magnetStack, HolderLookup.Provider registries) {
        int slots = getUnlockedFilterSlots(magnetStack);
        List<ItemStack> list = new ArrayList<>(slots);
        for (int i = 0; i < slots; i++) list.add(ItemStack.EMPTY);

        CompoundTag tag = readTag(magnetStack);
        if (tag.contains("FilterList", Tag.TAG_LIST)) {
            ListTag nbtList = tag.getList("FilterList", Tag.TAG_COMPOUND);
            for (int i = 0; i < Math.min(slots, nbtList.size()); i++) {
                CompoundTag itemTag = nbtList.getCompound(i);
                if (!itemTag.isEmpty()) {
                    list.set(i, ItemStack.parseOptional(registries, itemTag));
                }
            }
        }
        return list;
    }

    public static void saveFilterItems(ItemStack magnetStack, List<ItemStack> items, HolderLookup.Provider registries) {
        CompoundTag tag = readTag(magnetStack);
        ListTag nbtList = new ListTag();
        for (ItemStack s : items) {
            if (s.isEmpty()) {
                nbtList.add(new CompoundTag());
            } else {
                nbtList.add(s.copyWithCount(1).save(registries, new CompoundTag()));
            }
        }
        tag.put("FilterList", nbtList);
        writeTag(magnetStack, tag);
    }

    public static boolean matchesFilter(ItemStack magnetStack, ItemStack candidate, HolderLookup.Provider registries) {
        List<ItemStack> filters = getFilterItems(magnetStack, registries);
        boolean anyFilterConfigured = false;
        boolean matched = false;
        for (ItemStack f : filters) {
            if (!f.isEmpty()) {
                anyFilterConfigured = true;
                if (ItemStack.isSameItem(f, candidate)) {
                    matched = true;
                    break;
                }
            }
        }
        boolean whitelist = isWhitelist(magnetStack);
        if (!anyFilterConfigured) {
            return !whitelist; // Empty blacklist pulls everything; empty whitelist pulls nothing
        }
        return whitelist ? matched : !matched;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide() && !player.isShiftKeyDown() && player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new net.minecraft.world.SimpleMenuProvider(
                    (id, inv, p) -> new net.corstagamingmods.mystictools.screen.custom.MagnetRingMenu(id, inv, hand),
                    Component.literal("Magnetic Attraction Ring")
            ), buf -> buf.writeVarInt(hand == InteractionHand.OFF_HAND ? 1 : 0));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }



    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Mode: " + getAttractMode(stack).label)
                .withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.literal("Item Range: " + getItemRange(stack) + "m | XP Range: " + getXpRange(stack) + "m")
                .withStyle(ChatFormatting.GREEN));
        tooltip.add(Component.literal("Filter: " + (isWhitelist(stack) ? "Whitelist" : "Blacklist")
                        + " (" + getUnlockedFilterSlots(stack) + " slots)")
                .withStyle(ChatFormatting.LIGHT_PURPLE));
        tooltip.add(Component.literal("Sneak + Right-click to cycle mode (Sneak pauses pull)")
                .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}