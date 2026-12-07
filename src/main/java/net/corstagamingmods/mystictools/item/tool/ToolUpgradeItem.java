package net.corstagamingmods.mystictools.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class ToolUpgradeItem extends Item {

    public enum ToolModuleType {
        // Universal Tool & Weapon Modules
        OVERCLOCK_EFFICIENCY("overclock_efficiency", "Overclock & Efficiency", 1, true,
                "Boosts mining speed, attack speed, & ranged draw speed"),
        SHARPNESS_POWER("sharpness_power", "Damage & Power Amplifier", 1, true,
                "Increases melee, smash, & projectile damage via FE"),

        // Harvesting & Utility Modules
        AREA_EXCAVATION("area_excavation", "Area Excavation (3x3 - 7x7)", 1, false,
                "Toggles 1x1, 3x3, 5x5, & 7x7 block breaking/tilling/shearing"),
        VEIN_TIMBER("vein_timber", "Vein-Miner & Timber", 1, false,
                "Sneak-mine to harvest entire ore veins or trees at once"),
        SMELT_FORTUNE("smelt_fortune", "Auto-Smelt & Fortune/Silk", 2, false,
                "Toggleable Auto-Smelt + Fortune V or Silk Touch"),
        MAGNET_VOID("magnet_void", "Magnet & Void Filter", 1, false,
                "Teleports mined drops into inventory & voids junk blocks"),

        // Combat & Ranged Modules
        CLEAVE_LOOTING("cleave_looting", "Arcane Cleave & Looting", 2, false,
                "Wide AoE melee shockwave + Looting V + XP siphon"),
        THUNDER_RIPTIDE("thunder_riptide", "Thunderbolt & Riptide", 2, false,
                "Calls lightning on hit & empowers Mace slam / Trident dash"),
        INFINITY_VOLLEY("infinity_volley", "Infinity & Multi-Volley", 2, false,
                "FE-powered infinite arrows, Tri-Shot spread, & Piercing");

        public final String id;
        public final String displayName;
        public final int minTier;
        public final boolean stackable;
        public final String description;

        ToolModuleType(String id, String displayName, int minTier, boolean stackable, String description) {
            this.id = id;
            this.displayName = displayName;
            this.minTier = minTier;
            this.stackable = stackable;
            this.description = description;
        }
    }

    private final ToolModuleType moduleType;

    public ToolUpgradeItem(ToolModuleType moduleType, Properties properties) {
        super(properties.stacksTo(16));
        this.moduleType = moduleType;
    }

    public ToolModuleType getModuleType() {
        return moduleType;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.literal(moduleType.description).withStyle(ChatFormatting.GRAY));
        String tierText = switch (moduleType.minTier) {
            case 2 -> "Mystic Steel+";
            case 3 -> "Mythic+";
            case 4 -> "Celestial Only";
            default -> "Red-Steel+ (All Tiers)";
        };
        tooltip.add(Component.literal("Min Tier: " + tierText + (moduleType.stackable ? "  |  Stackable" : ""))
                .withStyle(ChatFormatting.AQUA));
    }
}
