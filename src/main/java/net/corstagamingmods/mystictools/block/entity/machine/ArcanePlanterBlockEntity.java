package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.recipe.FertilizerDataManager;
import net.corstagamingmods.mystictools.screen.custom.ArcanePlanterMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class ArcanePlanterBlockEntity extends AbstractMachineBlockEntity {
    public static final int SEED_START = 0;
    public static final int SEED_END = 8; // 9 seed/sapling slots (3x3)
    public static final int FERT_START = 9;
    public static final int FERT_END = 11; // 3 fertilizer slots
    public static final int UPGRADE_SLOT_1 = 12;
    public static final int UPGRADE_SLOT_2 = 13;
    public static final int UPGRADE_SLOT_3 = 14;

    private static final Map<ResourceKey<Level>, Set<BlockPos>> WATERED_PLANTERS = new ConcurrentHashMap<>();

    private int radius = 4; // 1=3x3, 2=5x5, 3=7x7, 4=9x9 centered on planter
    private boolean showAreaPreview = false;
    private int fertilizerUsesRemaining = 0;
    private int activeGrowthBonus = 0;

    public final FluidTank waterTank = new FluidTank(MachinesConfig.PLANTER_WATER_CAPACITY.get()) {
        @Override
        public boolean isFluidValid(FluidStack stack) {
            return stack.getFluid() == Fluids.WATER;
        }

        @Override
        protected void onContentsChanged() {
            setChanged();
        }
    };

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            long stored = energyStorage.getLongEnergyStored();
            long max = energyStorage.getLongMaxEnergyStored();
            return switch (index) {
                case 0 -> radius;
                case 1 -> showAreaPreview ? 1 : 0;
                case 2 -> waterTank.getFluidAmount();
                case 3 -> waterTank.getCapacity();
                case 4 -> activeGrowthBonus;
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
                case 0 -> radius = value;
                case 1 -> showAreaPreview = (value == 1);
                case 2 -> waterTank.setFluid(new FluidStack(Fluids.WATER, value));
                case 4 -> activeGrowthBonus = value;
            }
        }

        @Override
        public int getCount() {
            return 9;
        }
    };

    public ArcanePlanterBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.ARCANE_PLANTER_BE.get(),
                pos,
                state,
                15,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.PLANTER_CAPACITY.get(),
                MachinesConfig.PLANTER_MAX_TRANSFER.get(),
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

    public boolean isShowAreaPreview() {
        return showAreaPreview;
    }

    public void cycleRadius() {
        int max = MachinesConfig.HARVESTER_MAX_RADIUS.get();
        this.radius = (this.radius % max) + 1;
        setChanged();
    }

    public void toggleShowAreaPreview() {
        this.showAreaPreview = !this.showAreaPreview;
        setChanged();
    }

    private static boolean isInsideWateredPlanter(ServerLevel level, BlockPos targetPos) {
        Set<BlockPos> planters = WATERED_PLANTERS.get(level.dimension());
        if (planters == null || planters.isEmpty()) {
            return false;
        }
        for (BlockPos pPos : planters) {
            int dx = Math.abs(targetPos.getX() - pPos.getX());
            int dz = Math.abs(targetPos.getZ() - pPos.getZ());
            int dy = targetPos.getY() - pPos.getY();
            if (dx <= 8 && dz <= 8 && dy >= 1 && dy <= 4) {
                return true;
            }
        }
        return false;
    }

    private static final Map<ResourceKey<Level>, Set<BlockPos>> SUSTAINED_CANE = new ConcurrentHashMap<>();

    @SubscribeEvent
    public static void onBlockBroken(BlockEvent.BreakEvent event) {
        if (event.getLevel() instanceof ServerLevel level) {
            Set<BlockPos> caneSet = SUSTAINED_CANE.get(level.dimension());
            if (caneSet != null) {
                caneSet.remove(event.getPos());
            }
        }
    }


    public static void serverTick(Level level, BlockPos pos, BlockState state, ArcanePlanterBlockEntity planter) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        boolean hasWater = planter.waterTank.getFluidAmount() >= Math.max(1, MachinesConfig.PLANTER_WATER_PER_CYCLE.get());
        Set<BlockPos> activeSet = WATERED_PLANTERS.computeIfAbsent(level.dimension(), k -> ConcurrentHashMap.newKeySet());
        if (hasWater) {
            activeSet.add(pos);
            // Keep sustained Sugar Cane from popping due to dry-soil neighbor ticks
            Set<BlockPos> caneSet = SUSTAINED_CANE.get(level.dimension());
            if (hasWater && caneSet != null && !caneSet.isEmpty()) {
                for (BlockPos canePos : Set.copyOf(caneSet)) {
                    if (Math.abs(canePos.getX() - pos.getX()) <= planter.radius
                            && Math.abs(canePos.getZ() - pos.getZ()) <= planter.radius
                            && canePos.getY() == pos.getY() + 1) {
                        if (serverLevel.getBlockState(canePos).isAir()) {
                            serverLevel.setBlock(canePos, Blocks.SUGAR_CANE.defaultBlockState(), 2);
                        }
                    }
                }
            }
        } else {
            activeSet.remove(pos);
        }

        if (level.getGameTime() % 8 == 0 && planter.autoInput) {
            planter.pullItemsFromNeighbors();
        }

        if (!planter.canRunWithRedstone()) return;

        int r = planter.radius;
        if (planter.showAreaPreview && level.getGameTime() % 15 == 0) {
            planter.spawnPreviewParticles(serverLevel, pos, r);
        }

        int interval = Math.max(2, (int) Math.round(16.0 / planter.getSpeedMultiplier()));
        if (level.getGameTime() % interval != 0) return;

        // 1. Hydrate farmland in range if water is available
        int waterCost = MachinesConfig.PLANTER_WATER_PER_CYCLE.get();
        boolean hydratedAny = false;
        if (planter.waterTank.getFluidAmount() >= waterCost) {
            for (int dx = -r; dx <= r; dx++) {
                for (int dz = -r; dz <= r; dz++) {
                    if (dx == 0 && dz == 0) continue;
                    BlockPos groundPos = pos.offset(dx, 0, dz);
                    BlockState groundState = level.getBlockState(groundPos);
                    if (groundState.getBlock() instanceof FarmBlock && groundState.getValue(FarmBlock.MOISTURE) < 7) {
                        level.setBlock(groundPos, groundState.setValue(FarmBlock.MOISTURE, 7), 2);
                        hydratedAny = true;
                    }
                }
            }
            if (hydratedAny && waterCost > 0) {
                planter.waterTank.drain(waterCost, IFluidHandler.FluidAction.EXECUTE);
            }
        }
// 2. Plant seeds/saplings/bushes/cactus/sugarcane across the centered (2r+1)x(2r+1) grid
        long fePerPlant = Math.max(1L, Math.round(MachinesConfig.PLANTER_ENERGY_PER_PLANT.get() * planter.getEfficiencyMultiplier()));
        int plantedCount = 0;
        int maxPerCycle = Math.max(1, (int) Math.round(planter.getSpeedMultiplier()));
        for (int dx = -r; dx <= r && plantedCount < maxPerCycle; dx++) {
            for (int dz = -r; dz <= r && plantedCount < maxPerCycle; dz++) {
                if (dx == 0 && dz == 0) continue;
                BlockPos groundPos = pos.offset(dx, 0, dz);
                BlockPos plantPos = groundPos.above();
                if (!level.getBlockState(plantPos).isAir()) continue;
                if (planter.tryPlantAt(serverLevel, groundPos, plantPos, fePerPlant)) {
                    plantedCount++;
                }
            }
        }
// 3. Consume Fertilizer to boost growth speed of planted crops/saplings/bushes in range
        planter.tickFertilizerGrowth(serverLevel, pos, r);
    }
    private boolean tryPlantAt(ServerLevel level, BlockPos groundPos, BlockPos plantPos, long feCost) {
        if (energyStorage.getLongEnergyStored() < feCost) return false;
        for (int slot = SEED_START; slot <= SEED_END; slot++) {
            ItemStack seedStack = inventory.getStackInSlot(slot);
            if (seedStack.isEmpty() || !(seedStack.getItem() instanceof BlockItem blockItem)) continue;
            Block toPlant = blockItem.getBlock();
            BlockState plantState = toPlant.defaultBlockState();
            BlockState groundState = level.getBlockState(groundPos);
// A. Crops -> automatically till dirt/grass to farmland if needed
            if (toPlant instanceof CropBlock) {
                if (!(groundState.getBlock() instanceof FarmBlock)) {
                    if (groundState.is(BlockTags.DIRT) || groundState.is(Blocks.GRASS_BLOCK)) {
                        int moisture = waterTank.getFluidAmount() > 0 ? 7 : 0;
                        level.setBlock(groundPos, Blocks.FARMLAND.defaultBlockState().setValue(FarmBlock.MOISTURE, moisture), 3);
                    } else {
                        continue;
                    }
                }
                if (plantState.canSurvive(level, plantPos)) {
                    level.setBlock(plantPos, plantState, 3);
                    seedStack.shrink(1);
                    energyStorage.consumeEnergyInternal(feCost);
                    setChanged();
                    return true;
                }
            }
// B. Cactus -> requires sand/red sand AND all 4 horizontal neighbors empty!
            if (toPlant instanceof CactusBlock) {
                if (!groundState.is(BlockTags.SAND)) continue;
                boolean clearNeighbors = true;
                for (Direction dir : Direction.Plane.HORIZONTAL) {
                    if (!level.getBlockState(plantPos.relative(dir)).isAir()) {
                        clearNeighbors = false;
                        break;
                    }
                }
                if (clearNeighbors && plantState.canSurvive(level, plantPos)) {
                    level.setBlock(plantPos, plantState, 3);
                    seedStack.shrink(1);
                    energyStorage.consumeEnergyInternal(feCost);
                    setChanged();
                    return true;
                }
            }
            // C. Sugar Cane -> plants next to existing water, OR uses 1,000 mB from the water tank to create an adjacent water source!
            if (toPlant instanceof SugarCaneBlock) {
                boolean validSoil = groundState.is(BlockTags.DIRT) || groundState.is(Blocks.GRASS_BLOCK) || groundState.is(BlockTags.SAND);
                if (!validSoil) continue;

                if (!plantState.canSurvive(level, plantPos) && waterTank.getFluidAmount() >= 1000) {
                    // Create a real water source in an adjacent ground slot within range
                    for (Direction dir : Direction.Plane.HORIZONTAL) {
                        BlockPos adjGround = groundPos.relative(dir);
                        if (adjGround.equals(worldPosition)) continue;
                        BlockState adjState = level.getBlockState(adjGround);
                        if (Math.abs(adjGround.getX() - worldPosition.getX()) <= radius
                                && Math.abs(adjGround.getZ() - worldPosition.getZ()) <= radius
                                && !adjState.isAir()
                                && level.getBlockState(adjGround.above()).isAir()) {
                            // Drop displaced block above the Planter using standard loot (Grass/Podzol/Mycelium -> Dirt)
                            for (ItemStack drop : Block.getDrops(adjState, level, adjGround, level.getBlockEntity(adjGround))) {
                                if (!drop.isEmpty()) {
                                    Block.popResource(level, worldPosition.above(), drop);
                                }
                            }
                            level.setBlock(adjGround, Blocks.WATER.defaultBlockState(), 3);
                            waterTank.drain(1000, IFluidHandler.FluidAction.EXECUTE);
                            break;
                        }
                    }
                }

                if (plantState.canSurvive(level, plantPos)) {
                    level.setBlock(plantPos, plantState, 3);
                    seedStack.shrink(1);
                    energyStorage.consumeEnergyInternal(feCost);
                    setChanged();
                    return true;
                }
            }

// D. Saplings & Berry/Modded Bushes
            if (toPlant instanceof SaplingBlock || (toPlant instanceof BushBlock && !(toPlant instanceof CropBlock))) {
                if (plantState.canSurvive(level, plantPos)) {
                    level.setBlock(plantPos, plantState, 3);
                    seedStack.shrink(1);
                    energyStorage.consumeEnergyInternal(feCost);
                    setChanged();
                    return true;
                }
            }
        }
        return false;
    }
    private void tickFertilizerGrowth(ServerLevel level, BlockPos center, int r) {
        if (fertilizerUsesRemaining <= 0) {
            activeGrowthBonus = 0;
            for (int slot = FERT_START; slot <= FERT_END; slot++) {
                ItemStack fert = inventory.getStackInSlot(slot);
                if (FertilizerDataManager.isFertilizer(fert)) {
                    var stats = FertilizerDataManager.getStats(fert);
                    fert.shrink(1);
                    fertilizerUsesRemaining = stats.usesPerItem();
                    activeGrowthBonus = stats.growthTicks();
                    setChanged();
                    break;
                }
            }
        }
        if (fertilizerUsesRemaining <= 0 || activeGrowthBonus <= 0) return;
        boolean boostedAny = false;
        for (int i = 0; i < 4; i++) {
            int dx = level.random.nextInt(r * 2 + 1) - r;
            int dz = level.random.nextInt(r * 2 + 1) - r;
            if (dx == 0 && dz == 0) continue;
            BlockPos plantPos = center.offset(dx, 1, dz);
            BlockState plantState = level.getBlockState(plantPos);
            if (plantState.getBlock() instanceof BonemealableBlock && plantState.isRandomlyTicking()) {
                for (int t = 0; t < activeGrowthBonus; t++) {
                    plantState.randomTick(level, plantPos, level.random);
                }
                level.sendParticles(ParticleTypes.HAPPY_VILLAGER, plantPos.getX() + 0.5, plantPos.getY() + 0.5, plantPos.getZ() + 0.5, 2, 0.2, 0.2, 0.2, 0);
                boostedAny = true;
            }
        }
        if (boostedAny) {
            fertilizerUsesRemaining--;
            setChanged();
        }
    }
    private void spawnPreviewParticles(ServerLevel level, BlockPos center, int r) {
        for (int i = -r; i <= r; i++) {
            level.sendParticles(ParticleTypes.END_ROD, center.getX() + i + 0.5, center.getY() + 1.1, center.getZ() - r + 0.5, 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.END_ROD, center.getX() + i + 0.5, center.getY() + 1.1, center.getZ() + r + 0.5, 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.END_ROD, center.getX() - r + 0.5, center.getY() + 1.1, center.getZ() + i + 0.5, 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.END_ROD, center.getX() + r + 0.5, center.getY() + 1.1, center.getZ() + i + 0.5, 1, 0, 0, 0, 0);
        }
    }
    public void onRemovedFromWorld() {
        if (level != null) {
            Set set = WATERED_PLANTERS.get(level.dimension());
            if (set != null) set.remove(worldPosition);
        }
    }
    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot >= SEED_START && slot <= SEED_END) return stack.getItem() instanceof BlockItem;
        if (slot >= FERT_START && slot <= FERT_END) return FertilizerDataManager.isFertilizer(stack);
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
        return Set.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
    }
    @Override
    protected Set getOutputSlots() {
        return Set.of();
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
        return Component.translatable("block.mystictools.arcane_planter");
    }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new ArcanePlanterMenu(containerId, playerInventory, this, this.data);
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Radius", radius);
        tag.putBoolean("ShowPreview", showAreaPreview);
        tag.putInt("FertUses", fertilizerUsesRemaining);
        tag.putInt("GrowthBonus", activeGrowthBonus);
        waterTank.writeToNBT(registries, tag);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Radius")) radius = tag.getInt("Radius");
        if (tag.contains("ShowPreview")) showAreaPreview = tag.getBoolean("ShowPreview");
        fertilizerUsesRemaining = tag.getInt("FertUses");
        activeGrowthBonus = tag.getInt("GrowthBonus");
        waterTank.readFromNBT(registries, tag);
    }
}