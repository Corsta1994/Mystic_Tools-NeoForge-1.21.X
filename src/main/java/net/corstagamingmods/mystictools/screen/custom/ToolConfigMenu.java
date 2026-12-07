package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem;
import net.corstagamingmods.mystictools.item.tool.MysticToolHelper;
import net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool;
import net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ToolConfigMenu extends AbstractContainerMenu {

    public final int invSlotIndex;
    private final Player player;
    private final SimpleContainer moduleContainer;

    public ToolConfigMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, buf.readVarInt());
    }

    public ToolConfigMenu(int containerId, Inventory playerInv, int invSlotIndex) {
        super(CustomMenuTypes.TOOL_CONFIG_MENU.get(), containerId);
        this.invSlotIndex = invSlotIndex;
        this.player = playerInv.player;

        ItemStack toolStack = getToolStack();
        int slotCount = (toolStack.getItem() instanceof IMysticPoweredTool t) ? t.getBaseUpgradeSlots() : 6;
        this.moduleContainer = new SimpleContainer(6) {
            @Override
            public void setChanged() {
                super.setChanged();
                saveToTool();
            }
        };

        NonNullList<ItemStack> saved = MysticToolHelper.loadModules(toolStack, player.registryAccess());
        for (int i = 0; i < Math.min(slotCount, saved.size()); i++) {
            this.moduleContainer.setItem(i, saved.get(i));
        }

        // Slots 0..5: Dynamic Tool/Weapon Module Slots
        for (int i = 0; i < 6; i++) {
            final int idx = i;
            this.addSlot(new Slot(moduleContainer, i, 12 + i * 20, 22) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    if (idx >= slotCount) return false;
                    ItemStack curTool = getToolStack();
                    if (!(curTool.getItem() instanceof IMysticPoweredTool tool)) return false;
                    if (stack.getItem() instanceof ArmorUpgradeItem au && au.getModuleType() == ArmorUpgradeItem.ModuleType.ENERGY_CAPACITY) {
                        return true;
                    }
                    if (!(stack.getItem() instanceof ToolUpgradeItem tu)) return false;
                    if (tool.getToolTier() < tu.getModuleType().minTier) return false;
                    return tu.getModuleType().stackable || !MysticToolHelper.hasModule(curTool, tu.getModuleType());
                }

                @Override public boolean isActive() { return idx < slotCount; }
                @Override public int getMaxStackSize() { return 1; }
            });
        }

        // Player Inventory & Hotbar
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 28 + col * 18, 128 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            final int hotbarIdx = col;
            this.addSlot(new Slot(playerInv, col, 28 + col * 18, 186) {
                @Override public boolean mayPickup(Player p) { return hotbarIdx != invSlotIndex; }
            });
        }
    }

    public ItemStack getToolStack() {
        if (invSlotIndex >= 0 && invSlotIndex < player.getInventory().getContainerSize()) {
            return player.getInventory().getItem(invSlotIndex);
        }
        return ItemStack.EMPTY;
    }

    private void saveToTool() {
        ItemStack tool = getToolStack();
        if (!(tool.getItem() instanceof IMysticPoweredTool t)) return;
        int count = t.getBaseUpgradeSlots();
        NonNullList<ItemStack> list = NonNullList.withSize(count, ItemStack.EMPTY);
        for (int i = 0; i < count; i++) {
            list.set(i, moduleContainer.getItem(i));
        }
        MysticToolHelper.saveModules(tool, list, player.registryAccess());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < 6) {
            if (!this.moveItemStackTo(stack, 6, 42, true)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof ToolUpgradeItem || stack.getItem() instanceof ArmorUpgradeItem) {
            if (!this.moveItemStackTo(stack, 0, 6, false)) return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return getToolStack().getItem() instanceof IMysticPoweredTool;
    }
}
