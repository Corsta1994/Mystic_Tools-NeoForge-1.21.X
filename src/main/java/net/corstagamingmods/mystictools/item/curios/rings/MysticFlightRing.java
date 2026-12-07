package net.corstagamingmods.mystictools.item.curios.rings;

import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.component.ModDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class MysticFlightRing extends Item {
    public MysticFlightRing() {
        super(new Item.Properties()
                .stacksTo(1)
                .component(ModDataComponents.ENERGY, 0));
    }
    @Override
    public boolean isValidRepairItem(ItemStack toRepair, ItemStack repair) {
        if (CuriosAndUtilityConfig.FLIGHT_RING_MODE.get() == CuriosAndUtilityConfig.FlightRingMode.DURABILITY) {
            return repair.is(ItemsRegister.MYSTIC_GEM.get()) || super.isValidRepairItem(toRepair, repair);
        }
        return false;
    }


    @Override
    public int getMaxDamage(ItemStack stack) {
        if (CuriosAndUtilityConfig.FLIGHT_RING_MODE.get() == CuriosAndUtilityConfig.FlightRingMode.DURABILITY) {
            return CuriosAndUtilityConfig.FLIGHT_RING_MAX_DURABILITY.get();
        }
        return super.getMaxDamage(stack);
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return CuriosAndUtilityConfig.FLIGHT_RING_MODE.get() == CuriosAndUtilityConfig.FlightRingMode.DURABILITY;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        CuriosAndUtilityConfig.FlightRingMode mode = CuriosAndUtilityConfig.FLIGHT_RING_MODE.get();
        if (mode == CuriosAndUtilityConfig.FlightRingMode.DURABILITY) {
            return stack.isDamaged();
        }
        if (mode == CuriosAndUtilityConfig.FlightRingMode.ENERGY) {
            return true;
        }
        return false;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        CuriosAndUtilityConfig.FlightRingMode mode = CuriosAndUtilityConfig.FLIGHT_RING_MODE.get();
        if (mode == CuriosAndUtilityConfig.FlightRingMode.ENERGY) {
            // <-- Spot 1: Used to calculate the energy bar width
            int energy = stack.getOrDefault(ModDataComponents.ENERGY, 0);
            int capacity = Math.max(1, CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_CAPACITY.get());
            return Math.round(13.0F * Math.min(1.0F, (float) energy / (float) capacity));
        }
        return super.getBarWidth(stack);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        if (CuriosAndUtilityConfig.FLIGHT_RING_MODE.get() == CuriosAndUtilityConfig.FlightRingMode.ENERGY) {
            return Mth.color(0.2F, 0.85F, 1.0F);
        }
        return super.getBarColor(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        CuriosAndUtilityConfig.FlightRingMode mode = CuriosAndUtilityConfig.FLIGHT_RING_MODE.get();

        switch (mode) {
            case INFINITE -> tooltipComponents.add(
                    Component.literal("Grants Infinite Creative Flight")
                            .withStyle(ChatFormatting.LIGHT_PURPLE)
            );
            case DURABILITY -> {
                int max = CuriosAndUtilityConfig.FLIGHT_RING_MAX_DURABILITY.get();
                int remaining = Math.max(0, max - stack.getDamageValue());
                tooltipComponents.add(
                        Component.literal("Durability: " + remaining + " / " + max)
                                .withStyle(ChatFormatting.GREEN)
                );
            }
            case ENERGY -> {
                // <-- Spot 2: Used to display the FE amount on the tooltip
                int energy = stack.getOrDefault(ModDataComponents.ENERGY, 0);
                int capacity = CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_CAPACITY.get();
                int usage = CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_PER_TICK.get();
                tooltipComponents.add(
                        Component.literal(String.format("Energy: %,d / %,d FE", energy, capacity))
                                .withStyle(ChatFormatting.AQUA)
                );
                tooltipComponents.add(
                        Component.literal("Usage: " + usage + " FE/t while flying")
                                .withStyle(ChatFormatting.GRAY)
                );
            }
        }

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
