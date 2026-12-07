package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.custom.WirelessRedstoneBlock;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.screen.custom.WirelessRedstoneMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class WirelessRedstoneBlockEntity extends BlockEntity implements MenuProvider {

    private static final Set<WirelessRedstoneBlockEntity> ACTIVE_TRANSCEIVERS = ConcurrentHashMap.newKeySet();
    private static final java.util.Map<String, Long> REMOTE_ACTIVE_UNTIL = new ConcurrentHashMap<>();

    public static void triggerRemoteChannel(String freq, boolean isPublic, @Nullable UUID ownerUuid, long expiryTick) {
        String key = buildChannelKey(freq, isPublic, ownerUuid);
        if (expiryTick <= 0) {
            REMOTE_ACTIVE_UNTIL.remove(key);
        } else {
            REMOTE_ACTIVE_UNTIL.put(key, expiryTick);
        }
    }

    public static boolean isRemoteChannelLatched(String freq, boolean isPublic, @Nullable UUID ownerUuid) {
        Long until = REMOTE_ACTIVE_UNTIL.get(buildChannelKey(freq, isPublic, ownerUuid));
        return until != null && until == Long.MAX_VALUE;
    }

    private static String buildChannelKey(String freq, boolean isPublic, @Nullable UUID ownerUuid) {
        String cleanFreq = (freq == null || freq.isBlank()) ? "default" : freq.trim();
        return isPublic ? ("PUB:" + cleanFreq) : ("PRIV:" + ownerUuid + ":" + cleanFreq);
    }


    private final boolean dimensional;
    private boolean receiverMode = false;
    private String frequency = "default";
    private boolean isPublic = true;
    private UUID ownerUuid = null;
    private String ownerName = "";
    private int currentOutputPower = 0;

    public WirelessRedstoneBlockEntity(BlockPos pos, BlockState state, boolean dimensional) {
        super(dimensional ? CustomBlockEntities.DIMENSIONAL_REDSTONE_BE.get() : CustomBlockEntities.WIRELESS_REDSTONE_BE.get(), pos, state);
        this.dimensional = dimensional;
    }

    public boolean isDimensional() { return dimensional; }
    public boolean isReceiverMode() { return receiverMode; }
    public String getFrequency() { return frequency; }
    public boolean isPublic() { return isPublic; }
    public UUID getOwnerUuid() { return ownerUuid; }
    public String getOwnerName() { return ownerName; }
    public int getCurrentOutputPower() { return currentOutputPower; }

    public void setOwner(UUID uuid, String name) {
        this.ownerUuid = uuid;
        this.ownerName = name;
        sync();
    }

    public void updateSettings(String newFreq, boolean newReceiverMode, boolean newIsPublic) {
        this.frequency = (newFreq == null || newFreq.isBlank()) ? "default" : newFreq.trim();
        this.receiverMode = newReceiverMode;
        this.isPublic = newIsPublic;
        if (level != null) {
            BlockState state = getBlockState();
            if (state.hasProperty(WirelessRedstoneBlock.RECEIVER)) {
                level.setBlock(worldPosition, state.setValue(WirelessRedstoneBlock.RECEIVER, receiverMode), 3);
                level.updateNeighborsAt(worldPosition, state.getBlock());
            }
        }
        sync();
    }

    private void sync() {
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, WirelessRedstoneBlockEntity be) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        ACTIVE_TRANSCEIVERS.add(be);

        if (!be.receiverMode) {
            int inputPower = serverLevel.getBestNeighborSignal(pos);
            if (inputPower != be.currentOutputPower) {
                be.currentOutputPower = inputPower;
                if (state.hasProperty(WirelessRedstoneBlock.POWER) && state.getValue(WirelessRedstoneBlock.POWER) != inputPower) {
                    serverLevel.setBlock(pos, state.setValue(WirelessRedstoneBlock.POWER, inputPower), 3);
                }
            }
        } else {
            int strongest = 0;
            int maxRange = CuriosAndUtilityConfig.WIRELESS_REDSTONE_RANGE.get();
            double maxRangeSq = (double) maxRange * maxRange;

            for (WirelessRedstoneBlockEntity other : ACTIVE_TRANSCEIVERS) {
                if (other == be || other.isRemoved() || other.receiverMode) continue;
                if (other.getLevel() == null || !other.getLevel().isLoaded(other.getBlockPos())) continue;
                if (!other.frequency.equals(be.frequency)) continue;
                if (other.isPublic != be.isPublic) continue;
                if (!be.isPublic && (be.ownerUuid == null || !be.ownerUuid.equals(other.ownerUuid))) continue;

                // Tier 1 requires same dimension & distance <= WIRELESS_REDSTONE_RANGE; Tier 2 is cross-dim & infinite!
                if (!be.dimensional && !other.dimensional) {
                    if (other.getLevel().dimension() != serverLevel.dimension()) continue;
                    if (other.getBlockPos().distSqr(pos) > maxRangeSq) continue;
                } else if (!be.dimensional || !other.dimensional) {
                    // If one is Tier 1 and one is Tier 2, enforce Tier 1's range/dim rule
                    if (other.getLevel().dimension() != serverLevel.dimension()) continue;
                    if (other.getBlockPos().distSqr(pos) > maxRangeSq) continue;
                }

                strongest = Math.max(strongest, other.currentOutputPower);
                if (strongest == 15) break;
            }
            Long remoteExpiry = REMOTE_ACTIVE_UNTIL.get(buildChannelKey(be.frequency, be.isPublic, be.ownerUuid));
            if (remoteExpiry != null) {
                if (serverLevel.getGameTime() <= remoteExpiry) {
                    strongest = 15;
                } else {
                    REMOTE_ACTIVE_UNTIL.remove(buildChannelKey(be.frequency, be.isPublic, be.ownerUuid));
                }
            }


            if (strongest != be.currentOutputPower || (state.hasProperty(WirelessRedstoneBlock.POWER) && state.getValue(WirelessRedstoneBlock.POWER) != strongest)) {
                be.currentOutputPower = strongest;
                if (state.hasProperty(WirelessRedstoneBlock.POWER)) {
                    serverLevel.setBlock(pos, state.setValue(WirelessRedstoneBlock.POWER, strongest), 3);
                }
                serverLevel.updateNeighborsAt(pos, state.getBlock());
            }
        }
    }

    public void onRemovedFromWorld() {
        ACTIVE_TRANSCEIVERS.remove(this);
    }

    @Override
    public void setRemoved() {
        ACTIVE_TRANSCEIVERS.remove(this);
        super.setRemoved();
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable(dimensional
                ? "block.mystictools.dimensional_redstone_transceiver"
                : "block.mystictools.wireless_redstone_transceiver");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new WirelessRedstoneMenu(containerId, playerInventory, this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("ReceiverMode", receiverMode);
        tag.putString("Frequency", frequency);
        tag.putBoolean("IsPublic", isPublic);
        if (ownerUuid != null) tag.putUUID("OwnerUuid", ownerUuid);
        tag.putString("OwnerName", ownerName);
        tag.putInt("OutputPower", currentOutputPower);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        receiverMode = tag.getBoolean("ReceiverMode");
        if (tag.contains("Frequency")) frequency = tag.getString("Frequency");
        if (tag.contains("IsPublic")) isPublic = tag.getBoolean("IsPublic");
        if (tag.hasUUID("OwnerUuid")) ownerUuid = tag.getUUID("OwnerUuid");
        ownerName = tag.getString("OwnerName");
        currentOutputPower = tag.getInt("OutputPower");
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
