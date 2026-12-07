package net.corstagamingmods.mystictools.compat.draconic;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.crystal.EnergyCrystalBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class DraconicCrystalCompat {

    public static boolean isLoaded() {
        return ModList.get().isLoaded("draconicevolution");
    }

    public static boolean isDraconicCrystal(@Nullable BlockEntity be) {
        if (!isLoaded() || be == null) return false;
        return DraconicCrystalHandler.isCrystal(be);
    }

    public static long transferWithDraconicCrystal(BlockEntity be, long amount, boolean pushToDraconic) {
        if (!isLoaded() || be == null || amount <= 0L) return 0L;
        return DraconicCrystalHandler.transfer(be, amount, pushToDraconic);
    }

    public static boolean tryLinkDraconicCrystals(Level level, BlockPos sourceCrystalPos, BlockPos targetPos, Direction face, Player player) {
        if (!isLoaded()) return false;
        return DraconicCrystalHandler.linkCrystals(level, sourceCrystalPos, targetPos, face, player);
    }

    private static @Nullable BlockPos extractDraconicBinderTarget(ItemStack binderStack) {
        for (TypedDataComponent<?> comp : binderStack.getComponents()) {
            ResourceLocation compId = BuiltInRegistries.DATA_COMPONENT_TYPE.getKey(comp.type());
            if (compId == null || !compId.getNamespace().equals("draconicevolution")) continue;
            Object val = comp.value();
            if (val == null) continue;

            try {
                for (Method m : val.getClass().getMethods()) {
                    if (m.getParameterCount() == 0 && m.getReturnType() == BlockPos.class) {
                        BlockPos pos = (BlockPos) m.invoke(val);
                        if (pos != null) return pos;
                    }
                }
                for (Field f : val.getClass().getDeclaredFields()) {
                    f.setAccessible(true);
                    Object fv = f.get(val);
                    if (fv instanceof BlockPos pos) return pos;
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onRightClickWithDraconicBinder(PlayerInteractEvent.RightClickBlock event) {
        if (!isLoaded()) return;

        ItemStack held = event.getItemStack();
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(held.getItem());
        if (itemId == null || !itemId.toString().equals("draconicevolution:crystal_binder")) return;

        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        Player player = event.getEntity();
        Direction face = event.getFace() != null ? event.getFace() : Direction.UP;

        BlockEntity clickedBe = level.getBlockEntity(pos);
        BlockPos storedMysticCrystal = getBinderMysticPos(held);

        if (player.isShiftKeyDown() && clickedBe instanceof EnergyCrystalBlockEntity) {
            event.setUseBlock(TriState.FALSE);
            event.setUseItem(TriState.FALSE);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));

            if (!level.isClientSide()) {
                setBinderMysticPos(held, pos);
                level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 0.8F, 1.4F);
                player.displayClientMessage(
                        Component.literal("Bound Crystal Binder to Mystic Crystal at [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]")
                                .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD),
                        true
                );
            }
            return;
        }

        if (player.isShiftKeyDown() && isDraconicCrystal(clickedBe)) {
            if (storedMysticCrystal != null && !level.isClientSide()) {
                setBinderMysticPos(held, null);
            }
            return;
        }

        if (storedMysticCrystal != null) {
            event.setUseBlock(TriState.FALSE);
            event.setUseItem(TriState.FALSE);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));

            if (!level.isClientSide()) {
                if (level.getBlockEntity(storedMysticCrystal) instanceof EnergyCrystalBlockEntity mysticCrystal) {
                    mysticCrystal.toggleLink(pos, face, player);
                    level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.7F, 1.3F);
                } else {
                    setBinderMysticPos(held, null);
                    player.displayClientMessage(Component.literal("Bound Crystal no longer exists — binding cleared.").withStyle(ChatFormatting.RED), true);
                }
            }
            return;
        }

        if (!player.isShiftKeyDown() && clickedBe instanceof EnergyCrystalBlockEntity mysticCrystal) {
            BlockPos draconicSourcePos = extractDraconicBinderTarget(held);
            if (draconicSourcePos != null && isDraconicCrystal(level.getBlockEntity(draconicSourcePos))) {
                event.setUseBlock(TriState.FALSE);
                event.setUseItem(TriState.FALSE);
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));

                if (!level.isClientSide()) {
                    mysticCrystal.toggleLink(draconicSourcePos, face, player);
                    level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.7F, 1.3F);
                }
            }
        }
    }

    private static void setBinderMysticPos(ItemStack stack, @Nullable BlockPos pos) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        if (pos == null) {
            tag.remove("MysticBoundCrystalX");
            tag.remove("MysticBoundCrystalY");
            tag.remove("MysticBoundCrystalZ");
        } else {
            tag.putInt("MysticBoundCrystalX", pos.getX());
            tag.putInt("MysticBoundCrystalY", pos.getY());
            tag.putInt("MysticBoundCrystalZ", pos.getZ());
        }
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    private static @Nullable BlockPos getBinderMysticPos(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || data.isEmpty()) return null;
        CompoundTag tag = data.copyTag();
        if (!tag.contains("MysticBoundCrystalX")) return null;
        return new BlockPos(
                tag.getInt("MysticBoundCrystalX"),
                tag.getInt("MysticBoundCrystalY"),
                tag.getInt("MysticBoundCrystalZ")
        );
    }
}
