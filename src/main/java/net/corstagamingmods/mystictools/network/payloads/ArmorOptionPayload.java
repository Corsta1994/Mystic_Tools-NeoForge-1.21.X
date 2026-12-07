package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool;
import net.corstagamingmods.mystictools.screen.custom.ArmorConfigMenu;
import net.corstagamingmods.mystictools.screen.custom.ToolConfigMenu;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ArmorOptionPayload(
        String key,
        boolean isIntValue,
        boolean boolValue,
        int intValue
) implements CustomPacketPayload {

    public static final Type<ArmorOptionPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "armor_option"));

    public static final StreamCodec<ByteBuf, ArmorOptionPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, ArmorOptionPayload::key,
            ByteBufCodecs.BOOL, ArmorOptionPayload::isIntValue,
            ByteBufCodecs.BOOL, ArmorOptionPayload::boolValue,
            ByteBufCodecs.VAR_INT, ArmorOptionPayload::intValue,
            ArmorOptionPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(ArmorOptionPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;

            ItemStack target = ItemStack.EMPTY;
            if (player.containerMenu instanceof ArmorConfigMenu armorMenu) {
                target = armorMenu.getArmorStack();
            } else if (player.containerMenu instanceof ToolConfigMenu toolMenu) {
                target = toolMenu.getToolStack();
            }

            if (!(target.getItem() instanceof MysticArmorItem) && !(target.getItem() instanceof IMysticPoweredTool)) {
                return;
            }

            if (MysticArmorItem.KEY_HIDE_MODEL.equals(payload.key)) {
                MysticArmorItem.setArmorModelHidden(target, payload.boolValue);
            } else if (payload.isIntValue) {
                MysticArmorItem.setModuleSettingInt(target, payload.key, payload.intValue);
            } else {
                MysticArmorItem.setModuleSettingEnabled(target, payload.key, payload.boolValue);
            }
            player.inventoryMenu.broadcastChanges();
        });
    }
}
