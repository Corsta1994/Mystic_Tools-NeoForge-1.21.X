package net.corstagamingmods.mystictools.screen.custom;

import net.corstagamingmods.mystictools.event.TomeEvents;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class TomeMenu extends AbstractContainerMenu {

    public final ItemStack tomeStack;
    public final int tier;
    private final SimpleContainer tomeContainer;
    private final SimpleContainer pageContainer;
    private final Player player;
    public boolean pageTwo = false;

    public TomeMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, resolveTomeFromSource(playerInv.player, buf.readVarInt()), 0);
    }

    private static ItemStack resolveTomeFromSource(Player player, int sourceType) {
        if (sourceType >= 200) {
            int curioIdx = sourceType - 200;
            if (net.neoforged.fml.ModList.get().isLoaded("curios")) {
                var opt = top.theillusivec4.curios.api.CuriosApi.getCuriosInventory(player);
                if (opt.isPresent()) {
                    var inv = opt.get().getEquippedCurios();
                    if (curioIdx >= 0 && curioIdx < inv.getSlots()) return inv.getStackInSlot(curioIdx);
                }
            }
        }
        if (sourceType >= 100) {
            int invIdx = sourceType - 100;
            if (invIdx >= 0 && invIdx < player.getInventory().getContainerSize()) {
                return player.getInventory().getItem(invIdx);
            }
        }
        if (sourceType == 0 && player.getMainHandItem().getItem() instanceof MysticTomeItem) return player.getMainHandItem();
        if (sourceType == 1 && player.getOffhandItem().getItem() instanceof MysticTomeItem) return player.getOffhandItem();
        return TomeEvents.findActiveTome(player);
    }


    public TomeMenu(int containerId, Inventory playerInv, ItemStack tomeStack, int ignoredSource) {
        super(CustomMenuTypes.TOME_MENU.get(), containerId);
        this.player = playerInv.player;
        this.tomeStack = tomeStack;
        this.tier = (tomeStack.getItem() instanceof MysticTomeItem t) ? t.getTier() : 1;

        NonNullList<ItemStack> saved = MysticTomeItem.loadContents(tomeStack, player.registryAccess());
        this.tomeContainer = new SimpleContainer(MysticTomeItem.TOTAL_SLOTS) {
            @Override
            public void setChanged() {
                super.setChanged();
                saveToTome();
            }
        };
        for (int i = 0; i != MysticTomeItem.TOTAL_SLOTS; i++) {
            this.tomeContainer.setItem(i, saved.get(i));
        }

        this.pageContainer = new SimpleContainer(1) {
            @Override
            public void setChanged() {
                super.setChanged();
                if (tomeStack.getItem() instanceof MysticTomeItem) {
                    ItemStack pages = this.getItem(0);
                    MysticTomeItem.setCelestialPages(tomeStack, pages.isEmpty() ? 0 : pages.getCount());
                }
            }
        };
        int curPages = MysticTomeItem.getCelestialPages(tomeStack);
        if (curPages > 0) {
            this.pageContainer.setItem(0, new ItemStack(ItemsRegister.CELESTIAL_PAGE.get(), curPages));
        }

        // Slots 0..17: Tome Filter/Potion Slots (Only active when !pageTwo)
        int unlocked = tier == 1 ? 9 : 18;
        for (int row = 0; row != 2; row++) {
            for (int col = 0; col != 9; col++) {
                final int slotIdx = row * 9 + col;
                this.addSlot(new Slot(tomeContainer, slotIdx, 8 + col * 18, 22 + row * 28) {
                    @Override
                    public boolean mayPlace(ItemStack stack) {
                        return !pageTwo && slotIdx < unlocked
                                && tomeStack.getItem() instanceof MysticTomeItem t
                                && t.canAcceptItem(slotIdx, stack);
                    }

                    @Override
                    public boolean isActive() {
                        return !pageTwo && slotIdx < unlocked;
                    }

                    @Override
                    public int getMaxStackSize() {
                        return 1;
                    }
                });
            }
        }

        // Slot 18: Celestial Page Upgrade Slot (Only active when pageTwo && tier >= 3)
        this.addSlot(new Slot(pageContainer, 0, 148, 76) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return pageTwo && tier >= 3 && stack.is(ItemsRegister.CELESTIAL_PAGE.get());
            }

            @Override
            public boolean isActive() {
                return pageTwo && tier >= 3;
            }

            @Override
            public int getMaxStackSize() {
                return 10;
            }
        });

        // Player Inventory & Hotbar (Slots 19..54)
        for (int row = 0; row != 3; row++) {
            for (int col = 0; col != 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 108 + row * 18));
            }
        }
        for (int col = 0; col != 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 166));
        }
    }

    public void setPageMode(boolean pageTwo) {
        this.pageTwo = pageTwo;
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == 100) {
            setPageMode(!this.pageTwo);
            return true;
        }
        return super.clickMenuButton(player, id);
    }

    private void saveToTome() {
        if (!(tomeStack.getItem() instanceof MysticTomeItem)) return;
        NonNullList<ItemStack> list = NonNullList.withSize(MysticTomeItem.TOTAL_SLOTS, ItemStack.EMPTY);
        for (int i = 0; i != MysticTomeItem.TOTAL_SLOTS; i++) {
            list.set(i, tomeContainer.getItem(i));
        }
        MysticTomeItem.saveContents(tomeStack, list, player.registryAccess());
    }

    @Override
    public void removed(Player player) {
        saveToTome();
        super.removed(player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index <= 18) {
            if (!this.moveItemStackTo(stack, 19, 55, true)) return ItemStack.EMPTY;
        } else if (pageTwo && tier >= 3 && stack.is(ItemsRegister.CELESTIAL_PAGE.get())) {
            if (!this.moveItemStackTo(stack, 18, 19, false)) return ItemStack.EMPTY;
        } else if (!pageTwo) {
            int unlocked = tier == 1 ? 9 : 18;
            if (!this.moveItemStackTo(stack, 0, unlocked, false)) return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return !tomeStack.isEmpty() && tomeStack.getItem() instanceof MysticTomeItem;
    }
}
