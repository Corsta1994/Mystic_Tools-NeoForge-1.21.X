package net.corstagamingmods.mystictools.client;

import com.mojang.brigadier.CommandDispatcher;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.client.hud.HudEditorScreen;
import net.corstagamingmods.mystictools.client.hud.HudPositionScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class MysticClientCommands {

    @SubscribeEvent
    public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        // /mystictools hud (usable by anyone, no OP needed)
        dispatcher.register(Commands.literal("mystictools")
                .then(Commands.literal("hud")
                        .executes(ctx -> {
                            Minecraft mc = Minecraft.getInstance();
                            mc.tell(() -> mc.setScreen(new HudEditorScreen()));
                            return 1;
                        })));

        // Optional shortcut /mthud if no other mod has claimed it
        if (dispatcher.getRoot().getChild("mthud") == null) {
            dispatcher.register(Commands.literal("mthud")
                    .executes(ctx -> {
                        Minecraft mc = Minecraft.getInstance();
                        mc.tell(() -> mc.setScreen(new HudEditorScreen()));
                        return 1;
                    }));
        }
        // /mtools hud
        dispatcher.register(Commands.literal("mtools")
                .then(Commands.literal("hud")
                        .executes(ctx -> openHudEditor())));

        // /hud (only registered if no other mod already claimed /hud)
        if (dispatcher.getRoot().getChild("hud") == null) {
            dispatcher.register(Commands.literal("hud")
                    .executes(ctx -> openHudEditor()));
        }
    }
    private static int openHudEditor() {
        Minecraft mc = Minecraft.getInstance();
        mc.tell(() -> mc.setScreen(new net.corstagamingmods.mystictools.client.hud.HudEditorScreen()));
        return 1;
    }
}
