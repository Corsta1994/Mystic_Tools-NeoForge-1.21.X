package net.corstagamingmods.mystictools.item.upgrades;

import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class PipeUpgradeItem extends Item {

    public enum Type {
        SPEED("Increases transfer rate and reduces tick interval."),
        REDSTONE("Unlocks Redstone Mode control on a pipe connector."),
        FILTER("Unlocks a 4-slot vertical filter with Whitelist/Blacklist."),
        FILTER_EXPANSION("Adds +1 column (4 slots) to a Pipe Filter (up to 8 upgrades = 4x9 slots).");

        public final String description;

        Type(String description) {
            this.description = description;
        }
    }

    private final Type type;

    public PipeUpgradeItem(Type type) {
        super(new Item.Properties().stacksTo(type == Type.SPEED || type == Type.FILTER_EXPANSION ? 64 : 16));
        this.type = type;
    }

    public Type getType() {
        return type;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.literal(type.description).withStyle(ChatFormatting.GRAY));
        if (type == Type.SPEED) {
            int pct = (int) Math.round(MachinesConfig.PIPE_SPEED_UPGRADE_RATE_BONUS.get() * 100);
            int tickRed = MachinesConfig.PIPE_SPEED_UPGRADE_TICK_REDUCTION.get();
            tooltipComponents.add(Component.literal("+" + pct + "% Rate, -" + tickRed + "t Delay per upgrade")
                    .withStyle(ChatFormatting.AQUA));
        } else if (type == Type.FILTER_EXPANSION) {
            tooltipComponents.add(Component.literal("Requires a Pipe Filter Upgrade installed")
                    .withStyle(ChatFormatting.YELLOW));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
