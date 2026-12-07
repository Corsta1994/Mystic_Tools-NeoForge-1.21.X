package net.corstagamingmods.mystictools.event;

import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import top.theillusivec4.curios.api.CuriosApi;

public class CuriosTomeHelper {

    public static ItemStack getEquippedTome(Player player) {
        var opt = CuriosApi.getCuriosInventory(player);
        if (opt.isPresent()) {
            var found = opt.get().findFirstCurio(stack -> stack.getItem() instanceof MysticTomeItem);
            if (found.isPresent()) return found.get().stack();
        }
        return ItemStack.EMPTY;
    }

    public static ItemStack insertIntoEquippedBackpacks(Player player, ItemStack stack) {
        ItemStack remaining = stack;
        var opt = CuriosApi.getCuriosInventory(player);
        if (opt.isPresent()) {
            var equipped = opt.get().getEquippedCurios();
            for (int i = 0; i != equipped.getSlots(); i++) {
                ItemStack curioStack = equipped.getStackInSlot(i);
                if (curioStack.isEmpty() || curioStack.getItem() instanceof MysticTomeItem) continue;
                IItemHandler handler = curioStack.getCapability(Capabilities.ItemHandler.ITEM);
                if (handler != null) {
                    remaining = ItemHandlerHelper.insertItemStacked(handler, remaining, false);
                    if (remaining.isEmpty()) break;
                }
            }
        }
        return remaining;
    }
}