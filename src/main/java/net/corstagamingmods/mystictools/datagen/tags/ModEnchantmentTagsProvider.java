package net.corstagamingmods.mystictools.datagen.tags;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.event.ModEnchantmentEvents;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EnchantmentTagsProvider;
import net.minecraft.tags.EnchantmentTags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModEnchantmentTagsProvider extends EnchantmentTagsProvider {

    public ModEnchantmentTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper
    ) {
        super(output, lookupProvider, MysticTools.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // 1. Enchanting Table
        this.tag(EnchantmentTags.IN_ENCHANTING_TABLE)
                .add(ModEnchantmentEvents.XP_ENCHANTMENT);

        // 2. Loot Chests & Fishing (Dungeons, Strongholds, End Cities, Ancient Cities, Fishing, etc.)
        this.tag(EnchantmentTags.ON_RANDOM_LOOT)
                .add(ModEnchantmentEvents.XP_ENCHANTMENT);

        // 3. Librarian Villager Trades
        this.tag(EnchantmentTags.TRADEABLE)
                .add(ModEnchantmentEvents.XP_ENCHANTMENT);

        // 4. Mob Spawn Equipment (allows Zombies/Skeletons to spawn with this enchant)
        this.tag(EnchantmentTags.ON_MOB_SPAWN_EQUIPMENT)
                .add(ModEnchantmentEvents.XP_ENCHANTMENT);
    }
}
