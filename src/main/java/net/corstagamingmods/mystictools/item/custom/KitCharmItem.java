package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.screen.custom.KitCharmScreen;
import net.corstagamingmods.mystictools.entity.CustomEntities;
import net.corstagamingmods.mystictools.entity.custom.KitFoxEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.neoforged.fml.ModList;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

public class KitCharmItem extends Item implements ICurioItem {

    public static final String KEY_VARIANT = "KitVariant";
    public static final String KEY_NAME_COLOR = "KitNameColor";
    public static final String KEY_KEEN_INSTINCTS = "PerkKeenInstincts";
    public static final String KEY_LUCKY_POUNCE = "PerkLuckyPounce";
    public static final String KEY_SWIFT_TAIL = "PerkSwiftTail";
    public static final String KEY_MUTED = "KitMuted";

    public static final String[] VARIANT_NAMES = {
            "Baby Snow Fox",
            "Snow Fox",
            "Baby Red Fox",
            "Red Fox"
    };

    public KitCharmItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    public static int getVariant(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? Math.max(0, Math.min(3, data.copyTag().getInt(KEY_VARIANT))) : 0; // Default: 0 = Baby Snow Fox
    }

    public static void setVariant(ItemStack stack, int variant) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putInt(KEY_VARIANT, Math.floorMod(variant, 4));
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static int getNameColor(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data != null && data.copyTag().contains(KEY_NAME_COLOR)) {
            return data.copyTag().getInt(KEY_NAME_COLOR);
        }
        return 0x38BDF8;
    }

    public static void setNameColor(ItemStack stack, int rgb) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putInt(KEY_NAME_COLOR, rgb);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static boolean isPerkEnabled(ItemStack stack, String perkKey) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || !data.copyTag().contains(perkKey)) return true; // All 3 perks enabled by default
        return data.copyTag().getBoolean(perkKey);
    }

    public static void setPerkEnabled(ItemStack stack, String perkKey, boolean enabled) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putBoolean(perkKey, enabled);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static ItemStack findEquippedCharm(Player player) {
        if (!ModList.get().isLoaded("curios")) return ItemStack.EMPTY;
        var opt = CuriosApi.getCuriosInventory(player);
        if (opt.isPresent()) {
            var inv = opt.get().getEquippedCurios();
            for (int i = 0; i != inv.getSlots(); i++) {
                ItemStack s = inv.getStackInSlot(i);
                if (s.getItem() instanceof KitCharmItem) return s;
            }
        }
        return ItemStack.EMPTY;
    }

    public static boolean isMuted(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.copyTag().getBoolean(KEY_MUTED);
    }

    public static void setMuted(ItemStack stack, boolean muted) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putBoolean(KEY_MUTED, muted);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        LivingEntity entity = slotContext.entity();
        if (!(entity instanceof Player player) || !(player.level() instanceof ServerLevel serverLevel)) return;

        // Ensure Kit is spawned whenever the Charm is equipped in a Curio slot
        if (player.tickCount % 20 == 0) {
            AABB box = player.getBoundingBox().inflate(32.0);
            List<KitFoxEntity> existing = serverLevel.getEntitiesOfClass(KitFoxEntity.class, box,
                    kit -> player.getUUID().equals(kit.getOwnerUuid()));
            if (existing.isEmpty()) {
                KitFoxEntity kit = CustomEntities.KIT_FOX.get().create(serverLevel);
                if (kit != null) {
                    kit.setOwner(player);
                    kit.setFoxVariant(getVariant(stack));
                    kit.setNameColor(getNameColor(stack));
                    kit.moveTo(player.getX() + 0.8, player.getY() + 0.2, player.getZ() + 0.8, player.getYRot(), 0.0F);
                    serverLevel.addFreshEntity(kit);
                }
            }
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                openCharmScreen(stack, hand);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }
        return super.use(level, player, hand);
    }

    private static void openCharmScreen(ItemStack stack, InteractionHand hand) {
        Minecraft.getInstance().setScreen(new KitCharmScreen(stack, hand));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        int variant = getVariant(stack);
        int nameCol = getNameColor(stack);
        tooltip.add(Component.literal("Companion: ")
                .withStyle(ChatFormatting.GRAY)
                .append(Component.literal("Kit").withStyle(s -> s.withColor(nameCol).withBold(true)))
                .append(Component.literal(" (" + VARIANT_NAMES[variant] + ")").withStyle(ChatFormatting.AQUA)));
        tooltip.add(Component.literal("• Shift + Scroll: Cycle Fox Form").withStyle(ChatFormatting.DARK_GRAY));
        tooltip.add(Component.literal("• Shift + Right-Click: Configure Perks & Color").withStyle(ChatFormatting.DARK_GRAY));
    }
}
