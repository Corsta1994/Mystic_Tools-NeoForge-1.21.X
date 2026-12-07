package net.corstagamingmods.mystictools.item.custom;

import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Implemented by modular Mystic Tools Armor & Tools so they automatically appear
 * with module slots and toggle/value settings inside MysticGearConfigScreen.
 */
public interface IMysticConfigurableItem {

    record ConfigOption(String key, String label, boolean defaultEnabled) {}

    default int getModuleSlotCount(ItemStack stack) {
        return 0;
    }

    default List<ConfigOption> getConfigOptions(ItemStack stack) {
        return List.of();
    }
}
