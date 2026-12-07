package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.PlayerChargingCrystalBlockEntity;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.ItemsRegister;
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

public class PlayerChargingCrystalMenu extends AbstractContainerMenu {

    public final PlayerChargingCrystalBlockEntity blockEntity;
    private final ContainerData data;

    public PlayerChargingCrystalMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(buf.readBlockPos()), new SimpleContainerData(9));
    }

    public PlayerChargingCrystalMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.PLAYER_CHARGING_CRYSTAL_MENU.get(), containerId);
        this.blockEntity = (PlayerChargingCrystalBlockEntity) entity;
        this.data = data;
        this.addDataSlots(data);

        // Slot 0: Battery Bind Slot (Center-Left)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PlayerChargingCrystalBlockEntity.BATTERY_BIND_SLOT, 56, 48) {
            @Override public boolean mayPlace(ItemStack stack) { return PlayerChargingCrystalBlockEntity.isValidBindBattery(stack); }
            @Override public void setChanged() { super.setChanged(); blockEntity.setBoundOwner(playerInv.player); }
            @Override public int getMaxStackSize() { return 1; }
        });

        // Slots 1, 2, 3: 3 Vertical Capacity Upgrade Slots on the Left (next to Energy Bar)
        for (int i = 0; i != 3; i++) {
            this.addSlot(new SlotItemHandler(blockEntity.inventory, PlayerChargingCrystalBlockEntity.CAP_SLOT_1 + i, 28, 17 + i * 18) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.CAPACITY;
                }
                @Override public int getMaxStackSize() { return MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get(); }
            });
        }

        // Slot 4: Chunk Loader Upgrade Slot (Middle)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PlayerChargingCrystalBlockEntity.CHUNK_LOADER_SLOT, 96, 48) {
            @Override public boolean mayPlace(ItemStack stack) { return stack.is(ItemsRegister.CHUNK_LOADER_UPGRADE.get()); }
            @Override public int getMaxStackSize() { return 1; }
        });

        // Slot 5: Cross-Dimension Upgrade Slot (Middle)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PlayerChargingCrystalBlockEntity.CROSS_DIM_SLOT, 118, 48) {
            @Override public boolean mayPlace(ItemStack stack) { return stack.is(ItemsRegister.CROSS_DIMENSION_UPGRADE.get()); }
            @Override public int getMaxStackSize() { return 1; }
        });

        // Player Inventory (Slots 6..32) & Hotbar (Slots 33..41)
        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col != 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    public long getEnergyStored() { return ((long) data.get(1) << 32) | (data.get(0) & 0xFFFFFFFFL); }
    public long getMaxEnergyStored() { return ((long) data.get(3) << 32) | (data.get(2) & 0xFFFFFFFFL); }
    public long getTransferRate() { return ((long) data.get(5) << 32) | (data.get(4) & 0xFFFFFFFFL); }
    public boolean isBound() { return data.get(6) == 1; }
    public boolean hasCrossDim() { return data.get(7) == 1; }
    public boolean isChunkLoaded() { return data.get(8) == 1; }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < 6) {
            if (!this.moveItemStackTo(stack, 6, 42, true)) return ItemStack.EMPTY;
        } else if (PlayerChargingCrystalBlockEntity.isValidBindBattery(stack)) {
            if (!this.moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY;
        } else if (stack.is(ItemsRegister.CHUNK_LOADER_UPGRADE.get())) {
            if (!this.moveItemStackTo(stack, 4, 5, false)) return ItemStack.EMPTY;
        } else if (stack.is(ItemsRegister.CROSS_DIMENSION_UPGRADE.get())) {
            if (!this.moveItemStackTo(stack, 5, 6, false)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof MachineUpgradeItem up && up.getType() == MachineUpgradeItem.Type.CAPACITY) {
            if (!this.moveItemStackTo(stack, 1, 4, false)) return ItemStack.EMPTY;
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
                player, BlocksRegister.PLAYER_CHARGING_CRYSTAL.get());
    }
    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == 0) {
            blockEntity.clearBinding(player);
            return true;
        }
        return super.clickMenuButton(player, id);
    }

}