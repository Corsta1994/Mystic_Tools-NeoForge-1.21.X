package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.block.custom.PipeBlock;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeBlockEntity;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeEndpointConfig;
import net.corstagamingmods.mystictools.item.upgrades.PipeUpgradeItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PipeMenu extends AbstractContainerMenu {
    public final PipeBlockEntity pipe;
    public final Direction side;
    public final PipeEndpointConfig endpoint;

    public PipeMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(
                containerId,
                inv,
                (PipeBlockEntity) inv.player.level().getBlockEntity(extraData.readBlockPos()),
                Direction.from3DDataValue(extraData.readInt())
        );
    }

    public PipeMenu(int containerId, Inventory inv, PipeBlockEntity pipe, Direction side) {
        super(CustomMenuTypes.PIPE_MENU.get(), containerId);
        this.pipe = pipe;
        this.side = side;
        this.endpoint = pipe.getSideConfig(side);

        // Slots 0..3: 4 Upgrade Slots stacked vertically on the left (x = 8, y = 18..72)
        for (int u = 0; u != 4; u++) {
            this.addSlot(new SlotItemHandler(endpoint.upgrades, u, 8, 18 + u * 18) {
                @Override
                public void setChanged() {
                    super.setChanged();
                    pipe.syncToClient();
                }
            });
        }

        // Slots 4..39: 36 Ghost Filter Slots arranged in 9 columns x 4 rows (column-major so each expansion adds +1 vertical column of 4!)
        for (int col = 0; col != 9; col++) {
            for (int row = 0; row != 4; row++) {
                int filterIdx = col * 4 + row;
                this.addSlot(new SlotItemHandler(endpoint.filterGhostItems, filterIdx, 34 + col * 18, 18 + row * 18) {
                    @Override
                    public boolean isActive() {
                        return filterIdx + 1 <= endpoint.getActiveFilterSlotCount();
                    }

                    @Override
                    public boolean mayPlace(ItemStack stack) {
                        return false;
                    }

                    @Override
                    public boolean mayPickup(Player player) {
                        return false;
                    }
                });
            }
        }

        addPlayerInventory(inv);
        addPlayerHotbar(inv);
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        // Intercept clicks on the 36 Ghost Filter Slots (indices 4..39)
        if (slotId >= 4 && slotId <= 39) {
            int filterIdx = slotId - 4;
            if (filterIdx + 1 <= endpoint.getActiveFilterSlotCount()) {
                ItemStack carried = getCarried();
                if (carried.isEmpty()) {
                    endpoint.filterGhostItems.setStackInSlot(filterIdx, ItemStack.EMPTY);
                } else {
                    // For Fluid Pipes, only stamp items that hold a fluid (e.g., Water Bucket)
                    if (pipe.getKind() == PipeBlockEntity.PipeKind.FLUID && FluidUtil.getFluidContained(carried).isEmpty()) {
                        return;
                    }
                    endpoint.filterGhostItems.setStackInSlot(filterIdx, carried.copyWithCount(1));
                }
                pipe.syncToClient();
            }
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copy = sourceStack.copy();

        if (index <= 3) {
            if (!moveItemStackTo(sourceStack, 40, 76, true)) return ItemStack.EMPTY;
        } else if (sourceStack.getItem() instanceof PipeUpgradeItem) {
            if (!moveItemStackTo(sourceStack, 0, 4, false)) return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty()) sourceSlot.set(ItemStack.EMPTY);
        else sourceSlot.setChanged();
        pipe.syncToClient();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        if (pipe.getLevel() == null) return false;
        return pipe.getLevel().getBlockState(pipe.getBlockPos()).getBlock() instanceof PipeBlock
                && player.distanceToSqr(pipe.getBlockPos().getCenter()) <= 64.0;
    }

    private void addPlayerInventory(Inventory inv) {
        for (int row = 0; row != 3; ++row) {
            for (int col = 0; col != 9; ++col) {
                this.addSlot(new Slot(inv, col + row * 9 + 9, 20 + col * 18, 120 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory inv) {
        for (int col = 0; col != 9; ++col) {
            this.addSlot(new Slot(inv, col, 20 + col * 18, 178));
        }
    }
}
