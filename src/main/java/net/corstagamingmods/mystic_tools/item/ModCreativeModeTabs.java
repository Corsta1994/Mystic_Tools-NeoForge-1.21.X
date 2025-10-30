package net.corstagamingmods.mystic_tools.item;

import net.corstagamingmods.mystic_tools.MysticTools;
import net.corstagamingmods.mystic_tools.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MysticTools.MOD_ID);

    public static final Supplier<CreativeModeTab> MYSTIC_TOOLS_ITEMS_TAB = CREATIVE_MODE_TAB.register("mystic_tools_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TIN_INGOT.get()))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.TIN_INGOT);
                        output.accept(ModItems.RAW_TIN);
                        output.accept(ModItems.TIN_DUST);
                        output.accept(ModItems.TIN_NUGGET);
                        output.accept(ModItems.RED_COAL);
                        output.accept(ModItems.PINEAPPLE);
                    }).build());

    public static final Supplier<CreativeModeTab> MYSTIC_TOOLS_BLOCKS_TAB = CREATIVE_MODE_TAB.register("mystic_tools_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.TIN_BLOCK.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_items_tab"))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.TIN_BLOCK);
                        output.accept(ModBlocks.TIN_ORE);
                        output.accept(ModBlocks.DEEPSLATE_TIN_ORE);
                        output.accept(ModBlocks.RED_COAL_ORE);
                        output.accept(ModBlocks.DEEPSLATE_RED_COAL_ORE);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
