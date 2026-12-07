package net.corstagamingmods.mystictools.item.upgrades;

import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;


public class MachineUpgradeItem extends Item {
    public enum Type {
        SPEED,      // Increases processing ticks per tick (or FE/t generation rate)
        EFFICIENCY, // Reduces FE consumption per tick (or extends generator burn time)
        CAPACITY    // Increases internal FE storage capacity
    }

    private final Type type;
    private final double modifierPerItem;
    private final String tooltipText;

    public MachineUpgradeItem(Type type, double modifierPerItem, String tooltipText) {
        super(new Item.Properties().stacksTo(64));
        this.type = type;
        this.modifierPerItem = modifierPerItem;
        this.tooltipText = tooltipText;
    }

    public Type getType() { return type; }
    public double getModifierPerItem() { return modifierPerItem; }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, java.util.List<net.minecraft.network.chat.Component> tooltip, net.minecraft.world.item.TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        int max = MachinesConfig.MACHINE_MAX_UPGRADES_PER_SLOT.get();
        tooltip.add(net.minecraft.network.chat.Component.literal("Max per slot: " + max)
                .withStyle(net.minecraft.ChatFormatting.GOLD));
    }


}
