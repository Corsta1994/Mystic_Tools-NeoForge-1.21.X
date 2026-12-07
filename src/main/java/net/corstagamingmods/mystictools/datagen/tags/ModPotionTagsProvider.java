package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModPotionTagsProvider extends TagsProvider<Potion> {

    public ModPotionTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper
    ) {
        super(output, Registries.POTION, lookupProvider, MysticTools.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // Example utility potions allowed to fire infinitely by default
        this.tag(ModTags.Potions.INFINITE_POTIONS_WHITELIST)
                .add(Potions.NIGHT_VISION.getKey())
                .add(Potions.LONG_NIGHT_VISION.getKey())
                .add(Potions.WATER_BREATHING.getKey())
                .add(Potions.LONG_WATER_BREATHING.getKey());

        // Example high-impact combat potions always consumed by default
        this.tag(ModTags.Potions.INFINITE_POTIONS_BLACKLIST)
                .add(Potions.HARMING.getKey())
                .add(Potions.STRONG_HARMING.getKey())
                .add(Potions.HEALING.getKey())
                .add(Potions.STRONG_HEALING.getKey());
    }
}
