package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.machine.PoweredMysticCrusherBlockEntity;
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
import net.neoforged.neoforge.items.SlotItemHandler;

public class PoweredMysticCrusherMenu extends AbstractContainerMenu {
    public final PoweredMysticCrusherBlockEntity blockEntity;
    private final ContainerData data;
    public int getRemainingTicks() { return data.get(4); }
    public int getFeUsagePerTick() { return data.get(5); }

    public PoweredMysticCrusherMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(
                containerId,
                inv,
                (PoweredMysticCrusherBlockEntity) inv.player.level().getBlockEntity(extraData.readBlockPos()),
                new SimpleContainerData(6) // <-- Must be 6 to match PoweredMysticCrusherBlockEntity's ContainerData!
        );
    }

    public PoweredMysticCrusherMenu(int containerId, Inventory inv, PoweredMysticCrusherBlockEntity entity, ContainerData data) {
        super(CustomMenuTypes.POWERED_MYSTIC_CRUSHER_MENU.get(), containerId);
        this.blockEntity = entity;
        this.data = data;

        // Input Slot (left) & Output Slot (right of progress bar)
        this.addSlot(new SlotItemHandler(entity.getSidedItems(null), PoweredMysticCrusherBlockEntity.INPUT_SLOT, 52, 35));
        this.addSlot(new SlotItemHandler(entity.getSidedItems(null), PoweredMysticCrusherBlockEntity.OUTPUT_SLOT, 116, 35) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false; // Output slot cannot accept player-inserted items
            }
        });

        // 3 Locked Upgrade Slots: Top (2) = Speed, Middle (3) = Efficiency, Bottom (4) = Capacity
        for (int i = 0; i != 3; i++) {
            final MachineUpgradeItem.Type requiredType = switch (i) {
                case 0 -> MachineUpgradeItem.Type.SPEED;
                case 1 -> MachineUpgradeItem.Type.EFFICIENCY;
                default -> MachineUpgradeItem.Type.CAPACITY;
            };
            this.addSlot(new SlotItemHandler(blockEntity.inventory, PoweredMysticCrusherBlockEntity.UPGRADE_SLOT_1 + i, 152, 17 + i * 18) {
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


        addPlayerInventory(inv);
        addPlayerHotbar(inv);
        addDataSlots(data);
    }
    public int getProgress() { return data.get(0); }
    public int getMaxProgress() { return Math.max(1, data.get(1)); }
//    public int getCrushProgress(int pixels) {
//        int prog = data.get(0);
//        int maxProg = data.get(1);
//        return maxProg > 0 ? (prog * pixels) / maxProg : 0;
//    }

    public int getEnergyStored() { return data.get(2); }
    public int getMaxEnergyStored() { return Math.max(1, data.get(3)); }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copy = sourceStack.copy();

        if (index < 5) {
            if (!moveItemStackTo(sourceStack, 5, 41, true)) return ItemStack.EMPTY;
        } else {
            if (!moveItemStackTo(sourceStack, 0, 5, false)) return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty()) sourceSlot.set(ItemStack.EMPTY);
        else sourceSlot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player, BlocksRegister.POWERED_MYSTIC_CRUSHER.get());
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
