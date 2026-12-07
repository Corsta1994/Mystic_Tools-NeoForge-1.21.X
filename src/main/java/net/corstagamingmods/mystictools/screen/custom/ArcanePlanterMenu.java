package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.ArcanePlanterBlockEntity;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.recipe.FertilizerDataManager;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

public class ArcanePlanterMenu extends AbstractContainerMenu {

    public final ArcanePlanterBlockEntity blockEntity;
    private final ContainerData data;

    public ArcanePlanterMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()), new SimpleContainerData(9));
    }

    public ArcanePlanterMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.ARCANE_PLANTER_MENU.get(), containerId);
        this.blockEntity = (ArcanePlanterBlockEntity) entity;
        this.data = data;
        this.addDataSlots(data);

        // 3x3 Seed/Sapling Slots (indices 0..8)
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                this.addSlot(new SlotItemHandler(blockEntity.inventory, row * 3 + col, 44 + col * 18, 22 + row * 18) {
                    @Override public boolean mayPlace(ItemStack stack) { return stack.getItem() instanceof BlockItem; }
                });
            }
        }

        // 3 Fertilizer Slots (indices 9..11)
        for (int i = 0; i < 3; i++) {
            this.addSlot(new SlotItemHandler(blockEntity.inventory, ArcanePlanterBlockEntity.FERT_START + i, 116, 22 + i * 18) {
                @Override public boolean mayPlace(ItemStack stack) { return FertilizerDataManager.isFertilizer(stack); }
            });
        }

        // 3 Locked Upgrade Slots: Top (2) = Speed, Middle (3) = Efficiency, Bottom (4) = Capacity
        for (int i = 0; i != 3; i++) {
            final MachineUpgradeItem.Type requiredType = switch (i) {
                case 0 -> MachineUpgradeItem.Type.SPEED;
                case 1 -> MachineUpgradeItem.Type.EFFICIENCY;
                default -> MachineUpgradeItem.Type.CAPACITY;
            };
            this.addSlot(new SlotItemHandler(blockEntity.inventory, ArcanePlanterBlockEntity.UPGRADE_SLOT_1 + i, 152, 17 + i * 18) {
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
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 106 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 164));
        }
    }

    public int getRadius() { return Math.max(1, data.get(0)); }
    public boolean isShowPreview() { return data.get(1) == 1; }
    public int getWaterAmount() { return data.get(2); }
    public int getWaterCapacity() { return Math.max(1, data.get(3)); }
    public int getGrowthBonus() { return data.get(4); }
    public long getEnergyStored() { return ((long) data.get(6) << 32) | (data.get(5) & 0xFFFFFFFFL); }
    public long getMaxEnergyStored() { return ((long) data.get(8) << 32) | (data.get(7) & 0xFFFFFFFFL); }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        switch (id) {
            case 0 -> { blockEntity.cycleRadius(); return true; }
            case 1 -> { blockEntity.toggleShowAreaPreview(); return true; }
        }
        return super.clickMenuButton(player, id);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < 15) {
            if (!this.moveItemStackTo(stack, 15, 51, true)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof MachineUpgradeItem) {
            if (!this.moveItemStackTo(stack, 12, 15, false)) return ItemStack.EMPTY;
        } else if (FertilizerDataManager.isFertilizer(stack)) {
            if (!this.moveItemStackTo(stack, 9, 12, false)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof BlockItem) {
            if (!this.moveItemStackTo(stack, 0, 9, false)) return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player, BlocksRegister.ARCANE_PLANTER.get());
    }
}
