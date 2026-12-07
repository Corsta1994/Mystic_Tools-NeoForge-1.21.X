package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.ArcaneHarvesterMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class ArcaneHarvesterBlockEntity extends AbstractMachineBlockEntity {
    public static final int OUTPUT_START = 0;
    public static final int OUTPUT_END = 14;
    public static final int UPGRADE_SLOT_1 = 15;
    public static final int UPGRADE_SLOT_2 = 16;
    public static final int UPGRADE_SLOT_3 = 17;

    private int radius = 4; // 1=3x3, 2=5x5, 3=7x7, 4=9x9
    private boolean preserveSeeds = true;
    private boolean showAreaPreview = false;

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            long stored = energyStorage.getLongEnergyStored();
            long max = energyStorage.getLongMaxEnergyStored();
            return switch (index) {
                case 0 -> radius;
                case 1 -> preserveSeeds ? 1 : 0;
                case 2 -> showAreaPreview ? 1 : 0;
                case 3 -> (int) stored;
                case 4 -> (int) (stored >>> 32);
                case 5 -> (int) max;
                case 6 -> (int) (max >>> 32);
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> radius = value;
                case 1 -> preserveSeeds = (value == 1);
                case 2 -> showAreaPreview = (value == 1);
            }
        }

        @Override
        public int getCount() {
            return 7;
        }
    };

    public ArcaneHarvesterBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.ARCANE_HARVESTER_BE.get(),
                pos,
                state,
                18,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.HARVESTER_CAPACITY.get(),
                MachinesConfig.HARVESTER_MAX_TRANSFER.get(),
                0L
        );
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
    }

    public int getRadius() {
        return radius;
    }

    public boolean isPreserveSeeds() {
        return preserveSeeds;
    }

    public boolean isShowAreaPreview() {
        return showAreaPreview;
    }

    public void cycleRadius() {
        int max = MachinesConfig.HARVESTER_MAX_RADIUS.get();
        this.radius = (this.radius % max) + 1;
        setChanged();
    }

    public void togglePreserveSeeds() {
        this.preserveSeeds = !this.preserveSeeds;
        setChanged();
    }

    public void toggleShowAreaPreview() {
        this.showAreaPreview = !this.showAreaPreview;
        setChanged();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ArcaneHarvesterBlockEntity harvester) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        if (level.getGameTime() % 8 == 0 && harvester.autoOutput) {
            harvester.pushItemsToNeighbors();
        }

        if (!harvester.canRunWithRedstone()) return;

        Direction facing = state.getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
        int r = harvester.radius;
        BlockPos areaCenter = pos.relative(facing, r + 1);

        if (harvester.showAreaPreview && level.getGameTime() % 15 == 0) {
            harvester.spawnPreviewParticles(serverLevel, areaCenter, r);
        }

        int interval = Math.max(2, (int) Math.round(12.0 / harvester.getSpeedMultiplier()));
        if (level.getGameTime() % interval != 0) return;

        long fePerBlock = Math.max(1L, Math.round(MachinesConfig.HARVESTER_ENERGY_PER_BLOCK.get() * harvester.getEfficiencyMultiplier()));
        int harvestedCount = 0;
        int maxPerCycle = Math.max(2, (int) Math.round(harvester.getSpeedMultiplier() * 2.0));

        for (int dx = -r; dx <= r && harvestedCount < maxPerCycle; dx++) {
            for (int dz = -r; dz <= r && harvestedCount < maxPerCycle; dz++) {
                BlockPos basePos = areaCenter.offset(dx, 0, dz);
                if (harvester.tryHarvestColumn(serverLevel, basePos, fePerBlock)) {
                    harvestedCount++;
                }
            }
        }
    }

    private boolean tryHarvestColumn(ServerLevel level, BlockPos basePos, long feCost) {
        if (energyStorage.getLongEnergyStored() < feCost) return false;

        // Scan up to 32 blocks tall so mega/tall trees are fully detected
        for (int dy = 32; dy >= -1; dy--) {
            BlockPos targetPos = basePos.above(dy);
            BlockState targetState = level.getBlockState(targetPos);
            Block block = targetState.getBlock();

            if (targetState.isAir() || block instanceof SaplingBlock) continue;

            // 1. Mature Crops (Vanilla & Modded CropBlock)
            if (block instanceof CropBlock crop && crop.isMaxAge(targetState)) {
                List<ItemStack> drops = collectBlockDrops(level, targetPos, targetState, ItemStack.EMPTY);
                if (!canInsertAll(drops)) return false;

                energyStorage.consumeEnergyInternal(feCost);
                if (preserveSeeds) {
                    boolean removedSeed = false;
                    for (ItemStack d : drops) {
                        if (!removedSeed && d.is(block.asItem())) {
                            d.shrink(1);
                            removedSeed = true;
                        }
                    }
                    level.setBlock(targetPos, crop.getStateForAge(0), 3);
                } else {
                    level.destroyBlock(targetPos, false);
                }
                insertAll(drops);
                return true;
            }

            // 2. Berry Bushes
            if (block instanceof SweetBerryBushBlock && targetState.hasProperty(SweetBerryBushBlock.AGE)) {
                int age = targetState.getValue(SweetBerryBushBlock.AGE);
                if (age >= 2) {
                    List<ItemStack> drops = collectBlockDrops(level, targetPos, targetState, ItemStack.EMPTY);
                    if (!canInsertAll(drops)) return false;

                    energyStorage.consumeEnergyInternal(feCost);
                    if (preserveSeeds) {
                        level.setBlock(targetPos, targetState.setValue(SweetBerryBushBlock.AGE, 1), 3);
                    } else {
                        level.destroyBlock(targetPos, false);
                    }
                    insertAll(drops);
                    return true;
                }
            }

            // 3. Modded Bushes (when Collect-All mode is active)
            if (!preserveSeeds && block instanceof BushBlock && !(block instanceof CropBlock)) {
                List<ItemStack> drops = collectBlockDrops(level, targetPos, targetState, ItemStack.EMPTY);
                if (!canInsertAll(drops)) return false;
                energyStorage.consumeEnergyInternal(feCost);
                level.destroyBlock(targetPos, false);
                insertAll(drops);
                return true;
            }

            // 4. Sugar Cane & Cactus (leaves bottom block when preserveSeeds is true)
            if (block instanceof SugarCaneBlock || block instanceof CactusBlock) {
                if (preserveSeeds && dy == 0) continue;
                List<ItemStack> drops = collectBlockDrops(level, targetPos, targetState, ItemStack.EMPTY);
                if (!canInsertAll(drops)) return false;
                energyStorage.consumeEnergyInternal(feCost);
                level.destroyBlock(targetPos, false);
                insertAll(drops);
                return true;
            }

            // 5. Trees (Flood-fills connected Logs & Leaves up to 32 blocks high, even outside horizontal radius!)
            if (targetState.is(BlockTags.LOGS) || targetState.is(BlockTags.LEAVES)) {
                return fellConnectedTree(level, targetPos, feCost);
            }
        }
        return false;
    }
    private boolean fellConnectedTree(ServerLevel level, BlockPos startPos, long feCost) {
        Queue<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        queue.add(startPos);
        visited.add(startPos);

        int broken = 0;
        while (!queue.isEmpty() && broken < 128) {
            if (energyStorage.getLongEnergyStored() < feCost) break;

            BlockPos current = queue.poll();
            BlockState state = level.getBlockState(current);
            if (!state.is(BlockTags.LOGS) && !state.is(BlockTags.LEAVES)) continue;
            ItemStack tool = state.is(BlockTags.LEAVES) ? ItemStack.EMPTY : new ItemStack(Items.DIAMOND_AXE);
            List<ItemStack> drops = collectBlockDrops(level, current, state, tool);
            if (!canInsertAll(drops)) break;
            energyStorage.consumeEnergyInternal(feCost);
            level.destroyBlock(current, false);
            insertAll(drops);
            broken++;
// Expand to neighboring logs & leaves within 4 blocks of the tree trunk
            for (int ox = -1; ox <= 1; ox++) {
                for (int oy = -1; oy <= 1; oy++) {
                    for (int oz = -1; oz <= 1; oz++) {
                        if (ox == 0 && oy == 0 && oz == 0) continue;
                        BlockPos next = current.offset(ox, oy, oz);
                        if (!visited.contains(next) && visited.size() < 256) {
                            visited.add(next);
                            BlockState nextState = level.getBlockState(next);
                            if (nextState.is(BlockTags.LOGS) || nextState.is(BlockTags.LEAVES)) {
                                queue.add(next);
                            }
                        }
                    }
                }
            }
        }
        return broken > 0;
    }
    private List collectBlockDrops(ServerLevel level, BlockPos pos, BlockState state, ItemStack tool) {
        LootParams.Builder builder = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
                .withParameter(LootContextParams.TOOL, tool)
                .withOptionalParameter(LootContextParams.BLOCK_ENTITY, level.getBlockEntity(pos));
        List result = new ArrayList<>();
        for (ItemStack s : state.getDrops(builder)) {
            if (!s.isEmpty()) {
                result.add(s.copy());
            }
        }
        return result;
    }
    private boolean canInsertAll(List<ItemStack> drops) {
        for (ItemStack drop : drops) {
            if (drop.isEmpty()) continue;
            ItemStack rem = drop.copy();
            for (int slot = OUTPUT_START; slot <= OUTPUT_END; slot++) {
                rem = inventory.insertItem(slot, rem, true);
                if (rem.isEmpty()) break;
            }
            if (!rem.isEmpty()) return false;
        }
        return true;
    }

    private void insertAll(List<ItemStack> drops) {
        for (ItemStack drop : drops) {
            if (drop.isEmpty()) continue;
            ItemStack rem = drop.copy();
            for (int slot = OUTPUT_START; slot <= OUTPUT_END; slot++) {
                rem = inventory.insertItem(slot, rem, false);
                if (rem.isEmpty()) break;
            }
        }
        setChanged();
    }
    private void spawnPreviewParticles(ServerLevel level, BlockPos center, int r) {
        for (int i = -r; i <= r; i++) {
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, center.getX() + i + 0.5, center.getY() + 0.2, center.getZ() - r + 0.5, 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, center.getX() + i + 0.5, center.getY() + 0.2, center.getZ() + r + 0.5, 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, center.getX() - r + 0.5, center.getY() + 0.2, center.getZ() + i + 0.5, 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, center.getX() + r + 0.5, center.getY() + 0.2, center.getZ() + i + 0.5, 1, 0, 0, 0, 0);
        }
    }
    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot >= OUTPUT_START && slot <= OUTPUT_END) return true;
        if (slot == UPGRADE_SLOT_1) {
            return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.SPEED;
        }
        if (slot == UPGRADE_SLOT_2) {
            return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.EFFICIENCY;
        }
        if (slot == UPGRADE_SLOT_3) {
            return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.CAPACITY;
        }
        return false;
    }
    @Override
    protected Set getInputSlots() {
        return Set.of();
    }
    @Override
    protected Set getOutputSlots() {
        return Set.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14);
    }
    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < inventory.getSlots(); i++) {
            container.setItem(i, inventory.getStackInSlot(i));
        }
        Containers.dropContents(level, worldPosition, container);
    }
    @Override
    public Component getDisplayName() {
        return Component.translatable("block.mystictools.arcane_harvester");
    }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new ArcaneHarvesterMenu(containerId, playerInventory, this, this.data);
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Radius", radius);
        tag.putBoolean("PreserveSeeds", preserveSeeds);
        tag.putBoolean("ShowPreview", showAreaPreview);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Radius")) radius = tag.getInt("Radius");
        if (tag.contains("PreserveSeeds")) preserveSeeds = tag.getBoolean("PreserveSeeds");
        if (tag.contains("ShowPreview")) showAreaPreview = tag.getBoolean("ShowPreview");
    }
}