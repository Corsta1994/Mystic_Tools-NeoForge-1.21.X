package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.custom.MagneticAttractionRingItem;
import net.corstagamingmods.mystictools.screen.custom.MagnetInhibitorMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ArcaneMagnetInhibitorBlockEntity extends BlockEntity implements MenuProvider {

    private static final Map<ResourceKey<Level>, Set<BlockPos>> ACTIVE_INHIBITORS = new ConcurrentHashMap<>();

    static {
        MagneticAttractionRingItem.registerInhibitorHook((level, itemPos, stack) -> {
            Set<BlockPos> positions = ACTIVE_INHIBITORS.get(level.dimension());
            if (positions == null || positions.isEmpty()) return false;

            for (BlockPos pos : positions) {
                if (!level.isLoaded(pos)) continue;
                if (level.getBlockEntity(pos) instanceof ArcaneMagnetInhibitorBlockEntity inhibitor) {
                    if (inhibitor.isInhibiting(itemPos, stack)) {
                        return true;
                    }
                }
            }
            return false;
        });
    }

    private int radius;
    private boolean whitelist = false; // false = Block ALL items except listed; true = Block ONLY listed items
    private int redstoneMode = 0;      // 0 = Always Active, 1 = Redstone High, 2 = Redstone Low

    public final SimpleContainer upgradeContainer = new SimpleContainer(2) {
        @Override
        public void setChanged() {
            super.setChanged();
            ArcaneMagnetInhibitorBlockEntity.this.setChanged();
        }
    };

    public final SimpleContainer filterContainer = new SimpleContainer(27) {
        @Override
        public void setChanged() {
            super.setChanged();
            ArcaneMagnetInhibitorBlockEntity.this.setChanged();
        }
    };

    public final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> radius;
                case 1 -> whitelist ? 1 : 0;
                case 2 -> redstoneMode;
                case 3 -> getUnlockedFilterSlots();
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> radius = value;
                case 1 -> whitelist = (value == 1);
                case 2 -> redstoneMode = value;
            }
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public ArcaneMagnetInhibitorBlockEntity(BlockPos pos, BlockState state) {
        super(CustomBlockEntities.ARCANE_MAGNET_INHIBITOR_BE.get(), pos, state);
        this.radius = CuriosAndUtilityConfig.MAGNET_INHIBITOR_DEFAULT_RADIUS.get();
    }

    public int getRadius() { return radius; }
    public boolean isWhitelist() { return whitelist; }
    public int getRedstoneMode() { return redstoneMode; }

    public void setRadius(int newRadius) {
        int max = CuriosAndUtilityConfig.MAGNET_INHIBITOR_MAX_RADIUS.get();
        this.radius = Math.max(1, Math.min(max, newRadius));
        setChanged();
    }

    public void toggleWhitelist() {
        this.whitelist = !this.whitelist;
        setChanged();
    }

    public void cycleRedstoneMode() {
        this.redstoneMode = (this.redstoneMode + 1) % 3;
        setChanged();
    }

    public int getUnlockedFilterSlots() {
        int expansions = 0;
        for (int i = 0; i < upgradeContainer.getContainerSize(); i++) {
            if (upgradeContainer.getItem(i).is(ItemsRegister.PIPE_FILTER_EXPANSION_UPGRADE.get())) {
                expansions++;
            }
        }
        return 9 + (expansions * 9);
    }

    public boolean isRedstoneEnabled() {
        if (level == null) return true;
        boolean powered = level.hasNeighborSignal(worldPosition);
        return switch (redstoneMode) {
            case 1 -> powered;
            case 2 -> !powered;
            default -> true;
        };
    }

    public boolean isInhibiting(BlockPos itemPos, ItemStack stack) {
        if (!isRedstoneEnabled()) return false;
        if (Math.abs(itemPos.getX() - worldPosition.getX()) > radius
                || Math.abs(itemPos.getY() - worldPosition.getY()) > radius
                || Math.abs(itemPos.getZ() - worldPosition.getZ()) > radius) {
            return false;
        }

        int unlocked = getUnlockedFilterSlots();
        boolean anyConfigured = false;
        boolean matched = false;
        for (int i = 0; i < unlocked; i++) {
            ItemStack f = filterContainer.getItem(i);
            if (!f.isEmpty()) {
                anyConfigured = true;
                if (ItemStack.isSameItem(f, stack)) {
                    matched = true;
                    break;
                }
            }
        }

        if (!anyConfigured) {
            return !whitelist; // Empty blacklist blocks ALL items; empty whitelist blocks nothing
        }
        return whitelist ? matched : !matched;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ArcaneMagnetInhibitorBlockEntity inhibitor) {
        ACTIVE_INHIBITORS.computeIfAbsent(level.dimension(), k -> ConcurrentHashMap.newKeySet()).add(pos);

        if (level.isClientSide() || level.getGameTime() % 4 != 0) return;

        int r = inhibitor.getRadius();
        net.minecraft.world.phys.AABB scanBox = new net.minecraft.world.phys.AABB(pos).inflate(r + 1.0D);

        for (net.minecraft.world.entity.item.ItemEntity itemEntity : level.getEntitiesOfClass(
                net.minecraft.world.entity.item.ItemEntity.class, scanBox)) {
            if (!itemEntity.isAlive()) continue;

            boolean blocked = inhibitor.isInhibiting(itemEntity.blockPosition(), itemEntity.getItem());
            var data = itemEntity.getPersistentData();

            if (blocked) {
                // Standard cross-mod tag respected by Botania, Ender IO, Thermal, AE2, Sophisticated Backpacks, etc.
                data.putBoolean("PreventRemoteMovement", true);
                data.putBoolean("AllowMachineRemoteMovement", true); // Still allows vacuum hoppers / item collectors if desired!

                // Counteract brute-force magnets that ignore PreventRemoteMovement
                var vel = itemEntity.getDeltaMovement();
                if (!itemEntity.onGround() && vel.y >= -0.02 && (Math.abs(vel.x) > 0.08 || Math.abs(vel.z) > 0.08)) {
                    itemEntity.setDeltaMovement(vel.x * 0.15, Math.min(vel.y, 0.0), vel.z * 0.15);
                }
            } else if (data.getBoolean("PreventRemoteMovement")) {
                data.remove("PreventRemoteMovement");
                data.remove("AllowMachineRemoteMovement");
            }
        }
    }


    public void onRemovedFromWorld() {
        if (level != null) {
            Set<BlockPos> set = ACTIVE_INHIBITORS.get(level.dimension());
            if (set != null) set.remove(worldPosition);
        }
    }

    @Override
    public void setRemoved() {
        onRemovedFromWorld();
        super.setRemoved();
    }

    public void drops() {
        if (level != null) {
            Containers.dropContents(level, worldPosition, upgradeContainer);
        }
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.mystictools.arcane_magnet_inhibitor");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new MagnetInhibitorMenu(containerId, playerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Radius", radius);
        tag.putBoolean("Whitelist", whitelist);
        tag.putInt("RedstoneMode", redstoneMode);

        ListTag upgList = new ListTag();
        for (int i = 0; i < 2; i++) {
            ItemStack s = upgradeContainer.getItem(i);
            upgList.add(s.isEmpty() ? new CompoundTag() : s.save(registries, new CompoundTag()));
        }
        tag.put("Upgrades", upgList);

        ListTag filterList = new ListTag();
        for (int i = 0; i < 27; i++) {
            ItemStack s = filterContainer.getItem(i);
            filterList.add(s.isEmpty() ? new CompoundTag() : s.save(registries, new CompoundTag()));
        }
        tag.put("Filters", filterList);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Radius")) radius = tag.getInt("Radius");
        if (tag.contains("Whitelist")) whitelist = tag.getBoolean("Whitelist");
        if (tag.contains("RedstoneMode")) redstoneMode = tag.getInt("RedstoneMode");

        if (tag.contains("Upgrades", Tag.TAG_LIST)) {
            ListTag upgList = tag.getList("Upgrades", Tag.TAG_COMPOUND);
            for (int i = 0; i < Math.min(2, upgList.size()); i++) {
                CompoundTag itemTag = upgList.getCompound(i);
                upgradeContainer.setItem(i, itemTag.isEmpty() ? ItemStack.EMPTY : ItemStack.parseOptional(registries, itemTag));
            }
        }

        if (tag.contains("Filters", Tag.TAG_LIST)) {
            ListTag filterList = tag.getList("Filters", Tag.TAG_COMPOUND);
            for (int i = 0; i < Math.min(27, filterList.size()); i++) {
                CompoundTag itemTag = filterList.getCompound(i);
                filterContainer.setItem(i, itemTag.isEmpty() ? ItemStack.EMPTY : ItemStack.parseOptional(registries, itemTag));
            }
        }
    }
}
