package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.corstagamingmods.mystictools.network.payloads.JukeboxRemotePayload;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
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
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class JukeboxRemoteItem extends Item {

    public static final String[] ACTION_LABELS = {"Play / Stop", "Previous Track", "Next Track", "Cycle Play Mode"};

    public JukeboxRemoteItem(Properties props) {
        super(props.stacksTo(1));
    }

    public static @Nullable BlockPos getBoundJukeboxPos(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return null;
        CompoundTag tag = data.copyTag();
        if (!tag.contains("JukeboxX")) return null;
        return new BlockPos(tag.getInt("JukeboxX"), tag.getInt("JukeboxY"), tag.getInt("JukeboxZ"));
    }

    public static void setBoundJukeboxPos(ItemStack stack, BlockPos pos) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putInt("JukeboxX", pos.getX());
        tag.putInt("JukeboxY", pos.getY());
        tag.putInt("JukeboxZ", pos.getZ());
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static int getSelectedAction(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? 0 : Mth.clamp(data.copyTag().getInt("RemoteAction"), 0, ACTION_LABELS.length - 1);
    }

    public static void cycleAction(ItemStack stack, Player player, boolean reverse) {
        int cur = getSelectedAction(stack);
        int next = (cur + (reverse ? -1 : 1) + ACTION_LABELS.length) % ACTION_LABELS.length;
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putInt("RemoteAction", next);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);

        player.displayClientMessage(
                Component.literal("Jukebox Remote: ").withStyle(ChatFormatting.LIGHT_PURPLE)
                        .append(Component.literal(ACTION_LABELS[next]).withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD)),
                true
        );
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        if (player != null && player.isShiftKeyDown() && level.getBlockEntity(pos) instanceof AutoJukeboxBlockEntity) {
            if (!level.isClientSide()) {
                setBoundJukeboxPos(context.getItemInHand(), pos);
                level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.8F, 1.3F);
                player.displayClientMessage(Component.literal("Bound Jukebox Remote to [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]!")
                        .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD), true);
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        BlockPos boundPos = getBoundJukeboxPos(stack);

        if (boundPos == null) {
            if (!level.isClientSide()) {
                player.displayClientMessage(Component.literal("Sneak + Right-Click an Auto Jukebox first to bind this remote!")
                        .withStyle(ChatFormatting.YELLOW), true);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                PacketDistributor.sendToServer(new JukeboxRemotePayload(boundPos, -1)); // Request live song info & open GUI
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            JukeboxRemotePayload.executeActionOnServer(serverPlayer, boundPos, getSelectedAction(stack));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        BlockPos pos = getBoundJukeboxPos(stack);
        if (pos == null) {
            tooltip.add(Component.literal("Unbound — Sneak + Right-Click an Auto Jukebox").withStyle(ChatFormatting.RED));
        } else {
            tooltip.add(Component.literal("Bound Jukebox: [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]").withStyle(ChatFormatting.GREEN));
            tooltip.add(Component.literal("Active Button: " + ACTION_LABELS[getSelectedAction(stack)]).withStyle(ChatFormatting.AQUA));
        }
        tooltip.add(Component.literal("Sneak + Scroll to switch button | Sneak + Right-Click Air for UI").withStyle(ChatFormatting.GRAY));
    }
}
