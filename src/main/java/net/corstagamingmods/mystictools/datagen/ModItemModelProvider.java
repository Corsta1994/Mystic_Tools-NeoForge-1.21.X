package net.corstagamingmods.mystictools.datagen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlockRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.LinkedHashMap;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(DataGenerator generator, ExistingFileHelper fileHelper) {
        super(generator.getPackOutput(), MysticTools.MOD_ID, fileHelper);
    }
    private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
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
//        //Materials
//        basicItem(ItemsRegister.RAW_TIN.get());
//        basicItem(ItemsRegister.STEEL_INGOT.get());
//        basicItem(ItemsRegister.RED_STEEL_INGOT.get());
//        basicItem(ItemsRegister.TIN_DUST.get());
//        basicItem(ItemsRegister.TIN_INGOT.get());
//        basicItem(ItemsRegister.TIN_NUGGET.get());
//        basicItem(ItemsRegister.RED_COAL.get());
//        basicItem(ItemsRegister.BRONZE_DUST.get());
//        basicItem(ItemsRegister.BRONZE_INGOT.get());
//        basicItem(ItemsRegister.BRONZE_NUGGET.get());
//        basicItem(ItemsRegister.COPPER_DUST.get());
//        basicItem(ItemsRegister.IRON_DUST.get());
//        basicItem(ItemsRegister.GOLD_DUST.get());
//        basicItem(ItemsRegister.CARBON_FIBER_INFUSED_STRING.get());
//        basicItem(ItemsRegister.MYSTIC_DUST.get());
//        basicItem(ItemsRegister.COAL_DUST.get());
//        basicItem(ItemsRegister.RED_COAL_DUST.get());
//        basicItem(ItemsRegister.MYSTIC_STEEL_INGOT.get());
//        basicItem(ItemsRegister.MYSTIC_GEM.get());
//        //Weapons and Tools
//        handheldItem(ItemsRegister.TIN_SWORD.get());
//        handheldItem(ItemsRegister.TIN_PICKAXE.get());
//        handheldItem(ItemsRegister.TIN_SHOVEL.get());
//        handheldItem(ItemsRegister.TIN_AXE.get());
//        handheldItem(ItemsRegister.TIN_HOE.get());
//        handheldItem(ItemsRegister.BRONZE_SWORD.get());
//        handheldItem(ItemsRegister.BRONZE_PICKAXE.get());
//        handheldItem(ItemsRegister.BRONZE_SHOVEL.get());
//        handheldItem(ItemsRegister.BRONZE_AXE.get());
//        handheldItem(ItemsRegister.BRONZE_HOE.get());
        //Armor
        trimmedArmorItem(ItemsRegister.TIN_HELMET);
        trimmedArmorItem(ItemsRegister.TIN_CHESTPLATE);
        trimmedArmorItem(ItemsRegister.TIN_LEGGINGS);
        trimmedArmorItem(ItemsRegister.TIN_BOOTS);
        trimmedArmorItem(ItemsRegister.BRONZE_HELMET);
        trimmedArmorItem(ItemsRegister.BRONZE_CHESTPLATE);
        trimmedArmorItem(ItemsRegister.BRONZE_LEGGINGS);
        trimmedArmorItem(ItemsRegister.BRONZE_BOOTS);
//        basicItem(ItemsRegister.MYSTIC_SMITHING_TEMPLATE.get());
        //Foods and Drinks
//        basicItem(ItemsRegister.CHILLI.get());
//        basicItem(ItemsRegister.LETTUCE.get());
//        basicItem(ItemsRegister.PINEAPPLE.get());
//        basicItem(ItemsRegister.RICE.get());
//        basicItem(ItemsRegister.TOMATO.get());
//        basicItem(ItemsRegister.PEPPER.get());
//        basicItem(ItemsRegister.COFFEE_BEAN.get());
//        basicItem(ItemsRegister.BACON.get());
//        basicItem(ItemsRegister.BLT_SANDWICH.get());
//        basicItem(ItemsRegister.CHEESE.get());
//        basicItem(ItemsRegister.CHICKEN_PASTA_BAKE.get());
//        basicItem(ItemsRegister.CHICKEN_SALT.get());
//        basicItem(ItemsRegister.CHICKEN_SANDWICH.get());
//        basicItem(ItemsRegister.CHICKEN_SCHNITZEL.get());
//        basicItem(ItemsRegister.CHOCOLATE_BAR.get());
//        basicItem(ItemsRegister.ORANGE.get());
//        basicItem(ItemsRegister.CORN.get());
//        basicItem(ItemsRegister.COOKED_CHICKEN_BREAST.get());
//        basicItem(ItemsRegister.RAW_CHICKEN_BREAST.get());
//        basicItem(ItemsRegister.ICED_CHOCOLATE.get());
//        basicItem(ItemsRegister.HOT_MOCHA.get());
//        basicItem(ItemsRegister.ICED_MOCHA.get());
//        basicItem(ItemsRegister.FLOUR.get());
//        basicItem(ItemsRegister.FRIES.get());
//        basicItem(ItemsRegister.HAM.get());
//        basicItem(ItemsRegister.HAMBURGER.get());
//        basicItem(ItemsRegister.HAMBURGER_WITH_CHEESE.get());
//        basicItem(ItemsRegister.HARD_TACO.get());
//        basicItem(ItemsRegister.MAYO.get());
//        basicItem(ItemsRegister.PASTA.get());
//        basicItem(ItemsRegister.RAW_CHICKEN_SCHNITZEL.get());
//        basicItem(ItemsRegister.RAW_FRIES.get());
//        basicItem(ItemsRegister.SALT.get());
//        basicItem(ItemsRegister.SHREDDED_CHEESE.get());
//        basicItem(ItemsRegister.SPAGHETTI.get());
//        basicItem(ItemsRegister.SPAGHETTI_AND_MEATBALLS.get());
//        basicItem(ItemsRegister.TACO_SHELL.get());
//        basicItem(ItemsRegister.TORTILLA.get());
//        basicItem(ItemsRegister.SOFT_TACO.get());
//        basicItem(ItemsRegister.ICED_COFFEE.get());
//        basicItem(ItemsRegister.HOT_CHOCOLATE.get());
//        basicItem(ItemsRegister.MANTA.get());
//        basicItem(ItemsRegister.MINECRAFT_DEW.get());
//        basicItem(ItemsRegister.HOT_COFFEE.get());
//        basicItem(ItemsRegister.CHILLI_CON_CARNE_WITH_RICE.get());
//        //Food Prep Items
//        basicItem(ItemsRegister.MIXING_BOWL.get());
//
//        //Music
//        basicItem(ItemsRegister.THE_PARTY_NEXT_DOOR_MUSIC_DISC.get());
//        //Seeds
//        basicItem(ItemsRegister.CHILLI_SEEDS.get());
//        basicItem(ItemsRegister.LETTUCE_SEEDS.get());
//        basicItem(ItemsRegister.PINEAPPLE_SEEDS.get());
//        basicItem(ItemsRegister.RICE_SEEDS.get());
//        basicItem(ItemsRegister.TOMATO_SEEDS.get());
//        basicItem(ItemsRegister.PEPPER_SEEDS.get());
//        basicItem(ItemsRegister.CORN_SEEDS.get());

        saplingItem(BlockRegister.BLOODWOOD_SAPLING);
        saplingItem(BlockRegister.BOW_ELDER_SAPLING);
        saplingItem(BlockRegister.PURPLE_HEART_SAPLING);
        saplingItem(BlockRegister.ENCHANTED_MYSTIC_SAPLING);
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
}
