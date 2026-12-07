package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.block.custom.MiningTeleporterBlock;
import net.corstagamingmods.mystictools.block.custom.TeleporterPadBlock;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.energy.IEnergyStorage;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class WarpLinkerItem extends Item {

    public record WarpEntry(String name, String dim, int x, int y, int z) {}

    private final int tier;
    private final LongSupplier maxCapacity;
    private final LongSupplier maxReceive;
    private final IntSupplier maxPads;

    public WarpLinkerItem(int tier, LongSupplier maxCapacity, LongSupplier maxReceive, IntSupplier maxPads, Properties props) {
        super(props.stacksTo(1));
        this.tier = tier;
        this.maxCapacity = maxCapacity;
        this.maxReceive = maxReceive;
        this.maxPads = maxPads;
    }

    public int getTier() { return tier; }
    public long getMaxCapacity() { return maxCapacity.getAsLong(); }
    public long getMaxReceive() { return maxReceive.getAsLong(); }
    public int getMaxPads() { return maxPads.getAsInt(); }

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

    public static List<WarpEntry> getEntries(ItemStack stack) {
        List<WarpEntry> list = new ArrayList<>();
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return list;
        ListTag nbtList = data.copyTag().getList("WarpEntries", Tag.TAG_COMPOUND);
        for (int i = 0; i != nbtList.size(); i++) {
            CompoundTag e = nbtList.getCompound(i);
            list.add(new WarpEntry(e.getString("Name"), e.getString("Dim"), e.getInt("X"), e.getInt("Y"), e.getInt("Z")));
        }
        return list;
    }

    public static void saveEntries(ItemStack stack, List<WarpEntry> entries, int selectedIndex) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        ListTag nbtList = new ListTag();
        for (WarpEntry w : entries) {
            CompoundTag e = new CompoundTag();
            e.putString("Name", w.name());
            e.putString("Dim", w.dim());
            e.putInt("X", w.x());
            e.putInt("Y", w.y());
            e.putInt("Z", w.z());
            nbtList.add(e);
        }
        tag.put("WarpEntries", nbtList);
        int clamped = entries.isEmpty() ? 0 : Mth.clamp(selectedIndex, 0, entries.size() - 1);
        tag.putInt("SelectedIndex", clamped);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static int getSelectedIndex(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return 0;
        List<WarpEntry> entries = getEntries(stack);
        if (entries.isEmpty()) return 0;
        return Mth.clamp(data.copyTag().getInt("SelectedIndex"), 0, entries.size() - 1);
    }

    public static void cycleDestination(ItemStack stack, Player player, boolean reverse) {
        List<WarpEntry> entries = getEntries(stack);
        if (entries.isEmpty()) {
            player.displayClientMessage(Component.literal("No Teleporter Pads bound to this Warp Linker.")
                    .withStyle(ChatFormatting.YELLOW), true);
            return;
        }
        int cur = getSelectedIndex(stack);
        int next = (cur + (reverse ? -1 : 1) + entries.size()) % entries.size();
        saveEntries(stack, entries, next);
        WarpEntry active = entries.get(next);
        player.displayClientMessage(
                Component.literal("[" + (next + 1) + "/" + entries.size() + "] ")
                        .withStyle(ChatFormatting.GOLD)
                        .append(Component.literal(active.name()).withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD))
                        .append(Component.literal(" (" + active.x() + ", " + active.y() + ", " + active.z() + ")").withStyle(ChatFormatting.GRAY)),
                true
        );
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;

        Block block = level.getBlockState(pos).getBlock();
        if (player.isShiftKeyDown() && (block instanceof TeleporterPadBlock || block instanceof MiningTeleporterBlock)) {
            if (!level.isClientSide()) {
                ItemStack stack = context.getItemInHand();
                List<WarpEntry> entries = getEntries(stack);
                String dimStr = level.dimension().location().toString();

                // Check if already bound
                for (int i = 0; i != entries.size(); i++) {
                    WarpEntry e = entries.get(i);
                    if (e.dim().equals(dimStr) && e.x() == pos.getX() && e.y() == pos.getY() && e.z() == pos.getZ()) {
                        saveEntries(stack, entries, i);
                        player.displayClientMessage(Component.literal("Selected existing bound pad: " + e.name())
                                .withStyle(ChatFormatting.AQUA), true);
                        return InteractionResult.CONSUME;
                    }
                }

                if (entries.size() >= getMaxPads()) {
                    player.displayClientMessage(Component.literal("Warp Linker is full (" + getMaxPads() + "/" + getMaxPads() + " pads)! Remove one in the UI.")
                            .withStyle(ChatFormatting.RED), true);
                    return InteractionResult.CONSUME;
                }

                String defaultName = (block instanceof MiningTeleporterBlock ? "Mining Portal #" : "Warp Pad #") + (entries.size() + 1);
                entries.add(new WarpEntry(defaultName, dimStr, pos.getX(), pos.getY(), pos.getZ()));
                saveEntries(stack, entries, entries.size() - 1);
                level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.8F, 1.3F);
                player.displayClientMessage(Component.literal("Bound '" + defaultName + "' [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]!")
                        .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD), true);
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);

        // Sneak + Right-Click Air -> Open Warp Linker Manager GUI on Client
        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                net.corstagamingmods.mystictools.screen.custom.WarpLinkerScreen.openClient(usedHand);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        // Normal Right-Click -> Teleport to Selected Destination
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            teleportToIndex(serverPlayer, stack, getSelectedIndex(stack));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public static void teleportToIndex(ServerPlayer player, ItemStack stack, int index) {
        List<WarpEntry> entries = getEntries(stack);
        if (entries.isEmpty() || index < 0 || index >= entries.size()) {
            player.displayClientMessage(Component.literal("No destination selected! Sneak + Right-Click a Teleporter Pad to bind.")
                    .withStyle(ChatFormatting.YELLOW), true);
            return;
        }

        WarpEntry target = entries.get(index);
        ResourceKey<Level> dimKey = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse(target.dim()));
        ServerLevel destLevel = player.server.getLevel(dimKey);
        if (destLevel == null) {
            player.displayClientMessage(Component.literal("Target dimension '" + target.dim() + "' is unavailable.")
                    .withStyle(ChatFormatting.RED), true);
            return;
        }
        boolean crossDim = destLevel.dimension() != player.level().dimension();
        long feCost = crossDim ? CuriosAndUtilityConfig.WARP_FE_CROSS_DIM.get() : CuriosAndUtilityConfig.WARP_FE_SAME_DIM.get();
        long stored = getEnergy(stack);
        if (stored < feCost && !player.isCreative()) {
            player.displayClientMessage(Component.literal(String.format("Insufficient FE! Need %,d FE (Stored: %,d FE).", feCost, stored))
                    .withStyle(ChatFormatting.RED), true);
            return;
        }
        BlockPos padPos = new BlockPos(target.x(), target.y(), target.z());
        destLevel.getChunk(padPos.getX() >> 4, padPos.getZ() >> 4);
        Block padBlock = destLevel.getBlockState(padPos).getBlock();
        if (!(padBlock instanceof TeleporterPadBlock) && !(padBlock instanceof MiningTeleporterBlock)) {
            player.displayClientMessage(Component.literal("Teleporter Pad at '" + target.name() + "' is missing or destroyed!")
                    .withStyle(ChatFormatting.RED), true);
            return;
        }
        if (!player.isCreative() && feCost > 0) {
            setEnergy(stack, stored - feCost);
        }
        player.teleportTo(destLevel, target.x() + 0.5, target.y() + 0.3, target.z() + 0.5, player.getYRot(), player.getXRot());
        destLevel.playSound(null, padPos, SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.2F);
        player.displayClientMessage(Component.literal("Warped to '" + target.name() + "'!")
                .withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD), true);
    }
    @Override
    public boolean isBarVisible(ItemStack stack) {
        return getMaxCapacity() > 0;
    }
    @Override
    public int getBarWidth(ItemStack stack) {
        return (int) Math.round(13.0 * Math.min(1.0, (double) getEnergy(stack) / Math.max(1L, getMaxCapacity())));
    }
    @Override
    public int getBarColor(ItemStack stack) {
        return 0x38BDF8;
    }
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List tooltip, TooltipFlag flag) {
        List entries = getEntries(stack);
        tooltip.add(Component.literal(String.format("Energy: %,d / %,d FE", getEnergy(stack), getMaxCapacity()))
                .withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.literal("Bound Pads: " + entries.size() + " / " + getMaxPads())
                .withStyle(ChatFormatting.GOLD));
        if (!entries.isEmpty()) {
            WarpEntry active = (WarpEntry) entries.get(getSelectedIndex(stack));
            tooltip.add(Component.literal("Selected: " + active.name() + " [" + active.x() + ", " + active.y() + ", " + active.z() + "]")
                    .withStyle(ChatFormatting.GREEN));
        }
        tooltip.add(Component.literal("Sneak + Right-Click Pad to bind | Sneak + Scroll to cycle")
                .withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("Sneak + Right-Click Air to manage/rename destinations")
                .withStyle(ChatFormatting.DARK_GRAY));
    }
    public static IEnergyStorage getItemEnergy(ItemStack stack) {
        if (!(stack.getItem() instanceof WarpLinkerItem linker)) return null;
        return new IEnergyStorage() {
            @Override public int receiveEnergy(int maxReceive, boolean simulate) {
                long cur = getEnergy(stack);
                long max = linker.getMaxCapacity();
                int accepted = (int) Math.min(Math.min(maxReceive, linker.getMaxReceive()), Math.max(0L, max - cur));
                if (!simulate && accepted > 0) setEnergy(stack, cur + accepted);
                return accepted;
            }
            @Override public int extractEnergy(int maxExtract, boolean simulate) { return 0; }
            @Override public int getEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, getEnergy(stack)); }
            @Override public int getMaxEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, linker.getMaxCapacity()); }
            @Override public boolean canExtract() { return false; }
            @Override public boolean canReceive() { return true; }
        };
    }
}