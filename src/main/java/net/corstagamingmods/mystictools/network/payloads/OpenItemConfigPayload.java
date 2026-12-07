package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.custom.*;
import net.corstagamingmods.mystictools.screen.custom.BatteryMenu;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import top.theillusivec4.curios.api.CuriosApi;

public record OpenItemConfigPayload(
        boolean isCurioSlot,
        int slotIndex,
        int actionId
) implements CustomPacketPayload {

    public static final Type<OpenItemConfigPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "open_item_config"));

    public static final StreamCodec<ByteBuf, OpenItemConfigPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, OpenItemConfigPayload::isCurioSlot,
            ByteBufCodecs.INT, OpenItemConfigPayload::slotIndex,
            ByteBufCodecs.INT, OpenItemConfigPayload::actionId,
            OpenItemConfigPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static ItemStack resolveTargetStack(ServerPlayer player, boolean isCurio, int slotIndex) {
        if (isCurio) {
            if (ModList.get().isLoaded("curios")) {
                var opt = CuriosApi.getCuriosInventory(player);
                if (opt.isPresent()) {
                    var inv = opt.get().getEquippedCurios();
                    if (slotIndex >= 0 && slotIndex < inv.getSlots()) {
                        return inv.getStackInSlot(slotIndex);
                    }
                }
            }
            return ItemStack.EMPTY;
        }
        if (slotIndex >= 0 && slotIndex < player.getInventory().getContainerSize()) {
            return player.getInventory().getItem(slotIndex);
        }
        return ItemStack.EMPTY;
    }

    public static void handle(OpenItemConfigPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            ItemStack target = resolveTargetStack(player, payload.isCurioSlot, payload.slotIndex);
            if (target.isEmpty()) return;

            // 0. Modular Mystic Armor -> Opens ArmorConfigMenu directly from equipped Armor slot or Inventory!
            if (target.getItem() instanceof net.corstagamingmods.mystictools.item.armor.MysticArmorItem && !payload.isCurioSlot) {
                int invSlot = payload.slotIndex;
                player.openMenu(
                        new SimpleMenuProvider(
                                (id, inv, p) -> new net.corstagamingmods.mystictools.screen.custom.ArmorConfigMenu(id, inv, invSlot),
                                target.getHoverName()
                        ),
                        buf -> buf.writeVarInt(invSlot)
                );
                return;
            }
            if (target.getItem() instanceof net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool && !payload.isCurioSlot) {
                int invSlot = payload.slotIndex;
                player.openMenu(
                        new SimpleMenuProvider(
                                (id, inv, p) -> new net.corstagamingmods.mystictools.screen.custom.ToolConfigMenu(id, inv, invSlot),
                                target.getHoverName()
                        ),
                        buf -> buf.writeVarInt(invSlot)
                );
                return;
            }
            // Action 1: Cycle Mystic Wrench Mode directly
            if (payload.actionId == 1 && target.getItem() instanceof MysticWrenchItem) {
                MysticWrenchItem.WrenchMode[] modes = MysticWrenchItem.WrenchMode.values();
                MysticWrenchItem.WrenchMode next = modes[(MysticWrenchItem.getMode(target).ordinal() + 1) % modes.length];
                MysticWrenchItem.setMode(target, next);
                player.inventoryMenu.broadcastChanges();
                return;
            }

            // Action 2: Toggle Creative Battery On/Off
            if (payload.actionId == 2 && target.getItem() instanceof BatteryItem) {
                boolean next = !BatteryItem.isEnabled(target);
                BatteryItem.setEnabled(target, next);
                player.level().playSound(null, player.blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.5F, next ? 1.4F : 0.8F);
                player.displayClientMessage(Component.literal("Battery Charging: " + (next ? "ENABLED" : "DISABLED"))
                        .withStyle(next ? ChatFormatting.AQUA : ChatFormatting.GRAY), true);
                player.inventoryMenu.broadcastChanges();
                return;
            }

            // 1. Mystic, Mythic, & Celestial Tomes -> Opens exact Tier 1/2/3 TomeMenu from ANY slot!
            if (target.getItem() instanceof MysticTomeItem) {
                int sourceSlotType = payload.isCurioSlot ? (200 + payload.slotIndex) : (100 + payload.slotIndex);
                MysticTomeItem.openTomeMenu(player, target, sourceSlotType);
                return;
            }

            // 2. Batteries -> Opens BatteryMenu directly with exact inventory slotIndex (or toggles if in Curio)
            if (target.getItem() instanceof BatteryItem) {
                if (!payload.isCurioSlot && payload.slotIndex >= 0 && payload.slotIndex <= 40) {
                    int invSlot = payload.slotIndex;
                    player.openMenu(
                            new SimpleMenuProvider(
                                    (id, inv, p) -> new BatteryMenu(id, inv, invSlot),
                                    target.getHoverName()
                            ),
                            buf -> buf.writeInt(invSlot)
                    );
                } else {
                    boolean next = !BatteryItem.isEnabled(target);
                    BatteryItem.setEnabled(target, next);
                    player.displayClientMessage(Component.literal("Battery Charging: " + (next ? "ENABLED" : "DISABLED"))
                            .withStyle(next ? ChatFormatting.AQUA : ChatFormatting.GRAY), true);
                }
                return;
            }

            // 3. Warp Linkers, Jukebox Remote, Wireless Redstone Controller -> Normal right-click opens their UI!
            if (target.getItem() instanceof WarpLinkerItem
                    || target.getItem() instanceof JukeboxRemoteItem
                    || target.getItem() instanceof WirelessRedstoneControllerItem) {
                boolean sameAsMain = !payload.isCurioSlot && payload.slotIndex == player.getInventory().selected;
                ItemStack prevMain = player.getMainHandItem().copy();
                if (!sameAsMain) player.setItemInHand(InteractionHand.MAIN_HAND, target);

                boolean wasSneaking = player.isShiftKeyDown();
                player.setShiftKeyDown(false);
                target.getItem().use(player.serverLevel(), player, InteractionHand.MAIN_HAND);
                player.setShiftKeyDown(wasSneaking);

                if (!sameAsMain) {
                    ItemStack updated = player.getMainHandItem();
                    if (payload.isCurioSlot && ModList.get().isLoaded("curios")) {
                        CuriosApi.getCuriosInventory(player).ifPresent(inv ->
                                inv.getEquippedCurios().setStackInSlot(payload.slotIndex, updated));
                    } else {
                        player.getInventory().setItem(payload.slotIndex, updated);
                    }
                    player.setItemInHand(InteractionHand.MAIN_HAND, prevMain);
                }
                player.inventoryMenu.broadcastChanges();
                return;
            }
            // 4. Magnetic Attraction Ring -> Opens MagnetRingMenu directly from any Curio, Hotbar, or Bag slot!
            if (target.getItem() instanceof MagneticAttractionRingItem) {
                int sourceCode = payload.isCurioSlot ? (200 + payload.slotIndex) : (100 + payload.slotIndex);
                player.openMenu(
                        new SimpleMenuProvider(
                                (id, inv, p) -> new net.corstagamingmods.mystictools.screen.custom.MagnetRingMenu(id, inv, sourceCode),
                                target.getHoverName()
                        ),
                        buf -> buf.writeVarInt(sourceCode)
                );
                return;
            }
        });
    }
}
