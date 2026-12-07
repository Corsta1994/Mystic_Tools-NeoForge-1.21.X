package net.corstagamingmods.mystictools.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ModClientConfig {
    public static final ModConfigSpec CLIENT_SPEC;

    public static final ModConfigSpec.BooleanValue WRENCH_SCROLL_WHEEL_SWITCH;
    public static final ModConfigSpec.BooleanValue WRENCH_AIR_RIGHT_CLICK_SWITCH;
    public static final ModConfigSpec.BooleanValue RENDER_CRYSTAL_BEAMS;
    public static final ModConfigSpec.IntValue CRYSTAL_HUD_X;
    public static final ModConfigSpec.IntValue CRYSTAL_HUD_Y;
    public static final ModConfigSpec.DoubleValue WRENCH_HUD_X_RATIO;
    public static final ModConfigSpec.DoubleValue WRENCH_HUD_Y_RATIO;
    public static ModConfigSpec.IntValue WRENCH_HUD_X;
    public static ModConfigSpec.IntValue WRENCH_HUD_Y;
    public static ModConfigSpec.IntValue SOUND_LINKER_HUD_X;
    public static ModConfigSpec.IntValue SOUND_LINKER_HUD_Y;

    public static ModConfigSpec.BooleanValue SHOW_ENERGY_SHIELD;
    public static ModConfigSpec.IntValue SHIELD_HIT_VOLUME;
    public static ModConfigSpec.IntValue ARMOR_HUD_X;
    public static ModConfigSpec.IntValue ARMOR_HUD_Y;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push("shield_options");
        SHOW_ENERGY_SHIELD = builder
                .comment("Enables the shield rendering or not")
                        .define("showShield", true);
        SHIELD_HIT_VOLUME = builder
                .comment("Enables the shield rendering or not")
                .defineInRange("shieldVolume", 100, 0,100);
        ARMOR_HUD_X = builder
                .comment("Default X coordinate for the Armor & Shield HUD")
                .defineInRange("armorHudX", 10, 0, 4096);
        ARMOR_HUD_Y = builder
                .comment("Default Y coordinate for the Armor & Shield HUD")
                .defineInRange("armorHudY", 120, 0, 4096);
        builder.pop();
        builder.push("wrench");
        WRENCH_SCROLL_WHEEL_SWITCH = builder
                .comment("Allow switching Mystic Wrench modes by holding Shift and scrolling the mouse wheel")
                .define("scrollWheelSwitch", true);

        WRENCH_AIR_RIGHT_CLICK_SWITCH = builder
                .comment("Allow switching Mystic Wrench modes by holding Shift and right-clicking in the air")
                .define("airRightClickSwitch", true);
        builder.pop();

        builder.push("visuals");
        RENDER_CRYSTAL_BEAMS = builder
                .comment("Render visible energy beams in-world when Wireless or I/O Crystals are actively transferring power")
                .define("renderCrystalBeams", true);
        builder.pop();

        builder.push("hud_positions");
        CRYSTAL_HUD_X = builder
                .comment("X position of the Bound Crystal Link HUD overlay")
                .defineInRange("crystalHudX", 10, 0, 4096);
        CRYSTAL_HUD_Y = builder
                .comment("Y position of the Bound Crystal Link HUD overlay")
                .defineInRange("crystalHudY", 10, 0, 4096);
        WRENCH_HUD_X_RATIO = builder
                .comment("Horizontal screen position ratio (0.0 = left, 0.5 = center, 1.0 = right)")
                .defineInRange("wrenchHudXRatio", 0.5, 0.0, 1.0);
        WRENCH_HUD_Y_RATIO = builder
                .comment("Vertical screen position ratio (0.0 = top, 1.0 = bottom)")
                .defineInRange("wrenchHudYRatio", 0.02, 0.0, 1.0);
        WRENCH_HUD_X = builder.defineInRange("wrenchHudX", 180, 0, 4096);
        WRENCH_HUD_Y = builder.defineInRange("wrenchHudY", 10, 0, 4096);
        SOUND_LINKER_HUD_X = builder
                .comment("Default X coordinate for the Sound Linker Now Playing HUD")
                .defineInRange("soundLinkerHudX", 8, 0, 4096);
        SOUND_LINKER_HUD_Y = builder
                .comment("Default Y coordinate for the Sound Linker Now Playing HUD")
                .defineInRange("soundLinkerHudY", 64, 0, 4096);


        builder.pop();

        CLIENT_SPEC = builder.build();
    }
}
