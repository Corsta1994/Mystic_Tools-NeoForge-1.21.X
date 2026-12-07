package net.corstagamingmods.mystictools.compat.curios;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.item.curios.CelestialFlightCharmItem;
import net.corstagamingmods.mystictools.item.curios.DragonsWrathAmuletItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

import java.util.List;

public class CuriosSetBonusHandler {
    private static final ResourceLocation SET_DAMAGE_ID =
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_curio_set_damage");
    private static final ResourceLocation SET_LUCK_ID =
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_curio_set_luck");
    private static final ResourceLocation ASCENDED_SPEED_ID =
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "ascended_curio_set_speed");

    // --- Synced Set Bonus Toggles (Shared Across Celestial Flight Charm & Dragon's Wrath Amulet) ---
    public static boolean isSetSpeedEnabled(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return true;
        CompoundTag tag = data.copyTag();
        return !tag.contains("SetSpeedEnabled") || tag.getBoolean("SetSpeedEnabled");
    }

    public static boolean isSetEffectsEnabled(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return true;
        CompoundTag tag = data.copyTag();
        return !tag.contains("SetEffectsEnabled") || tag.getBoolean("SetEffectsEnabled");
    }

    public static void setSetSpeedEnabled(ItemStack stack, boolean enabled) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = data != null ? data.copyTag() : new CompoundTag();
        tag.putBoolean("SetSpeedEnabled", enabled);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static void setSetEffectsEnabled(ItemStack stack, boolean enabled) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = data != null ? data.copyTag() : new CompoundTag();
        tag.putBoolean("SetEffectsEnabled", enabled);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static void syncSetTogglesAcrossPlayer(Player player, boolean speedEnabled, boolean effectsEnabled) {
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            if (CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM != null) {
                inv.findFirstCurio(CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get()).map(SlotResult::stack).ifPresent(s -> {
                    setSetSpeedEnabled(s, speedEnabled);
                    setSetEffectsEnabled(s, effectsEnabled);
                });
            }
            if (CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET != null) {
                inv.findFirstCurio(CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get()).map(SlotResult::stack).ifPresent(s -> {
                    setSetSpeedEnabled(s, speedEnabled);
                    setSetEffectsEnabled(s, effectsEnabled);
                });
            }
        });
        for (ItemStack handStack : List.of(player.getMainHandItem(), player.getOffhandItem())) {
            if (handStack.getItem() instanceof CelestialFlightCharmItem || handStack.getItem() instanceof DragonsWrathAmuletItem) {
                setSetSpeedEnabled(handStack, speedEnabled);
                setSetEffectsEnabled(handStack, effectsEnabled);
            }
        }
    }

    public static boolean isPlayerSetSpeedEnabled(Player player) {
        return CuriosApi.getCuriosInventory(player).map(inv -> {
            if (CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM != null) {
                var charm = inv.findFirstCurio(CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get()).map(SlotResult::stack);
                if (charm.isPresent()) return isSetSpeedEnabled(charm.get());
            }
            if (CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET != null) {
                var amulet = inv.findFirstCurio(CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get()).map(SlotResult::stack);
                if (amulet.isPresent()) return isSetSpeedEnabled(amulet.get());
            }
            return true;
        }).orElse(true);
    }

    public static boolean isPlayerSetEffectsEnabled(Player player) {
        return CuriosApi.getCuriosInventory(player).map(inv -> {
            if (CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM != null) {
                var charm = inv.findFirstCurio(CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get()).map(SlotResult::stack);
                if (charm.isPresent()) return isSetEffectsEnabled(charm.get());
            }
            if (CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET != null) {
                var amulet = inv.findFirstCurio(CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get()).map(SlotResult::stack);
                if (amulet.isPresent()) return isSetEffectsEnabled(amulet.get());
            }
            return true;
        }).orElse(true);
    }

    /** True if wearing Belt + Cloak + (Vitality Necklace OR Dragon's Wrath Amulet) + (Flight Ring OR Celestial Flight Charm) */
    public static boolean hasFullMysticSet(LivingEntity entity) {
        if (!CuriosAndUtilityConfig.ENABLE_CURIO_SET_BONUS.get()) {
            return false;
        }
        return CuriosApi.getCuriosInventory(entity).map(inv -> {
            boolean hasBelt = CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT != null
                    && inv.isEquipped(CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT.get());
            boolean hasCloak = CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK != null
                    && inv.isEquipped(CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK.get());

            boolean hasNecklace = (CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE != null
                    && inv.isEquipped(CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE.get()))
                    || (CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET != null
                    && inv.isEquipped(CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get()));

            boolean hasFlight = (CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING != null
                    && inv.isEquipped(CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING.get()))
                    || (CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM != null
                    && inv.isEquipped(CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get()));

            return hasBelt && hasCloak && hasNecklace && hasFlight;
        }).orElse(false);
    }

    /** True if wearing Belt + Cloak + Dragon's Wrath Amulet + Celestial Flight Charm */
    public static boolean hasAscendedSet(LivingEntity entity) {
        if (!CuriosAndUtilityConfig.ENABLE_CURIO_SET_BONUS.get()) {
            return false;
        }
        return CuriosApi.getCuriosInventory(entity).map(inv ->
                CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT != null
                        && inv.isEquipped(CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT.get())
                        && CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK != null
                        && inv.isEquipped(CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK.get())
                        && CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET != null
                        && inv.isEquipped(CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get())
                        && CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM != null
                        && inv.isEquipped(CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get())
        ).orElse(false);
    }

    @net.neoforged.bus.api.SubscribeEvent
    public static void onPlayerLogout(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) {
        Player player = event.getEntity();
        if (!player.level().isClientSide() && player.getHealth() > 20.0F) {
            player.getPersistentData().putFloat("MysticSavedHealth", player.getHealth());
        }
    }

    @net.neoforged.bus.api.SubscribeEvent
    public static void onPlayerLogin(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (!player.level().isClientSide() && player.getPersistentData().contains("MysticSavedHealth")) {
            player.getPersistentData().putInt("MysticRestoreHealthTicks", 3);
        }
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) {
            return;
        }

        // Restore saved bonus health 3 ticks after login once Curios has re-applied MAX_HEALTH attributes
        var pData = player.getPersistentData();
        if (pData.contains("MysticRestoreHealthTicks")) {
            int ticksLeft = pData.getInt("MysticRestoreHealthTicks") - 1;
            if (ticksLeft <= 0) {
                float savedHp = pData.getFloat("MysticSavedHealth");
                if (savedHp > player.getHealth()) {
                    player.setHealth(Math.min(player.getMaxHealth(), savedHp));
                }
                pData.remove("MysticRestoreHealthTicks");
                pData.remove("MysticSavedHealth");
            } else {
                pData.putInt("MysticRestoreHealthTicks", ticksLeft);
            }
        }

        if (player.tickCount % 10 != 0) {
            return;
        }


        boolean fullSet = hasFullMysticSet(player);
        boolean ascendedSet = hasAscendedSet(player);
        boolean applyEffects = fullSet && isPlayerSetEffectsEnabled(player);
        boolean applyAscendedSpeed = ascendedSet && isPlayerSetSpeedEnabled(player);

        double dmgBonus = CuriosAndUtilityConfig.SET_BONUS_ATTACK_DAMAGE.get() + (ascendedSet ? 0.15D : 0.0D);
        double luckBonus = ascendedSet ? 4.0D : 2.0D;

        updateModifier(player.getAttribute(Attributes.ATTACK_DAMAGE), SET_DAMAGE_ID,
                dmgBonus, AttributeModifier.Operation.ADD_MULTIPLIED_BASE, applyEffects);
        updateModifier(player.getAttribute(Attributes.LUCK), SET_LUCK_ID,
                luckBonus, AttributeModifier.Operation.ADD_VALUE, applyEffects);
        updateModifier(player.getAttribute(Attributes.MOVEMENT_SPEED), ASCENDED_SPEED_ID,
                0.20D, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, applyAscendedSpeed);
    }

    private static void updateModifier(
            AttributeInstance instance,
            ResourceLocation id,
            double amount,
            AttributeModifier.Operation operation,
            boolean active
    ) {
        if (instance == null) {
            return;
        }
        boolean hasModifier = instance.hasModifier(id);
        if (active && amount > 0 && !hasModifier) {
            instance.addTransientModifier(new AttributeModifier(id, amount, operation));
        } else if ((!active || amount <= 0) && hasModifier) {
            instance.removeModifier(id);
        }
    }
}