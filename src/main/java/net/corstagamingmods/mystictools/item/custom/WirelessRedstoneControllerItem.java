package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.block.entity.machine.WirelessRedstoneBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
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

public class WirelessRedstoneControllerItem extends Item {

    public static final int MAX_CHANNELS = 8;

    public record ChannelEntry(String label, String frequency, boolean isPublic, boolean toggleMode, int pulseTicks) {}

    public WirelessRedstoneControllerItem(Properties props) {
        super(props.stacksTo(1));
    }

    public static List<ChannelEntry> getChannels(ItemStack stack) {
        List<ChannelEntry> list = new ArrayList<>(MAX_CHANNELS);
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag root = data != null ? data.copyTag() : new CompoundTag();
        ListTag nbtList = root.getList("Channels", Tag.TAG_COMPOUND);

        for (int i = 0; i != MAX_CHANNELS; i++) {
            if (i < nbtList.size()) {
                CompoundTag c = nbtList.getCompound(i);
                String label = c.getString("Label");
                String freq = c.getString("Freq");
                boolean pub = !c.contains("Public") || c.getBoolean("Public");
                boolean toggle = c.getBoolean("Toggle");
                int pulse = c.contains("PulseTicks") ? Mth.clamp(c.getInt("PulseTicks"), 1, 1200) : 10;
                list.add(new ChannelEntry(
                        label.isEmpty() ? ("Channel " + (i + 1)) : label,
                        freq.isEmpty() ? ("ch_" + (i + 1)) : freq,
                        pub, toggle, pulse
                ));
            } else {
                list.add(new ChannelEntry("Channel " + (i + 1), "ch_" + (i + 1), true, false, 10));
            }
        }
        return list;
    }

    public static void saveChannels(ItemStack stack, List<ChannelEntry> channels, int selectedIndex) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag root = existing != null ? existing.copyTag() : new CompoundTag();
        ListTag nbtList = new ListTag();
        for (int i = 0; i != MAX_CHANNELS; i++) {
            ChannelEntry e = i < channels.size()
                    ? channels.get(i)
                    : new ChannelEntry("Channel " + (i + 1), "ch_" + (i + 1), true, false, 10);
            CompoundTag c = new CompoundTag();
            c.putString("Label", e.label());
            c.putString("Freq", e.frequency());
            c.putBoolean("Public", e.isPublic());
            c.putBoolean("Toggle", e.toggleMode());
            c.putInt("PulseTicks", Mth.clamp(e.pulseTicks(), 1, 1200));
            nbtList.add(c);
        }
        root.put("Channels", nbtList);
        root.putInt("SelectedIndex", Mth.clamp(selectedIndex, 0, MAX_CHANNELS - 1));
        CustomData.set(DataComponents.CUSTOM_DATA, stack, root);
    }

    public static int getSelectedIndex(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? 0 : Mth.clamp(data.copyTag().getInt("SelectedIndex"), 0, MAX_CHANNELS - 1);
    }

    public static void cycleChannel(ItemStack stack, Player player, boolean reverse) {
        List<ChannelEntry> list = getChannels(stack);
        int cur = getSelectedIndex(stack);
        int next = (cur + (reverse ? -1 : 1) + MAX_CHANNELS) % MAX_CHANNELS;
        saveChannels(stack, list, next);
        ChannelEntry active = list.get(next);
        String modeDesc = active.toggleMode() ? "TOGGLE" : ("PULSE " + active.pulseTicks() + "t");
        player.displayClientMessage(
                Component.literal("[" + (next + 1) + "/8] ").withStyle(ChatFormatting.GOLD)
                        .append(Component.literal(active.label()).withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD))
                        .append(Component.literal(" (Freq: " + active.frequency() + " | " + modeDesc + ")").withStyle(ChatFormatting.GRAY)),
                true
        );
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                net.corstagamingmods.mystictools.screen.custom.WirelessControllerScreen.openClient(hand);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            int idx = getSelectedIndex(stack);
            ChannelEntry ch = getChannels(stack).get(idx);

            if (ch.toggleMode()) {
                boolean currentlyOn = WirelessRedstoneBlockEntity.isRemoteChannelLatched(ch.frequency(), ch.isPublic(), serverPlayer.getUUID());
                long nextState = currentlyOn ? 0L : Long.MAX_VALUE;
                WirelessRedstoneBlockEntity.triggerRemoteChannel(ch.frequency(), ch.isPublic(), serverPlayer.getUUID(), nextState);
                serverPlayer.displayClientMessage(
                        Component.literal(ch.label() + " (" + ch.frequency() + "): " + (currentlyOn ? "OFF" : "ON"))
                                .withStyle(currentlyOn ? ChatFormatting.RED : ChatFormatting.GREEN, ChatFormatting.BOLD),
                        true
                );
            } else {
                long expiry = level.getGameTime() + ch.pulseTicks();
                WirelessRedstoneBlockEntity.triggerRemoteChannel(ch.frequency(), ch.isPublic(), serverPlayer.getUUID(), expiry);
                serverPlayer.displayClientMessage(
                        Component.literal("Sent " + ch.pulseTicks() + "t pulse to '" + ch.label() + "' (Freq: " + ch.frequency() + ")")
                                .withStyle(ChatFormatting.AQUA),
                        true
                );
            }
            level.playSound(null, serverPlayer.blockPosition(), SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.PLAYERS, 0.6F, 1.4F);
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        int idx = getSelectedIndex(stack);
        ChannelEntry ch = getChannels(stack).get(idx);
        tooltip.add(Component.literal("Active [" + (idx + 1) + "/8]: " + ch.label() + " (Freq: " + ch.frequency() + ")")
                .withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.literal("Mode: " + (ch.toggleMode() ? "Toggle (Latch)" : ("Pulse (" + ch.pulseTicks() + " ticks)")))
                .withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.literal("Sneak + Scroll to switch | Sneak + Right-Click to configure")
                .withStyle(ChatFormatting.GRAY));
    }
}
