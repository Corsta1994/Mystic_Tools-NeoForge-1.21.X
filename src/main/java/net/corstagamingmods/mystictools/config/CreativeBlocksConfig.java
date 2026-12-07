package net.corstagamingmods.mystictools.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CreativeBlocksConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue ALLOW_WRENCH_PICKUP;
    public static final ModConfigSpec.BooleanValue ALLOW_CHANGE_STORED_TYPE;
    public static final ModConfigSpec.BooleanValue ALLOW_NBT_ITEMS;
    public static final ModConfigSpec.BooleanValue ENFORCE_BLACKLIST_TAGS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("creative_drawer_and_tank");
        ALLOW_WRENCH_PICKUP = builder
                .comment("Allow players to pick up Creative Drawers & Creative Fluid Tanks using the Mystic Wrench")
                .define("allowWrenchPickup", true);
        ALLOW_CHANGE_STORED_TYPE = builder
                .comment("Allow players to set, swap, or clear the stored item/fluid in Creative Drawers & Tanks")
                .define("allowChangeStoredType", true);
        ALLOW_NBT_ITEMS = builder
                .comment("Allow items with custom NBT/DataComponents (like backpacks or filled cells) in Creative Drawers unless whitelisted via #mystictools:creative_drawer_nbt_whitelist")
                .define("allowNbtItems", false);
        ENFORCE_BLACKLIST_TAGS = builder
                .comment("Enforce #mystictools:creative_drawer_blacklist and #mystictools:creative_tank_blacklist tags")
                .define("enforceBlacklistTags", true);
        builder.pop();

        SPEC = builder.build();
    }
}
