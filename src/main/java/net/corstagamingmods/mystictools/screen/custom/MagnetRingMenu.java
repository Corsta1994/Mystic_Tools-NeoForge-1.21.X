package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.custom.MagneticAttractionRingItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

import java.util.ArrayList;
import java.util.List;

public class MagnetRingMenu extends AbstractContainerMenu {

    public final InteractionHand hand;
    private final int sourceCode;
    private final Player player;
    private final SimpleContainer upgradeContainer;
    private final SimpleContainer filterContainer;

    public MagnetRingMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, buf.readVarInt());
    }

    public MagnetRingMenu(int containerId, Inventory playerInv, InteractionHand hand) {
        this(containerId, playerInv, hand == InteractionHand.OFF_HAND ? 1 : 0);
    }

    public MagnetRingMenu(int containerId, Inventory playerInv, int sourceCode) {
        super(CustomMenuTypes.MAGNET_RING_MENU.get(), containerId);
        this.sourceCode = sourceCode;
        this.hand = sourceCode == 1 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        this.player = playerInv.player;
        this.upgradeContainer = new SimpleContainer(2) {
            @Override
            public void setChanged() {
                super.setChanged();
                syncUpgradesToRing();
            }
        };
        this.filterContainer = new SimpleContainer(27);

        loadFromRing();

        // 2 Upgrade Slots (Top Right: only accepts Pipe Filter Expansion Upgrade)
        for (int i = 0; i < 2; i++) {
            this.addSlot(new Slot(upgradeContainer, i, 152, 22 + i * 20) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.is(ItemsRegister.PIPE_FILTER_EXPANSION_UPGRADE.get());
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }
            });
        }

        // 27 Ghost Filter Slots (3 rows x 9 columns)
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                final int idx = row * 9 + col;
                this.addSlot(new Slot(filterContainer, idx, 8 + col * 18, 68 + row * 18) {
                    @Override
                    public boolean mayPlace(ItemStack stack) {
                        return false;
                    }

                    @Override
                    public boolean mayPickup(Player p) {
                        return false;
                    }

                    @Override
                    public boolean isActive() {
                        return idx < MagneticAttractionRingItem.getUnlockedFilterSlots(getRingStack());
                    }
                });
            }
        }

        // Player Inventory (3 rows x 9)
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 136 + row * 18));
            }
        }

        // Player Hotbar (1 row x 9)
        for (int col = 0; col < 9; col++) {
            final int slotIdx = col;
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 194) {
                @Override
                public boolean mayPickup(Player p) {
                    if (sourceCode == 0 && slotIdx == playerInv.selected) return false;
                    if (sourceCode >= 100 && sourceCode < 200 && (sourceCode - 100) == slotIdx) return false;
                    return true;
                }
            });
        }
    }

    public ItemStack getRingStack() {
        if (sourceCode >= 200) {
            int curioIdx = sourceCode - 200;
            if (net.neoforged.fml.ModList.get().isLoaded("curios")) {
                var opt = top.theillusivec4.curios.api.CuriosApi.getCuriosInventory(player);
                if (opt.isPresent()) {
                    var inv = opt.get().getEquippedCurios();
                    if (curioIdx >= 0 && curioIdx < inv.getSlots()) return inv.getStackInSlot(curioIdx);
                }
            }
        }
        if (sourceCode >= 100 && sourceCode < 200) {
            int invIdx = sourceCode - 100;
            if (invIdx >= 0 && invIdx < player.getInventory().getContainerSize()) {
                return player.getInventory().getItem(invIdx);
            }
        }
        return player.getItemInHand(hand);
    }


    private void loadFromRing() {
        ItemStack ring = getRingStack();
        if (!(ring.getItem() instanceof MagneticAttractionRingItem)) return;

        HolderLookup.Provider registries = player.registryAccess();
        CustomData data = ring.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = data != null ? data.copyTag() : new CompoundTag();

        if (tag.contains("SavedUpgrades", Tag.TAG_LIST)) {
            ListTag upgList = tag.getList("SavedUpgrades", Tag.TAG_COMPOUND);
            for (int i = 0; i < Math.min(2, upgList.size()); i++) {
                CompoundTag itemTag = upgList.getCompound(i);
                if (!itemTag.isEmpty()) {
                    upgradeContainer.setItem(i, ItemStack.parseOptional(registries, itemTag));
                }
            }
        }

        List<ItemStack> filters = MagneticAttractionRingItem.getFilterItems(ring, registries);
        for (int i = 0; i < Math.min(27, filters.size()); i++) {
            filterContainer.setItem(i, filters.get(i));
        }
    }

    private void syncUpgradesToRing() {
        ItemStack ring = getRingStack();
        if (!(ring.getItem() instanceof MagneticAttractionRingItem)) return;

        HolderLookup.Provider registries = player.registryAccess();
        int count = 0;
        ListTag upgList = new ListTag();
        for (int i = 0; i < 2; i++) {
            ItemStack s = upgradeContainer.getItem(i);
            if (!s.isEmpty()) {
                count++;
                upgList.add(s.copyWithCount(1).save(registries, new CompoundTag()));
            } else {
                upgList.add(new CompoundTag());
            }
        }

        CustomData data = ring.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = data != null ? data.copyTag() : new CompoundTag();
        tag.put("SavedUpgrades", upgList);
        tag.putInt("ExpansionCount", count);
        CustomData.set(DataComponents.CUSTOM_DATA, ring, tag);
    }

    private void syncFiltersToRing() {
        ItemStack ring = getRingStack();
        if (!(ring.getItem() instanceof MagneticAttractionRingItem)) return;

        int unlocked = MagneticAttractionRingItem.getUnlockedFilterSlots(ring);
        List<ItemStack> items = new ArrayList<>(unlocked);
        for (int i = 0; i < unlocked; i++) {
            items.add(filterContainer.getItem(i));
        }
        MagneticAttractionRingItem.saveFilterItems(ring, items, player.registryAccess());
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        // Handle Ghost Filter Slots (indices 2..28)
        if (slotId >= 2 && slotId < 29) {
            int filterIdx = slotId - 2;
            if (filterIdx < MagneticAttractionRingItem.getUnlockedFilterSlots(getRingStack())) {
                ItemStack carried = getCarried();
                if (carried.isEmpty() || button == 1) {
                    filterContainer.setItem(filterIdx, ItemStack.EMPTY);
                } else {
                    filterContainer.setItem(filterIdx, carried.copyWithCount(1));
                }
                syncFiltersToRing();
            }
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < 2) {
            // Move from Upgrade Slots -> Player Inventory
            if (!this.moveItemStackTo(stack, 29, 65, true)) return ItemStack.EMPTY;
        } else if (index >= 29) {
            // Shift-click Pipe Filter Expansion Upgrade into Upgrade Slots
            if (stack.is(ItemsRegister.PIPE_FILTER_EXPANSION_UPGRADE.get())) {
                if (!this.moveItemStackTo(stack, 0, 2, false)) return ItemStack.EMPTY;
            } else {
                return ItemStack.EMPTY;
            }
        } else {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return getRingStack().getItem() instanceof MagneticAttractionRingItem;
    }
}
