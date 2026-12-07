package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ArmorConfigMenu extends AbstractContainerMenu {

    public final int invSlotIndex;
    private final Player player;
    private final SimpleContainer moduleContainer;

    public ArmorConfigMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, buf.readVarInt());
    }

    public ArmorConfigMenu(int containerId, Inventory playerInv, int invSlotIndex) {
        super(CustomMenuTypes.ARMOR_CONFIG_MENU.get(), containerId);
        this.invSlotIndex = invSlotIndex;
        this.player = playerInv.player;

        ItemStack armorStack = getArmorStack();
        int slotCount = (armorStack.getItem() instanceof MysticArmorItem a) ? a.getUpgradeSlotCount() : 6;
        this.moduleContainer = new SimpleContainer(6) {
            @Override
            public void setChanged() {
                super.setChanged();
                saveToArmor();
            }
        };

        NonNullList<ItemStack> saved = MysticArmorItem.loadModules(armorStack, player.registryAccess());
        for (int i = 0; i < Math.min(slotCount, saved.size()); i++) {
            this.moduleContainer.setItem(i, saved.get(i));
        }

        // Slots 0..5: Dynamic Module Slots (Active up to tier's slotCount)
        for (int i = 0; i < 6; i++) {
            final int idx = i;
            this.addSlot(new Slot(moduleContainer, i, 12 + i * 20, 22) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    if (idx >= slotCount) return false;
                    ItemStack curArmor = getArmorStack();
                    if (!(curArmor.getItem() instanceof MysticArmorItem armor)) return false;
                    if (!(stack.getItem() instanceof ArmorUpgradeItem upg)) return false;
                    if (!upg.canInstallInto(armor)) return false;
                    if (!upg.getModuleType().stackable && MysticArmorItem.hasInstalledModule(curArmor, upg.getModuleType())) {
                        return false;
                    }
                    return true;
                }

                @Override
                public boolean isActive() {
                    return idx < slotCount;
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }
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
                @Override
                public boolean mayPickup(Player p) {
                    return hotbarIdx != invSlotIndex;
                }
            });
        }
    }

    public ItemStack getArmorStack() {
        if (invSlotIndex >= 0 && invSlotIndex < player.getInventory().getContainerSize()) {
            return player.getInventory().getItem(invSlotIndex);
        }
        return ItemStack.EMPTY;
    }

    private void saveToArmor() {
        ItemStack armor = getArmorStack();
        if (!(armor.getItem() instanceof MysticArmorItem a)) return;
        int count = a.getUpgradeSlotCount();
        NonNullList<ItemStack> list = NonNullList.withSize(count, ItemStack.EMPTY);
        for (int i = 0; i < count; i++) {
            list.set(i, moduleContainer.getItem(i));
        }
        MysticArmorItem.saveModules(armor, list, player.registryAccess());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < 6) {
            if (!this.moveItemStackTo(stack, 6, 42, true)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof ArmorUpgradeItem) {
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
        return getArmorStack().getItem() instanceof MysticArmorItem;
    }
}