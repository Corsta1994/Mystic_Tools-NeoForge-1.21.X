package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.WorldAndCommandsConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.SolarPanelMenu;
import net.corstagamingmods.mystictools.worldgen.ModWorldGen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.function.Supplier;

public class SolarPanelBlockEntity extends AbstractMachineBlockEntity {

    public enum SolarTier {
        BASIC(1, 50_000L, 64L, CustomBlockEntities.BASIC_SOLAR_BE::get),
        STEEL(2, 250_000L, 256L, CustomBlockEntities.STEEL_SOLAR_BE::get),
        RED_STEEL(3, 1_000_000L, 1_024L, CustomBlockEntities.RED_STEEL_SOLAR_BE::get),
        MYSTIC(4, 5_000_000L, 4_096L, CustomBlockEntities.MYSTIC_SOLAR_BE::get),
        MYTHIC(5, 25_000_000L, 16_384L, CustomBlockEntities.MYTHIC_SOLAR_BE::get);

        public final int level;
        public final long baseCapacity;
        public final long baseOutput;
        public final Supplier<BlockEntityType<SolarPanelBlockEntity>> beType;

        SolarTier(int level, long baseCapacity, long baseOutput, Supplier<BlockEntityType<SolarPanelBlockEntity>> beType) {
            this.level = level;
            this.baseCapacity = baseCapacity;
            this.baseOutput = baseOutput;
            this.beType = beType;
        }

        public BlockEntityType<SolarPanelBlockEntity> getType() {
            return beType.get();
        }
    }

    public static final int UPGRADE_SPEED = 0;
    public static final int UPGRADE_EFFICIENCY = 1;
    public static final int UPGRADE_CAPACITY = 2;

    private final SolarTier solarTier;
    private long currentGenerating = 0L;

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
                case 4 -> (int) currentGenerating;
                case 5 -> (int) (currentGenerating >>> 32);
                case 6 -> getSkyEfficiencyPublic();
                default -> 0;
            };
        }

        @Override public void set(int index, int value) {}
        @Override public int getCount() { return 7; }
    };


    public SolarPanelBlockEntity(BlockPos pos, BlockState state, SolarTier solarTier) {
        super(
                solarTier.getType(),
                pos,
                state,
                3,
                new int[]{UPGRADE_SPEED, UPGRADE_EFFICIENCY, UPGRADE_CAPACITY},
                solarTier.baseCapacity,
                0L,
                solarTier.baseOutput * 2L
        );
        this.solarTier = solarTier;
        for (RelativeSide side : RelativeSide.values()) {
            sideModes.put(side, side == RelativeSide.TOP ? SideMode.NONE : SideMode.OUTPUT);
        }
    }

    public SolarTier getSolarTier() {
        return solarTier;
    }

    public long getEnergyStoredPublic() {
        return energyStorage.getLongEnergyStored();
    }

    public long getMaxEnergyPublic() {
        return energyStorage.getLongMaxEnergyStored();
    }

    public long getCurrentFePerTickPublic() {
        return currentGenerating;
    }

    public int getSkyEfficiencyPublic() {
        if (level == null || !level.canSeeSky(worldPosition.above())) {
            return 0;
        }
        if (level.dimension() == ModWorldGen.MINING_DIMENSION_KEY && WorldAndCommandsConfig.MINING_DIM_ALWAYS_DAY.getAsBoolean()) {
            return 100;
        }
        if (!level.isDay()) {
            return 0;
        }
        // Smooth sun-angle curve from sunrise (0%) -> noon (100%) -> sunset (0%)
        float angle = level.getSunAngle(1.0F);
        double sunHeight = Math.cos(angle);
        return (int) Math.round(Math.max(0.0, Math.min(1.0, sunHeight)) * 100.0);
    }

    private int countUpgrade(int slot, MachineUpgradeItem.Type type) {
        ItemStack s = inventory.getStackInSlot(slot);
        return (s.getItem() instanceof MachineUpgradeItem up && up.getType() == type) ? s.getCount() : 0;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, SolarPanelBlockEntity panel) {
        panel.currentGenerating = 0L;

        if (panel.canRunWithRedstone() && level.canSeeSky(pos.above())) {
            boolean isMiningDimNoon = level.dimension() == ModWorldGen.MINING_DIMENSION_KEY
                    && WorldAndCommandsConfig.MINING_DIM_ALWAYS_DAY.getAsBoolean();
            boolean isDaylight = isMiningDimNoon || (level.isDay() && level.getSkyDarken() < 4);

            // BASIC, STEEL, and RED_STEEL generate 0 FE at night; MYSTIC and MYTHIC trickle 15% at night
            if (isDaylight || panel.solarTier.level >= 4) {
                double nightFactor = isDaylight ? 1.0 : 0.15;
                int speedCount = panel.countUpgrade(UPGRADE_SPEED, MachineUpgradeItem.Type.SPEED);
                int effCount = panel.countUpgrade(UPGRADE_EFFICIENCY, MachineUpgradeItem.Type.EFFICIENCY);
                double skyRatio = isMiningDimNoon ? 1.0 : Math.max(0.0, 1.0 - (level.getSkyDarken() / 15.0));

                double mult = (1.0 + speedCount * 0.25) * (1.0 + effCount * 0.20 * skyRatio);
                long generated = Math.max(1L, Math.round(panel.solarTier.baseOutput * nightFactor * mult));

                panel.energyStorage.addEnergyInternal(generated);
                panel.currentGenerating = generated;
                panel.setChanged();
            }
        }

        // Auto-push energy out of OUTPUT sides
        if (panel.energyStorage.getLongEnergyStored() > 0) {
            int capCount = panel.countUpgrade(UPGRADE_CAPACITY, MachineUpgradeItem.Type.CAPACITY);
            long maxTransfer = Math.round(panel.solarTier.baseOutput * 2L * (1.0 + capCount * 0.50));
            for (Direction dir : Direction.values()) {
                SideMode mode = panel.getSideMode(panel.getRelativeSide(dir));
                if (mode != SideMode.OUTPUT && mode != SideMode.BOTH) continue;

                IEnergyStorage neighbor = level.getCapability(Capabilities.EnergyStorage.BLOCK, pos.relative(dir), dir.getOpposite());
                if (neighbor != null && neighbor.canReceive()) {
                    long toSend = Math.min(maxTransfer, panel.energyStorage.getLongEnergyStored());
                    int sent = neighbor.receiveEnergy((int) Math.min(Integer.MAX_VALUE, toSend), false);
                    if (sent > 0) {
                        panel.energyStorage.consumeEnergyInternal(sent);
                        panel.setChanged();
                    }
                }
            }
        }
    }

    private RelativeSide getRelativeSide(Direction dir) {
        return null;
    }

    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (!(stack.getItem() instanceof MachineUpgradeItem up)) return false;
        return switch (slot) {
            case UPGRADE_SPEED -> up.getType() == MachineUpgradeItem.Type.SPEED;
            case UPGRADE_EFFICIENCY -> up.getType() == MachineUpgradeItem.Type.EFFICIENCY;
            case UPGRADE_CAPACITY -> up.getType() == MachineUpgradeItem.Type.CAPACITY;
            default -> false;
        };
    }

    @Override protected Set<Integer> getInputSlots() { return Set.of(); }
    @Override protected Set<Integer> getOutputSlots() { return Set.of(); }

    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i != inventory.getSlots(); i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable(getBlockState().getBlock().getDescriptionId());
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new SolarPanelMenu(containerId, playerInventory, this, this.data);
    }
}
