package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.ElectricSmelterBlockEntity;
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

public class ElectricSmelterMenu extends AbstractContainerMenu {

    public final ElectricSmelterBlockEntity blockEntity;
    private final ContainerData data;

    public ElectricSmelterMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()), new SimpleContainerData(7));
    }

    public ElectricSmelterMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.ELECTRIC_SMELTER_MENU.get(), containerId);
        this.blockEntity = (ElectricSmelterBlockEntity) entity;
        this.data = data;
        this.addDataSlots(data);

        // Input Slot (0) & Output Slot (1)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, ElectricSmelterBlockEntity.INPUT_SLOT, 56, 35));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, ElectricSmelterBlockEntity.OUTPUT_SLOT, 116, 35) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });

        // 3 Locked Upgrade Slots: Top (2) = Speed, Middle (3) = Efficiency, Bottom (4) = Capacity
        for (int i = 0; i != 3; i++) {
            final MachineUpgradeItem.Type requiredType = switch (i) {
                case 0 -> MachineUpgradeItem.Type.SPEED;
                case 1 -> MachineUpgradeItem.Type.EFFICIENCY;
                default -> MachineUpgradeItem.Type.CAPACITY;
            };
            this.addSlot(new SlotItemHandler(blockEntity.inventory, ElectricSmelterBlockEntity.UPGRADE_SLOT_1 + i, 152, 17 + i * 18) {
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
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    public int getProgress() { return data.get(0); }
    public int getMaxProgress() { return Math.max(1, data.get(1)); }
    public long getEnergyStored() { return ((long) data.get(3) << 32) | (data.get(2) & 0xFFFFFFFFL); }
    public long getMaxEnergyStored() { return ((long) data.get(5) << 32) | (data.get(4) & 0xFFFFFFFFL); }
    public int getStoredXp() { return data.get(6); }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == 0) {
            blockEntity.collectXp(player);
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

        if (index < 5) {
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
                player, BlocksRegister.ELECTRIC_SMELTER.get());
    }
}