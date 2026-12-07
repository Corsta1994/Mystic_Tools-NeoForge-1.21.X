package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.FluidBottlerBlockEntity;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

public class FluidBottlerMenu extends AbstractContainerMenu {

    public final FluidBottlerBlockEntity blockEntity;
    private final ContainerData data;

    public FluidBottlerMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()), new SimpleContainerData(7));
    }

    public FluidBottlerMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.FLUID_BOTTLER_MENU.get(), containerId);
        this.blockEntity = (FluidBottlerBlockEntity) entity;
        this.data = data;
        this.addDataSlots(data);

        // Container Input Slot (0) & Finished Output Slot (1)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, FluidBottlerBlockEntity.INPUT_SLOT, 68, 26));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, FluidBottlerBlockEntity.OUTPUT_SLOT, 118, 26) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });

        // 3 Locked Upgrade Slots: Top (2) = Speed, Middle (3) = Efficiency, Bottom (4) = Capacity
        for (int i = 0; i != 3; i++) {
            final MachineUpgradeItem.Type requiredType = switch (i) {
                case 0 -> MachineUpgradeItem.Type.SPEED;
                case 1 -> MachineUpgradeItem.Type.EFFICIENCY;
                default -> MachineUpgradeItem.Type.CAPACITY;
            };
            this.addSlot(new SlotItemHandler(blockEntity.inventory, FluidBottlerBlockEntity.UPGRADE_SLOT_1 + i, 152, 17 + i * 18) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == requiredType;
                }

                @Override
                public int getMaxStackSize() {
                    return 8;
                }
            });
        }


        // Player Inventory & Hotbar
        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col != 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    public boolean isDrainMode() { return data.get(0) == 1; }
    public int getFluidAmount() { return data.get(1); }
    public int getFluidCapacity() { return Math.max(1, data.get(2)); }
    public long getEnergyStored() { return ((long) data.get(4) << 32) | (data.get(3) & 0xFFFFFFFFL); }
    public long getMaxEnergyStored() { return ((long) data.get(6) << 32) | (data.get(5) & 0xFFFFFFFFL); }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == 0) {
            blockEntity.toggleDrainMode();
            return true;
        }
        return super.clickMenuButton(player, id);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index >= 0 && index <= 4) {
            if (!this.moveItemStackTo(stack, 5, 41, true)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof MachineUpgradeItem) {
            if (!this.moveItemStackTo(stack, 2, 5, false)) return ItemStack.EMPTY;
        } else {
            if (!this.moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player, BlocksRegister.FLUID_BOTTLER.get());
    }
}
