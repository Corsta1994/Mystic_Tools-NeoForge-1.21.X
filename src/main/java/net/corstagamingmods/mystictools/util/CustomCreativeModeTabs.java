package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CustomCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MysticTools.MOD_ID);

    public static final Supplier<CreativeModeTab> MYSTIC_TOOLS_ITEMS_TAB = CREATIVE_MODE_TAB.register("mystic_tools_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.get()))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        //Materials
                        output.accept(ItemsRegister.TIN_INGOT);
                        output.accept(ItemsRegister.RAW_TIN);
                        output.accept(ItemsRegister.TIN_DUST);
                        output.accept(ItemsRegister.COPPER_DUST);
                        output.accept(ItemsRegister.BRONZE_DUST);
                        output.accept(ItemsRegister.MYSTIC_GEM);
                        output.accept(ItemsRegister.BRONZE_INGOT);
                        output.accept(ItemsRegister.BRONZE_NUGGET);
                        output.accept(ItemsRegister.TIN_NUGGET);
                        output.accept(ItemsRegister.RED_COAL);
                        output.accept(ItemsRegister.MYSTIC_DUST);
                        output.accept(ItemsRegister.MYSTIC_STEEL_INGOT);
                        output.accept(ItemsRegister.CARBON_FIBER_INFUSED_STRING);
                        output.accept(ItemsRegister.STEEL_COMPOUND);
                        output.accept(ItemsRegister.RED_STEEL_COMPOUND);
                        output.accept(ItemsRegister.MYSTIC_STEEL_COMPOUND);
                        output.accept(ItemsRegister.RED_STEEL_INGOT);
                        output.accept(ItemsRegister.STEEL_INGOT);
                        output.accept(ItemsRegister.STEEL_DUST);
                        output.accept(ItemsRegister.RED_STEEL_DUST);
                        output.accept(ItemsRegister.MYSTIC_STEEL_DUST);
                        output.accept(ItemsRegister.STEEL_NUGGET);
                        output.accept(ItemsRegister.RED_STEEL_NUGGET);
                        output.accept(ItemsRegister.MYSTIC_STEEL_NUGGET);
                        output.accept(ItemsRegister.DRAGON_HEART);
                        output.accept(ItemsRegister.MYSTIC_ROD);
                        output.accept(ItemsRegister.MYSTIC_DIAMOND);
                        //Weapons and Tools
                        output.accept(ItemsRegister.REINFORCED_BOW);
                        output.accept(ItemsRegister.MYSTIC_BOW);
                        output.accept(ItemsRegister.TEST_BOW);
                        output.accept(ItemsRegister.MYTHIC_BOW);
                        output.accept(ItemsRegister.TIN_SWORD);
                        output.accept(ItemsRegister.TIN_AXE);
                        output.accept(ItemsRegister.TIN_PICKAXE);
                        output.accept(ItemsRegister.TIN_HOE);
                        output.accept(ItemsRegister.TIN_SHOVEL);
                        output.accept(ItemsRegister.BRONZE_SWORD);
                        output.accept(ItemsRegister.BRONZE_AXE);
                        output.accept(ItemsRegister.BRONZE_PICKAXE);
                        output.accept(ItemsRegister.BRONZE_HOE);
                        output.accept(ItemsRegister.BRONZE_SHOVEL);
                        output.accept(ItemsRegister.STEEL_SWORD);
                        output.accept(ItemsRegister.STEEL_AXE);
                        output.accept(ItemsRegister.STEEL_PICKAXE);
                        output.accept(ItemsRegister.STEEL_HOE);
                        output.accept(ItemsRegister.STEEL_SHOVEL);
                        output.accept(ItemsRegister.RED_STEEL_SWORD);
                        output.accept(ItemsRegister.RED_STEEL_AXE);
                        output.accept(ItemsRegister.RED_STEEL_PICKAXE);
                        output.accept(ItemsRegister.RED_STEEL_HOE);
                        output.accept(ItemsRegister.RED_STEEL_SHOVEL);
                        output.accept(ItemsRegister.MYSTIC_STEEL_SWORD);
                        output.accept(ItemsRegister.MYSTIC_STEEL_AXE);
                        output.accept(ItemsRegister.MYSTIC_STEEL_PICKAXE);
                        output.accept(ItemsRegister.MYSTIC_STEEL_HOE);
                        output.accept(ItemsRegister.MYSTIC_STEEL_SHOVEL);
                        output.accept(ItemsRegister.MYTHIC_SWORD);
                        output.accept(ItemsRegister.MYTHIC_AXE);
                        output.accept(ItemsRegister.MYTHIC_PICKAXE);
                        output.accept(ItemsRegister.MYTHIC_HOE);
                        output.accept(ItemsRegister.MYTHIC_SHOVEL);
                        //Armor
                        output.accept(ItemsRegister.TIN_HELMET);
                        output.accept(ItemsRegister.TIN_CHESTPLATE);
                        output.accept(ItemsRegister.TIN_LEGGINGS);
                        output.accept(ItemsRegister.TIN_BOOTS);
                        output.accept(ItemsRegister.BRONZE_HELMET);
                        output.accept(ItemsRegister.BRONZE_CHESTPLATE);
                        output.accept(ItemsRegister.BRONZE_LEGGINGS);
                        output.accept(ItemsRegister.BRONZE_BOOTS);
                        output.accept(ItemsRegister.STEEL_HELMET);
                        output.accept(ItemsRegister.STEEL_CHESTPLATE);
                        output.accept(ItemsRegister.STEEL_LEGGINGS);
                        output.accept(ItemsRegister.STEEL_BOOTS);
                        output.accept(ItemsRegister.RED_STEEL_HELMET);
                        output.accept(ItemsRegister.RED_STEEL_CHESTPLATE);
                        output.accept(ItemsRegister.RED_STEEL_LEGGINGS);
                        output.accept(ItemsRegister.RED_STEEL_BOOTS);
                        output.accept(ItemsRegister.MYSTIC_STEEL_HELMET);
                        output.accept(ItemsRegister.MYSTIC_STEEL_CHESTPLATE);
                        output.accept(ItemsRegister.MYSTIC_STEEL_LEGGINGS);
                        output.accept(ItemsRegister.MYSTIC_STEEL_BOOTS);
                        output.accept(ItemsRegister.MYTHIC_MYSTIC_HELMET);
                        output.accept(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE);
                        output.accept(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS);
                        output.accept(ItemsRegister.MYTHIC_MYSTIC_BOOTS);
                        output.accept(ItemsRegister.MYSTIC_SMITHING_TEMPLATE);
                        //Food Prep Items
                        output.accept(ItemsRegister.MIXING_BOWL);
                        //Music
                        output.accept(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC);
                        //Seeds
                        output.accept(ItemsRegister.CHILLI_SEEDS);
                        output.accept(ItemsRegister.LETTUCE_SEEDS);
                        output.accept(ItemsRegister.PINEAPPLE_SEEDS);
                        output.accept(ItemsRegister.RICE_SEEDS);
                        output.accept(ItemsRegister.TOMATO_SEEDS);
                        output.accept(ItemsRegister.PEPPER_SEEDS);
                        output.accept(ItemsRegister.CORN_SEEDS);
                        output.accept(ItemsRegister.COFFEE_BEAN_SEEDS);
                        output.accept(BlockRegister.BLOODWOOD_SAPLING);
                        output.accept(BlockRegister.BOW_ELDER_SAPLING);
                        output.accept(BlockRegister.PURPLE_HEART_SAPLING);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_SAPLING);
                    }).build());

    public static final Supplier<CreativeModeTab> MYSTIC_TOOLS_BLOCKS_TAB = CREATIVE_MODE_TAB.register("mystic_tools_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(BlockRegister.TEST_BLOCK.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_items_tab"))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(BlockRegister.TIN_BLOCK);
                        output.accept(BlockRegister.BRONZE_BLOCK);
                        output.accept(BlockRegister.TIN_ORE);
                        output.accept(BlockRegister.RAW_TIN_BLOCK);
                        output.accept(BlockRegister.DEEPSLATE_TIN_ORE);
                        output.accept(BlockRegister.RED_COAL_ORE);
                        output.accept(BlockRegister.RED_COAL_BLOCK);
                        output.accept(BlockRegister.DEEPSLATE_RED_COAL_ORE);
                        output.accept(BlockRegister.TEST_BLOCK);
                        output.accept(BlockRegister.STEEL_BLOCK);
                        output.accept(BlockRegister.RED_STEEL_BLOCK);
                        output.accept(BlockRegister.MYSTIC_STEEL_BLOCK);
                        output.accept(BlockRegister.END_MYSTIC_ORE);
                        output.accept(BlockRegister.NETHER_MYSTIC_ORE);
                        output.accept(BlockRegister.BLOODWOOD_LOG);
                        output.accept(BlockRegister.BLOODWOOD_WOOD);
                        output.accept(BlockRegister.STRIPPED_BLOODWOOD_LOG);
                        output.accept(BlockRegister.STRIPPED_BLOODWOOD_WOOD);
                        output.accept(BlockRegister.BLOODWOOD_PLANKS);
                        output.accept(BlockRegister.BLOODWOOD_LEAVES);
                        output.accept(BlockRegister.BOW_ELDER_LOG);
                        output.accept(BlockRegister.BOW_ELDER_WOOD);
                        output.accept(BlockRegister.STRIPPED_BOW_ELDER_LOG);
                        output.accept(BlockRegister.STRIPPED_BOW_ELDER_WOOD);
                        output.accept(BlockRegister.BOW_ELDER_PLANKS);
                        output.accept(BlockRegister.BOW_ELDER_LEAVES);
                        output.accept(BlockRegister.PURPLE_HEART_LOG);
                        output.accept(BlockRegister.PURPLE_HEART_WOOD);
                        output.accept(BlockRegister.STRIPPED_PURPLE_HEART_LOG);
                        output.accept(BlockRegister.STRIPPED_PURPLE_HEART_WOOD);
                        output.accept(BlockRegister.PURPLE_HEART_PLANKS);
                        output.accept(BlockRegister.PURPLE_HEART_LEAVES);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_LOG);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_WOOD);
                        output.accept(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG);
                        output.accept(BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_PLANKS);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_LEAVES);
                        output.accept(BlockRegister.EXPERIENCE_ORE);
                        output.accept(BlockRegister.END_EXPERIENCE_ORE);
                        output.accept(BlockRegister.DEEPSLATE_EXPERIENCE_ORE);
                        output.accept(BlockRegister.NETHER_EXPERIENCE_ORE);

                        output.accept(BlockRegister.BLOODWOOD_STAIRS);
                        output.accept(BlockRegister.BLOODWOOD_SLAB);
                        output.accept(BlockRegister.BLOODWOOD_FENCE);
                        output.accept(BlockRegister.BLOODWOOD_FENCE_GATE);
                        output.accept(BlockRegister.BLOODWOOD_PRESSURE_PLATE);
                        output.accept(BlockRegister.BLOODWOOD_BUTTON);
                        output.accept(BlockRegister.BLOODWOOD_DOOR);
                        output.accept(BlockRegister.BLOODWOOD_TRAPDOOR);

                        output.accept(BlockRegister.BOW_ELDER_STAIRS);
                        output.accept(BlockRegister.BOW_ELDER_SLAB);
                        output.accept(BlockRegister.BOW_ELDER_FENCE);
                        output.accept(BlockRegister.BOW_ELDER_FENCE_GATE);
                        output.accept(BlockRegister.BOW_ELDER_PRESSURE_PLATE);
                        output.accept(BlockRegister.BOW_ELDER_BUTTON);
                        output.accept(BlockRegister.BOW_ELDER_DOOR);
                        output.accept(BlockRegister.BOW_ELDER_TRAPDOOR);

                        output.accept(BlockRegister.PURPLE_HEART_STAIRS);
                        output.accept(BlockRegister.PURPLE_HEART_SLAB);
                        output.accept(BlockRegister.PURPLE_HEART_FENCE);
                        output.accept(BlockRegister.PURPLE_HEART_FENCE_GATE);
                        output.accept(BlockRegister.PURPLE_HEART_PRESSURE_PLATE);
                        output.accept(BlockRegister.PURPLE_HEART_BUTTON);
                        output.accept(BlockRegister.PURPLE_HEART_DOOR);
                        output.accept(BlockRegister.PURPLE_HEART_TRAPDOOR);

                        output.accept(BlockRegister.ENCHANTED_MYSTIC_STAIRS);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_SLAB);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_FENCE);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_FENCE_GATE);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_BUTTON);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_DOOR);
                        output.accept(BlockRegister.ENCHANTED_MYSTIC_TRAPDOOR);

                        output.accept(BlockRegister.TEST_BLOCK_STAIRS);
                        output.accept(BlockRegister.TEST_BLOCK_SLAB);
                        output.accept(BlockRegister.TEST_BLOCK_FENCE);
                        output.accept(BlockRegister.TEST_BLOCK_FENCE_GATE);
                        output.accept(BlockRegister.TEST_BLOCK_PRESSURE_PLATE);
                        output.accept(BlockRegister.TEST_BLOCK_BUTTON);
                        output.accept(BlockRegister.TEST_BLOCK_DOOR);
                        output.accept(BlockRegister.TEST_BLOCK_TRAPDOOR);
                        output.accept(BlockRegister.TEST_BLOCK_WALL);

                        output.accept(BlockRegister.PEDESTAL);
                        output.accept(BlockRegister.MYSTIC_CRUSHER);

                    }).build());
    public static final Supplier<CreativeModeTab> MYSTIC_TOOLS_FOOD_TAB = CREATIVE_MODE_TAB.register("mystic_tools_foods_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ItemsRegister.CHILLI.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_blocks_tab"))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_foods"))
                    .displayItems((itemDisplayParameters, output) -> {
                        //Foods and Drinks
                        output.accept(ItemsRegister.CHILLI);
                        output.accept(ItemsRegister.LETTUCE);
                        output.accept(ItemsRegister.PINEAPPLE);
                        output.accept(ItemsRegister.RICE);
                        output.accept(ItemsRegister.TOMATO);
                        output.accept(ItemsRegister.PEPPER);
                        output.accept(ItemsRegister.COFFEE_BEAN);
                        output.accept(ItemsRegister.BACON);
                        output.accept(ItemsRegister.BLT_SANDWICH);
                        output.accept(ItemsRegister.CHEESE);
                        output.accept(ItemsRegister.CHICKEN_PASTA_BAKE);
                        output.accept(ItemsRegister.CHICKEN_SALT);
                        output.accept(ItemsRegister.CHICKEN_SANDWICH);
                        output.accept(ItemsRegister.CHICKEN_SCHNITZEL);
                        output.accept(ItemsRegister.CHOCOLATE_BAR);
                        output.accept(ItemsRegister.CORN);
                        output.accept(ItemsRegister.FLOUR);
                        output.accept(ItemsRegister.FRIES);
                        output.accept(ItemsRegister.HAM);
                        output.accept(ItemsRegister.HAMBURGER);
                        output.accept(ItemsRegister.HAMBURGER_WITH_CHEESE);
                        output.accept(ItemsRegister.HARD_TACO);
                        output.accept(ItemsRegister.MAYO);
                        output.accept(ItemsRegister.PASTA);
                        output.accept(ItemsRegister.RAW_CHICKEN_SCHNITZEL);
                        output.accept(ItemsRegister.RAW_FRIES);
                        output.accept(ItemsRegister.SALT);
                        output.accept(ItemsRegister.ORANGE);
                        output.accept(ItemsRegister.COOKED_CHICKEN_BREAST);
                        output.accept(ItemsRegister.RAW_CHICKEN_BREAST);
                        output.accept(ItemsRegister.ICED_CHOCOLATE);
                        output.accept(ItemsRegister.HOT_MOCHA);
                        output.accept(ItemsRegister.ICED_MOCHA);
                        output.accept(ItemsRegister.SHREDDED_CHEESE);
                        output.accept(ItemsRegister.SOFT_TACO);
                        output.accept(ItemsRegister.SPAGHETTI);
                        output.accept(ItemsRegister.SPAGHETTI_AND_MEATBALLS);
                        output.accept(ItemsRegister.TORTILLA);
                        output.accept(ItemsRegister.TACO_SHELL);
                        output.accept(ItemsRegister.ICED_COFFEE);
                        output.accept(ItemsRegister.HOT_CHOCOLATE);
                        output.accept(ItemsRegister.MANTA);
                        output.accept(ItemsRegister.MINECRAFT_DEW);
                        output.accept(ItemsRegister.CHILLI_CON_CARNE_WITH_RICE);
                        output.accept(ItemsRegister.HOT_COFFEE);
                        output.accept(ItemsRegister.MYSTIC_APPLE);
                        output.accept(ItemsRegister.ENCHANTED_MYSTIC_APPLE);
                        output.accept(ItemsRegister.MYSTIC_CARROT);
                    }).build());

    public static final Supplier<CreativeModeTab> MYSTIC_TOOLS_PLUSH_TAB = CREATIVE_MODE_TAB.register("mystic_tools_plush_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(BlockRegister.SLEEPING_RED_FOX.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_tools_foods_tab"))
                    .title(Component.translatable("creativetab.mystictools.mystic_tools_plush"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(BlockRegister.RED_FOX);
                        output.accept(BlockRegister.SLEEPING_RED_FOX);
                        output.accept(BlockRegister.SNOW_FOX);
                        output.accept(BlockRegister.SLEEPING_SNOW_FOX);
                        output.accept(BlockRegister.ALLAY);
                        output.accept(BlockRegister.YELLOW_ALLAY);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
