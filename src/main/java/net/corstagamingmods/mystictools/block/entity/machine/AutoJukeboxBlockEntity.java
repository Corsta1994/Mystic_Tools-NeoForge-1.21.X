package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.custom.WirelessSpeakerBlock;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.network.payloads.AutoJukeboxAudioPayload;
import net.corstagamingmods.mystictools.screen.custom.AutoJukeboxMenu;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxPlayable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class AutoJukeboxBlockEntity extends AbstractMachineBlockEntity {
    public static final int DISC_START = 0;
    public static final int DISC_END = 26;
    public static final int BATTERY_SLOT = 27;


    public static final int MODE_SEQUENTIAL = 0;
    public static final int MODE_SHUFFLE = 1;
    public static final int MODE_REPEAT_ONE = 2;

    private final Set<BlockPos> linkedSpeakers = new LinkedHashSet<>();
    private int playMode = MODE_SEQUENTIAL;
    private boolean playing = true;
    private int volumePercent = 100;
    private int currentSlot = 0;
    private int songTicksRemaining = 0;
    private int redstoneHighTicks = 0;

    private final Set<java.util.UUID> activeAudioListeners = new java.util.HashSet<>();

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            long stored = energyStorage.getLongEnergyStored();
            long max = energyStorage.getLongMaxEnergyStored();
            return switch (index) {
                case 0 -> playMode;
                case 1 -> playing ? 1 : 0;
                case 2 -> volumePercent;
                case 3 -> currentSlot;
                case 4 -> linkedSpeakers.size();
                case 5 -> (int) stored;
                case 6 -> (int) (stored >>> 32);
                case 7 -> (int) max;
                case 8 -> (int) (max >>> 32);
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> playMode = value;
                case 1 -> playing = (value == 1);
                case 2 -> volumePercent = value;
                case 3 -> currentSlot = value;
            }
        }

        @Override
        public int getCount() {
            return 9;
        }
    };

    public AutoJukeboxBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.AUTO_JUKEBOX_BE.get(),
                pos,
                state,
                28,
                new int[]{},
                MachinesConfig.AUTO_JUKEBOX_CAPACITY.get(),
                MachinesConfig.AUTO_JUKEBOX_MAX_TRANSFER.get(),
                0L
        );
        for (RelativeSide side : RelativeSide.values()) {
            sideModes.put(side, (side == RelativeSide.BOTTOM || side == RelativeSide.BACK) ? SideMode.OUTPUT : SideMode.INPUT);
        }
    }


    public int getPlayMode() { return playMode; }
    public boolean isPlaying() { return playing; }
    public int getVolumePercent() { return volumePercent; }
    public int getCurrentSlot() { return currentSlot; }
    public int getSpeakerCount() { return linkedSpeakers.size(); }
    public Set<BlockPos> getLinkedSpeakers() { return Collections.unmodifiableSet(linkedSpeakers); }

    public void cyclePlayMode() {
        this.playMode = (this.playMode + 1) % 3;
        setChanged();
    }

    public int getSongTicksRemaining() {
        return songTicksRemaining;
    }

    public void syncClientTrackState() {
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public void togglePlaying() {
        this.playing = !this.playing;
        if (!this.playing) {
            this.songTicksRemaining = 0;
            stopAllAudio();
        } else {
            this.songTicksRemaining = 0;
        }
        syncClientTrackState();
    }


    public void setVolumePercent(int vol) {
        this.volumePercent = Math.max(0, Math.min(200, vol));
        setChanged();
        syncActiveAudioSettings();
    }

    public void nextTrack() {
        this.songTicksRemaining = 0;
        stopAllAudio();
        advanceSlot(1, true);
        if (this.playing && level instanceof ServerLevel serverLevel) {
            ItemStack active = inventory.getStackInSlot(currentSlot);
            if (MusicSynthesizerBlockEntity.isValidTargetDisc(active.getItem())) {
                startCurrentDisc(serverLevel, active);
            }
        }
        setChanged();
    }

    public void previousTrack() {
        this.songTicksRemaining = 0;
        stopAllAudio();
        advanceSlot(-1, true);
        if (this.playing && level instanceof ServerLevel serverLevel) {
            ItemStack active = inventory.getStackInSlot(currentSlot);
            if (MusicSynthesizerBlockEntity.isValidTargetDisc(active.getItem())) {
                startCurrentDisc(serverLevel, active);
            }
        }
        setChanged();
    }

    public void toggleSpeakerLink(BlockPos speakerPos, Player player) {
        if (linkedSpeakers.contains(speakerPos)) {
            linkedSpeakers.remove(speakerPos);
            player.displayClientMessage(Component.literal("Unlinked Wireless Speaker at [" + speakerPos.getX() + ", " + speakerPos.getY() + ", " + speakerPos.getZ() + "]")
                    .withStyle(ChatFormatting.YELLOW), true);
        } else {
            linkedSpeakers.add(speakerPos.immutable());
            player.displayClientMessage(Component.literal("Linked Wireless Speaker! Total Speakers: " + linkedSpeakers.size())
                    .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD), true);
        }
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
        syncActiveAudioSettings();
    }

    private void syncActiveAudioSettings() {
        if (playing && songTicksRemaining > 0 && level instanceof ServerLevel serverLevel) {
            List<BlockPos> emitters = new ArrayList<>();
            emitters.add(worldPosition);
            emitters.addAll(linkedSpeakers);
            AutoJukeboxAudioPayload packet = new AutoJukeboxAudioPayload(
                    worldPosition, "__SYNC__", volumePercent / 100.0F, false, emitters);
            for (ServerPlayer player : serverLevel.players()) {
                PacketDistributor.sendToPlayer(player, packet);
            }
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, AutoJukeboxBlockEntity jukebox) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        if (serverLevel.getGameTime() % 20 == 0) {
            jukebox.syncClientTrackState();

            if (jukebox.playing && jukebox.songTicksRemaining > 0) {
                ItemStack curDisc = jukebox.inventory.getStackInSlot(jukebox.currentSlot);
                if (MusicSynthesizerBlockEntity.isValidTargetDisc(curDisc.getItem())) {
                    double maxRange = MachinesConfig.AUTO_JUKEBOX_RANGE.get() + 8.0;
                    double maxRangeSq = maxRange * maxRange;
                    Set<java.util.UUID> inRangeIds = new java.util.HashSet<>();
                    for (ServerPlayer sp : serverLevel.players()) {
                        double distSq = sp.blockPosition().distSqr(pos);
                        for (BlockPos speakerPos : jukebox.linkedSpeakers) {
                            distSq = Math.min(distSq, sp.blockPosition().distSqr(speakerPos));
                        }
                        if (distSq <= maxRangeSq) {
                            inRangeIds.add(sp.getUUID());
                            if (jukebox.activeAudioListeners.add(sp.getUUID())) {
                                jukebox.sendTrackPacketToPlayer(sp, curDisc);
                            }
                        }
                    }
                    jukebox.activeAudioListeners.retainAll(inRangeIds);
                }
            } else {
                jukebox.activeAudioListeners.clear();
            }
        }


        // Draw FE from slotted Battery (Slot 27) when internal FE buffer is low
        long needed = (MachinesConfig.AUTO_JUKEBOX_BASE_FE_PER_TICK.get()
                + (long) jukebox.linkedSpeakers.size() * MachinesConfig.SPEAKER_FE_PER_TICK.get()) * 2L;
        if (jukebox.energyStorage.getLongEnergyStored() < needed) {
            ItemStack batStack = jukebox.inventory.getStackInSlot(BATTERY_SLOT);
            if (!batStack.isEmpty()) {
                var batEnergy = batStack.getCapability(net.neoforged.neoforge.capabilities.Capabilities.EnergyStorage.ITEM);
                if (batEnergy != null && batEnergy.canExtract()) {
                    int pulled = batEnergy.extractEnergy((int) Math.min(Integer.MAX_VALUE, Math.max(1000L, needed * 10L)), false);
                    if (pulled > 0) {
                        jukebox.energyStorage.addEnergyInternal(pulled);
                    }
                }
            }
        }

        if (level.getGameTime() % 8 == 0) {
            if (jukebox.autoInput) jukebox.pullItemsFromNeighbors();
            if (jukebox.autoOutput && !jukebox.playing) jukebox.pushItemsToNeighbors();
        }

        if (jukebox.linkedSpeakers.removeIf(sp -> !(serverLevel.getBlockState(sp).getBlock() instanceof WirelessSpeakerBlock))) {
            jukebox.setChanged();
            serverLevel.sendBlockUpdated(pos, state, state, 3);
        }

        // Custom Redstone Control: Short pulse (1..6 ticks) = Skip to Next Song; Sustained signal (> 6 ticks) = Pause
        boolean hasSignal = serverLevel.hasNeighborSignal(pos);
        if (hasSignal) {
            jukebox.redstoneHighTicks++;
            if (jukebox.redstoneHighTicks > 6 && jukebox.songTicksRemaining > 0) {
                jukebox.songTicksRemaining = 0;
                jukebox.stopAllAudio();
            }
            return;
        } else if (jukebox.redstoneHighTicks > 0) {
            int pulseLen = jukebox.redstoneHighTicks;
            jukebox.redstoneHighTicks = 0;
            if (pulseLen <= 6) {
                jukebox.playing = true;
                jukebox.nextTrack();
                return;
            }
        }

        if (!jukebox.playing) {
            if (jukebox.songTicksRemaining > 0) {
                jukebox.songTicksRemaining = 0;
                jukebox.stopAllAudio();
            }
            return;
        }

        long totalFeCost = Math.max(1L, Math.round(
                (MachinesConfig.AUTO_JUKEBOX_BASE_FE_PER_TICK.get() + (jukebox.linkedSpeakers.size() * MachinesConfig.SPEAKER_FE_PER_TICK.get()))
                        * jukebox.getEfficiencyMultiplier()
        ));

        if (jukebox.energyStorage.getLongEnergyStored() < totalFeCost) {
            if (jukebox.songTicksRemaining > 0) {
                jukebox.songTicksRemaining = 0;
                jukebox.stopAllAudio();
            }
            return;
        }
        ItemStack activeDisc = jukebox.inventory.getStackInSlot(jukebox.currentSlot);
        if (!MusicSynthesizerBlockEntity.isValidTargetDisc(activeDisc.getItem())) {
            jukebox.advanceSlot(1, false);
            activeDisc = jukebox.inventory.getStackInSlot(jukebox.currentSlot);
            if (!MusicSynthesizerBlockEntity.isValidTargetDisc(activeDisc.getItem())) {
                return;
            }
            jukebox.songTicksRemaining = 0;
        }
        jukebox.energyStorage.consumeEnergyInternal(totalFeCost);
        if (jukebox.songTicksRemaining <= 0) {
            jukebox.startCurrentDisc(serverLevel, activeDisc);
            jukebox.syncClientTrackState();
        } else {
            jukebox.songTicksRemaining--;
            if (jukebox.songTicksRemaining <= 0) {
                jukebox.advanceSlot(1, false);
            }
        }
        if (serverLevel.getGameTime() % 20 == 0) {
            jukebox.syncClientTrackState();

            // Re-sync active audio to any player who just joined, entered range, or returned from another dimension
            if (jukebox.playing && jukebox.songTicksRemaining > 0) {
                ItemStack curDisc = jukebox.inventory.getStackInSlot(jukebox.currentSlot);
                if (MusicSynthesizerBlockEntity.isValidTargetDisc(curDisc.getItem())) {
                    Set<java.util.UUID> presentIds = new java.util.HashSet<>();
                    for (ServerPlayer sp : serverLevel.players()) {
                        presentIds.add(sp.getUUID());
                        if (jukebox.activeAudioListeners.add(sp.getUUID())) {
                            jukebox.sendTrackPacketToPlayer(sp, curDisc);
                        }
                    }
                    jukebox.activeAudioListeners.retainAll(presentIds);
                }
            } else {
                jukebox.activeAudioListeners.clear();
            }
        }

    }
    private void startCurrentDisc(ServerLevel level, ItemStack disc) {
        JukeboxPlayable playable = disc.get(DataComponents.JUKEBOX_PLAYABLE);
        int durationTicks = 2400;
        if (playable != null) {
            var songHolder = playable.song().unwrap(level.registryAccess());
            if (songHolder.isPresent()) {
                durationTicks = songHolder.get().value().lengthInTicks() + 20;
            }
        }
        this.songTicksRemaining = durationTicks;
        String itemId = BuiltInRegistries.ITEM.getKey(disc.getItem()).toString();
        List emitters = new ArrayList<>();
        emitters.add(worldPosition);
        emitters.addAll(linkedSpeakers);
        AutoJukeboxAudioPayload packet = new AutoJukeboxAudioPayload(worldPosition, itemId, volumePercent / 100.0F, false, emitters);
        for (ServerPlayer player : level.players()) {
            PacketDistributor.sendToPlayer(player, packet);
        }
    }
    private void sendTrackPacketToPlayer(ServerPlayer player, ItemStack disc) {
        if (level == null) return;
        float elapsedSeconds = 0.0F;
        JukeboxPlayable playable = disc.get(DataComponents.JUKEBOX_PLAYABLE);
        if (playable != null) {
            var songHolder = playable.song().unwrap(level.registryAccess());
            if (songHolder.isPresent()) {
                int totalTicks = songHolder.get().value().lengthInTicks() + 20;
                int elapsedTicks = Math.max(0, totalTicks - this.songTicksRemaining);
                elapsedSeconds = elapsedTicks / 20.0F;
            }
        }
        String itemId = BuiltInRegistries.ITEM.getKey(disc.getItem()).toString();
        List<BlockPos> emitters = new ArrayList<>();
        emitters.add(worldPosition);
        emitters.addAll(linkedSpeakers);
        AutoJukeboxAudioPayload packet = new AutoJukeboxAudioPayload(
                worldPosition, itemId, volumePercent / 100.0F, false, emitters, elapsedSeconds);
        PacketDistributor.sendToPlayer(player, packet);
    }


    public void stopAllAudio() {
        if (level instanceof ServerLevel serverLevel) {
            AutoJukeboxAudioPayload packet = new AutoJukeboxAudioPayload(worldPosition, "", 0.0F, true, List.of());
            for (ServerPlayer player : serverLevel.players()) {
                PacketDistributor.sendToPlayer(player, packet);
            }
        }
    }
    private void advanceSlot(int direction, boolean forceMove) {
        if (!forceMove && playMode == MODE_REPEAT_ONE) return;
        List populated = new ArrayList<>();
        for (int i = DISC_START; i <= DISC_END; i++) {
            if (MusicSynthesizerBlockEntity.isValidTargetDisc(inventory.getStackInSlot(i).getItem())) {
                populated.add(i);
            }
        }
        if (populated.isEmpty()) return;
        if (playMode == MODE_SHUFFLE && level != null) {
            currentSlot = (int) populated.get(level.random.nextInt(populated.size()));
            return;
        }
        for (int offset = 1; offset <= 27; offset++) {
            int candidate = (currentSlot + (offset * direction) + 270) % 27;
            if (MusicSynthesizerBlockEntity.isValidTargetDisc(inventory.getStackInSlot(candidate).getItem())) {
                currentSlot = candidate;
                return;
            }
        }
    }
    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot == BATTERY_SLOT) {
            return stack.getItem() instanceof net.corstagamingmods.mystictools.item.custom.BatteryItem;
        }
        return slot >= DISC_START && slot <= DISC_END && MusicSynthesizerBlockEntity.isValidTargetDisc(stack.getItem());
    }

    @Override
    protected Set getInputSlots() {
        Set s = new LinkedHashSet<>();
        for (int i = DISC_START; i <= DISC_END; i++) s.add(i);
        return s;
    }
    @Override protected Set getOutputSlots() { return getInputSlots(); }
    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i != inventory.getSlots(); i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }
    @Override public Component getDisplayName() { return Component.translatable("block.mystictools.auto_jukebox"); }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new AutoJukeboxMenu(containerId, playerInventory, this, this.data);
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("PlayMode", playMode);
        tag.putBoolean("Playing", playing);
        tag.putInt("VolumePercent", volumePercent);
        tag.putInt("CurrentSlot", currentSlot);
        tag.putInt("SongTicksRemaining", songTicksRemaining);
        ListTag speakersTag = new ListTag();
        for (BlockPos sp : linkedSpeakers) {
            CompoundTag pTag = new CompoundTag();
            pTag.putInt("X", sp.getX());
            pTag.putInt("Y", sp.getY());
            pTag.putInt("Z", sp.getZ());
            speakersTag.add(pTag);
        }
        tag.put("Speakers", speakersTag);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("SongTicksRemaining")) {
            songTicksRemaining = tag.getInt("SongTicksRemaining");
        }
        playMode = tag.getInt("PlayMode");
        playing = !tag.contains("Playing") || tag.getBoolean("Playing");
        volumePercent = tag.contains("Volume") ? tag.getInt("Volume") : 100;
        currentSlot = tag.getInt("CurrentSlot");
        linkedSpeakers.clear();
        ListTag speakersTag = tag.getList("Speakers", Tag.TAG_COMPOUND);
        for (int i = 0; i != speakersTag.size(); i++) {
            CompoundTag pTag = speakersTag.getCompound(i);
            linkedSpeakers.add(new BlockPos(pTag.getInt("X"), pTag.getInt("Y"), pTag.getInt("Z")));
        }
    }
    @Override public CompoundTag getUpdateTag(HolderLookup.Provider registries) { return saveWithoutMetadata(registries); }
    @Override public @Nullable Packet getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
}
