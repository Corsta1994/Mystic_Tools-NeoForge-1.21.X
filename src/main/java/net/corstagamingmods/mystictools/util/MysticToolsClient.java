package net.corstagamingmods.mystictools.util;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = "mystictools", dist = Dist.CLIENT)
public class MysticToolsClient {
    public MysticToolsClient(ModContainer modContainer) {
        // Registers the built-in NeoForge config UI for this mod
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
