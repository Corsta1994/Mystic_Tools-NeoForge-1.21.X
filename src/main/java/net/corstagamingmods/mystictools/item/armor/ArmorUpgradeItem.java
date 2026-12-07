package net.corstagamingmods.mystictools.item.armor;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ArmorUpgradeItem extends Item {

    public enum ModuleType {
        // Universal Modules (Fit Any Armor Piece)
        ENERGY_CAPACITY("energy_capacity", "Energy Capacity", null, 1, true,
                "Multiplies piece max FE capacity & wireless charge speed"),
        SHIELD_CAPACITY("shield_capacity", "Shield Strength", null, 1, true,
                "Increases maximum Energy Shield capacity"),
        SHIELD_RECHARGE("shield_recharge", "Shield Recharge", null, 1, true,
                "Boosts Energy Shield recharge rate & reduces recharge delay"),
        SOLAR_KINETIC("solar_kinetic", "Solar & Kinetic Charger", null, 1, false,
                "Passively generates FE from sunlight & movement"),

        // Helmet Modules
        OPTICS_ABYSSAL("optics_abyssal", "Abyssal & Night Optics", EquipmentSlot.HEAD, 1, false,
                "Night Vision, Infinite Air, & Aqua Affinity"),
        PURIFICATION_VITALITY("purification_vitality", "Purification & Vitality", EquipmentSlot.HEAD, 2, false,
                "Clears Wither/Poison/Blindness & grants Regeneration"),
        AUTO_FEED("auto_feed", "Auto-Feed & Saturation", EquipmentSlot.HEAD, 1, false,
                "Automatically restores hunger & grants Saturation using FE"),

        // Chestplate Modules
        ELYTRA_JET_BOOST("elytra_jet_boost", "Elytra & FE Jet-Boost", EquipmentSlot.CHEST, 1, false,
                "Enables Elytra flight + hold Shift while gliding for FE rocket boost"),
        CREATIVE_FLIGHT("creative_flight", "Creative Flight", EquipmentSlot.CHEST, 3, false,
                "True creative flight with speed & inertia brake controls"),
        THERMAL_WITHER_CORE("thermal_wither_core", "Thermal & Wither Core", EquipmentSlot.CHEST, 1, false,
                "Fire, Lava, Freeze, & Wither immunity"),
        MAGNETISM_FORTUNE("magnetism_fortune", "Magnetism & Fortune Aura", EquipmentSlot.CHEST, 2, false,
                "Pulls nearby items/XP & grants Luck"),
        CELESTIAL_PHASE("celestial_phase", "Celestial Phase Drive", EquipmentSlot.CHEST, 4, false,
                "Phase through solid blocks with spectator vision (Tier 4 Celestial)"),

        // Leggings Modules
        KINETIC_STRIDE("kinetic_stride", "Kinetic Stride & Step", EquipmentSlot.LEGS, 1, false,
                "Adjustable movement speed boost & 1-block Step Assist"),
        COMBAT_POWER("combat_power", "Combat Power", EquipmentSlot.LEGS, 2, false,
                "Grants Strength bonus scaled to armor tier"),

        // Boots Modules
        SHOCK_ABSORBER("shock_absorber", "Shock Absorber & High Jump", EquipmentSlot.FEET, 1, false,
                "100% Fall Damage immunity & adjustable High Jump"),
        ELEMENTAL_STRIDER("elemental_strider", "Elemental Strider", EquipmentSlot.FEET, 1, false,
                "Walk on Water & Lava + Hot Floor immunity");

        public final String id;
        public final String displayName;
        public final @Nullable EquipmentSlot requiredSlot;
        public final int minTier;
        public final boolean stackable;
        public final String description;

        ModuleType(String id, String displayName, @Nullable EquipmentSlot requiredSlot,
                   int minTier, boolean stackable, String description) {
            this.id = id;
            this.displayName = displayName;
            this.requiredSlot = requiredSlot;
            this.minTier = minTier;
            this.stackable = stackable;
            this.description = description;
        }
    }

    private final ModuleType moduleType;

    public ArmorUpgradeItem(ModuleType moduleType, Properties properties) {
        super(properties.stacksTo(16));
        this.moduleType = moduleType;
    }

    public ModuleType getModuleType() {
        return moduleType;
    }

    public boolean canInstallInto(MysticArmorItem armor) {
        if (armor.getTier() < moduleType.minTier) return false;
        return moduleType.requiredSlot == null || moduleType.requiredSlot == armor.getEquipmentSlot();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.literal(moduleType.description).withStyle(ChatFormatting.GRAY));
        String slotText = moduleType.requiredSlot == null ? "Any Armor Piece" : switch (moduleType.requiredSlot) {
            case HEAD -> "Helmet Only";
            case CHEST -> "Chestplate Only";
            case LEGS -> "Leggings Only";
            case FEET -> "Boots Only";
            default -> "Armor";
        };
        String tierText = switch (moduleType.minTier) {
            case 2 -> "Mystic Steel+";
            case 3 -> "Mythic Mystic+";
            case 4 -> "Celestial Only";
            default -> "Red-Steel+ (All Tiers)";
        };
        tooltip.add(Component.literal("Slot: " + slotText + "  |  Min Tier: " + tierText)
                .withStyle(ChatFormatting.AQUA));
        if (moduleType.stackable) {
            tooltip.add(Component.literal("Stackable in multiple slots").withStyle(ChatFormatting.GREEN));
        }
    }
}
