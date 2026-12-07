package net.corstagamingmods.mystictools.item.curios;

import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;
import java.util.function.Supplier;

public class ConfigurableCurioItem extends Item {
    private final Supplier<List<Component>> tooltipSupplier;
    private final boolean partOfSet;

    public ConfigurableCurioItem(Supplier<List<Component>> tooltipSupplier) {
        this(tooltipSupplier, false);
    }

    public ConfigurableCurioItem(Supplier<List<Component>> tooltipSupplier, boolean partOfSet) {
        super(new Item.Properties().stacksTo(1));
        this.tooltipSupplier = tooltipSupplier;
        this.partOfSet = partOfSet;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.addAll(tooltipSupplier.get());

        if (this.partOfSet && CuriosAndUtilityConfig.ENABLE_CURIO_SET_BONUS.get()) {
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.literal("Mystic Set Bonus (Full Set):")
                    .withStyle(ChatFormatting.GOLD));
            tooltipComponents.add(Component.literal(" +" + (int) Math.round(CuriosAndUtilityConfig.SET_BONUS_ATTACK_DAMAGE.get() * 100) + "% Attack Damage")
                    .withStyle(ChatFormatting.YELLOW));
            tooltipComponents.add(Component.literal(" +2 Luck & -" + (int) Math.round((1.0 - CuriosAndUtilityConfig.SET_BONUS_FLIGHT_COST_MULTIPLIER.get()) * 100) + "% Flight Cost")
                    .withStyle(ChatFormatting.YELLOW));
        }

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}