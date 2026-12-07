package net.corstagamingmods.mystictools.block.entity.crystal;

import net.corstagamingmods.mystictools.block.custom.EnergyCrystalBlock;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.block.entity.machine.MysticAltarBlockEntity;
import net.corstagamingmods.mystictools.compat.draconic.DraconicCrystalCompat;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class EnergyCrystalBlockEntity extends BlockEntity {

    public enum CrystalKind {
        WIRELESS,
        IO
    }

    public enum IoMode {
        EXTRACT("Extract (From Block -> Network)"),
        INSERT("Insert (From Network -> Block)");

        public final String label;
        IoMode(String label) { this.label = label; }
    }

    private final CrystalKind kind;
    private final CrystalTier tier;
    private IoMode ioMode = IoMode.EXTRACT;
    private long storedEnergy = 0L;
    private boolean transferring = false;
    private long lastSyncedEnergy = -1L;

    private final List<BlockPos> linkedCrystals = new ArrayList<>();
    private final List<BlockPos> linkedMachines = new ArrayList<>();

    public EnergyCrystalBlockEntity(BlockPos pos, BlockState state, CrystalKind kind, CrystalTier tier) {
        super(CustomBlockEntities.ENERGY_CRYSTAL_BE.get(), pos, state);
        this.kind = kind;
        this.tier = tier;
    }

    public CrystalKind getKind() { return kind; }
    public CrystalTier getTier() { return tier; }
    public IoMode getIoMode() { return ioMode; }
    public long getStoredEnergy() { return storedEnergy; }
    public long getMaxBuffer() { return tier.getBufferCapacity(); }
    public boolean isTransferring() { return transferring; }

    public BlockPos[] getLinkedCrystalsArray() {
        return linkedCrystals.toArray(BlockPos[]::new);
    }

    public BlockPos[] getLinkedMachinesArray() {
        return linkedMachines.toArray(BlockPos[]::new);
    }

    public void toggleIoMode(@Nullable Player player) {
        if (kind != CrystalKind.IO) return;
        this.ioMode = (this.ioMode == IoMode.EXTRACT) ? IoMode.INSERT : IoMode.EXTRACT;
        syncToClient();
        if (player != null) {
            player.displayClientMessage(
                    Component.literal("I/O Crystal Mode: ").withStyle(ChatFormatting.GRAY)
                            .append(Component.literal(ioMode.label).withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD)),
                    true
            );
        }
    }

    public void syncToClient() {
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    // --- Linking / Unlinking Logic (Called by Mystic Wrench in BIND Mode & Draconic Crystal Binder) ---
    public void toggleLink(BlockPos targetPos, Direction clickedFace, @Nullable Player player) {
        if (level == null || level.isClientSide() || targetPos.equals(worldPosition)) return;

        double dist = Math.sqrt(worldPosition.distSqr(targetPos));
        int maxRange = tier.getRange();
        if (dist > maxRange) {
            if (player != null) {
                player.displayClientMessage(
                        Component.literal("Target out of range! (" + (int) Math.ceil(dist) + " / " + maxRange + " blocks)")
                                .withStyle(ChatFormatting.RED),
                        true
                );
            }
            return;
        }

        BlockEntity targetBe = level.getBlockEntity(targetPos);

        // 1a. Linking to another Mystic/Mythic Energy Crystal (Wireless or I/O)
        if (targetBe instanceof EnergyCrystalBlockEntity otherCrystal) {
            if (linkedCrystals.contains(targetPos)) {
                linkedCrystals.remove(targetPos);
                otherCrystal.linkedCrystals.remove(worldPosition);
                syncToClient();
                otherCrystal.syncToClient();
                if (player != null) {
                    player.displayClientMessage(
                            Component.literal("Unlinked Crystal (" + linkedCrystals.size() + "/" + tier.getMaxCrystalLinks() + ")")
                                    .withStyle(ChatFormatting.YELLOW),
                            true
                    );
                }
                return;
            }

            if (linkedCrystals.size() >= tier.getMaxCrystalLinks()) {
                if (player != null) {
                    player.displayClientMessage(
                            Component.literal("Max Crystal Links reached (" + tier.getMaxCrystalLinks() + ")!")
                                    .withStyle(ChatFormatting.RED),
                            true
                    );
                }
                return;
            }

            if (otherCrystal.linkedCrystals.size() >= otherCrystal.tier.getMaxCrystalLinks()) {
                if (player != null) {
                    player.displayClientMessage(
                            Component.literal("Target Crystal has reached its max Crystal Links (" + otherCrystal.tier.getMaxCrystalLinks() + ")!")
                                    .withStyle(ChatFormatting.RED),
                            true
                    );
                }
                return;
            }

            linkedCrystals.add(targetPos.immutable());
            otherCrystal.linkedCrystals.add(worldPosition.immutable());
            syncToClient();
            otherCrystal.syncToClient();
            if (player != null) {
                player.displayClientMessage(
                        Component.literal("Linked Crystal! (" + linkedCrystals.size() + "/" + tier.getMaxCrystalLinks() + " Crystals)")
                                .withStyle(ChatFormatting.GREEN),
                        true
                );
            }
            return;
        }

        // 1b. Linking to a Draconic Evolution Crystal / Relay
        if (DraconicCrystalCompat.isDraconicCrystal(targetBe)) {
            if (linkedCrystals.contains(targetPos)) {
                linkedCrystals.remove(targetPos);
                syncToClient();
                if (player != null) {
                    player.displayClientMessage(
                            Component.literal("Unlinked Draconic Crystal (" + linkedCrystals.size() + "/" + tier.getMaxCrystalLinks() + ")")
                                    .withStyle(ChatFormatting.YELLOW),
                            true
                    );
                }
                return;
            }

            if (linkedCrystals.size() >= tier.getMaxCrystalLinks()) {
                if (player != null) {
                    player.displayClientMessage(
                            Component.literal("Max Crystal Links reached (" + tier.getMaxCrystalLinks() + ")!")
                                    .withStyle(ChatFormatting.RED),
                            true
                    );
                }
                return;
            }

            linkedCrystals.add(targetPos.immutable());
            syncToClient();
            if (player != null) {
                player.displayClientMessage(
                        Component.literal("Linked Draconic Crystal! (" + linkedCrystals.size() + "/" + tier.getMaxCrystalLinks() + " Crystals)")
                                .withStyle(ChatFormatting.GREEN),
                        true
                );
            }
            return;
        }

        // 2. Unlinking an already-linked Machine or Mystic Altar
        if (linkedMachines.contains(targetPos)) {
            linkedMachines.remove(targetPos);
            if (targetBe instanceof MysticAltarBlockEntity altar) {
                altar.setWirelessCrystalLinked(false);
            }
            syncToClient();
            if (player != null) {
                player.displayClientMessage(
                        Component.literal("Unlinked Machine (" + linkedMachines.size() + "/" + tier.getMaxMachineLinks() + ")")
                                .withStyle(ChatFormatting.YELLOW),
                        true
                );
            }
            return;
        }

        if (linkedMachines.size() >= tier.getMaxMachineLinks()) {
            if (player != null) {
                player.displayClientMessage(
                        Component.literal("Max Machine Links reached (" + tier.getMaxMachineLinks() + ")!")
                                .withStyle(ChatFormatting.RED),
                        true
                );
            }
            return;
        }

        // 3. Validate that the clicked face of the Machine / Altar actually accepts Forge Energy
        boolean isAltar = targetBe instanceof MysticAltarBlockEntity;
        IEnergyStorage faceCap = level.getCapability(Capabilities.EnergyStorage.BLOCK, targetPos, clickedFace);

        if (!isAltar && faceCap == null) {
            if (player != null) {
                player.displayClientMessage(
                        Component.literal("Cannot bind: Block does not accept power on this side (side may be disabled)!")
                                .withStyle(ChatFormatting.RED),
                        true
                );
            }
            return;
        }
        if (!isAltar && !faceCap.canReceive()) {
            if (player != null) {
                player.displayClientMessage(
                        Component.literal("Cannot bind: This side is set to Output only and cannot receive power!")
                                .withStyle(ChatFormatting.RED),
                        true
                );
            }
            return;
        }
        linkedMachines.add(targetPos.immutable());
        if (isAltar && targetBe instanceof MysticAltarBlockEntity altar) {
            altar.setWirelessCrystalLinked(true);
        }
        syncToClient();
        if (player != null) {
            player.displayClientMessage(
                    Component.literal("Linked Machine! (" + linkedMachines.size() + "/" + tier.getMaxMachineLinks() + " Machines)")
                            .withStyle(ChatFormatting.AQUA),
                    true
            );
        }
    }
    public void clearAllLinks() {
        if (level != null && !level.isClientSide()) {
            for (BlockPos cPos : getLinkedCrystalsArray()) {
                if (level.getBlockEntity(cPos) instanceof EnergyCrystalBlockEntity other) {
                    other.linkedCrystals.remove(worldPosition);
                    other.syncToClient();
                }
            }
            for (BlockPos mPos : getLinkedMachinesArray()) {
                if (level.getBlockEntity(mPos) instanceof MysticAltarBlockEntity altar) {
                    altar.setWirelessCrystalLinked(false);
                }
            }
        }
        linkedCrystals.clear();
        linkedMachines.clear();
        syncToClient();
    }
    // --- Sided Energy Capability (For I/O Crystal attached face) ---
    public @Nullable IEnergyStorage getSidedEnergy(@Nullable Direction side) {
        if (kind != CrystalKind.IO) return null;
        Direction attachedDir = getBlockState().getValue(EnergyCrystalBlock.FACING).getOpposite();
        if (side != null && side != attachedDir) return null;
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int toReceive, boolean simulate) {
                if (ioMode != IoMode.EXTRACT || toReceive <= 0) return 0;
                long cap = getMaxBuffer();
                long maxRate = tier.getMaxTransferRate();
                long accepted = Math.min(cap - storedEnergy, Math.min(maxRate, (long) toReceive));
                if (!simulate && accepted > 0L) {
                    storedEnergy += accepted;
                    setChanged();
                }
                return (int) Math.min(Integer.MAX_VALUE, accepted);
            }
            @Override
            public int extractEnergy(int maxExtract, boolean simulate) {
                if (ioMode != IoMode.INSERT || maxExtract <= 0) return 0;
                long maxRate = tier.getMaxTransferRate();
                long extracted = Math.min(storedEnergy, Math.min(maxRate, (long) maxExtract));
                if (!simulate && extracted > 0L) {
                    storedEnergy -= extracted;
                    setChanged();
                }
                return (int) Math.min(Integer.MAX_VALUE, extracted);
            }
            @Override public int getEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, storedEnergy); }
            @Override public int getMaxEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, getMaxBuffer()); }
            @Override public boolean canExtract() { return ioMode == IoMode.INSERT; }
            @Override public boolean canReceive() { return ioMode == IoMode.EXTRACT; }
        };
    }
    // --- Server Tick ---
    public static void serverTick(Level level, BlockPos pos, BlockState state, EnergyCrystalBlockEntity crystal) {
        long maxRate = crystal.tier.getMaxTransferRate();
        boolean transferredAny = false;
// 1. I/O Crystal: Pull from or Push to the block it is mounted onto
        if (crystal.kind == CrystalKind.IO) {
            Direction mountDir = state.getValue(EnergyCrystalBlock.FACING).getOpposite();
            BlockPos hostPos = pos.relative(mountDir);
            IEnergyStorage hostEnergy = level.getCapability(Capabilities.EnergyStorage.BLOCK, hostPos, mountDir.getOpposite());
            if (hostEnergy != null) {
                if (crystal.ioMode == IoMode.EXTRACT && hostEnergy.canExtract() && crystal.storedEnergy < crystal.getMaxBuffer()) {
                    int space = (int) Math.min(Integer.MAX_VALUE, Math.min(maxRate, crystal.getMaxBuffer() - crystal.storedEnergy));
                    int pulled = hostEnergy.extractEnergy(space, false);
                    if (pulled > 0) {
                        crystal.storedEnergy += pulled;
                        crystal.setChanged();
                        transferredAny = true;
                    }
                } else if (crystal.ioMode == IoMode.INSERT && hostEnergy.canReceive() && crystal.storedEnergy > 0L) {
                    int toPush = (int) Math.min(Integer.MAX_VALUE, Math.min(maxRate, crystal.storedEnergy));
                    int pushed = hostEnergy.receiveEnergy(toPush, false);
                    if (pushed > 0) {
                        crystal.storedEnergy -= pushed;
                        crystal.setChanged();
                        transferredAny = true;
                    }
                }
            }
        }
// 2. Balance / Share Energy with Linked Crystals (Mystic/Mythic & Draconic Evolution)
        if (!crystal.linkedCrystals.isEmpty()) {
            for (int i = crystal.linkedCrystals.size() - 1; i >= 0; i--) {
                BlockPos targetPos = crystal.linkedCrystals.get(i);
                if (!level.isLoaded(targetPos)) continue;
                BlockEntity targetBe = level.getBlockEntity(targetPos);
// Case A: Peer is one of our Mystic/Mythic Energy Crystals
                if (targetBe instanceof EnergyCrystalBlockEntity peer) {
                    if (crystal.storedEnergy <= 0L) continue;
                    boolean peerWantsAll = (peer.kind == CrystalKind.IO && peer.ioMode == IoMode.INSERT);
                    long diff = peerWantsAll
                            ? Math.min(crystal.storedEnergy, peer.getMaxBuffer() - peer.storedEnergy)
                            : (crystal.storedEnergy - peer.storedEnergy) / 2L;
                    if (diff > 0L) {
                        long effectiveRate = Math.min(maxRate, peer.tier.getMaxTransferRate());
                        long transfer = Math.min(diff, Math.min(effectiveRate, peer.getMaxBuffer() - peer.storedEnergy));
                        if (transfer > 0L) {
                            crystal.storedEnergy -= transfer;
                            peer.storedEnergy += transfer;
                            crystal.setChanged();
                            peer.setChanged();
                            transferredAny = true;
                        }
                    }
                    continue;
                }
// Case B: Peer is a Draconic Evolution Crystal / Relay
                // Case B: Peer is a Draconic Evolution Crystal / Relay
                if (DraconicCrystalCompat.isDraconicCrystal(targetBe)) {
                    // Push power to Draconic Crystal if we have energy (e.g. from an EXTRACT I/O Crystal or Wireless Crystal)
                    if (crystal.storedEnergy > 0L && !(crystal.kind == CrystalKind.IO && crystal.ioMode == IoMode.INSERT)) {
                        long budget = Math.min(maxRate, crystal.storedEnergy);
                        long pushed = DraconicCrystalCompat.transferWithDraconicCrystal(targetBe, budget, true);
                        if (pushed > 0L) {
                            crystal.storedEnergy -= pushed;
                            crystal.setChanged();
                            transferredAny = true;
                        }
                    }

                    // Pull power from Draconic Crystal if we have empty buffer space
                    if (crystal.storedEnergy < crystal.getMaxBuffer() && !(crystal.kind == CrystalKind.IO && crystal.ioMode == IoMode.EXTRACT)) {
                        long space = Math.min(maxRate, crystal.getMaxBuffer() - crystal.storedEnergy);
                        long pulled = DraconicCrystalCompat.transferWithDraconicCrystal(targetBe, space, false);
                        if (pulled > 0L) {
                            crystal.storedEnergy += pulled;
                            crystal.setChanged();
                            transferredAny = true;
                        }
                    }
                    continue;
                }

// Target crystal was broken/removed
                crystal.linkedCrystals.remove(i);
                crystal.syncToClient();
            }
        }
// 3. Beam Energy to Linked Machines & Mystic Infusion Altars
        if (!crystal.linkedMachines.isEmpty() && crystal.storedEnergy > 0L) {
            for (int i = crystal.linkedMachines.size() - 1; i >= 0; i--) {
                BlockPos mPos = crystal.linkedMachines.get(i);
                if (!level.isLoaded(mPos)) continue;
                if (level.getBlockEntity(mPos) instanceof MysticAltarBlockEntity altar) {
                    altar.setWirelessCrystalLinked(true);
                    long budget = Math.min(maxRate, crystal.storedEnergy);
                    long accepted = altar.receiveLongEnergy(budget, false);
                    if (accepted > 0L) {
                        crystal.storedEnergy -= accepted;
                        crystal.setChanged();
                        transferredAny = true;
                    }
                    continue;
                }
                IEnergyStorage sink = findMachineEnergySink(level, mPos);
                if (sink == null) {
                    if (level.getBlockEntity(mPos) == null) {
                        crystal.linkedMachines.remove(i);
                        crystal.syncToClient();
                    }
                    continue;
                }
                int budget = (int) Math.min(Integer.MAX_VALUE, Math.min(maxRate, crystal.storedEnergy));
                if (budget > 0) {
                    int accepted = sink.receiveEnergy(budget, false);
                    if (accepted > 0) {
                        crystal.storedEnergy -= accepted;
                        crystal.setChanged();
                        transferredAny = true;
                    }
                }
            }
        }
        // 4. Sync transferring state to client only when it changes
        // 4. Sync transferring state & energy buffer to client for real-time HUD & beam updates
        // 4. Sync transferring state & energy buffer to client whenever energy changes (every 5 ticks)
        boolean energyChanged = (crystal.storedEnergy != crystal.lastSyncedEnergy) && (level.getGameTime() % 5 == 0);
        if (crystal.transferring != transferredAny || energyChanged) {
            crystal.transferring = transferredAny;
            crystal.lastSyncedEnergy = crystal.storedEnergy;
            crystal.syncToClient();
        }

    }
    private static @Nullable IEnergyStorage findMachineEnergySink(Level level, BlockPos pos) {
        for (Direction d : Direction.values()) {
            IEnergyStorage s = level.getCapability(Capabilities.EnergyStorage.BLOCK, pos, d);
            if (s != null && s.canReceive()) return s;
        }
        return null;
    }
    // --- NBT & Client Sync ---
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putString("IoMode", ioMode.name());
        tag.putLong("StoredEnergy", storedEnergy);
        tag.putBoolean("Transferring", transferring);
        ListTag cList = new ListTag();
        for (BlockPos p : getLinkedCrystalsArray()) {
            CompoundTag pt = new CompoundTag();
            pt.putInt("x", p.getX());
            pt.putInt("y", p.getY());
            pt.putInt("z", p.getZ());
            cList.add(pt);
        }
        tag.put("LinkedCrystals", cList);
        ListTag mList = new ListTag();
        for (BlockPos p : getLinkedMachinesArray()) {
            CompoundTag pt = new CompoundTag();
            pt.putInt("x", p.getX());
            pt.putInt("y", p.getY());
            pt.putInt("z", p.getZ());
            mList.add(pt);
        }
        tag.put("LinkedMachines", mList);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("IoMode")) ioMode = IoMode.valueOf(tag.getString("IoMode"));
        storedEnergy = tag.getLong("StoredEnergy");
        transferring = tag.getBoolean("Transferring");
        linkedCrystals.clear();
        if (tag.contains("LinkedCrystals", Tag.TAG_LIST)) {
            ListTag cList = tag.getList("LinkedCrystals", Tag.TAG_COMPOUND);
            for (int i = 0; i != cList.size(); i++) {
                CompoundTag pt = cList.getCompound(i);
                linkedCrystals.add(new BlockPos(pt.getInt("x"), pt.getInt("y"), pt.getInt("z")));
            }
        }
        linkedMachines.clear();
        if (tag.contains("LinkedMachines", Tag.TAG_LIST)) {
            ListTag mList = tag.getList("LinkedMachines", Tag.TAG_COMPOUND);
            for (int i = 0; i != mList.size(); i++) {
                CompoundTag pt = mList.getCompound(i);
                linkedMachines.add(new BlockPos(pt.getInt("x"), pt.getInt("y"), pt.getInt("z")));
            }
        }
    }
    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }
    @Override
    public @Nullable Packet getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}