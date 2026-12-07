package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SoundLinkerItem extends Item {

    public SoundLinkerItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    public static void bindJukebox(ItemStack stack, ResourceKey<Level> dim, BlockPos pos) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putString("BoundJukeboxDim", dim.location().toString());
        tag.putInt("BoundJukeboxX", pos.getX());
        tag.putInt("BoundJukeboxY", pos.getY());
        tag.putInt("BoundJukeboxZ", pos.getZ());
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static boolean isBound(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.copyTag().contains("BoundJukeboxDim");
    }

    public static @Nullable BlockPos getBoundPos(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return null;
        CompoundTag tag = data.copyTag();
        if (!tag.contains("BoundJukeboxX")) return null;
        return new BlockPos(tag.getInt("BoundJukeboxX"), tag.getInt("BoundJukeboxY"), tag.getInt("BoundJukeboxZ"));
    }

    public static String getBoundDim(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? data.copyTag().getString("BoundJukeboxDim") : "";
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        if (level.getBlockEntity(pos) instanceof AutoJukeboxBlockEntity) {
            if (!level.isClientSide() && context.getPlayer() != null) {
                bindJukebox(context.getItemInHand(), level.dimension(), pos);
                level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.7F, 1.4F);
                context.getPlayer().displayClientMessage(
                        Component.literal("Sound Linker bound to Auto Jukebox at [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]")
                                .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD),
                        true
                );
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        return super.useOn(context);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.literal("Sneak + Right-Click an Auto Jukebox to bind").withStyle(ChatFormatting.GRAY));
        if (isBound(stack)) {
            BlockPos pos = getBoundPos(stack);
            if (Screen.hasShiftDown() && pos != null) {
                tooltip.add(Component.literal("Dimension: " + getBoundDim(stack)).withStyle(ChatFormatting.AQUA));
                tooltip.add(Component.literal("Coords: [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]").withStyle(ChatFormatting.GREEN));
            } else {
                tooltip.add(Component.literal("Bound to Auto Jukebox (Hold Shift for Coords)").withStyle(ChatFormatting.GREEN));
            }
        } else {
            tooltip.add(Component.literal("Unbound").withStyle(ChatFormatting.YELLOW));
        }
    }
}
