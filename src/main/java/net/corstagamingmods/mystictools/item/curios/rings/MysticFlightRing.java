package net.corstagamingmods.mystictools.item.curios.rings;

import net.corstagamingmods.mystictools.item.curios.MysticCurioBase;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

public class MysticFlightRing extends MysticCurioBase {
    public MysticFlightRing() {
        super(new Item.Properties().stacksTo(1).durability(0));
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        super.curioTick(slotContext, stack);
    }
}
