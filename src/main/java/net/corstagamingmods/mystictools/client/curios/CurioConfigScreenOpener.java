package net.corstagamingmods.mystictools.client.curios;

import net.corstagamingmods.mystictools.screen.custom.CurioConfigScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;

public class CurioConfigScreenOpener {
    public static void openFlightCharmScreen(InteractionHand hand) {
        Minecraft.getInstance().setScreen(new CurioConfigScreen(hand, true));
    }

    public static void openDragonsWrathScreen(InteractionHand hand) {
        Minecraft.getInstance().setScreen(new CurioConfigScreen(hand, false));
    }
    public static void openFlightCharmScreen(net.minecraft.world.item.ItemStack stack) {
        Minecraft.getInstance().setScreen(new CurioConfigScreen(stack, true));
    }

    public static void openDragonsWrathScreen(net.minecraft.world.item.ItemStack stack) {
        Minecraft.getInstance().setScreen(new CurioConfigScreen(stack, false));
    }
}
