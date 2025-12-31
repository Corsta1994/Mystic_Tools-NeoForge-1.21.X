package net.corstagamingmods.mystictools.item.materials.rare;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class MysticDiamondItem extends Item {
    public MysticDiamondItem() {
        super(new Properties().rarity(Rarity.RARE).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true).fireResistant());
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if(Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.mystic_diamond_line1.tooltip"));
            tooltipComponents.add(Component.translatable("tooltip.mystictools.mystic_diamond_line2.tooltip"));
            tooltipComponents.add(Component.translatable("tooltip.mystictools.mystic_diamond_line3.tooltip"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.mystictools.mystic_diamond.shift.tooltip"));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}

