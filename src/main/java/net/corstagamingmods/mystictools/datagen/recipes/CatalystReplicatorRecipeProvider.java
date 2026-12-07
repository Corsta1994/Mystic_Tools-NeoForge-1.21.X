package net.corstagamingmods.mystictools.datagen.recipes;

import net.corstagamingmods.mystictools.datagen.recipes.builders.CatalystReplicationRecipeBuilder;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CatalystReplicatorRecipeProvider extends RecipeProvider {

    public CatalystReplicatorRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // 1. Netherite Upgrade Smithing Template (7 Netherite Ingots + 1 Netherrack + 500 mB Lava)
        CatalystReplicationRecipeBuilder.replicate(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
                .requires(Items.NETHERITE_INGOT, 7)
                .requires(Items.NETHERRACK)
                .fluid(Fluids.LAVA, 500)
                .energy(25000)
                .time(100)
                .unlockedBy("has_netherite_template", has(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE))
                .save(output, "netherite_upgrade_smithing_template");

        // 2. All 16 Vanilla Armor Trim Smithing Templates (7 Diamonds + 1 Base Block + 250 mB Water)
        record TrimEntry(String name, Item template, Item baseBlock) {}
        List<TrimEntry> trims = List.of(
                new TrimEntry("coast_armor_trim", Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, Items.COBBLESTONE),
                new TrimEntry("dune_armor_trim", Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.SANDSTONE),
                new TrimEntry("eye_armor_trim", Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.END_STONE),
                new TrimEntry("host_armor_trim", Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, Items.TERRACOTTA),
                new TrimEntry("raiser_armor_trim", Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE, Items.TERRACOTTA),
                new TrimEntry("rib_armor_trim", Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE, Items.NETHERRACK),
                new TrimEntry("sentry_armor_trim", Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE, Items.COBBLESTONE),
                new TrimEntry("shaper_armor_trim", Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE, Items.TERRACOTTA),
                new TrimEntry("silence_armor_trim", Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.COBBLED_DEEPSLATE),
                new TrimEntry("snout_armor_trim", Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, Items.BLACKSTONE),
                new TrimEntry("spire_armor_trim", Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.PURPUR_BLOCK),
                new TrimEntry("tide_armor_trim", Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.PRISMARINE),
                new TrimEntry("vex_armor_trim", Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE, Items.COBBLESTONE),
                new TrimEntry("ward_armor_trim", Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE, Items.COBBLED_DEEPSLATE),
                new TrimEntry("wayfinder_armor_trim", Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE, Items.TERRACOTTA),
                new TrimEntry("wild_armor_trim", Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE, Items.MOSSY_COBBLESTONE)
        );

        for (TrimEntry trim : trims) {
            CatalystReplicationRecipeBuilder.replicate(trim.template())
                    .requires(Items.DIAMOND, 7)
                    .requires(trim.baseBlock())
                    .fluid(Fluids.WATER, 250)
                    .energy(15000)
                    .time(80)
                    .unlockedBy("has_" + trim.name(), has(trim.template()))
                    .save(output, trim.name());
        }

        // 3. Add your custom Mystic Tools Catalyst Replicator recipes below!
        // Example (without fluid):
        // CatalystReplicationRecipeBuilder.replicate(ItemsRegister.MYSTIC_TEMPLATE.get())
        //         .requires(ItemsRegister.MYSTIC_INGOT.get(), 4)
        //         .energy(50000)
        //         .time(120)
        //         .unlockedBy("has_mystic_template", has(ItemsRegister.MYSTIC_TEMPLATE.get()))
        //         .save(output, "mystic_template");

         CatalystReplicationRecipeBuilder.replicate(ItemsRegister.RED_STEEL_TEMPLATE.get())
                 .requires(ItemsRegister.RED_COAL_DUST.get(), 7)
                 .requires(Items.NETHERITE_INGOT, 7)
                 .energy(50000)
                 .time(120)
                 .unlockedBy("has_red_steel_template", has(ItemsRegister.RED_STEEL_TEMPLATE.get()))
                 .save(output, "red_steel_template");

        // Lava Replication: Lava Bucket in CORE + 4x Netherrack -> 1000 mB Lava
        CatalystReplicationRecipeBuilder.replicateFluid(Items.LAVA_BUCKET, Fluids.LAVA, 1000)
                .requires(Items.NETHERRACK, 4)
                .energy(20000)
                .time(100)
                .unlockedBy("has_lava_bucket", has(Items.LAVA_BUCKET))
                .save(output, "lava_from_netherrack");

        // Lava Replication (Stone Tag): Lava Bucket in CORE + 8x #minecraft:stone_crafting_materials -> 1000 mB Lava
        CatalystReplicationRecipeBuilder.replicateFluid(Items.LAVA_BUCKET, Fluids.LAVA, 1000)
                .requires(net.minecraft.tags.ItemTags.STONE_CRAFTING_MATERIALS, 8)
                .energy(30000)
                .time(140)
                .unlockedBy("has_lava_bucket", has(Items.LAVA_BUCKET))
                .save(output, "lava_from_stone");

        // Water Replication: Water Bucket in CORE + 0 items -> 1000 mB Water (power only!)
        CatalystReplicationRecipeBuilder.replicateFluid(Items.WATER_BUCKET, Fluids.WATER, 1000)
                .energy(2000)
                .time(40)
                .unlockedBy("has_water_bucket", has(Items.WATER_BUCKET))
                .save(output, "water_from_power");
    }
}
