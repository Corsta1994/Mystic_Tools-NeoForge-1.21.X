package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.custom.FluidTankBlock;
import net.corstagamingmods.mystictools.block.entity.machine.FluidTankBlockEntity;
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
import net.neoforged.neoforge.items.SlotItemHandler;

public class FluidTankMenu extends AbstractContainerMenu {
    public final FluidTankBlockEntity blockEntity;
    private final ContainerData data;

    public FluidTankMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(containerId, inv, (FluidTankBlockEntity) inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(3));
    }

    public FluidTankMenu(int containerId, Inventory inv, FluidTankBlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.FLUID_TANK_MENU.get(), containerId);
        this.blockEntity = entity;
        this.data = data;

        if (entity.isCreative()) {
            // Single Bucket Template Slot in the center-left
            this.addSlot(new SlotItemHandler(entity.getSidedItems(null), FluidTankBlockEntity.CONTAINER_INPUT_SLOT, 44, 35));
        } else {
            // Container Input (top-left), Container Output (bottom-left), and Capacity Upgrade (right)
            this.addSlot(new SlotItemHandler(entity.getSidedItems(null), FluidTankBlockEntity.CONTAINER_INPUT_SLOT, 44, 17));
            this.addSlot(new SlotItemHandler(entity.getSidedItems(null), FluidTankBlockEntity.CONTAINER_OUTPUT_SLOT, 44, 53) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return false;
                }
            });
            this.addSlot(new SlotItemHandler(entity.getSidedItems(null), FluidTankBlockEntity.UPGRADE_SLOT, 148, 35));
        }

        addPlayerInventory(inv);
        addPlayerHotbar(inv);
        addDataSlots(data);
    }

    public int getFluidAmount() { return data.get(0); }
    public int getFluidCapacity() { return Math.max(1, data.get(1)); }

    public Fluid getFluid() {
        int id = data.get(2);
        return id < 0 ? Fluids.EMPTY : BuiltInRegistries.FLUID.byId(id);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copy = sourceStack.copy();

        int machineSlots = blockEntity.isCreative() ? 1 : 3;

        if (index < machineSlots) {
            if (!moveItemStackTo(sourceStack, machineSlots, machineSlots + 36, true)) return ItemStack.EMPTY;
        } else if (!blockEntity.isCreative() && sourceStack.getItem() instanceof MachineUpgradeItem) {
            if (!moveItemStackTo(sourceStack, 2, 3, false)) return ItemStack.EMPTY;
        } else {
            if (!moveItemStackTo(sourceStack, 0, 1, false)) return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty()) sourceSlot.set(ItemStack.EMPTY);
        else sourceSlot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        if (blockEntity.getLevel() == null) return false;
        return blockEntity.getLevel().getBlockState(blockEntity.getBlockPos()).getBlock() instanceof FluidTankBlock
                && player.distanceToSqr(blockEntity.getBlockPos().getCenter()) <= 64.0;
    }

    private void addPlayerInventory(Inventory inv) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(inv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory inv) {
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(inv, col, 8 + col * 18, 142));
        }
    }
}
