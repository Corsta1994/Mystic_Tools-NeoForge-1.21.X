package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.datagen.tags.MysticItemTagProvider;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.RedCoalGeneratorMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.capabilities.Capabilities;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class RedCoalGeneratorBlockEntity extends AbstractMachineBlockEntity {
    public static final int FUEL_SLOT = 0;
    public static final int UPGRADE_SLOT_1 = 1;
    public static final int UPGRADE_SLOT_2 = 2;
    public static final int UPGRADE_SLOT_3 = 3;
    public static final int CHARGE_SLOT = 4;

    private int burnTime = 0;
    private int maxBurnTime = 0;

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> RedCoalGeneratorBlockEntity.this.burnTime;
                case 1 -> RedCoalGeneratorBlockEntity.this.maxBurnTime;
                case 2 -> RedCoalGeneratorBlockEntity.this.energyStorage.getEnergyStored();
                case 3 -> RedCoalGeneratorBlockEntity.this.energyStorage.getMaxEnergyStored();
                case 4 -> RedCoalGeneratorBlockEntity.this.burnTime > 0
                        ? (int) Math.round(MachinesConfig.GENERATOR_BASE_FE_PER_TICK.get() * RedCoalGeneratorBlockEntity.this.getSpeedMultiplier())
                        : 0;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> RedCoalGeneratorBlockEntity.this.burnTime = value;
                case 1 -> RedCoalGeneratorBlockEntity.this.maxBurnTime = value;
                case 2 -> RedCoalGeneratorBlockEntity.this.energyStorage.setEnergy(value);
                case 3 -> RedCoalGeneratorBlockEntity.this.energyStorage.setCapacityAndTransfer(value, energyStorage.getLongMaxTransfer());
                case 4 -> { }
            }
        }

        @Override
        public int getCount() {
            return 5;
        }
    };

    public RedCoalGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.RED_COAL_GENERATOR_BE.get(),
                pos,
                state,
                5,
                new int[]{UPGRADE_SLOT_1, UPGRADE_SLOT_2, UPGRADE_SLOT_3},
                MachinesConfig.GENERATOR_BASE_CAPACITY.get(),
                0L,
                MachinesConfig.GENERATOR_MAX_TRANSFER.get()
        );
        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, RedCoalGeneratorBlockEntity gen) {
        boolean wasLit = gen.burnTime > 0;
        boolean dirty = false;

        // 1. Auto-pull fuel & auto-push energy to adjacent cables/machines

        // 2. Charge any FE-compatible item placed in CHARGE_SLOT
        if (gen.chargeItemInSlot(CHARGE_SLOT)) {
            dirty = true;
        }

        // 3. Burn fuel & generate FE when Redstone Mode allows
        if (gen.canRunWithRedstone()) {
            if (gen.burnTime > 0) {
                gen.burnTime--;
                long generatedFe = Math.round(MachinesConfig.GENERATOR_BASE_FE_PER_TICK.get() * gen.getSpeedMultiplier());
                gen.energyStorage.addEnergyInternal(generatedFe);
                dirty = true;
            }

            if (gen.burnTime <= 0 && gen.energyStorage.getLongEnergyStored() < gen.energyStorage.getLongMaxEnergyStored()) {
                ItemStack fuelStack = gen.inventory.getStackInSlot(FUEL_SLOT);
                int fuelTicks = gen.getFuelBurnTime(fuelStack);

                if (fuelTicks > 0) {
                    double efficiencyBonus = 2.0 - gen.getEfficiencyMultiplier();
                    int scaledBurn = (int) Math.round(fuelTicks * efficiencyBonus);

                    gen.burnTime = scaledBurn;
                    gen.maxBurnTime = scaledBurn;

                    ItemStack remainder = fuelStack.getCraftingRemainingItem();
                    fuelStack.shrink(1);
                    if (fuelStack.isEmpty() && !remainder.isEmpty()) {
                        gen.inventory.setStackInSlot(FUEL_SLOT, remainder);
                    }
                    dirty = true;
                }
            }
        }
        gen.tickAutoTransfer();


        // 4. Update LIT blockstate property
        boolean isLitNow = gen.burnTime > 0;
        if (wasLit != isLitNow && state.hasProperty(BlockStateProperties.LIT)) {
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, isLitNow), 3);
            dirty = true;
        }

        if (dirty) {
            gen.setChanged();
        }
    }

    private int getFuelBurnTime(ItemStack stack) {
        if (stack.isEmpty()) return 0;

        double redCoalMult = MachinesConfig.GENERATOR_RED_COAL_BONUS.get();

        if (stack.is(BlocksRegister.RED_COAL_BLOCK.asItem())) {
            return (int) Math.round(32_000 * redCoalMult);
        }
        if (stack.is(ItemsRegister.RED_COAL.get()) || stack.is(MysticItemTagProvider.RED_COAL_FUELS)) {
            return (int) Math.round(3_200 * redCoalMult);
        }
        if (stack.is(ItemsRegister.RED_COAL_CHUNK.get()) || stack.is(MysticItemTagProvider.RED_COAL_CHUNK_FUELS)) {
            return (int) Math.round(400 * redCoalMult);
        }
        if (stack.is(ItemsRegister.RED_COAL_NUGGET.get()) || stack.is(MysticItemTagProvider.RED_COAL_NUGGET_FUELS)) {
            return (int) Math.round(200 * redCoalMult);
        }

        return stack.getBurnTime(net.minecraft.world.item.crafting.RecipeType.SMELTING);
    }

    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        if (slot == FUEL_SLOT) {
            return getFuelBurnTime(stack) > 0;
        }
        if (slot == CHARGE_SLOT) {
            return stack.getCapability(Capabilities.EnergyStorage.ITEM) != null;
        }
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
    protected Set<Integer> getInputSlots() {
        return Set.of(FUEL_SLOT);
    }

    @Override
    protected Set<Integer> getOutputSlots() {
        ItemStack inFuel = inventory.getStackInSlot(FUEL_SLOT);
        if (!inFuel.isEmpty() && getFuelBurnTime(inFuel) <= 0) {
            return Set.of(FUEL_SLOT);
        }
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
        return Component.translatable("block.mystictools.red_steel_generator");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new RedCoalGeneratorMenu(containerId, playerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("BurnTime", burnTime);
        tag.putInt("MaxBurnTime", maxBurnTime);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        burnTime = tag.getInt("BurnTime");
        maxBurnTime = tag.getInt("MaxBurnTime");
    }
}
