package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.CatalystReplicatorBlockEntity;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.items.SlotItemHandler;

public class CatalystReplicatorMenu extends AbstractContainerMenu {
    public final CatalystReplicatorBlockEntity blockEntity;
    private final ContainerData data;

    public CatalystReplicatorMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(containerId, inv, (CatalystReplicatorBlockEntity) inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(12));
    }

    public CatalystReplicatorMenu(int containerId, Inventory inv, CatalystReplicatorBlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.CATALYST_REPLICATOR_MENU.get(), containerId);
        this.blockEntity = entity;
        this.data = data;

        var handler = entity.getSidedItems(null);

        // Slot 0: Unconsumed CORE Slot (left-top)
        this.addSlot(new SlotItemHandler(handler, CatalystReplicatorBlockEntity.CORE_SLOT, 44, 17) {
            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });

        // Slots 1..9: 3x3 Ingredient Grid (center)
        for (int r = 0; r != 3; r++) {
            for (int c = 0; c != 3; c++) {
                int slotIdx = CatalystReplicatorBlockEntity.GRID_START + r * 3 + c;
                this.addSlot(new SlotItemHandler(handler, slotIdx, 68 + c * 18, 17 + r * 18));
            }
        }

        // Slot 10: Item Output Slot (right-top)
        this.addSlot(new SlotItemHandler(handler, CatalystReplicatorBlockEntity.OUTPUT_SLOT, 158, 17) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        // Slot 11: Input Fluid Bucket Slot (left-bottom)
        this.addSlot(new SlotItemHandler(handler, CatalystReplicatorBlockEntity.BUCKET_SLOT, 44, 53));

        // Slots 12..14: 3 Upgrade Slots (far-right column)
        // 3 Locked Upgrade Slots: Top (2) = Speed, Middle (3) = Efficiency, Bottom (4) = Capacity
        for (int i = 0; i != 3; i++) {
            final MachineUpgradeItem.Type requiredType = switch (i) {
                case 0 -> MachineUpgradeItem.Type.SPEED;
                case 1 -> MachineUpgradeItem.Type.EFFICIENCY;
                default -> MachineUpgradeItem.Type.CAPACITY;
            };
            this.addSlot(new SlotItemHandler(blockEntity.inventory, CatalystReplicatorBlockEntity.UPGRADE_SLOT_1 + i, 182, 17 + i * 18) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == requiredType;
                }

                @Override
                public int getMaxStackSize() {
                    return MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get();
                }
            });
        }

        // Slot 15: Output Fluid Bucket Slot (right-bottom, below Item Output)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, CatalystReplicatorBlockEntity.OUTPUT_BUCKET_SLOT, 158, 53) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getCapability(net.neoforged.neoforge.capabilities.Capabilities.FluidHandler.ITEM) != null;
            }
            @Override public int getMaxStackSize() { return 1; }
            @Override public int getMaxStackSize(ItemStack stack) { return 1; }
        });

        addPlayerInventory(inv);
        addPlayerHotbar(inv);
        addDataSlots(data);
    }

    private long getLongFromData(int lowIdx, int highIdx) {
        return ((long) data.get(highIdx) << 32) | (data.get(lowIdx) & 0xFFFFFFFFL);
    }

    public int getProgress() { return data.get(0); }
    public int getMaxProgress() { return Math.max(1, data.get(1)); }
    public long getEnergyStored() { return getLongFromData(2, 3); }
    public long getMaxEnergyStored() { return Math.max(1L, getLongFromData(4, 5)); }

    public int getInputFluidAmount() { return data.get(6); }
    public int getInputFluidCapacity() { return Math.max(1, data.get(7)); }
    public Fluid getInputFluid() {
        int id = data.get(8);
        return id <= -1 ? Fluids.EMPTY : BuiltInRegistries.FLUID.byId(id);
    }

    public int getOutputFluidAmount() { return data.get(9); }
    public int getOutputFluidCapacity() { return Math.max(1, data.get(10)); }
    public Fluid getOutputFluid() {
        int id = data.get(11);
        return id <= -1 ? Fluids.EMPTY : BuiltInRegistries.FLUID.byId(id);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copy = sourceStack.copy();

        if (index <= 15) {
            if (!moveItemStackTo(sourceStack, 16, 52, true)) return ItemStack.EMPTY;
        } else if (sourceStack.getItem() instanceof MachineUpgradeItem) {
            if (!moveItemStackTo(sourceStack, 12, 15, false)) return ItemStack.EMPTY;
        } else if (FluidUtil.getFluidHandler(sourceStack).isPresent()) {
            // Filled container -> Input Bucket Slot (11); Empty bucket -> Output Bucket Slot (15)
            boolean hasFluid = FluidUtil.getFluidContained(sourceStack).isPresent();
            if (hasFluid) {
                if (!moveItemStackTo(sourceStack, 11, 12, false)) return ItemStack.EMPTY;
            } else {
                if (!moveItemStackTo(sourceStack, 15, 16, false)) return ItemStack.EMPTY;
            }
        } else {
            if (!moveItemStackTo(sourceStack, 1, 10, false)) return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty()) sourceSlot.set(ItemStack.EMPTY);
        else sourceSlot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        if (blockEntity.getLevel() == null) return false;
        return blockEntity.getLevel().getBlockState(blockEntity.getBlockPos()).is(BlocksRegister.CATALYST_REPLICATOR.get())
                && player.distanceToSqr(blockEntity.getBlockPos().getCenter()) <= 64.0;
    }

    private void addPlayerInventory(Inventory inv) {
        for (int row = 0; row != 3; ++row) {
            for (int col = 0; col != 9; ++col) {
                this.addSlot(new Slot(inv, col + row * 9 + 9, 22 + col * 18, 84 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory inv) {
        for (int col = 0; col != 9; ++col) {
            this.addSlot(new Slot(inv, col, 22 + col * 18, 142));
        }
    }
}
