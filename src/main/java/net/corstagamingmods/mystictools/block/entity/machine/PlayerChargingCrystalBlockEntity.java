package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.custom.BatteryItem;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.PlayerChargingCrystalMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.UUID;

public class PlayerChargingCrystalBlockEntity extends AbstractMachineBlockEntity {

    public static final int BATTERY_BIND_SLOT = 0;
    public static final int CAP_SLOT_1 = 1;
    public static final int CAP_SLOT_2 = 2;
    public static final int CAP_SLOT_3 = 3;
    public static final int CHUNK_LOADER_SLOT = 4;
    public static final int CROSS_DIM_SLOT = 5;

    private @Nullable UUID boundPlayerUuid = null;
    private String boundPlayerName = "";
    private String boundBatteryId = "";
    private String boundBatteryCustomName = "";
    private boolean chunkCurrentlyForced = false;
    private long effectiveTransferRate = CuriosAndUtilityConfig.CHARGING_CRYSTAL_BASE_TRANSFER.get();

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            long stored = energyStorage.getLongEnergyStored();
            long max = energyStorage.getLongMaxEnergyStored();
            return switch (index) {
                case 0 -> (int) stored;
                case 1 -> (int) (stored >>> 32);
                case 2 -> (int) max;
                case 3 -> (int) (max >>> 32);
                case 4 -> (int) getEffectiveTransferRate();
                case 5 -> (int) (getEffectiveTransferRate() >>> 32);
                case 6 -> (boundPlayerUuid != null && !boundBatteryId.isEmpty()) ? 1 : 0;
                case 7 -> hasCrossDimUpgrade() ? 1 : 0;
                case 8 -> chunkCurrentlyForced ? 1 : 0;
                default -> 0;
            };
        }

        @Override public void set(int index, int value) {}
        @Override public int getCount() { return 9; }
    };

    public PlayerChargingCrystalBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.PLAYER_CHARGING_CRYSTAL_BE.get(),
                pos,
                state,
                6,
                new int[]{CAP_SLOT_1, CAP_SLOT_2, CAP_SLOT_3, CHUNK_LOADER_SLOT, CROSS_DIM_SLOT},
                CuriosAndUtilityConfig.CHARGING_CRYSTAL_BASE_CAPACITY.get(),
                CuriosAndUtilityConfig.CHARGING_CRYSTAL_BASE_TRANSFER.get(),
                CuriosAndUtilityConfig.CHARGING_CRYSTAL_BASE_TRANSFER.get()
        );
        for (RelativeSide side : RelativeSide.values()) {
            sideModes.put(side, SideMode.INPUT);
        }
    }

    public static boolean isValidBindBattery(ItemStack stack) {
        if (stack.isEmpty() || !(stack.getItem() instanceof BatteryItem)) return false;
        String path = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        return !path.contains("creative");
    }

    public String getBoundBatteryDisplayName() {
        if (!boundBatteryCustomName.isEmpty()) return boundBatteryCustomName;
        if (boundBatteryId.isEmpty()) return "";
        ResourceLocation rl = ResourceLocation.tryParse(boundBatteryId);
        if (rl != null && BuiltInRegistries.ITEM.containsKey(rl)) {
            return new ItemStack(BuiltInRegistries.ITEM.get(rl)).getHoverName().getString();
        }
        return "";
    }


    public boolean hasCrossDimUpgrade() {
        return inventory.getStackInSlot(CROSS_DIM_SLOT).is(ItemsRegister.CROSS_DIMENSION_UPGRADE.get());
    }

    public boolean hasChunkLoaderUpgrade() {
        return inventory.getStackInSlot(CHUNK_LOADER_SLOT).is(ItemsRegister.CHUNK_LOADER_UPGRADE.get());
    }

    public long getEffectiveTransferRate() {
        int capUpgrades = 0;
        for (int slot = CAP_SLOT_1; slot <= CAP_SLOT_3; slot++) {
            ItemStack s = inventory.getStackInSlot(slot);
            if (s.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.CAPACITY) {
                capUpgrades += s.getCount();
            }
        }
        double mult = 1.0 + (capUpgrades * 0.50);
        this.effectiveTransferRate = Math.round(CuriosAndUtilityConfig.CHARGING_CRYSTAL_BASE_TRANSFER.get() * mult);
        return this.effectiveTransferRate;
    }

    public void setBoundOwner(Player player) {
        this.boundPlayerUuid = player.getUUID();
        this.boundPlayerName = player.getGameProfile().getName();
        setChanged();
    }

    public void clearBinding(@Nullable Player player) {
        this.boundBatteryId = "";
        this.boundBatteryCustomName = "";
        setChunkForcedState(false);

        // Clear bound tag if battery is currently sitting in Slot 0
        ItemStack slotBat = inventory.getStackInSlot(BATTERY_BIND_SLOT);
        if (!slotBat.isEmpty()) {
            BatteryItem.clearBoundCrystal(slotBat);
        }

        // Also clear bound tag from any battery in the player's inventory or Curios bound to THIS crystal
        if (player != null && level != null) {
            for (int i = 0; i != player.getInventory().getContainerSize(); i++) {
                ItemStack invStack = player.getInventory().getItem(i);
                if (!invStack.isEmpty() && BatteryItem.isBoundToSpecificCrystal(invStack, level.dimension(), worldPosition)) {
                    BatteryItem.clearBoundCrystal(invStack);
                }
            }
            if (ModList.get().isLoaded("curios")) {
                var curioOpt = top.theillusivec4.curios.api.CuriosApi.getCuriosInventory(player);
                if (curioOpt.isPresent()) {
                    var equipped = curioOpt.get().getEquippedCurios();
                    for (int i = 0; i != equipped.getSlots(); i++) {
                        ItemStack curioStack = equipped.getStackInSlot(i);
                        if (!curioStack.isEmpty() && BatteryItem.isBoundToSpecificCrystal(curioStack, level.dimension(), worldPosition)) {
                            BatteryItem.clearBoundCrystal(curioStack);
                        }
                    }
                }
            }
        }

        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }


    public void setChunkForcedState(boolean shouldForce) {
        if (this.chunkCurrentlyForced == shouldForce) return;
        if (this.level instanceof ServerLevel serverLevel) {
            ChunkPos cp = new ChunkPos(this.worldPosition);
            serverLevel.setChunkForced(cp.x, cp.z, shouldForce);
            this.chunkCurrentlyForced = shouldForce;
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PlayerChargingCrystalBlockEntity crystal) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        // AE2-style Binding: placing a Battery in Slot 0 stamps it & saves the link on the Crystal even after you take it out!
        ItemStack slotBattery = crystal.inventory.getStackInSlot(BATTERY_BIND_SLOT);
        if (!slotBattery.isEmpty() && isValidBindBattery(slotBattery)) {
            crystal.boundBatteryCustomName = slotBattery.getHoverName().getString();
            String newId = BuiltInRegistries.ITEM.getKey(slotBattery.getItem()).toString();
            boolean alreadyBoundHere = newId.equals(crystal.boundBatteryId)
                    && BatteryItem.isBoundToSpecificCrystal(slotBattery, serverLevel.dimension(), pos);

            if (!alreadyBoundHere) {
                crystal.boundBatteryId = newId;
                BatteryItem.setBoundCrystal(slotBattery, serverLevel.dimension(), pos);
                crystal.inventory.setStackInSlot(BATTERY_BIND_SLOT, slotBattery);

                if (crystal.boundPlayerUuid == null) {
                    Player nearest = serverLevel.getNearestPlayer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 16.0, false);
                    if (nearest != null) crystal.setBoundOwner(nearest);
                }

                crystal.setChanged();
                serverLevel.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 0.7F, 1.3F);
                serverLevel.sendBlockUpdated(pos, state, state, 3);
            }
        }


        boolean isBound = crystal.boundPlayerUuid != null && !crystal.boundBatteryId.isEmpty();
        long upkeep = CuriosAndUtilityConfig.CHARGING_CRYSTAL_CHUNK_LOAD_FE_PER_TICK.get();

        // Chunk Loader Upgrade: forces chunk while bound & powered (even after taking the Battery out!)
        boolean wantForce = isBound && crystal.hasChunkLoaderUpgrade() && crystal.energyStorage.getLongEnergyStored() >= upkeep;
        if (wantForce) {
            if (upkeep > 0) crystal.energyStorage.consumeEnergyInternal(upkeep);
            crystal.setChunkForcedState(true);
        } else {
            crystal.setChunkForcedState(false);
        }

        if (!isBound || !crystal.canRunWithRedstone() || crystal.energyStorage.getLongEnergyStored() <= 0) return;

        ServerPlayer targetPlayer = serverLevel.getServer().getPlayerList().getPlayer(crystal.boundPlayerUuid);
        if (targetPlayer == null || !targetPlayer.isAlive()) return;

        boolean sameDimension = targetPlayer.level().dimension() == serverLevel.dimension();
        if (!sameDimension && !crystal.hasCrossDimUpgrade()) return;

        long transferBudget = Math.min(crystal.getEffectiveTransferRate(), crystal.energyStorage.getLongEnergyStored());
        if (transferBudget <= 0) return;

        ResourceLocation targetBatteryRl = ResourceLocation.tryParse(crystal.boundBatteryId);
        if (targetBatteryRl == null) return;

        // Charge the bound Battery carried in the player's inventory (only charges batteries linked to THIS crystal!)
        for (int i = 0; i != targetPlayer.getInventory().getContainerSize(); i++) {
            ItemStack invStack = targetPlayer.getInventory().getItem(i);
            if (!invStack.isEmpty()
                    && BuiltInRegistries.ITEM.getKey(invStack.getItem()).equals(targetBatteryRl)
                    && BatteryItem.isBoundToSpecificCrystal(invStack, serverLevel.dimension(), pos)) {
                IEnergyStorage batEnergy = invStack.getCapability(Capabilities.EnergyStorage.ITEM);
                if (batEnergy != null && batEnergy.canReceive() && transferBudget > 0) {
                    int pushed = batEnergy.receiveEnergy((int) Math.min(Integer.MAX_VALUE, transferBudget), false);
                    if (pushed > 0) {
                        crystal.energyStorage.consumeEnergyInternal(pushed);
                        transferBudget -= pushed;
                    }
                }
            }
        }
// Also check Curios equipped slots for the bound Battery
        if (transferBudget > 0 && ModList.get().isLoaded("curios")) {
            var curioOpt = top.theillusivec4.curios.api.CuriosApi.getCuriosInventory(targetPlayer);
            if (curioOpt.isPresent()) {
                var equipped = curioOpt.get().getEquippedCurios();
                for (int i = 0; i != equipped.getSlots(); i++) {
                    ItemStack curioStack = equipped.getStackInSlot(i);
                    if (!curioStack.isEmpty()
                            && BuiltInRegistries.ITEM.getKey(curioStack.getItem()).equals(targetBatteryRl)
                            && BatteryItem.isBoundToSpecificCrystal(curioStack, serverLevel.dimension(), pos)) {
                        IEnergyStorage batEnergy = curioStack.getCapability(Capabilities.EnergyStorage.ITEM);
                        if (batEnergy != null && batEnergy.canReceive() && transferBudget > 0) {
                            int pushed = batEnergy.receiveEnergy((int) Math.min(Integer.MAX_VALUE, transferBudget), false);
                            if (pushed > 0) {
                                crystal.energyStorage.consumeEnergyInternal(pushed);
                                transferBudget -= pushed;
                            }
                        }
                    }
                }
            }
        }
    }
    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        return switch (slot) {
            case BATTERY_BIND_SLOT -> isValidBindBattery(stack);
            case CAP_SLOT_1, CAP_SLOT_2, CAP_SLOT_3 ->
                    stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.CAPACITY;
            case CHUNK_LOADER_SLOT -> stack.is(ItemsRegister.CHUNK_LOADER_UPGRADE.get());
            case CROSS_DIM_SLOT -> stack.is(ItemsRegister.CROSS_DIMENSION_UPGRADE.get());
            default -> false;
        };
    }
    @Override protected Set getInputSlots() { return Set.of(); }
    @Override protected Set getOutputSlots() { return Set.of(); }
    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i != inventory.getSlots(); i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }
    @Override public Component getDisplayName() { return Component.translatable("block.mystictools.player_charging_crystal"); }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        if (this.boundPlayerUuid == null) setBoundOwner(player);
        return new PlayerChargingCrystalMenu(containerId, playerInventory, this, this.data);
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (boundPlayerUuid != null) tag.putUUID("BoundPlayer", boundPlayerUuid);
        tag.putString("BoundPlayerName", boundPlayerName);
        tag.putString("BoundBatteryId", boundBatteryId);
        tag.putString("BoundBatteryCustomName", boundBatteryCustomName);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        boundPlayerUuid = tag.hasUUID("BoundPlayer") ? tag.getUUID("BoundPlayer") : null;
        boundPlayerName = tag.getString("BoundPlayerName");
        boundBatteryId = tag.getString("BoundBatteryId");
        boundBatteryCustomName = tag.getString("BoundBatteryCustomName");
    }
    @Override public CompoundTag getUpdateTag(HolderLookup.Provider registries) { return saveWithoutMetadata(registries); }
    @Override public @Nullable net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener> getUpdatePacket() {
        return net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket.create(this);
    }
}