package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.datagen.tags.MysticItemTagProvider;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class MysticShapedRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MysticShapedRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    private static String idPath(Item item) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item).getPath();
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //Blocks
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.TIN_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.TIN_INGOT)
                .unlockedBy("has_tin_ingot", has(ItemsRegister.TIN_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.RAW_TIN_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.RAW_TIN)
                .unlockedBy("has_raw_tin", has(ItemsRegister.RAW_TIN)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.RED_COAL_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.RED_COAL)
                .unlockedBy("has_red_coal", has(ItemsRegister.RED_COAL)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.BRONZE_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.BRONZE_INGOT)
                .unlockedBy("has_bronze_ingot", has(ItemsRegister.BRONZE_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.STEEL_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.STEEL_INGOT)
                .unlockedBy("has_steel_ingot", has(ItemsRegister.STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.RED_STEEL_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.RED_STEEL_INGOT)
                .unlockedBy("has_red_steel_ingot", has(ItemsRegister.RED_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.MYSTIC_STEEL_BLOCK.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.MYSTIC_STEEL_INGOT)
                .unlockedBy("has_mystic_steel_ingot", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);
        //Ingots
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BRONZE_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.BRONZE_NUGGET)
                .unlockedBy("has_bronze_nugget", has(ItemsRegister.BRONZE_NUGGET)).save(recipeOutput, "mystictools:bronze_ingot_from_bronze_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.TIN_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.TIN_NUGGET)
                .unlockedBy("has_tin_nugget", has(ItemsRegister.TIN_NUGGET)).save(recipeOutput, "mystictools:tin_ingot_from_tin_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.STEEL_NUGGET)
                .unlockedBy("has_steel_nugget", has(ItemsRegister.STEEL_NUGGET)).save(recipeOutput, "mystictools:steel_ingot_from_steel_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.RED_STEEL_NUGGET)
                .unlockedBy("has_red_steel_nugget", has(ItemsRegister.RED_STEEL_NUGGET)).save(recipeOutput, "mystictools:red_steel_ingot_from_red_steel_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', MysticItemTagProvider.MYSTIC_STEEL_NUGGET)
                .unlockedBy("has_mystic_steel_nugget", has(ItemsRegister.MYSTIC_STEEL_NUGGET)).save(recipeOutput, "mystictools:mystic_steel_ingot_from_mystic_steel_nugget");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.STEEL_COMPOUND.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', MysticItemTagProvider.COAL_DUST)
                .define('B', MysticItemTagProvider.IRON_DUST)
                .unlockedBy("has_coal_dust", has(ItemsRegister.COAL_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_COMPOUND.get())
                .pattern("CAC").pattern("ABA").pattern("CAC")
                .define('A', MysticItemTagProvider.RED_COAL_DUST)
                .define('B', MysticItemTagProvider.STEEL_INGOT)
                .define('C', Items.NETHERITE_INGOT)
                .unlockedBy("has_steel_ingot", has(ItemsRegister.RED_COAL_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_COMPOUND.get())
                .pattern("CAC").pattern("ABA").pattern("CAC")
                .define('A', MysticItemTagProvider.MYSTIC_DUST)
                .define('B', MysticItemTagProvider.RED_STEEL_INGOT)
                .define('C', Items.NETHER_STAR)
                .unlockedBy("has_red_steel_ingot", has(ItemsRegister.MYSTIC_DUST)).save(recipeOutput);
        //Foods
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.ENCHANTED_MYSTIC_APPLE.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', MysticItemTagProvider.MYSTIC_STEEL_INGOT)
                .define('B', Items.ENCHANTED_GOLDEN_APPLE)
                .unlockedBy("has_mystic_steel_ingot", has(ItemsRegister.MYSTIC_STEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_CARROT.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', MysticItemTagProvider.MYSTIC_STEEL_NUGGET)
                .define('B', Items.GOLDEN_CARROT)
                .unlockedBy("has_mystic_steel_nugget", has(ItemsRegister.MYSTIC_STEEL_NUGGET)).save(recipeOutput);
        //Misc
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.CARBON_FIBER_INFUSED_STRING.get())
                .pattern(" A ").pattern("ABA").pattern(" A ")
                .define('A', MysticItemTagProvider.COAL_DUST)
                .define('B', Items.STRING)
                .unlockedBy("has_coal_dust", has(ItemsRegister.COAL_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_ROD.get())
                .pattern("  A").pattern(" A ").pattern("   ")
                .define('A', BlocksRegister.ENCHANTED_MYSTIC_LOG.get())
                .unlockedBy("has_mystic_log", has(BlocksRegister.ENCHANTED_MYSTIC_LOG)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_DIAMOND.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', MysticItemTagProvider.MYSTIC_DUST)
                .define('B', Items.DIAMOND)
                .unlockedBy("has_mystic_dust", has(ItemsRegister.MYSTIC_DUST)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.BLANK_DISC.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', ItemsRegister.DISC_FRAGMENT.get())
                .define('B', Items.DIAMOND)
                .unlockedBy("has_disc_fragment", has(ItemsRegister.DISC_FRAGMENT)).save(recipeOutput);
        //Templates
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_TEMPLATE.get())
                .pattern("ABA").pattern("ACA").pattern("AAA")
                .define('A', Items.NETHERITE_INGOT)
                .define('B', Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
                .define('C', MysticItemTagProvider.RED_STEEL_INGOT)
                .unlockedBy("has_netherite", has(ItemsRegister.RED_STEEL_TEMPLATE.get())).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.RED_STEEL_TEMPLATE.get(), 2)
                .pattern("ABA").pattern("ACA").pattern("AAA")
                .define('A', MysticItemTagProvider.RED_COAL_DUST)
                .define('B', ItemsRegister.RED_STEEL_TEMPLATE.get())
                .define('C', Items.NETHERITE_INGOT)
                .unlockedBy("has_netherite", has(ItemsRegister.RED_STEEL_TEMPLATE.get())).save(recipeOutput, idPath(ItemsRegister.RED_STEEL_TEMPLATE.get()) + "_duplicate");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_TEMPLATE.get())
                .pattern("ABA").pattern("ACA").pattern("AAA")
                .define('A', MysticItemTagProvider.MYSTIC_STEEL_NUGGET)
                .define('B', ItemsRegister.RED_STEEL_TEMPLATE.get())
                .define('C', MysticItemTagProvider.RED_STEEL_NUGGET)
                .unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get())).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYSTIC_STEEL_TEMPLATE.get(), 2)
                .pattern("ABA").pattern("ACA").pattern("AAA")
                .define('A', MysticItemTagProvider.RED_STEEL_NUGGET)
                .define('B', ItemsRegister.MYSTIC_STEEL_TEMPLATE.get())
                .define('C', MysticItemTagProvider.MYSTIC_STEEL_NUGGET)
                .unlockedBy("has_mystic_steel", has(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get())).save(recipeOutput, idPath(ItemsRegister.MYSTIC_STEEL_TEMPLATE.get()) + "_duplicate");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get())
                .pattern("ABA").pattern("ACA").pattern("AAA")
                .define('A', MysticItemTagProvider.MYSTIC_STEEL_NUGGET)
                .define('B', ItemsRegister.MYSTIC_STEEL_TEMPLATE.get())
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .unlockedBy("has_netherite", has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get())).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get(), 2)
                .pattern("ABA").pattern("CDC").pattern("ACA")
                .define('A', MysticItemTagProvider.RED_STEEL_INGOT)
                .define('B', ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get())
                .define('C', MysticItemTagProvider.MYSTIC_STEEL_NUGGET)
                .define('D', MysticItemTagProvider.MYSTIC_GEM)
                .unlockedBy("has_netherite", has(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get())).save(recipeOutput, idPath(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.get()) + "_duplicate");
        //Upgrade Material
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get())
                .pattern("ABC").pattern("BDB").pattern("CBA")
                .define('A', MysticItemTagProvider.MYSTIC_GEM)
                .define('B', MysticItemTagProvider.MYSTIC_STEEL_INGOT)
                .define('C', ItemsRegister.MYSTIC_ROD.get())
                .define('D', ItemsRegister.DRAGON_HEART.get())
                .unlockedBy("has_netherite", has(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get())).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get())
                .pattern("ABC").pattern("BDB").pattern("CBA")
                .define('A', ItemsRegister.MYSTIC_ROD.get())
                .define('B', MysticItemTagProvider.MYSTIC_STEEL_INGOT)
                .define('C', MysticItemTagProvider.MYSTIC_GEM)
                .define('D', ItemsRegister.DRAGON_HEART.get())
                .unlockedBy("has_netherite", has(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get())).save(recipeOutput, idPath(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()) + "_1");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get())
                .pattern("ABC").pattern("BDB").pattern("CBA")
                .define('A', MysticItemTagProvider.MYSTIC_STEEL_INGOT)
                .define('B', MysticItemTagProvider.MYSTIC_GEM)
                .define('C', ItemsRegister.MYSTIC_ROD.get())
                .define('D', ItemsRegister.DRAGON_HEART.get())
                .unlockedBy("has_netherite", has(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get())).save(recipeOutput, idPath(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()) + "_2");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get())
                .pattern("ABC").pattern("BDB").pattern("CBA")
                .define('A', ItemsRegister.MYSTIC_ROD.get())
                .define('B', MysticItemTagProvider.MYSTIC_GEM)
                .define('C', MysticItemTagProvider.MYSTIC_STEEL_INGOT)
                .define('D', ItemsRegister.DRAGON_HEART.get())
                .unlockedBy("has_netherite", has(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get())).save(recipeOutput, idPath(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.get()) + "_3");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get())
                .pattern("ABA").pattern("BCB").pattern("ABA")
                .define('A', MysticItemTagProvider.MYSTIC_GEM)
                .define('B', MysticItemTagProvider.MYSTIC_STEEL_INGOT)
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .unlockedBy("has_netherite", has(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get())).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get())
                .pattern("ABA").pattern("BCB").pattern("ABA")
                .define('A', MysticItemTagProvider.MYSTIC_STEEL_INGOT)
                .define('B', MysticItemTagProvider.MYSTIC_GEM)
                .define('C', ItemsRegister.DRAGON_HEART.get())
                .unlockedBy("has_netherite", has(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get())).save(recipeOutput, idPath(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.get()) + "_1");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.ENCHANTED_MYSTIC_SAPLING.get())
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', MysticItemTagProvider.MYSTIC_DUST)
                .define('B', MysticItemTagProvider.MYSTIC_SAPLINGS)
                .unlockedBy("has_mystic_dust", has(BlocksRegister.ENCHANTED_MYSTIC_SAPLING.get())).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.ENCHANTED_GOLDEN_APPLE)
                .pattern("AAA").pattern("ABA").pattern("AAA")
                .define('A', Items.GOLD_BLOCK)
                .define('B', Items.APPLE)
                .unlockedBy("has_apple", has(Items.APPLE)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.PEDESTAL.get())
                .pattern(" A ").pattern(" B ").pattern("BBB")
                .define('A', Items.MAGENTA_CONCRETE)
                .define('B', Items.BLACK_CONCRETE)
                .unlockedBy("has_black_concrete", has(Items.BLACK_CONCRETE)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.RED_FOX.get())
                .pattern("A A").pattern("BCB").pattern("DED")
                .define('A', Items.ORANGE_DYE)
                .define('B', Items.BLACK_DYE)
                .define('C', Items.EMERALD)
                .define('D', Items.WHITE_DYE)
                .define('E', Items.ORANGE_WOOL)
                .unlockedBy("has_orange_dye", has(Items.ORANGE_DYE)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.SNOW_FOX.get())
                .pattern("A A").pattern("BCB").pattern("ADA")
                .define('A', Items.WHITE_DYE)
                .define('B', Items.BLACK_DYE)
                .define('C', Items.EMERALD)
                .define('D', Items.WHITE_WOOL)
                .unlockedBy("has_white_dye", has(Items.WHITE_DYE)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.ALLAY.get())
                .pattern("A A").pattern("BCB").pattern("ADA")
                .define('A', Items.LIGHT_BLUE_DYE)
                .define('B', Items.WHITE_DYE)
                .define('C', Items.DIAMOND)
                .define('D', Items.LIGHT_BLUE_WOOL)
                .unlockedBy("has_white_dye", has(Items.LIGHT_BLUE_DYE)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocksRegister.YELLOW_ALLAY.get())
                .pattern("A A").pattern("BCB").pattern("ADA")
                .define('A', Items.YELLOW_DYE)
                .define('B', Items.WHITE_DYE)
                .define('C', Items.DIAMOND)
                .define('D', Items.YELLOW_WOOL)
                .unlockedBy("has_white_dye", has(Items.YELLOW_DYE)).save(recipeOutput);

//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.CHEESE_GRATER.get())
//                .pattern("AB ").pattern("AB ").pattern("   ")
//                .define('A', Items.IRON_INGOT)
//                .define('B', Items.IRON_NUGGET)
//                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT)).save(recipeOutput);

//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.MIXING_BOWL.get())
//                .pattern("  A").pattern("B B").pattern(" B ")
//                .define('A', Items.STICK)
//                .define('B', ItemTags.PLANKS)
//                .unlockedBy("has_planks", has(ItemTags.PLANKS)).save(recipeOutput);

        // Red Steel Anvil (3 Red Steel Blocks on top + 4 Red Steel Ingots)
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BlocksRegister.RED_STEEL_ANVIL.get())
                .pattern("BBB")
                .pattern(" I ")
                .pattern("III")
                .define('B', BlocksRegister.RED_STEEL_BLOCK.get())
                .define('I', ItemsRegister.RED_STEEL_INGOT.get())
                .unlockedBy("has_red_steel_block", has(BlocksRegister.RED_STEEL_BLOCK.get()))
                .save(recipeOutput);

        // Mythic Anvil (3 Mythic Steel Blocks on top + Dragon Heart core + 3 Mythic Steel Ingots)
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BlocksRegister.MYTHIC_ANVIL.get())
                .pattern("BBB")
                .pattern(" G ")
                .pattern("III")
                .define('B', BlocksRegister.MYSTIC_STEEL_BLOCK.get())
                .define('G', ItemsRegister.DRAGON_HEART.get())
                .define('I', ItemsRegister.MYSTIC_STEEL_INGOT.get())
                .unlockedBy("has_mystic_steel_block", has(BlocksRegister.MYSTIC_STEEL_BLOCK.get()))
                .save(recipeOutput);

        // Red Steel Generator
//        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BlockRegister.RED_STEEL_GENERATOR.get())
//                .pattern("RRR")
//                .pattern("RFR")
//                .pattern("RBR")
//                .define('R', Items.IRON_INGOT)
//                .define('F', Blocks.FURNACE)
//                .define('B', Blocks.BRICKS)
//                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
//                .save(recipeOutput);
//
//// Blank Upgrade Base / Speed Upgrade
//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.SPEED_UPGRADE.get())
//                .pattern("RSR")
//                .pattern("SGS")
//                .pattern("RSR")
//                .define('R', Items.REDSTONE)
//                .define('S', MysticItemTagProvider.STEEL_DUST)
////                .define('S', ItemsRegister.BLANK_UPGRADE.get())
//                .define('G', ItemsRegister.MYSTIC_DUST.get())
//                .unlockedBy("has_mystic_dust", has(ItemsRegister.MYSTIC_DUST.get()))
//                .save(recipeOutput);
//
//// Efficiency Upgrade
//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.EFFICIENCY_UPGRADE.get())
//                .pattern("CSC")
//                .pattern("SGS")
//                .pattern("CSC")
//                .define('C', ItemsRegister.RED_COAL.get())
//                .define('S', ItemsRegister.STEEL_INGOT.get())
//                .define('G', ItemsRegister.MYSTIC_DUST.get())
//                .unlockedBy("has_red_coal", has(ItemsRegister.RED_COAL.get()))
//                .save(recipeOutput);
//
//// Capacity Upgrade
//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemsRegister.CAPACITY_UPGRADE.get())
//                .pattern("BSB")
//                .pattern("SGS")
//                .pattern("BSB")
//                .define('B', Items.COPPER_INGOT)
//                .define('S', ItemsRegister.STEEL_INGOT.get())
//                .define('G', ItemsRegister.MYSTIC_DUST.get())
//                .unlockedBy("has_mystic_dust", has(ItemsRegister.MYSTIC_DUST.get()))
//                .save(recipeOutput);
//
//        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BlockRegister.POWERED_MYSTIC_CRUSHER.get())
//                .pattern("MGM")
//                .pattern("RCR")
//                .pattern("MBM")
//                .define('M', ItemsRegister.MYSTIC_STEEL_INGOT.get())
//                .define('G', ItemsRegister.MYSTIC_GEM.get())
//                .define('R', Items.REDSTONE_BLOCK)
//                .define('C', BlockRegister.MYSTIC_CRUSHER.get())
//                .define('B', BlockRegister.RED_COAL_BLOCK.get())
//                .unlockedBy("has_mystic_crusher", has(BlockRegister.MYSTIC_CRUSHER.get()))
//                .save(recipeOutput);
//
//        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BlockRegister.ENERGY_STORAGE_CELL.get())
//                .pattern("RCR")
//                .pattern("CGC")
//                .pattern("RCR")
//                .define('R', ItemsRegister.RED_STEEL_INGOT.get())
//                .define('C', Items.COPPER_BLOCK)
//                .define('G', ItemsRegister.MYSTIC_GEM.get())
//                .unlockedBy("has_red_steel", has(ItemsRegister.RED_STEEL_INGOT.get()))
//                .save(recipeOutput);
//
//        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ItemsRegister.MYSTIC_WRENCH.get())
//                .pattern("S S")
//                .pattern(" M ")
//                .pattern(" S ")
//                .define('S', ItemsRegister.STEEL_INGOT.get())
//                .define('M', ItemsRegister.MYSTIC_DUST.get())
//                .unlockedBy("has_steel", has(ItemsRegister.STEEL_INGOT.get()))
//                .save(recipeOutput);

    }
}
