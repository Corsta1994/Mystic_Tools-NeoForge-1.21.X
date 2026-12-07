package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.RedCoalGeneratorBlockEntity;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.SlotItemHandler;

public class RedCoalGeneratorMenu extends AbstractContainerMenu {
    public final RedCoalGeneratorBlockEntity blockEntity;
    private final ContainerData data;

    public RedCoalGeneratorMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(containerId, inv, (RedCoalGeneratorBlockEntity) inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(5));
    }

    public RedCoalGeneratorMenu(int containerId, Inventory inv, RedCoalGeneratorBlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.RED_COAL_GENERATOR_MENU.get(), containerId);
        this.blockEntity = entity;
        this.data = data;

        // Fuel Slot (top-left) default x 80 y 17
        this.addSlot(new SlotItemHandler(entity.getSidedItems(null), RedCoalGeneratorBlockEntity.FUEL_SLOT, 80, 55));

        // 3 Locked Upgrade Slots: Top (2) = Speed, Middle (3) = Efficiency, Bottom (4) = Capacity
        for (int i = 0; i != 3; i++) {
            final MachineUpgradeItem.Type requiredType = switch (i) {
                case 0 -> MachineUpgradeItem.Type.SPEED;
                case 1 -> MachineUpgradeItem.Type.EFFICIENCY;
                default -> MachineUpgradeItem.Type.CAPACITY;
            };
            this.addSlot(new SlotItemHandler(blockEntity.inventory, RedCoalGeneratorBlockEntity.UPGRADE_SLOT_1 + i, 152, 17 + i * 18) {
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


        // New Charging Slot (bottom-left, directly below Fuel Slot) default x 80 y 55
        this.addSlot(new SlotItemHandler(entity.getSidedItems(null), RedCoalGeneratorBlockEntity.CHARGE_SLOT, 47, 34));

        addPlayerInventory(inv);
        addPlayerHotbar(inv);
        addDataSlots(data);
    }


    public int getProgress() { return data.get(0); }
    public int getMaxProgress() { return Math.max(1, data.get(1)); }
    public int getBurnProgress(int pixels) {
        int burn = data.get(0);
        int maxBurn = data.get(1);
        return maxBurn > 0 ? (burn * pixels) / maxBurn : 0;
    }

    public int getBurnTicksRemaining() { return data.get(0); }
    public int getEnergyStored() { return data.get(2); }
    public int getMaxEnergyStored() { return Math.max(1, data.get(3)); }
    public int getFePerTick() { return data.get(4); }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copy = sourceStack.copy();

        if (index < 5) {
            // Move from generator slots (0..4) to player inventory (5..40)
            if (!moveItemStackTo(sourceStack, 5, 41, true)) return ItemStack.EMPTY;
        } else if (sourceStack.getItem() instanceof MachineUpgradeItem) {
            // Shift-click upgrades into upgrade slots (1..3)
            if (!moveItemStackTo(sourceStack, 1, 4, false)) return ItemStack.EMPTY;
        } else if (sourceStack.getCapability(Capabilities.EnergyStorage.ITEM) != null) {
            // Shift-click chargeable FE items into the charging slot (4)
            if (!moveItemStackTo(sourceStack, 4, 5, false)) return ItemStack.EMPTY;
        } else {
            // Shift-click fuels into the fuel slot (0)
            if (!moveItemStackTo(sourceStack, 0, 1, false)) return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty()) sourceSlot.set(ItemStack.EMPTY);
        else sourceSlot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player, BlocksRegister.RED_STEEL_GENERATOR.get());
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
