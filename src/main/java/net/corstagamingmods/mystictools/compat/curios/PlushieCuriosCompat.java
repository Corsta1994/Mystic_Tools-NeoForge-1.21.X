package net.corstagamingmods.mystictools.compat.curios;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

public class PlushieCuriosCompat {
    public static void registerRenderers() {
        CuriosRendererRegistry.register(BlocksRegister.RED_FOX.get().asItem(), PlushieCurioRenderer::new);
        CuriosRendererRegistry.register(BlocksRegister.SLEEPING_RED_FOX.get().asItem(), PlushieCurioRenderer::new);
        CuriosRendererRegistry.register(BlocksRegister.SNOW_FOX.get().asItem(), PlushieCurioRenderer::new);
        CuriosRendererRegistry.register(BlocksRegister.SLEEPING_SNOW_FOX.get().asItem(), PlushieCurioRenderer::new);
        CuriosRendererRegistry.register(BlocksRegister.ALLAY.get().asItem(), PlushieCurioRenderer::new);
        CuriosRendererRegistry.register(BlocksRegister.YELLOW_ALLAY.get().asItem(), PlushieCurioRenderer::new);
    }
}
