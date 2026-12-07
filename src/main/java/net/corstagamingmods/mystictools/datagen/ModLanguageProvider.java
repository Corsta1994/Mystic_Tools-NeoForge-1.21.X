package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output, String enUs) {
        super(output, MysticTools.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
                // Material Items
                addItem(ItemsRegister.RAW_TIN, "Raw Tin");
                addItem(ItemsRegister.TIN_DUST, "Tin Dust");
                addItem(ItemsRegister.TIN_INGOT, "Tin Ingot");
                addItem(ItemsRegister.TIN_NUGGET, "Tin Nugget");
                addItem(ItemsRegister.BRONZE_DUST, "Bronze Dust");
                addItem(ItemsRegister.BRONZE_INGOT, "Bronze Ingot");
                addItem(ItemsRegister.BRONZE_NUGGET, "Bronze Nugget");
                addItem(ItemsRegister.COAL_NUGGET, "Coal Nugget");
                addItem(ItemsRegister.RED_COAL, "Red Coal");
                addItem(ItemsRegister.RED_COAL_NUGGET, "Red Coal Nugget");
                addItem(ItemsRegister.RED_COAL_CHUNK, "Red Coal Chunk");
                addItem(ItemsRegister.RED_COAL_DUST, "Red Coal Dust");
                addItem(ItemsRegister.RED_STEEL_COMPOUND, "Red Steel Compound");
                addItem(ItemsRegister.RED_STEEL_INGOT, "Red Steel Ingot");
                addItem(ItemsRegister.RED_STEEL_DUST, "Red Steel Dust");
                addItem(ItemsRegister.RED_STEEL_NUGGET, "Red Steel Nugget");
                addItem(ItemsRegister.COAL_DUST, "Coal Dust");
                addItem(ItemsRegister.STEEL_COMPOUND, "Steel Compound");
                addItem(ItemsRegister.STEEL_INGOT, "Steel Ingot");
                addItem(ItemsRegister.STEEL_DUST, "Steel Dust");
                addItem(ItemsRegister.STEEL_NUGGET, "Steel Nugget");
                addItem(ItemsRegister.MYSTIC_DUST, "Mystic Dust");
                addItem(ItemsRegister.MYSTIC_GEM, "Mystic Gem");
                add("tooltip.mystictools.mystic_diamond_line1.tooltip", "§3Requires 6,400 Ticks of fuel§r");
                add("tooltip.mystictools.mystic_diamond_line2.tooltip", "§3to smelt into a Mystic Gem.§r");
                add("tooltip.mystictools.mystic_diamond_line3.tooltip", "§3E.g. 2 Red Coal or 4 Regular Coal.§r");
                add("tooltip.mystictools.mystic_diamond.shift.tooltip", "§3Hold Shift for more info.§r");
                addItem(ItemsRegister.MYSTIC_DIAMOND, "Mythic Diamond");
                addItem(ItemsRegister.MYSTIC_STEEL_COMPOUND, "Mythic Steel Compound");
                addItem(ItemsRegister.MYSTIC_STEEL_INGOT, "Mythic Steel Ingot");
                addItem(ItemsRegister.MYSTIC_STEEL_DUST, "Mythic Steel Dust");
                addItem(ItemsRegister.MYSTIC_STEEL_NUGGET, "Mythic Steel Nugget");
                addItem(ItemsRegister.COPPER_DUST, "Copper Dust");
                addItem(ItemsRegister.IRON_DUST, "Iron Dust");
                addItem(ItemsRegister.GOLD_DUST, "Gold Dust");
                addItem(ItemsRegister.EXPERIENCE_ITEM, "Raw Experience");
                addItem(ItemsRegister.CARBON_BLOB, "Carbon Blob");
                addItem(ItemsRegister.DISC_FRAGMENT, "Blank Disc Fragment");

                // Tin Gear
                addItem(ItemsRegister.TIN_SWORD, "Tin Sword");
                addItem(ItemsRegister.TIN_PICKAXE, "Tin Pickaxe");
                addItem(ItemsRegister.TIN_SHOVEL, "Tin Shovel");
                addItem(ItemsRegister.TIN_AXE, "Tin Axe");
                addItem(ItemsRegister.TIN_HOE, "Tin hoe");
                addItem(ItemsRegister.TIN_HELMET, "Tin helmet");
                addItem(ItemsRegister.TIN_CHESTPLATE, "Tin Chestplate");
                addItem(ItemsRegister.TIN_LEGGINGS, "Tin Leggings");
                addItem(ItemsRegister.TIN_BOOTS, "Tin Boots");
                add("trim_material.mystictools.tin", "Tin Material");

                // Bronze Gear
                addItem(ItemsRegister.BRONZE_SWORD, "Bronze Sword");
                addItem(ItemsRegister.BRONZE_PICKAXE, "Bronze Pickaxe");
                addItem(ItemsRegister.BRONZE_SHOVEL, "Bronze Shovel");
                addItem(ItemsRegister.BRONZE_AXE, "Bronze Axe");
                addItem(ItemsRegister.BRONZE_HOE, "Bronze hoe");
                addItem(ItemsRegister.BRONZE_HELMET, "Bronze helmet");
                addItem(ItemsRegister.BRONZE_CHESTPLATE, "Bronze Chestplate");
                addItem(ItemsRegister.BRONZE_LEGGINGS, "Bronze Leggings");
                addItem(ItemsRegister.BRONZE_BOOTS, "Bronze Boots");
                add("trim_material.mystictools.bronze", "bronze Material");

                // Steel Gear
                addItem(ItemsRegister.STEEL_SWORD, "Steel Sword");
                addItem(ItemsRegister.STEEL_PICKAXE, "Steel Pickaxe");
                addItem(ItemsRegister.STEEL_SHOVEL, "Steel Shovel");
                addItem(ItemsRegister.STEEL_AXE, "Steel Axe");
                addItem(ItemsRegister.STEEL_HOE, "Steel hoe");
                addItem(ItemsRegister.REINFORCED_BOW, "Reinforced Bow");
                addItem(ItemsRegister.STEEL_HELMET, "Steel helmet");
                addItem(ItemsRegister.STEEL_CHESTPLATE, "Steel Chestplate");
                addItem(ItemsRegister.STEEL_LEGGINGS, "Steel Leggings");
                addItem(ItemsRegister.STEEL_BOOTS, "Steel Boots");
                add("trim_material.mystictools.steel", "Steel Material");

                // Red Steel Gear
                addItem(ItemsRegister.RED_STEEL_SWORD, "Red Steel Sword");
                addItem(ItemsRegister.RED_STEEL_PICKAXE, "Red Steel Pickaxe");
                addItem(ItemsRegister.RED_STEEL_SHOVEL, "Red Steel Shovel");
                addItem(ItemsRegister.RED_STEEL_AXE, "Red Steel Axe");
                addItem(ItemsRegister.RED_STEEL_HOE, "Red Steel hoe");
                addItem(ItemsRegister.RED_STEEL_HELMET, "Red Steel helmet");
                addItem(ItemsRegister.RED_STEEL_CHESTPLATE, "Red Steel Chestplate");
                addItem(ItemsRegister.RED_STEEL_LEGGINGS, "Red Steel Leggings");
                addItem(ItemsRegister.RED_STEEL_BOOTS, "Red Steel Boots");
                add("trim_material.mystictools.red_steel", "Red Steel Material");
                addItem(ItemsRegister.RED_STEEL_TEMPLATE, "Red Steel Upgrade Smithing Template");

                // Mystic Steel Gear
                addItem(ItemsRegister.MYSTIC_STEEL_SWORD, "Mystic Steel Sword");
                addItem(ItemsRegister.MYSTIC_STEEL_PICKAXE, "Mystic Steel Pickaxe");
                addItem(ItemsRegister.MYSTIC_STEEL_SHOVEL, "Mystic Steel Shovel");
                addItem(ItemsRegister.MYSTIC_STEEL_AXE, "Mystic Steel Axe");
                addItem(ItemsRegister.MYSTIC_STEEL_HOE, "Mystic Steel hoe");
                addItem(ItemsRegister.MYSTIC_BOW, "Mystic Steel Bow");
                addItem(ItemsRegister.MYSTIC_STEEL_HELMET, "Mystic Steel helmet");
                addItem(ItemsRegister.MYSTIC_STEEL_CHESTPLATE, "Mystic Steel Chestplate");
                addItem(ItemsRegister.MYSTIC_STEEL_LEGGINGS, "Mystic Steel Leggings");
                addItem(ItemsRegister.MYSTIC_STEEL_BOOTS, "Mystic Steel Boots");
                add("trim_material.mystictools.mytis_steel", "Mystic Steel Material");
                addItem(ItemsRegister.MYSTIC_STEEL_TEMPLATE, "Mystic Upgrade Smithing Template");

                // Mythic Mystic Gear
                addItem(ItemsRegister.MYTHIC_SWORD, "Mythic Mystic Sword");
                addItem(ItemsRegister.MYTHIC_PICKAXE, "Mythic Mystic Pickaxe");
                addItem(ItemsRegister.MYTHIC_SHOVEL, "Mythic Mystic Shovel");
                addItem(ItemsRegister.MYTHIC_AXE, "Mythic Mystic Axe");
                addItem(ItemsRegister.MYTHIC_HOE, "Mythic Mystic hoe");
                addItem(ItemsRegister.MYTHIC_BOW, "Mythic Bow");
                addItem(ItemsRegister.MYTHIC_MYSTIC_HELMET, "Mythic Mystic helmet");
                addItem(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE, "Mythic Mystic Chestplate");
                addItem(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS, "Mythic Mystic Leggings");
                addItem(ItemsRegister.MYTHIC_MYSTIC_BOOTS, "Mythic Mystic Boots");
                add("trim_material.mystictools.mythic_mystic", "Mythic Mystic Material");
                addItem(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE, "Mythic Upgrade Smithing Template");
                addItem(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM, "Mythic Armor Upgrade Material");
                addItem(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM, "Mythic Tool Upgrade Material");

                // Storage Blocks
                addBlock(BlocksRegister.RAW_TIN_BLOCK, "Block of Raw Tin");
                addBlock(BlocksRegister.TIN_BLOCK, "Block of Tin");
                addBlock(BlocksRegister.BRONZE_BLOCK, "Block of Bronze");
                addBlock(BlocksRegister.RED_COAL_BLOCK, "Red Coal Block");
                addBlock(BlocksRegister.STEEL_BLOCK, "Steel Block");
                addBlock(BlocksRegister.RED_STEEL_BLOCK, "Red Steel Block");
                addBlock(BlocksRegister.MYSTIC_STEEL_BLOCK, "Mystic Steel Block");

                // Ores
                addBlock(BlocksRegister.TIN_ORE, "Tin Ore");
                addBlock(BlocksRegister.DEEPSLATE_TIN_ORE, "Deepslate Tin Ore");
                addBlock(BlocksRegister.RED_COAL_ORE, "Red Coal Ore");
                addBlock(BlocksRegister.DEEPSLATE_RED_COAL_ORE, "Deepslate Red Coal Ore");
                addBlock(BlocksRegister.EXPERIENCE_ORE, "Experience Ore");
                addBlock(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE, "Deepslate Experience Ore");
                addBlock(BlocksRegister.NETHER_EXPERIENCE_ORE, "Nether Experience Ore");
                addBlock(BlocksRegister.END_EXPERIENCE_ORE, "End Experience Ore");
                addBlock(BlocksRegister.NETHER_MYSTIC_ORE, "Nether Mystic Ore");
                add("tooltip.mystictools.nether_mystic_ore.tooltip", "Spawns rarely anywhere in the Nether.");
                add("tooltip.mystictools.nether_mystic_ore_line2.tooltip", "§cOnly has a chance to drop Mystic Dust.§r");
                add("tooltip.mystictools.nether_mystic_ore_line3.tooltip", "§cOnly can be mined with a Red Steel, Mystic Steel and Mythic Mystic Pickaxe.§r");
                addBlock(BlocksRegister.END_MYSTIC_ORE, "End Mystic Ore");
                add("tooltip.mystictools.end_mystic_ore.tooltip", "Spawns uncommonly in the End Highlands, End Midlands and End Barrens.");
                add("tooltip.mystictools.end_mystic_ore_line2.tooltip", "§cOnly has a chance to drop Mystic Dust.§r");
                add("tooltip.mystictools.end_mystic_ore_line3.tooltip", "§cOnly can be mined with a Red Steel, Mystic Steel and Mythic Mystic Pickaxe.§r");

                // Foods
                addItem(ItemsRegister.CHILLI, "Chilli");
                addItem(ItemsRegister.ORANGE, "Orange");
                addItem(ItemsRegister.COOKED_CHICKEN_BREAST, "Cooked Chicken Breast");
                addItem(ItemsRegister.RAW_CHICKEN_BREAST, "Raw Chicken Breast");
                addItem(ItemsRegister.LETTUCE, "Lettuce");
                addItem(ItemsRegister.ICED_CHOCOLATE, "Iced Chocolate");
                addItem(ItemsRegister.CORN, "Corn");
                addItem(ItemsRegister.CORN_SEEDS, "Corn Seeds");
                addItem(ItemsRegister.ICED_MOCHA, "Iced Mocha");
                addItem(ItemsRegister.HOT_MOCHA, "Hot Mocha");
                addItem(ItemsRegister.PINEAPPLE, "Pineapple");
                addItem(ItemsRegister.RICE, "Rice");
                addItem(ItemsRegister.TOMATO, "Tomato");
                addItem(ItemsRegister.PEPPER, "Pepper");
                addItem(ItemsRegister.COFFEE_BEAN, "Coffee Bean");
                addItem(ItemsRegister.BACON, "Bacon");
                addItem(ItemsRegister.BLT_SANDWICH, "BLT Sandwich");
                addItem(ItemsRegister.CHEESE, "Cheese");
                addItem(ItemsRegister.CHICKEN_PASTA_BAKE, "Chicken Pasta Bake");
                addItem(ItemsRegister.CHICKEN_SALT, "Chicken Salt");
                addItem(ItemsRegister.CHICKEN_SANDWICH, "Chicken Sandwich");
                addItem(ItemsRegister.CHICKEN_SCHNITZEL, "Chicken Schnitzel");
                addItem(ItemsRegister.CHILLI_CON_CARNE_WITH_RICE, "Chilli Con Carne with Rice");
                addItem(ItemsRegister.CHOCOLATE_BAR, "Chocolate Bar");
                addItem(ItemsRegister.HOT_COFFEE, "Hot Coffee");
                addItem(ItemsRegister.FLOUR, "Flour");
                addItem(ItemsRegister.FRIES, "Fries");
                addItem(ItemsRegister.HAM, "Ham");
                addItem(ItemsRegister.HAMBURGER, "Hamburger");
                addItem(ItemsRegister.HAMBURGER_WITH_CHEESE, "Cheeseburger");
                addItem(ItemsRegister.HARD_TACO, "Hard Taco");
                addItem(ItemsRegister.ICED_COFFEE, "Iced Coffee");
                addItem(ItemsRegister.MANTA, "Manta");
                addItem(ItemsRegister.MAYO, "Mayo");
                addItem(ItemsRegister.MINECRAFT_DEW, "Minecraft Dew");
                addItem(ItemsRegister.PASTA, "Pasta");
                addItem(ItemsRegister.RAW_CHICKEN_SCHNITZEL, "Raw Chicken Schnitzel");
                addItem(ItemsRegister.RAW_FRIES, "Raw Fries");
                addItem(ItemsRegister.SALT, "Salt");
                addItem(ItemsRegister.SHREDDED_CHEESE, "Shredded Cheese");
                addItem(ItemsRegister.SOFT_TACO, "Soft Taco");
                addItem(ItemsRegister.SPAGHETTI, "Spaghetti");
                addItem(ItemsRegister.SPAGHETTI_AND_MEATBALLS, "Spaghetti and Meatballs");
                addItem(ItemsRegister.TACO_SHELL, "Taco Shell");
                addItem(ItemsRegister.TORTILLA, "Tortilla");
                addItem(ItemsRegister.HOT_CHOCOLATE, "Hot Chocolate");
                addItem(ItemsRegister.ENCHANTED_MYSTIC_APPLE, "Enchanted Mystic Apple");
                addItem(ItemsRegister.MYSTIC_APPLE, "Mystic Apple");
                addItem(ItemsRegister.MYSTIC_CARROT, "Mystic Carrot");
        // Seeds
                addItem(ItemsRegister.CHILLI_SEEDS, "Chilli Seeds");
                addItem(ItemsRegister.LETTUCE_SEEDS, "Lettuce Seeds");
                addItem(ItemsRegister.PINEAPPLE_SEEDS, "Pineapple Seeds");
                addItem(ItemsRegister.RICE_SEEDS, "Rice Seeds");
                addItem(ItemsRegister.TOMATO_SEEDS, "Tomato Seeds");
                addItem(ItemsRegister.PEPPER_SEEDS, "Pepper Corn Seeds");
                addItem(ItemsRegister.COFFEE_BEAN_SEEDS, "Coffee Bean Seeds");
        // Crops
                addBlock(BlocksRegister.CHILLI_CROP, "Chilli Crop");
                addBlock(BlocksRegister.LETTUCE_CROP, "Lettuce Crop");
                addBlock(BlocksRegister.PINEAPPLE_CROP, "Pineapple Crop");
                addBlock(BlocksRegister.RICE_CROP, "Rice Crop");
                addBlock(BlocksRegister.CORN_CROP, "Corn Crop");
                addBlock(BlocksRegister.TOMATO_CROP, "Tomato Crop");
                addBlock(BlocksRegister.PEPPER_CROP, "Tomato Crop");
                addBlock(BlocksRegister.COFFEE_BUSH, "Coffee Bean Bush");
                add("tooltip.mystictools.coffee_bean_seeds.tooltip", "You place these seeds on grass to grow!");
        // Kitchenware
                addItem(ItemsRegister.MIXING_BOWL, "Mixing Bowl");
        // Bloodwood
                addBlock(BlocksRegister.BLOODWOOD_LOG, "Bloodwood Log");
                addBlock(BlocksRegister.BLOODWOOD_WOOD, "Bloodwood Wood");
                addBlock(BlocksRegister.STRIPPED_BLOODWOOD_LOG, "Stripped Bloodwood Log");
                addBlock(BlocksRegister.STRIPPED_BLOODWOOD_WOOD, "Stripped Bloodwood Wood");
                addBlock(BlocksRegister.BLOODWOOD_PLANKS, "Bloodwood Planks");
                addBlock(BlocksRegister.BLOODWOOD_LEAVES, "Bloodwood Leaves");
                addBlock(BlocksRegister.BLOODWOOD_SAPLING, "Bloodwood Sapling");
                add("tooltip.mystictools.bloodwood_sapling.tooltip", "Spawns naturally in Plains, Savanna and Birch Forest Biomes.");
                addBlock(BlocksRegister.BLOODWOOD_STAIRS, "Bloodwood Stairs");
                addBlock(BlocksRegister.BLOODWOOD_SLAB, "Bloodwood Slab");
                addBlock(BlocksRegister.BLOODWOOD_FENCE, "Bloodwood Fence");
                addBlock(BlocksRegister.BLOODWOOD_FENCE_GATE, "Bloodwood Fence Gate");
                addBlock(BlocksRegister.BLOODWOOD_BUTTON, "Bloodwood Button");
                addBlock(BlocksRegister.BLOODWOOD_PRESSURE_PLATE, "Bloodwood Pressure Plate");
                addBlock(BlocksRegister.BLOODWOOD_DOOR, "Bloodwood Door");
                addBlock(BlocksRegister.BLOODWOOD_TRAPDOOR, "Bloodwood Trapdoor");
        // Bow Elder
                addBlock(BlocksRegister.BOW_ELDER_LOG, "Bow Elder Log");
                addBlock(BlocksRegister.BOW_ELDER_WOOD, "Bow Elder Wood");
                addBlock(BlocksRegister.STRIPPED_BOW_ELDER_LOG, "Stripped Bow Elder Log");
                addBlock(BlocksRegister.STRIPPED_BOW_ELDER_WOOD, "Stripped Bow Elder Wood");
                addBlock(BlocksRegister.BOW_ELDER_PLANKS, "Bow Elder Planks");
                addBlock(BlocksRegister.BOW_ELDER_LEAVES, "Bow Elder Leaves");
                addBlock(BlocksRegister.BOW_ELDER_SAPLING, "Bow Elder Sapling");
                add("tooltip.mystictools.bow_elder_sapling.tooltip", "Spawns naturally in Sparse Jungle, Forest and Taiga Biomes.");
                addBlock(BlocksRegister.BOW_ELDER_STAIRS, "Bow Elder Stairs");
                addBlock(BlocksRegister.BOW_ELDER_SLAB, "Bow Elder Slab");
                addBlock(BlocksRegister.BOW_ELDER_FENCE, "Bow Elder Fence");
                addBlock(BlocksRegister.BOW_ELDER_FENCE_GATE, "Bow Elder Fence Gate");
                addBlock(BlocksRegister.BOW_ELDER_BUTTON, "Bow Elder Button");
                addBlock(BlocksRegister.BOW_ELDER_PRESSURE_PLATE, "Bow Elder Pressure Plate");
                addBlock(BlocksRegister.BOW_ELDER_DOOR, "Bow Elder Door");
                addBlock(BlocksRegister.BOW_ELDER_TRAPDOOR, "Bow Elder Trapdoor");
        // Purple Heart
                addBlock(BlocksRegister.PURPLE_HEART_LOG, "Purple Heart Log");
                addBlock(BlocksRegister.PURPLE_HEART_WOOD, "Purple Heart Wood");
                addBlock(BlocksRegister.STRIPPED_PURPLE_HEART_LOG, "Stripped Purple Heart Log");
                addBlock(BlocksRegister.STRIPPED_PURPLE_HEART_WOOD, "Stripped Purple Heart Wood");
                addBlock(BlocksRegister.PURPLE_HEART_PLANKS, "Purple Heart Planks");
                addBlock(BlocksRegister.PURPLE_HEART_LEAVES, "Purple Heart Leaves");
                addBlock(BlocksRegister.PURPLE_HEART_SAPLING, "Purple Heart Sapling");
                add("tooltip.mystictools.purple_heart_sapling.tooltip", "Spawns naturally in Flower Forest, Forest and Cherry Grove Biomes.");
                addBlock(BlocksRegister.PURPLE_HEART_STAIRS, "Purple Heart Stairs");
                addBlock(BlocksRegister.PURPLE_HEART_SLAB, "Purple Heart Slab");
                addBlock(BlocksRegister.PURPLE_HEART_FENCE, "Purple Heart Fence");
                addBlock(BlocksRegister.PURPLE_HEART_FENCE_GATE, "Purple Heart Fence Gate");
                addBlock(BlocksRegister.PURPLE_HEART_BUTTON, "Purple Heart Button");
                addBlock(BlocksRegister.PURPLE_HEART_PRESSURE_PLATE, "Purple Heart Pressure Plate");
                addBlock(BlocksRegister.PURPLE_HEART_DOOR, "Purple Heart Door");
                addBlock(BlocksRegister.PURPLE_HEART_TRAPDOOR, "Purple Heart Trapdoor");
        // Mystic
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_LOG, "Enchanted Mystic Log");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_WOOD, "Enchanted Mystic Wood");
                addBlock(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_LOG, "Stripped Enchanted Mystic Log");
                addBlock(BlocksRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD, "Stripped Enchanted Mystic Wood");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_PLANKS, "Enchanted Mystic Planks");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_LEAVES, "Enchanted Mystic Leaves");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_SAPLING, "Enchanted Mystic Sapling");
                add("tooltip.mystictools.enchanted_mystic_sapling1.tooltip", "This sapling does not spawn naturally.");
                add("tooltip.mystictools.enchanted_mystic_sapling2.tooltip", "You will need to craft it using a Mystic Tools Mod Sapling, surrounded with Mystic Dust.");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_STAIRS, "Enchanted Mystic Stairs");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_SLAB, "Enchanted Mystic Slab");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_FENCE, "Enchanted Mystic Fence");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_FENCE_GATE, "Enchanted Mystic Fence Gate");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_BUTTON, "Enchanted Mystic Button");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_PRESSURE_PLATE, "Enchanted Mystic Pressure Plate");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_DOOR, "Enchanted Mystic Door");
                addBlock(BlocksRegister.ENCHANTED_MYSTIC_TRAPDOOR, "Enchanted Mystic Trapdoor");
        // Animated Rainbow Block
                addBlock(BlocksRegister.ANIMATED_RAINBOW_BLOCK, "Animated Rainbow Block");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_STAIRS, "Animated Rainbow Block Stairs");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_SLAB, "Animated Rainbow Block Slab");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_FENCE, "Animated Rainbow Block Fence");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_FENCE_GATE, "Animated Rainbow Block Fence Gate");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_BUTTON, "Animated Rainbow Block Button");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_PRESSURE_PLATE, "Animated Rainbow Block Pressure Plate");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_DOOR, "Animated Rainbow Block Door");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_TRAPDOOR, "Animated Rainbow Block Trapdoor");
                addBlock(BlocksRegister.ANIMATED_RAINBOW_WALL, "Animated Rainbow Block Wall");
        // Block Entity
                addBlock(BlocksRegister.PEDESTAL, "Pedestal");
        // Misc
                add("item.mystictools.bow_test", "Bow o' Testing");
                addItem(ItemsRegister.DUMMY_ITEM, "Dummy Item");
                addItem(ItemsRegister.MYSTIC_SMITHING_TEMPLATE, "Mystic Smithing Template");
                add("trim_pattern.mystictools.mystic", "Mystic Armor Trim");
                addItem(ItemsRegister.CARBON_FIBER_INFUSED_STRING, "Carbon Infused String");
                addItem(ItemsRegister.DRAGON_HEART, "Heart of the Ender Dragon");
                addItem(ItemsRegister.MYSTIC_ROD, "Enchanted Mystic Rod");
        // Music Disc
                addItem(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC, "Mystic Music Disc");
                add("item.mystictools.the_party_next_door_music_disc.desc", "The Party Next Door - CorstaGaming");
                addItem(ItemsRegister.BLANK_DISC, "Blank Music Disc");
        // Paintings
                add("painting.mystictools.fox.title", "Cute Lil Fox");
                add("painting.mystictools.fox.author", "CorstaGaming");
        // Enchantments
                add("enchantment.mystictools.experience_sapper", "Experience Sapper");
                add("enchantment.mystictools.experience_sapper.desc", "Saps experiences from mobs on hit (WIP)");
                add("enchantment.mystictools.experience_siphon", "Experience Siphon");
                add("enchantment.mystictools.experience_siphon.desc", "Grants a chance on hit to extract experience orbs from enemies based on damage dealt.");
        // Utility
                add("creativetab.mystictools.mystic_tools_items", "Mystic Tools Items");
                add("creativetab.mystictools.mystic_tools_foods", "Mystic Tools Foods");
                add("creativetab.mystictools.mystic_tools_blocks", "Mystic Tools Blocks");
                add("creativetab.mystictools.mystic_tools_plush", "Mystic Tools Plushies");
        // Plushies
                add("tooltip.mystictools.foxplush.tooltip", "Makes Fox sounds when right clicked in world!.");
                addBlock(BlocksRegister.RED_FOX, "Red Fox");
                addBlock(BlocksRegister.SLEEPING_RED_FOX, "Sleeping Red Fox");
                addBlock(BlocksRegister.SNOW_FOX, "Snow Fox");
                addBlock(BlocksRegister.SLEEPING_SNOW_FOX, "Sleeping Snow Fox");
                add("tooltip.mystictools.allayplush.tooltip", "Makes Allay sounds when right clicked in world!.");
                addBlock(BlocksRegister.ALLAY, "Allay");
                addBlock(BlocksRegister.YELLOW_ALLAY, "Allay (Yellow)");
                add("tooltip.mystictools.axolotlplush.tooltip", "Makes Axolotl sounds when right clicked in world!.");
        // Curios
                add("curios.identifier.mystic_ring_slot", "Mystic Ring");
                add("curios.identifier.mystic_back_slot", "Mystic Back");
                add("curios.identifier.mystic_necklace_slot", "Mystic Necklace");
                add("curios.identifier.mystic_belt_slot", "Mystic Belt");
                add("curios.identifier.mystic_battery_slot", "Mystic Battery");
                // Config Screen Translations
                add("mystictools.configuration.title", "Mystic Tools Configuration");
                add("mystictools.configuration.section.mystictools.server.toml", "Server Settings");
                add("mystictools.configuration.section.mystictools.server.toml.title", "Mystic Tools Server Settings");
                add("mystictools.configuration.MysticTreesGrowthChance", "Mystic Trees Growth Chance");
                add("mystictools.configuration.experience_siphon", "Experience Siphon");
                add("mystictools.configuration.experience_siphon.tooltip", "Settings controlling the Experience Siphon enchantment.");
                add("mystictools.configuration.baseChance", "Base Trigger Chance");
                add("mystictools.configuration.baseChance.tooltip", "Base chance to spawn XP at Level 1 (0.15 = 15%).");
                add("mystictools.configuration.chancePerLevel", "Chance Per Level");
                add("mystictools.configuration.chancePerLevel.tooltip", "Additional trigger chance added per level above Level 1.");
                add("mystictools.configuration.damageToXpMultiplier", "Damage-to-XP Multiplier");
                add("mystictools.configuration.damageToXpMultiplier.tooltip", "Multiplies attack damage to determine XP spawned.");
                add("mystictools.configuration.minXpAmount", "Minimum XP Amount");
                add("mystictools.configuration.minXpAmount.tooltip", "Minimum XP orbs awarded whenever the enchantment triggers.");
                add("mystictools.configuration.useActualDamage", "Use Actual Damage Dealt");
                add("mystictools.configuration.useActualDamage.tooltip", "If enabled, scales off final damage (including crits and armor). If disabled, uses raw weapon attack damage.");
                add("mystictools.configuration.cooldownTicks", "Cooldown (Ticks)");
                add("mystictools.configuration.cooldownTicks.tooltip", "Minimum ticks between triggers per attacker (20 ticks = 1 second).");
                add("mystictools.configuration.allowPassiveMobs", "Allow Passive Mobs");
                add("mystictools.configuration.allowPassiveMobs.tooltip", "Whether non-hostile mobs (animals, villagers) can drop siphoned XP.");
                add("mystictools.configuration.entityBlacklist", "Entity Blacklist");
                add("mystictools.configuration.entityBlacklist.tooltip", "List of entity registry IDs that will never trigger XP drops.");
                add("mystictools.configuration.playEffects", "Play Sound & Particles");
                add("mystictools.configuration.playEffects.tooltip", "Spawns enchanted particles and plays a chime when XP is siphoned.");
                add("mystictools.configuration.entityWhitelist", "Entity Whitelist");
                add("mystictools.configuration.entityWhitelist.tooltip", "List of entity IDs that can ALWAYS trigger XP drops (even if allowPassiveMobs is false), unless blacklisted.");
                add("mystictools.configuration.allowRangedWeapons", "Allow Bows & Crossbows");
                add("mystictools.configuration.allowRangedWeapons.tooltip", "Allows ranged weapons enchanted with Experience Siphon to siphon XP on arrow hits.");
                add("mystictools.configuration.rangedXpMultiplier", "Ranged XP Multiplier");
                add("mystictools.configuration.rangedXpMultiplier.tooltip", "Multiplier applied to siphoned XP from bows, crossbows, and thrown tridents.");
                // Curio Accessories Section & Individual Stats
//                add("mystictools.configuration.necklaceRegenInterval", "Necklace Regen Interval (Ticks)");
//                add("mystictools.configuration.necklaceRegenInterval.tooltip", "Ticks between passive 1 HP regeneration ticks (80 = every 4 seconds, 0 = disabled).");
//                add("mystictools.configuration.beltMovementSpeed", "Belt Movement Speed Bonus");
//                add("mystictools.configuration.beltMovementSpeed.tooltip", "Movement speed multiplier bonus for Mystic Belt of Swiftness (0.20 = +20%).");
//                add("mystictools.configuration.beltStepHeight", "Belt Step Height Bonus");
//                add("mystictools.configuration.beltStepHeight.tooltip", "Step height bonus for Mystic Belt of Swiftness (0.5 = step up full 1-block ledges).");
//                add("mystictools.configuration.cloakArmor", "Cloak Bonus Armor");
//                add("mystictools.configuration.cloakArmor.tooltip", "Bonus armor granted by Mystic Cloak of Warding.");
//                add("mystictools.configuration.cloakKnockbackResist", "Cloak Knockback Resistance");
//                add("mystictools.configuration.cloakKnockbackResist.tooltip", "Knockback resistance granted by Mystic Cloak of Warding (0.25 = 25%).");
//                add("mystictools.configuration.cloakFallDamageReduction", "Cloak Fall Damage Reduction");
//                add("mystictools.configuration.cloakFallDamageReduction.tooltip", "Fall damage reduction multiplier for Mystic Cloak of Warding (0.50 = -50% fall damage).");
                // Full Set Bonus Keys
//                add("mystictools.configuration.enableSetBonus", "Enable Full Set Bonus");
//                add("mystictools.configuration.enableSetBonus.tooltip", "Enables bonus stats and reduced flight cost when wearing all 4 Mystic Curios.");
//                add("mystictools.configuration.setBonusAttackDamage", "Set Bonus Attack Damage");
//                add("mystictools.configuration.setBonusAttackDamage.tooltip", "Bonus attack damage multiplier when wearing the full Mystic Curio set (0.15 = +15%).");
//                add("mystictools.configuration.setBonusFlightCostMultiplier", "Set Bonus Flight Cost Multiplier");
//                add("mystictools.configuration.setBonusFlightCostMultiplier.tooltip", "Multiplier applied to Flight Ring energy/durability drain when wearing the full set (0.5 = half drain).");
        if (CuriosCompat.isLoaded()) {
            addItem(CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING, "Mystic Ring of Flight");
            addItem(CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE, "Mystic Necklace of Vitality");
            addItem(CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT, "Mystic Belt of Swiftness");
            addItem(CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK, "Mystic Cloak of Warding");
        }
        // Bows Config Section
        add("mystictools.configuration.bows", "Custom Bows");
        add("mystictools.configuration.bows.tooltip", "Configure damage, draw speed, arrow drop, and zoom for Mystic Tools bows.");

        add("mystictools.configuration.reinforced_bow", "Reinforced Bow");
        add("mystictools.configuration.reinforced_bow.tooltip", "Settings for the Reinforced Bow.");

        add("mystictools.configuration.mystic_bow", "Mystic Steel Bow");
        add("mystictools.configuration.mystic_bow.tooltip", "Settings for the Mystic Steel Bow.");

        add("mystictools.configuration.mythic_bow", "Mythic Bow");
        add("mystictools.configuration.mythic_bow.tooltip", "Settings for the Mythic Bow.");

        add("mystictools.configuration.damageMultiplier", "Damage Multiplier");
        add("mystictools.configuration.damageMultiplier.tooltip", "Arrow damage multiplier (1.0 = vanilla bow damage).");

        add("mystictools.configuration.drawTicks", "Draw Time (Ticks)");
        add("mystictools.configuration.drawTicks.tooltip", "Ticks required for a full draw (20 = vanilla speed, lower = faster).");

        add("mystictools.configuration.arrowGravityMultiplier", "Arrow Gravity Multiplier");
        add("mystictools.configuration.arrowGravityMultiplier.tooltip", "Arrow gravity multiplier (1.0 = normal drop, 0.5 = half drop, 0.0 = straight line).");

        add("mystictools.configuration.zoomFactor", "FOV Zoom Factor");
        add("mystictools.configuration.zoomFactor.tooltip", "FOV zoom strength when fully drawn (0.15 = vanilla bow, 0.30 = strong zoom).");

        // Flight Ring Config Section
        add("mystictools.configuration.flight_ring", "Mystic Ring of Flight");
        add("mystictools.configuration.flight_ring.tooltip", "Resource mode, durability, and Forge Energy settings for the Mystic Ring of Flight.");

        add("mystictools.configuration.mode", "Resource Mode");
        add("mystictools.configuration.mode.tooltip", "Choose between INFINITE, DURABILITY, or ENERGY.");

        add("mystictools.configuration.maxDurability", "Max Durability");
        add("mystictools.configuration.maxDurability.tooltip", "Maximum durability when Resource Mode is set to DURABILITY.");

        add("mystictools.configuration.durabilityTickInterval", "Durability Drain Interval (Ticks)");
        add("mystictools.configuration.durabilityTickInterval.tooltip", "Ticks of active flying before 1 durability is consumed (20 ticks = 1 second).");

        add("mystictools.configuration.energyCapacity", "Energy Capacity (FE)");
        add("mystictools.configuration.energyCapacity.tooltip", "Maximum Forge Energy capacity when Resource Mode is set to ENERGY.");

        add("mystictools.configuration.energyPerTick", "Energy Usage (FE/t)");
        add("mystictools.configuration.energyPerTick.tooltip", "Forge Energy consumed per tick while actively flying.");

        add("mystictools.configuration.energyTransferRate", "Energy Charge Rate (FE/t)");
        add("mystictools.configuration.energyTransferRate.tooltip", "Maximum Forge Energy per tick the ring can accept from chargers.");

        // Tiered Fuel Config Keys
        add("mystictools.configuration.fuelLowEnergyValue", "Low-Tier Fuel Energy (FE)");
        add("mystictools.configuration.fuelLowEnergyValue.tooltip", "Forge Energy restored per item in #mystictools:flight_ring_fuel/low.");

        add("mystictools.configuration.fuelMediumEnergyValue", "Medium-Tier Fuel Energy (FE)");
        add("mystictools.configuration.fuelMediumEnergyValue.tooltip", "Forge Energy restored per item in #mystictools:flight_ring_fuel/medium.");

        add("mystictools.configuration.fuelHighEnergyValue", "High-Tier Fuel Energy (FE)");
        add("mystictools.configuration.fuelHighEnergyValue.tooltip", "Forge Energy restored per item in #mystictools:flight_ring_fuel/high.");

        // Curio Accessories & Full Set Bonus Config Section
        add("mystictools.configuration.curio_accessories", "Curio Accessories");
        add("mystictools.configuration.curio_accessories.tooltip", "Settings for Mystic Curios and Full Set Bonuses.");

        add("mystictools.configuration.necklaceMaxHealth", "Necklace Bonus Max Health");
        add("mystictools.configuration.necklaceMaxHealth.tooltip", "Bonus max health granted by Mystic Necklace of Vitality (2.0 = 1 Heart).");

        add("mystictools.configuration.necklaceRegenInterval", "Necklace Regen Interval (Ticks)");
        add("mystictools.configuration.necklaceRegenInterval.tooltip", "Ticks between passive 1 HP regeneration ticks (80 = every 4 seconds, 0 = disabled).");

        add("mystictools.configuration.beltMovementSpeed", "Belt Movement Speed Bonus");
        add("mystictools.configuration.beltMovementSpeed.tooltip", "Movement speed multiplier bonus for Mystic Belt of Swiftness (0.20 = +20%).");

        add("mystictools.configuration.beltStepHeight", "Belt Step Height Bonus");
        add("mystictools.configuration.beltStepHeight.tooltip", "Step height bonus for Mystic Belt of Swiftness (0.5 = step up full 1-block ledges).");

        add("mystictools.configuration.cloakArmor", "Cloak Bonus Armor");
        add("mystictools.configuration.cloakArmor.tooltip", "Bonus armor granted by Mystic Cloak of Warding.");

        add("mystictools.configuration.cloakKnockbackResist", "Cloak Knockback Resistance");
        add("mystictools.configuration.cloakKnockbackResist.tooltip", "Knockback resistance granted by Mystic Cloak of Warding (0.25 = 25%).");

        add("mystictools.configuration.cloakFallDamageReduction", "Cloak Fall Damage Reduction");
        add("mystictools.configuration.cloakFallDamageReduction.tooltip", "Fall damage reduction multiplier for Mystic Cloak of Warding (0.50 = -50% fall damage).");

        add("mystictools.configuration.enableSetBonus", "Enable Full Set Bonus");
        add("mystictools.configuration.enableSetBonus.tooltip", "Enables bonus stats and reduced flight cost when wearing all 4 Mystic Curios.");

        add("mystictools.configuration.setBonusAttackDamage", "Set Bonus Attack Damage");
        add("mystictools.configuration.setBonusAttackDamage.tooltip", "Bonus attack damage multiplier when wearing the full Mystic Curio set (0.15 = +15%).");

        add("mystictools.configuration.setBonusFlightCostMultiplier", "Set Bonus Flight Cost Multiplier");
        add("mystictools.configuration.setBonusFlightCostMultiplier.tooltip", "Multiplier applied to Flight Ring energy/durability drain when wearing the full set (0.5 = half drain).");
        add("mystictools.configuration.consumeSpecialArrows", "Consume Special Arrows");
        add("mystictools.configuration.consumeSpecialArrows.tooltip", "If enabled, Tipped and Spectral arrows are still consumed even when Infinite Arrows is active.");
        add("mystictools.configuration.infiniteArrowsWhitelist", "Infinite Arrows Whitelist");
        add("mystictools.configuration.infiniteArrowsWhitelist.tooltip", "Item IDs that are never consumed when Infinite Arrows is enabled.");

        add("mystictools.configuration.infiniteArrowsBlacklist", "Infinite Arrows Blacklist");
        add("mystictools.configuration.infiniteArrowsBlacklist.tooltip", "Item IDs that are always consumed even when Infinite Arrows is enabled.");
        add("mystictools.configuration.infinitePotionsWhitelist", "Infinite Tipped Arrows Whitelist");
        add("mystictools.configuration.infinitePotionsWhitelist.tooltip", "Potion IDs (e.g., minecraft:night_vision) on Tipped Arrows that are never consumed.");

        add("mystictools.configuration.infinitePotionsBlacklist", "Infinite Tipped Arrows Blacklist");
        add("mystictools.configuration.infinitePotionsBlacklist.tooltip", "Potion IDs (e.g., minecraft:strong_harming) on Tipped Arrows that are always consumed.");

        // Anvils Block Names & Config Keys
        addBlock(BlocksRegister.RED_STEEL_ANVIL, "Red Steel Anvil");
        addBlock(BlocksRegister.MYTHIC_ANVIL, "Mythic Anvil");

        add("mystictools.configuration.anvils", "Custom Anvils");
        add("mystictools.configuration.anvils.tooltip", "Configure durability, XP cost multipliers, and level caps for Mystic Tools anvils.");

        add("mystictools.configuration.red_steel_anvil", "Red Steel Anvil");
        add("mystictools.configuration.red_steel_anvil.tooltip", "Settings for the Red Steel Anvil.");

        add("mystictools.configuration.mythic_anvil", "Mythic Anvil");
        add("mystictools.configuration.mythic_anvil.tooltip", "Settings for the Mythic Anvil.");

        add("mystictools.configuration.unbreakable", "Unbreakable");
        add("mystictools.configuration.unbreakable.tooltip", "If enabled, this anvil will never crack or break when used.");

        add("mystictools.configuration.xpCostMultiplier", "XP Cost Multiplier");
        add("mystictools.configuration.xpCostMultiplier.tooltip", "Multiplier applied to XP level cost (1.0 = vanilla cost, 0.0 = completely free).");

        add("mystictools.configuration.maxLevelCap", "Max XP Level Cap");
        add("mystictools.configuration.maxLevelCap.tooltip", "Maximum XP level cost before 'Too Expensive!' appears (40 = vanilla, 0 = no limit).");
        add("mystictools.configuration.preserveRepairCost", "No Prior-Work Penalty");
        add("mystictools.configuration.preserveRepairCost.tooltip", "Prevents the item's anvil repair cost penalty from increasing when used in this anvil.");

        addBlock(BlocksRegister.RED_STEEL_GENERATOR, "Red Steel Generator");
        addItem(ItemsRegister.SPEED_UPGRADE, "Speed Upgrade");
        addItem(ItemsRegister.EFFICIENCY_UPGRADE, "Efficiency Upgrade");
        addItem(ItemsRegister.CAPACITY_UPGRADE, "Capacity Upgrade");

// Machines & Upgrades Config Keys
        add("mystictools.configuration.machines", "Machines & Upgrades");
        add("mystictools.configuration.machines.tooltip", "Configure Mystic Tools machines and upgrade items.");

        add("mystictools.configuration.upgrades", "Machine Upgrades");
        add("mystictools.configuration.upgrades.tooltip", "Configure upgrade slot stack limits and bonus multipliers.");

        add("mystictools.configuration.maxUpgradesPerSlot", "Max Upgrades Per Slot");
        add("mystictools.configuration.maxUpgradesPerSlot.tooltip", "Maximum number of upgrades allowed in each machine upgrade slot (1 to 64).");

        add("mystictools.configuration.speedUpgradeBonus", "Speed Upgrade Bonus");
        add("mystictools.configuration.speedUpgradeBonus.tooltip", "Speed / FE generation multiplier added per Speed Upgrade item.");

        add("mystictools.configuration.efficiencyUpgradeBonus", "Efficiency Upgrade Bonus");
        add("mystictools.configuration.efficiencyUpgradeBonus.tooltip", "Efficiency bonus added per Efficiency Upgrade item.");

        add("mystictools.configuration.capacityUpgradeBonus", "Capacity Upgrade Bonus");
        add("mystictools.configuration.capacityUpgradeBonus.tooltip", "Internal energy capacity multiplier added per Capacity Upgrade item.");

        add("mystictools.configuration.red_steel_generator", "Red Steel Generator");
        add("mystictools.configuration.red_steel_generator.tooltip", "Configure power generation, storage, and transfer rates for the Red Steel Generator.");

        add("mystictools.configuration.baseCapacity", "Base Energy Capacity (FE)");
        add("mystictools.configuration.baseCapacity.tooltip", "Base Forge Energy storage capacity before Capacity Upgrades.");

        add("mystictools.configuration.maxTransferRate", "Max Output Rate (FE/t)");
        add("mystictools.configuration.maxTransferRate.tooltip", "Maximum Forge Energy pushed per tick to adjacent cables/machines.");

        add("mystictools.configuration.baseFePerTick", "Base Generation Rate (FE/t)");
        add("mystictools.configuration.baseFePerTick.tooltip", "Base Forge Energy generated per tick before Speed Upgrades.");

        add("mystictools.configuration.redCoalBurnBonus", "Red Coal Burn Multiplier");
        add("mystictools.configuration.redCoalBurnBonus.tooltip", "Burn time multiplier applied to Red Coal fuels inside the generator.");
        addBlock(BlocksRegister.POWERED_MYSTIC_CRUSHER, "Powered Mystic Crusher");

        add("mystictools.configuration.powered_mystic_crusher", "Powered Mystic Crusher");
        add("mystictools.configuration.powered_mystic_crusher.tooltip", "Configure power usage, processing speed, and capacity for the Powered Mystic Crusher.");

        add("mystictools.configuration.baseProcessTicks", "Base Process Time (Ticks)");
        add("mystictools.configuration.baseProcessTicks.tooltip", "Base ticks required to crush one item before Speed Upgrades (100 ticks = 5 seconds).");

        addBlock(BlocksRegister.ENERGY_STORAGE_CELL, "Energy Storage Cell");

        add("mystictools.configuration.energy_storage_cell", "Energy Storage Cell");
        add("mystictools.configuration.energy_storage_cell.tooltip", "Configure capacity, I/O transfer rates, and Capacity Upgrade multipliers for the Energy Storage Cell.");

        add("mystictools.configuration.baseMaxTransfer", "Base Max Transfer Rate (FE/t)");
        add("mystictools.configuration.baseMaxTransfer.tooltip", "Base Forge Energy input and output rate before Capacity Upgrades.");

        add("mystictools.configuration.capacityUpgradeMultiplier", "Capacity Upgrade Storage Multiplier");
        add("mystictools.configuration.capacityUpgradeMultiplier.tooltip", "Storage capacity multiplier added per Capacity Upgrade inside the Energy Storage Cell.");

        add("mystictools.configuration.transferUpgradeMultiplier", "Capacity Upgrade Transfer Multiplier");
        add("mystictools.configuration.transferUpgradeMultiplier.tooltip", "Max FE/t transfer multiplier added per Capacity Upgrade inside the Energy Storage Cell.");

        addItem(ItemsRegister.MYSTIC_WRENCH, "Mystic Wrench");
        addItem(ItemsRegister.RED_STEEL_BATTERY, "Red Steel Battery");
        addItem(ItemsRegister.MYSTIC_BATTERY, "Mystic Battery");
        addItem(ItemsRegister.MYTHIC_BATTERY, "Mythic Mystic Battery");
        // --- 4 Pipe Upgrade Items ---
        addItem(ItemsRegister.PIPE_SPEED_UPGRADE, "Pipe Speed Upgrade");
        addItem(ItemsRegister.PIPE_REDSTONE_UPGRADE, "Pipe Redstone Upgrade");
        addItem(ItemsRegister.PIPE_FILTER_UPGRADE, "Pipe Filter Upgrade");
        addItem(ItemsRegister.PIPE_FILTER_EXPANSION_UPGRADE, "Pipe Filter Expansion Upgrade");

// --- All 18 Pipe Blocks (Basic, Steel, Red Steel, Mystic, Mythic, Creative) ---
        for (var tier : net.corstagamingmods.mystictools.block.entity.pipe.PipeTier.values()) {
            String tierName = switch (tier) {
                case BASIC -> "Basic";
                case STEEL -> "Steel";
                case RED_STEEL -> "Red Steel";
                case MYSTIC -> "Mystic";
                case MYTHIC -> "Mythic";
                case CREATIVE -> "Creative";
            };
            addBlock(BlocksRegister.ITEM_PIPES.get(tier), tierName + " Item Pipe");
            addBlock(BlocksRegister.FLUID_PIPES.get(tier), tierName + " Fluid Pipe");
            addBlock(BlocksRegister.ENERGY_CABLES.get(tier), tierName + " Energy Cable");
        }

// --- Client Config Translations (Mystic Wrench) ---
        add("mystictools.configuration.wrench", "Mystic Wrench");
        add("mystictools.configuration.wrench.tooltip", "Configure how the Mystic Wrench switches between Wrench, Rotate, and Configure modes.");
        add("mystictools.configuration.scrollWheelSwitch", "Shift + Scroll Wheel Mode Switch");
        add("mystictools.configuration.scrollWheelSwitch.tooltip", "Allow switching Mystic Wrench modes by holding Shift and scrolling the mouse wheel.");
        add("mystictools.configuration.airRightClickSwitch", "Shift + Right-Click Air Mode Switch");
        add("mystictools.configuration.airRightClickSwitch.tooltip", "Allow switching Mystic Wrench modes by holding Shift and right-clicking in the air.");

// --- Common Config Translations (Pipes & Pipe Upgrades) ---
        add("mystictools.configuration.pipes", "Pipes & Cables");
        add("mystictools.configuration.pipes.tooltip", "Configure transfer rates, tick intervals, and upgrades for Item Pipes, Fluid Pipes, and Energy Cables.");

        add("mystictools.configuration.pipe_upgrades", "Pipe Upgrades");
        add("mystictools.configuration.pipe_upgrades.tooltip", "Configure Pipe Speed Upgrade scaling and stack limits.");
        add("mystictools.configuration.speedUpgradeRateBonus", "Speed Upgrade Transfer Rate Bonus");
        add("mystictools.configuration.speedUpgradeRateBonus.tooltip", "Transfer amount multiplier added per Pipe Speed Upgrade.");
        add("mystictools.configuration.speedUpgradeTickReduction", "Speed Upgrade Tick Reduction");
        add("mystictools.configuration.speedUpgradeTickReduction.tooltip", "Ticks removed from transfer interval per Pipe Speed Upgrade.");
        add("mystictools.configuration.maxSpeedUpgrades", "Max Speed Upgrades Per Connector");
        add("mystictools.configuration.maxSpeedUpgrades.tooltip", "Maximum number of Pipe Speed Upgrades allowed in one pipe connector.");

        add("mystictools.configuration.item_pipes", "Item Pipes");
        add("mystictools.configuration.item_pipes.tooltip", "Configure items moved per pulse and tick intervals for each Item Pipe tier.");
        add("mystictools.configuration.fluid_pipes", "Fluid Pipes");
        add("mystictools.configuration.fluid_pipes.tooltip", "Configure millibuckets (mB) moved per pulse and tick intervals for each Fluid Pipe tier.");
        add("mystictools.configuration.energy_cables", "Energy Cables");
        add("mystictools.configuration.energy_cables.tooltip", "Configure Forge Energy (FE/t) transfer rates for each Energy Cable tier.");
        addBlock(BlocksRegister.CATALYST_REPLICATOR, "Catalyst Replicator");
        add("mystictools.configuration.catalyst_replicator", "Catalyst Replicator");
        add("mystictools.configuration.catalyst_replicator.tooltip", "Configure energy capacity, transfer rate, and fluid tank capacity for the Catalyst Replicator.");
        add("mystictools.configuration.fluidCapacityMb", "Internal Fluid Tank Capacity (mB)");
        add("mystictools.configuration.fluidCapacityMb.tooltip", "Base fluid capacity in millibuckets (mB) of the Catalyst Replicator.");
        addBlock(BlocksRegister.MYSTIC_ALTAR, "Mystic Infusion Altar");
        add("mystictools.configuration.mystic_altar", "Mystic Infusion Altar");
        add("mystictools.configuration.mystic_altar.tooltip", "Configure energy buffer, max transfer rate, and scan radius for the Mystic Infusion Altar.");
        add("mystictools.configuration.scanRadius", "Pedestal & Tank Scan Radius");
        add("mystictools.configuration.scanRadius.tooltip", "Horizontal block radius around the Mystic Altar scanned for Pedestals and Fluid Tanks.");
        addItem(ItemsRegister.CREATIVE_BATTERY, "Creative Battery");
        addBlock(BlocksRegister.RED_STEEL_ENERGY_CELL, "Red Steel Energy Cell");
        addBlock(BlocksRegister.MYSTIC_ENERGY_CELL, "Mystic Energy Cell");
        addBlock(BlocksRegister.MYTHIC_ENERGY_CELL, "Mythic Energy Cell");
        addBlock(BlocksRegister.CREATIVE_ENERGY_CELL, "Creative Energy Cell");
        addBlock(BlocksRegister.MYSTIC_FLUID_TANK, "Mystic Tank");
        addBlock(BlocksRegister.CREATIVE_FLUID_TANK, "Creative Tank");
        addBlock(BlocksRegister.MYSTIC_WIRELESS_CRYSTAL, "Mystic Wireless Crystal");
        addBlock(BlocksRegister.MYTHIC_WIRELESS_CRYSTAL, "Mythic Wireless Crystal");
        addBlock(BlocksRegister.MYSTIC_IO_CRYSTAL, "Mystic I/O Crystal");
        addBlock(BlocksRegister.MYTHIC_IO_CRYSTAL, "Mythic I/O Crystal");
        addItem(CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM, "Celestial Flight Charm");
        addItem(CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET, "Dragons Wrath Amulet");

        add("block.mystictools.arcane_magnet_inhibitor", "Arcane Magnet Inhibitor");

        add("item.mystictools.void_anchor_charm", "Charm of the Void Anchor");

        add("item.mystictools.night_vision_ring", "Ring of Night Vision");
        add("item.mystictools.water_breathing_ring", "Ring of Water Breathing");
        add("item.mystictools.fire_ward_ring", "Ring of Fire Warding");
        add("item.mystictools.speed_ring", "Ring of Swiftness");
        add("item.mystictools.haste_ring", "Ring of Haste");
        add("item.mystictools.strength_ring", "Ring of Strength");
        add("item.mystictools.resistance_ring", "Ring of Resistance");
        add("item.mystictools.regeneration_ring", "Ring of Regeneration");
        add("item.mystictools.absorption_ring", "Ring of Absorption");

        add("item.mystictools.abyssal_clarity_charm", "Charm of Abyssal Clarity");
        add("item.mystictools.wither_ward_charm", "Charm of Wither Warding");
        add("item.mystictools.chrono_acceleration_ring", "Ring of Chrono Acceleration");
        add("item.mystictools.magnetic_attraction_ring", "Ring of Magnetic Attraction");
        add("item.mystictools.soul_leech_totem", "Totem of Soul Leeching");
        add("block.mystictools.arcane_harvester", "Arcane Harvester");
        add("block.mystictools.arcane_planter", "Arcane Planter");

        add("block.mystictools.redstone_signal_dial", "Redstone Signal Dial");
        add("block.mystictools.silent_redstone_latch", "Silent Dark Copper Bulb");
        add("block.mystictools.redstone_pulse_clock", "Programmable Redstone Clock");
        add("block.mystictools.wireless_redstone_transceiver", "Wireless Redstone Transceiver");
        add("block.mystictools.dimensional_redstone_transceiver", "Dimensional Redstone Transceiver");
        add("block.mystictools.basic_machine_frame", "Basic Machine Frame");
        add("block.mystictools.steel_machine_frame", "Steel Machine Frame");
        add("block.mystictools.red_steel_machine_frame", "Red Steel Machine Frame");
        add("block.mystictools.mystic_machine_frame", "Mystic Machine Frame");
        add("block.mystictools.mythic_machine_frame", "Mythic Machine Frame");

        add("item.mystictools.blank_upgrade", "Blank Upgrade Base");
        add("item.mystictools.resonance_coil", "Resonance Coil");
        add("item.mystictools.arcane_core", "Arcane Core");

        add("item.mystictools.basic_capacitor", "Basic Capacitor");
        add("item.mystictools.steel_capacitor", "Steel Capacitor");
        add("item.mystictools.red_steel_capacitor", "Red Steel Capacitor");
        add("item.mystictools.mystic_capacitor", "Mystic Capacitor");
        add("item.mystictools.mythic_capacitor", "Mythic Capacitor");
        add("item.mystictools.silicon_wafer", "Silicon Wafer");
        add("item.mystictools.printed_circuit_board", "Printed Circuit Board");
        add("item.mystictools.ram_module", "Memory Module (RAM)");
        add("item.mystictools.solid_state_drive", "Solid-State Drive (SSD)");
        add("item.mystictools.basic_cpu", "Basic Logic Processor");
        add("item.mystictools.advanced_cpu", "Advanced Logic Processor");
        add("item.mystictools.quantum_cpu", "Quantum Core Processor");

        add("block.mystictools.fluid_melter", "Fluid Melter");
        add("block.mystictools.fluid_bottler", "Fluid Bottler");
        add("item.mystictools.liquid_redstone_bucket", "Liquid Redstone Bucket");
        add("item.mystictools.liquid_glowstone_bucket", "Liquid Glowstone Bucket");
        add("item.mystictools.liquid_ender_bucket", "Liquid Ender Bucket");
        add("item.mystictools.liquid_mystic_bucket", "Liquid Mystic Bucket");
        add("item.mystictools.liquid_experience_bucket", "Liquid Experience Bucket");
        add("item.mystictools.dragons_blood_bucket", "Dragon's Blood Bucket");
        add("effect.mystictools.arcane_surge", "Arcane Surge");

        add("block.mystictools.teleporter_pad", "Teleporter Pad");
        add("block.mystictools.mining_teleporter", "Mining Dimension Teleporter");
        add("item.mystictools.basic_warp_linker", "Basic Warp Linker");
        add("item.mystictools.mystic_warp_linker", "Mystic Warp Linker");
        add("item.mystictools.mythic_warp_linker", "Mythic Warp Linker");

        add("mystictools.configuration.section.mystictools.machines.toml", "Machines, Pipes & Power");
        add("mystictools.configuration.section.mystictools.machines.toml.title", "Machines, Pipes & Power");
        add("mystictools.configuration.section.mystictools.armor.and.shields.toml", "Armor, Shields & Phase");
        add("mystictools.configuration.section.mystictools.armor.and.shields.toml.title", "Armor, Shields & Phase");
        add("mystictools.configuration.section.mystictools.tools.and.weapons.toml", "Tools, Weapons & Bows");
        add("mystictools.configuration.section.mystictools.tools.and.weapons.toml.title", "Tools, Weapons & Bows");
        add("mystictools.configuration.section.mystictools.curios.and.utility.toml", "Curios, Tomes & Utility");
        add("mystictools.configuration.section.mystictools.curios.and.utility.toml.title", "Curios, Tomes & Utility");
        add("mystictools.configuration.section.mystictools.world.and.commands.toml", "World Gen, Mining Dim & Commands");
        add("mystictools.configuration.section.mystictools.world.and.commands.toml.title", "World Gen, Mining Dim & Commands");
        add("mystictools.configuration.section.mystictools.creative.blocks.toml", "Creative Drawer & Tank Rules");
        add("mystictools.configuration.section.mystictools.creative.blocks.toml.title", "Creative Drawer & Tank Rules");
        add("mystictools.configuration.section.mystictools.client.toml", "Client HUD, Audio & Visuals");
        add("mystictools.configuration.section.mystictools.client.toml.title", "Client HUD, Audio & Visuals");
    }
}