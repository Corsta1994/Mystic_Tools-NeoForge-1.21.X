package net.corstagamingmods.mystictools.datagen.models;


import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.LinkedHashMap;

public class MysticItemModelProvider extends ItemModelProvider {
    public MysticItemModelProvider(DataGenerator generator, ExistingFileHelper fileHelper) {
        super(generator.getPackOutput(), MysticTools.MOD_ID, fileHelper);
    }

    private static final LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }

    @Override
    protected void registerModels() {
        //Block Items
        //Ore
        withExistingParent(BlocksRegister.TIN_ORE.getId().getPath(), modLoc("block/tin_ore"));
        withExistingParent(BlocksRegister.DEEPSLATE_TIN_ORE.getId().getPath(), modLoc("block/deepslate_tin_ore"));
        withExistingParent(BlocksRegister.RED_COAL_ORE.getId().getPath(), modLoc("block/red_coal_ore"));
        withExistingParent(BlocksRegister.DEEPSLATE_RED_COAL_ORE.getId().getPath(), modLoc("block/deepslate_red_coal_ore"));
        withExistingParent(BlocksRegister.NETHER_MYSTIC_ORE.getId().getPath(), modLoc("block/nether_mystic_ore"));
        withExistingParent(BlocksRegister.END_MYSTIC_ORE.getId().getPath(), modLoc("block/end_mystic_ore"));
        withExistingParent(BlocksRegister.EXPERIENCE_ORE.getId().getPath(), modLoc("block/experience_ore"));
        withExistingParent(BlocksRegister.DEEPSLATE_EXPERIENCE_ORE.getId().getPath(), modLoc("block/deepslate_experience_ore"));
        withExistingParent(BlocksRegister.NETHER_EXPERIENCE_ORE.getId().getPath(), modLoc("block/nether_experience_ore"));
        withExistingParent(BlocksRegister.END_EXPERIENCE_ORE.getId().getPath(), modLoc("block/end_experience_ore"));
        //Block
        withExistingParent(BlocksRegister.RAW_TIN_BLOCK.getId().getPath(), modLoc("block/raw_tin_block"));
        withExistingParent(BlocksRegister.TIN_BLOCK.getId().getPath(), modLoc("block/tin_block"));
        withExistingParent(BlocksRegister.BRONZE_BLOCK.getId().getPath(), modLoc("block/bronze_block"));
        withExistingParent(BlocksRegister.RED_COAL_BLOCK.getId().getPath(), modLoc("block/red_coal_block"));
        withExistingParent(BlocksRegister.ANIMATED_RAINBOW_BLOCK.getId().getPath(), modLoc("block/animated_rainbow_block"));
        withExistingParent(BlocksRegister.STEEL_BLOCK.getId().getPath(), modLoc("block/steel_block"));
        withExistingParent(BlocksRegister.RED_STEEL_BLOCK.getId().getPath(), modLoc("block/red_steel_block"));
        withExistingParent(BlocksRegister.MYSTIC_STEEL_BLOCK.getId().getPath(), modLoc("block/mystic_steel_block"));

        buttonItem(BlocksRegister.BLOODWOOD_BUTTON, BlocksRegister.BLOODWOOD_PLANKS);
        buttonItem(BlocksRegister.BOW_ELDER_BUTTON, BlocksRegister.BOW_ELDER_PLANKS);
        buttonItem(BlocksRegister.PURPLE_HEART_BUTTON, BlocksRegister.PURPLE_HEART_PLANKS);
        buttonItem(BlocksRegister.ENCHANTED_MYSTIC_BUTTON, BlocksRegister.ENCHANTED_MYSTIC_PLANKS);
        buttonItem(BlocksRegister.ANIMATED_RAINBOW_BUTTON, BlocksRegister.ANIMATED_RAINBOW_BLOCK);

        fenceItem(BlocksRegister.BLOODWOOD_FENCE, BlocksRegister.BLOODWOOD_PLANKS);
        fenceItem(BlocksRegister.BOW_ELDER_FENCE, BlocksRegister.BOW_ELDER_PLANKS);
        fenceItem(BlocksRegister.PURPLE_HEART_FENCE, BlocksRegister.PURPLE_HEART_PLANKS);
        fenceItem(BlocksRegister.ENCHANTED_MYSTIC_FENCE, BlocksRegister.ENCHANTED_MYSTIC_PLANKS);
        fenceItem(BlocksRegister.ANIMATED_RAINBOW_FENCE, BlocksRegister.ANIMATED_RAINBOW_BLOCK);

        wallItem(BlocksRegister.ANIMATED_RAINBOW_WALL, BlocksRegister.ANIMATED_RAINBOW_BLOCK);

        basicItem(BlocksRegister.BLOODWOOD_DOOR.asItem());
        basicItem(BlocksRegister.BOW_ELDER_DOOR.asItem());
        basicItem(BlocksRegister.PURPLE_HEART_DOOR.asItem());
        basicItem(BlocksRegister.ENCHANTED_MYSTIC_DOOR.asItem());
        basicItem(BlocksRegister.ANIMATED_RAINBOW_DOOR.asItem());

        //Item
        singleTexture(ItemsRegister.RAW_TIN.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/raw/raw_tin"));
        singleTexture(ItemsRegister.TIN_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/tin_dust"));
        singleTexture(ItemsRegister.TIN_INGOT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/ingots/tin_ingot"));
        singleTexture(ItemsRegister.TIN_NUGGET.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/nuggets/tin_nugget"));
        singleTexture(ItemsRegister.BRONZE_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/bronze_dust"));
        singleTexture(ItemsRegister.BRONZE_INGOT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/ingots/bronze_ingot"));
        singleTexture(ItemsRegister.BRONZE_NUGGET.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/nuggets/bronze_nugget"));
        singleTexture(ItemsRegister.RED_COAL.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/gems/red_coal"));
        singleTexture(ItemsRegister.RED_COAL_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/red_coal_dust"));
        singleTexture(ItemsRegister.RED_COAL_NUGGET.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/nuggets/red_coal_nugget"));
        singleTexture(ItemsRegister.RED_COAL_CHUNK.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/nuggets/red_coal_chunk"));
        singleTexture(ItemsRegister.RED_STEEL_INGOT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/ingots/red_steel_ingot"));
        singleTexture(ItemsRegister.STEEL_INGOT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/ingots/steel_ingot"));
        singleTexture(ItemsRegister.MYSTIC_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/mystic_dust"));
        singleTexture(ItemsRegister.MYSTIC_GEM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/gems/mystic_gem"));
        singleTexture(ItemsRegister.MYSTIC_STEEL_INGOT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/ingots/mystic_steel_ingot"));
        singleTexture(ItemsRegister.COPPER_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/copper_dust"));
        singleTexture(ItemsRegister.IRON_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/iron_dust"));
        singleTexture(ItemsRegister.GOLD_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/gold_dust"));
        singleTexture(ItemsRegister.COAL_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/coal_dust"));
        singleTexture(ItemsRegister.COAL_NUGGET.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/nuggets/coal_nugget"));
        singleTexture(ItemsRegister.CARBON_FIBER_INFUSED_STRING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/carbon_fiber_infused_string"));
        singleTexture(ItemsRegister.STEEL_COMPOUND.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/misc/steel_compound"));
        singleTexture(ItemsRegister.RED_STEEL_COMPOUND.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/misc/red_steel_compound"));
        singleTexture(ItemsRegister.MYSTIC_STEEL_COMPOUND.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/misc/mystic_steel_compound"));
        singleTexture(ItemsRegister.STEEL_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/steel_dust"));
        singleTexture(ItemsRegister.RED_STEEL_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/red_steel_dust"));
        singleTexture(ItemsRegister.MYSTIC_STEEL_DUST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/dusts/mystic_steel_dust"));
        singleTexture(ItemsRegister.STEEL_NUGGET.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/nuggets/steel_nugget"));
        singleTexture(ItemsRegister.RED_STEEL_NUGGET.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/nuggets/red_steel_nugget"));
        singleTexture(ItemsRegister.MYSTIC_STEEL_NUGGET.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/nuggets/mystic_steel_nugget"));
        singleTexture(ItemsRegister.DUMMY_ITEM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/dummy_item"));
        singleTexture(ItemsRegister.DRAGON_HEART.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/dragon_heart"));
        singleTexture(ItemsRegister.MYSTIC_ROD.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/mystic_rod"));
        singleTexture(ItemsRegister.MYSTIC_DIAMOND.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/gems/mystic_diamond"));
        singleTexture(ItemsRegister.RED_STEEL_TEMPLATE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/armors/red_steel_upgrade_smithing_template"));
        singleTexture(ItemsRegister.MYSTIC_STEEL_TEMPLATE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/armors/mystic_steel_upgrade_smithing_template"));
        singleTexture(ItemsRegister.MYTHIC_MYSTIC_TEMPLATE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/armors/mythic_mystic_upgrade_smithing_template"));
        singleTexture(ItemsRegister.MYTHIC_MYSTIC_TOOL_ITEM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/mythic_upgrade_tool_item"));
        singleTexture(ItemsRegister.MYTHIC_MYSTIC_ARMOR_ITEM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/mythic_upgrade_armor_item"));
        singleTexture(ItemsRegister.EXPERIENCE_ITEM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/materials/raw/experience"));
        singleTexture(ItemsRegister.CARBON_BLOB.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/carbon_blob"));
        //Curio
        singleTexture(CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/mystic_flight_ring"));
        singleTexture(CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/charms/celestial_flight_charm"));
        singleTexture(CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/back/mystic_warding_cloak"));
        singleTexture(CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/necklaces/mystic_vitality_necklace"));
        singleTexture(CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/necklaces/dragons_wrath_amulet"));
        singleTexture(CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/belts/mystic_swiftness_belt"));
        singleTexture(CuriosCompat.CuriosItems.WATER_BREATHING_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/water_breathing_ring"));
        singleTexture(CuriosCompat.CuriosItems.FIRE_WARD_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/fire_ward_ring"));
        singleTexture(CuriosCompat.CuriosItems.SPEED_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/speed_ring"));
        singleTexture(CuriosCompat.CuriosItems.HASTE_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/haste_ring"));
        singleTexture(CuriosCompat.CuriosItems.STRENGTH_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/strength_ring"));
        singleTexture(CuriosCompat.CuriosItems.RESISTANCE_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/resistance_ring"));
        singleTexture(CuriosCompat.CuriosItems.REGENERATION_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/regeneration_ring"));
        singleTexture(CuriosCompat.CuriosItems.ABSORPTION_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/absorption_ring"));
        singleTexture(CuriosCompat.CuriosItems.CHRONO_ACCELERATION_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/chrono_acceleration_ring"));
        singleTexture(CuriosCompat.CuriosItems.MAGNETIC_ATTRACTION_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/magnetic_attraction_ring"));
        singleTexture(CuriosCompat.CuriosItems.NIGHT_VISION_RING.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/rings/night_vision_ring"));
        singleTexture(CuriosCompat.CuriosItems.ABYSSAL_CLARITY_CHARM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/charms/abyssal_clarity_charm"));
        singleTexture(CuriosCompat.CuriosItems.WITHER_WARD_CHARM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/charms/wither_ward_charm"));
        singleTexture(CuriosCompat.CuriosItems.SOUL_LEECH_TOTEM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/charms/soul_leech_totem"));
        singleTexture(CuriosCompat.CuriosItems.VOID_ANCHOR_CHARM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/curios/charms/void_anchor_charm"));
        //Armor
        singleTexture(ItemsRegister.MYSTIC_SMITHING_TEMPLATE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/armors/mystic_armor_trim_smithing_template"));
        //Food  A B C D E F G H I J K L M N O P Q R S T U V W X Y Z
        singleTexture(ItemsRegister.BACON.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/bacon"));
        singleTexture(ItemsRegister.BLT_SANDWICH.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/blt_sandwich"));
        singleTexture(ItemsRegister.CHEESE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/cheese"));
        singleTexture(ItemsRegister.CHICKEN_SCHNITZEL.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/chicken_schnitzel"));
        singleTexture(ItemsRegister.CHICKEN_PASTA_BAKE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/chicken_pasta_bake"));
        singleTexture(ItemsRegister.CHICKEN_SANDWICH.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/chicken_sandwich"));
        singleTexture(ItemsRegister.CHICKEN_SALT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/chicken_salt"));
        singleTexture(ItemsRegister.CHILLI.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/chilli"));
        singleTexture(ItemsRegister.CHILLI_CON_CARNE_WITH_RICE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/chilli_con_carne_with_rice"));
        singleTexture(ItemsRegister.CHOCOLATE_BAR.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/chocolate_bar"));
        singleTexture(ItemsRegister.COFFEE_BEAN.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/coffee_bean"));
        singleTexture(ItemsRegister.COOKED_CHICKEN_BREAST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/cooked_chicken_breast"));
        singleTexture(ItemsRegister.CORN.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/corn"));
        singleTexture(ItemsRegister.ENCHANTED_MYSTIC_APPLE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/enchanted_mystic_apple"));
        singleTexture(ItemsRegister.FLOUR.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/flour"));
        singleTexture(ItemsRegister.FRIES.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/fries"));
        singleTexture(ItemsRegister.HAM.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/ham"));
        singleTexture(ItemsRegister.HAMBURGER.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/hamburger"));
        singleTexture(ItemsRegister.HAMBURGER_WITH_CHEESE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/hamburger_with_cheese"));
        singleTexture(ItemsRegister.HOT_CHOCOLATE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/hot_coffee"));
        singleTexture(ItemsRegister.HOT_COFFEE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/hot_coffee"));
        singleTexture(ItemsRegister.HOT_MOCHA.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/hot_mocha"));
        singleTexture(ItemsRegister.ICED_CHOCOLATE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/iced_chocolate"));
        singleTexture(ItemsRegister.ICED_COFFEE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/iced_coffee"));
        singleTexture(ItemsRegister.ICED_MOCHA.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/iced_mocha"));
        singleTexture(ItemsRegister.LETTUCE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/lettuce"));
        singleTexture(ItemsRegister.MANTA.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/manta"));
        singleTexture(ItemsRegister.HARD_TACO.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/hard_taco"));
        singleTexture(ItemsRegister.MAYO.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/mayo"));
        singleTexture(ItemsRegister.MINECRAFT_DEW.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/minecraft_dew"));
        singleTexture(ItemsRegister.MYSTIC_APPLE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/mystic_apple"));
        singleTexture(ItemsRegister.MYSTIC_CARROT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/mystic_carrot"));
        singleTexture(ItemsRegister.ORANGE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/orange"));
        singleTexture(ItemsRegister.PASTA.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/pasta"));
        singleTexture(ItemsRegister.PEPPER.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/pepper"));
        singleTexture(ItemsRegister.PINEAPPLE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/pineapple"));
        singleTexture(ItemsRegister.RAW_FRIES.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/raw_fries"));
        singleTexture(ItemsRegister.RAW_CHICKEN_BREAST.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/raw_chicken_breast"));
        singleTexture(ItemsRegister.RAW_CHICKEN_SCHNITZEL.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/raw_chicken_schnitzel"));
        singleTexture(ItemsRegister.RICE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/rice"));
        singleTexture(ItemsRegister.SALT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/salt"));
        singleTexture(ItemsRegister.SHREDDED_CHEESE.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/shredded_cheese"));
        singleTexture(ItemsRegister.SOFT_TACO.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/soft_taco"));
        singleTexture(ItemsRegister.SPAGHETTI.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/spaghetti"));
        singleTexture(ItemsRegister.SPAGHETTI_AND_MEATBALLS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/spaghetti_and_meatballs"));
        singleTexture(ItemsRegister.TACO_SHELL.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/taco_shell"));
        singleTexture(ItemsRegister.TOMATO.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/tomato"));
        singleTexture(ItemsRegister.TORTILLA.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/foods/tortilla"));

        //Kitchenware
        singleTexture(ItemsRegister.MIXING_BOWL.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/mixing_bowl"));

        //Seeds
        singleTexture(ItemsRegister.CHILLI_SEEDS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/seeds/chilli_seeds"));
        singleTexture(ItemsRegister.CORN_SEEDS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/seeds/corn_seeds"));
        singleTexture(ItemsRegister.LETTUCE_SEEDS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/seeds/lettuce_seeds"));
        singleTexture(ItemsRegister.PEPPER_SEEDS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/seeds/pepper_seeds"));
        singleTexture(ItemsRegister.PINEAPPLE_SEEDS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/seeds/pineapple_seeds"));
        singleTexture(ItemsRegister.RICE_SEEDS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/seeds/rice_seeds"));
        singleTexture(ItemsRegister.TOMATO_SEEDS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/seeds/tomato_seeds"));
        singleTexture(ItemsRegister.COFFEE_BEAN_SEEDS.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/seeds/coffee_bean_seeds"));

        //Music
        singleTexture(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/music_disc/the_party_next_door_music_disc"));
        singleTexture(ItemsRegister.DISC_FRAGMENT.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/music_disc/disc_fragment"));
        singleTexture(ItemsRegister.BLANK_DISC.getId().getPath(), mcLoc("item/generated"), "layer0", modLoc("item/music_disc/blank_disc"));
        //Upgrade
        basicItem(ItemsRegister.SPEED_UPGRADE.get());
        basicItem(ItemsRegister.EFFICIENCY_UPGRADE.get());
        basicItem(ItemsRegister.CAPACITY_UPGRADE.get());

//        handheldItem(ItemsRegister.MYSTIC_WRENCH.get());
        handheldItem(ItemsRegister.RED_STEEL_BATTERY.get());
        handheldItem(ItemsRegister.MYSTIC_BATTERY.get());
        handheldItem(ItemsRegister.MYTHIC_BATTERY.get());
        handheldItem(ItemsRegister.CREATIVE_BATTERY.get());

        // Inside MysticItemModelProvider#registerModels():
        basicItem(ItemsRegister.PIPE_SPEED_UPGRADE.get());
        basicItem(ItemsRegister.PIPE_REDSTONE_UPGRADE.get());
        basicItem(ItemsRegister.PIPE_FILTER_UPGRADE.get());
        basicItem(ItemsRegister.PIPE_FILTER_EXPANSION_UPGRADE.get());

        trimmedArmorItem(ItemsRegister.TIN_HELMET);
        trimmedArmorItem(ItemsRegister.TIN_CHESTPLATE);
        trimmedArmorItem(ItemsRegister.TIN_LEGGINGS);
        trimmedArmorItem(ItemsRegister.TIN_BOOTS);
        trimmedArmorItem(ItemsRegister.BRONZE_HELMET);
        trimmedArmorItem(ItemsRegister.BRONZE_CHESTPLATE);
        trimmedArmorItem(ItemsRegister.BRONZE_LEGGINGS);
        trimmedArmorItem(ItemsRegister.BRONZE_BOOTS);
        trimmedArmorItem(ItemsRegister.STEEL_HELMET);
        trimmedArmorItem(ItemsRegister.STEEL_CHESTPLATE);
        trimmedArmorItem(ItemsRegister.STEEL_LEGGINGS);
        trimmedArmorItem(ItemsRegister.STEEL_BOOTS);
        trimmedArmorItem(ItemsRegister.RED_STEEL_HELMET);
        trimmedArmorItem(ItemsRegister.RED_STEEL_CHESTPLATE);
        trimmedArmorItem(ItemsRegister.RED_STEEL_LEGGINGS);
        trimmedArmorItem(ItemsRegister.RED_STEEL_BOOTS);
        trimmedArmorItem(ItemsRegister.MYSTIC_STEEL_HELMET);
        trimmedArmorItem(ItemsRegister.MYSTIC_STEEL_CHESTPLATE);
        trimmedArmorItem(ItemsRegister.MYSTIC_STEEL_LEGGINGS);
        trimmedArmorItem(ItemsRegister.MYSTIC_STEEL_BOOTS);
        trimmedArmorItem(ItemsRegister.MYTHIC_MYSTIC_HELMET);
        trimmedArmorItem(ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE);
        trimmedArmorItem(ItemsRegister.MYTHIC_MYSTIC_LEGGINGS);
        trimmedArmorItem(ItemsRegister.MYTHIC_MYSTIC_BOOTS);

        saplingItem(BlocksRegister.BLOODWOOD_SAPLING);
        saplingItem(BlocksRegister.BOW_ELDER_SAPLING);
        saplingItem(BlocksRegister.PURPLE_HEART_SAPLING);
        saplingItem(BlocksRegister.ENCHANTED_MYSTIC_SAPLING);

        registerTools();
        registerBowModels();
        registerCrossbowModels();
    }

    private ItemModelBuilder saplingItem(DeferredBlock<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID,"block/" + item.getId().getPath()));
    }

    private void trimmedArmorItem(DeferredItem<ArmorItem> itemDeferredItem) {
        final String MOD_ID = MysticTools.MOD_ID;

        if(itemDeferredItem.get() instanceof ArmorItem armorItem) {
            trimMaterials.forEach((trimMaterial, value) -> {
                float trimValue = value;

                String armorType = switch (armorItem.getEquipmentSlot()) {
                    case HEAD -> "helmet";
                    case CHEST -> "chestplate";
                    case LEGS -> "leggings";
                    case FEET -> "boots";
                    default -> "";
                };

                String armorItemPath = armorItem.toString();
                String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
                String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
                ResourceLocation armorItemResLoc = ResourceLocation.parse(armorItemPath);
                ResourceLocation trimResLoc = ResourceLocation.parse(trimPath);
                ResourceLocation trimNameResLoc = ResourceLocation.parse(currentTrimName);

                existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");

                getBuilder(currentTrimName)
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", armorItemResLoc.getNamespace() + ":item/armors/" + armorItemResLoc.getPath())
                        .texture("layer1", trimResLoc);

                this.withExistingParent(itemDeferredItem.getId().getPath(),
                                mcLoc("item/generated"))
                        .override()
                        .model(new ModelFile.UncheckedModelFile(trimNameResLoc.getNamespace()  + ":item/armors/" + trimNameResLoc.getPath()))
                        .predicate(mcLoc("trim_type"), trimValue).end()
                        .texture("layer0",
                                ResourceLocation.fromNamespaceAndPath(MOD_ID,
                                        "item/armors/" + itemDeferredItem.getId().getPath()));
            });
        }
    }


    public void registerTools() {
        for (var tool : ItemsRegister.TOOLS.getEntries()) {
            String path = tool.getId().getPath();
            // Skip celestial_* entity-rendered tools so their custom builtin/entity Rainbow End-Portal models stay intact!
            if (path.startsWith("celestial_")) {
                continue;
            }
            if (path.startsWith("builders_")) {
                continue;
            }
//            if (path.startsWith("exchange_")) {
//                continue;
//            }
            if (path.startsWith("mystic_wrench")) {
                continue;
            }
            // If an _active texture exists, generate predicate override; otherwise generate standard handheld model!
            ResourceLocation activeTex = modLoc("item/tools/" + path + "_active");
            if (existingFileHelper.exists(activeTex, PackType.CLIENT_RESOURCES, ".png", "textures")) {
                registerEnabledTextureItem(path);
            } else {
                singleTexture(path, mcLoc("item/handheld"), "layer0", modLoc("item/tools/" + path));
            }
        }
    }

    protected ItemModelBuilder generated(ItemLike itemLike, ResourceLocation texture) {
        return withExistingParent(BuiltInRegistries.ITEM.getKey(itemLike.asItem()).getPath(), "item/generated").texture("layer0", texture);
    }

    protected ItemModelBuilder armorWithTrim(ArmorItem armorItem, ResourceLocation texture) {
        ItemModelBuilder builder = generated(armorItem, texture);
        for (ItemModelGenerators.TrimModelData trimModelData : ItemModelGenerators.GENERATED_TRIM_MODELS) {
            String trimId = trimModelData.name(armorItem.getMaterial());
            ItemModelBuilder override = withExistingParent(builder.getLocation().withSuffix("_" + trimId + "_trim").getPath(), "item/generated")
                    .texture("layer0", texture)
                    .texture("layer1", ResourceLocation.withDefaultNamespace("trims/items/" + armorItem.getType().getName() + "_trim_" + trimId));
            builder.override()
                    .predicate(ItemModelGenerators.TRIM_TYPE_PREDICATE_ID, trimModelData.itemModelIndex())
                    .model(override);
        }
        return builder;
    }

    public void registerEnabledTextureItem(String path) {
        ResourceLocation enabledModelPath = modLoc("item/tools/" + path + "_active"); // Path to your enabled model
        ResourceLocation defaultModelPath = modLoc("item/tools/" + path); // Path to your default model

        // Start building your item model
        getBuilder(path) // This should match your item's registry name
                .parent(getExistingFile(mcLoc("item/handheld")))
                .texture("layer0", defaultModelPath)
                .override()
                .predicate(ResourceLocation.fromNamespaceAndPath("mystictools", "enabled"), 1.0F) // Using custom property
                .model(singleTexture(path + "_active", mcLoc("item/handheld"), "layer0", enabledModelPath))
                .end();
    }

    private ItemModelBuilder forBows(ItemModelBuilder builder) {
        return builder
                .transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                .rotation(-80, 260, -40)
                .translation(-1.0f, -2.0f, 2.5f)
                .scale(0.9f, 0.9f, 0.9f)
                .end()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND)
                .rotation(-80, -280, 40)
                .translation(-1.0f, -2.0f, 2.5f)
                .scale(0.9f, 0.9f, 0.9f)
                .end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                .rotation(0, -90, 25)
                .translation(1.13f, 3.2f, 1.13f)
                .scale(0.68f, 0.68f, 0.68f)
                .end()
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND)
                .rotation(0, 90, -25)
                .translation(1.13f, 3.2f, 1.13f)
                .scale(0.68f, 0.68f, 0.68f)
                .end()
                .end();
    }

    private void registerBowModels() {
        for (var bow : ItemsRegister.BOWS.getEntries()) {
            String bowName = bow.getId().getPath();
            if (bowName.equals("celestial_bow")) {
                continue; // Handled by CelestialItemRenderer builtin/entity model
            }

            // Base bow model
            forBows(singleTexture(bowName, mcLoc("item/generated"), "layer0", modLoc("item/bows/" + bowName)));

            // Pulling models with consistent transformations
            for (int i = 0; i < 3; i++) {
                forBows(
                        getBuilder(bowName + "_pulling_" + i)
                                .parent(getExistingFile(mcLoc("item/generated")))
                                .texture("layer0", modLoc("item/bows/" + bowName + "_pulling_" + i))
                );
            }

            // Overrides for pulling states
            getBuilder(bowName)
                    .override().predicate(mcLoc("pulling"), 1).model(getExistingFile(modLoc("item/" + bowName + "_pulling_0"))).end()
                    .override().predicate(mcLoc("pulling"), 1).predicate(mcLoc("pull"), 0.45f).model(getExistingFile(modLoc("item/" + bowName + "_pulling_1"))).end()
                    .override().predicate(mcLoc("pulling"), 1).predicate(mcLoc("pull"), 0.9f).model(getExistingFile(modLoc("item/" + bowName + "_pulling_2"))).end();
        }
    }
    private void registerCrossbowModels() {
        for (var crossbow : ItemsRegister.CROSSBOWS.getEntries()) {
            String cbName = crossbow.getId().getPath();
            if (cbName.equals("celestial_crossbow")) {
                continue; // Handled by CelestialItemRenderer builtin/entity model
            }

            // Base uncharged crossbow model
            forCrossbows(singleTexture(cbName, mcLoc("item/generated"), "layer0", modLoc("item/bows/" + cbName)));

            // Pulling stages (0, 1, 2)
            for (int i = 0; i < 3; i++) {
                forCrossbows(
                        getBuilder(cbName + "_pulling_" + i)
                                .parent(getExistingFile(mcLoc("item/generated")))
                                .texture("layer0", modLoc("item/bows/" + cbName + "_pulling_" + i))
                );
            }

            // Loaded Arrow & Loaded Firework states
            forCrossbows(
                    getBuilder(cbName + "_arrow")
                            .parent(getExistingFile(mcLoc("item/generated")))
                            .texture("layer0", modLoc("item/bows/" + cbName + "_arrow"))
            );
            forCrossbows(
                    getBuilder(cbName + "_firework")
                            .parent(getExistingFile(mcLoc("item/generated")))
                            .texture("layer0", modLoc("item/bows/" + cbName + "_firework"))
            );

            // Predicate overrides matching vanilla CrossbowItem
            getBuilder(cbName)
                    .override().predicate(mcLoc("pulling"), 1).model(getExistingFile(modLoc("item/" + cbName + "_pulling_0"))).end()
                    .override().predicate(mcLoc("pulling"), 1).predicate(mcLoc("pull"), 0.58f).model(getExistingFile(modLoc("item/" + cbName + "_pulling_1"))).end()
                    .override().predicate(mcLoc("pulling"), 1).predicate(mcLoc("pull"), 1.0f).model(getExistingFile(modLoc("item/" + cbName + "_pulling_2"))).end()
                    .override().predicate(mcLoc("charged"), 1).model(getExistingFile(modLoc("item/" + cbName + "_arrow"))).end()
                    .override().predicate(mcLoc("charged"), 1).predicate(mcLoc("firework"), 1).model(getExistingFile(modLoc("item/" + cbName + "_firework"))).end();
        }
    }

    private ItemModelBuilder forCrossbows(ItemModelBuilder builder) {
        return builder
                .transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                .rotation(-90, 0, -60)
                .translation(2.0f, 0.1f, -3.0f)
                .scale(0.9f, 0.9f, 0.9f)
                .end()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND)
                .rotation(-90, 0, 30)
                .translation(2.0f, 0.1f, -3.0f)
                .scale(0.9f, 0.9f, 0.9f)
                .end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                .rotation(-90, 0, -55)
                .translation(1.13f, 3.2f, 1.13f)
                .scale(0.68f, 0.68f, 0.68f)
                .end()
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND)
                .rotation(-90, 0, 35)
                .translation(1.13f, 3.2f, 1.13f)
                .scale(0.68f, 0.68f, 0.68f)
                .end()
                .end();
    }


    public void buttonItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    @Override
    public String getName() {
        return "Mystic Tools Item Models";
    }
}