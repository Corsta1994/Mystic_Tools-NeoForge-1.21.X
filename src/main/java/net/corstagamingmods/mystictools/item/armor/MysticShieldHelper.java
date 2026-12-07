package net.corstagamingmods.mystictools.item.armor;

import net.corstagamingmods.mystictools.network.payloads.ShieldSyncPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MysticShieldHelper {

    // =========================================================================
    // EASY-TO-ADJUST SHIELD TUNING PARAMETERS (Edit these numbers anytime!)
    // =========================================================================
    public static float BASE_SHIELD_RED_STEEL = 0.0F;
    public static float BASE_SHIELD_MYSTIC_STEEL = 10.0F;   // 5 hearts of shield per piece (20 full set)
    public static float BASE_SHIELD_MYTHIC_MYSTIC = 25.0F;  // 12.5 hearts per piece (50 full set)
    public static float BASE_SHIELD_CELESTIAL = 60.0F;      // 30 hearts per piece (120 full set)

    public static float SHIELD_BONUS_PER_CAPACITY_MODULE = 15.0F;
    public static float BASE_RECHARGE_PER_SECOND = 2.0F;
    public static float RECHARGE_BONUS_PER_MODULE = 2.5F;
    public static int BASE_RECHARGE_DELAY_TICKS = 60;       // 3.0 seconds after taking a hit
    public static int DELAY_REDUCTION_PER_MODULE = 8;       // -0.4 seconds per Recharge Module (min 10 ticks)
    public static long FE_COST_PER_SHIELD_POINT = 250L;     // FE consumed to regenerate 1.0 shield point
    public static long CELESTIAL_FE_PER_DAMAGE = 5_000L;    // FE consumed per 1.0 damage absorbed by Celestial invulnerability
    // =========================================================================

    public static class ServerShieldState {
        public float currentShield = 0.0F;
        public float maxShield = 0.0F;
        public float rechargePerSec = 0.0F;
        public long lastHitGameTime = -1000L;
        public int hitFlashTicks = 0;
    }

    private static final Map<UUID, ServerShieldState> SERVER_STATES = new HashMap<>();

    // Client-side synced values for HUD & 3D Body Shield Renderer
    public static float clientCurrentShield = 0.0F;
    public static float clientMaxShield = 0.0F;
    public static float clientRechargePerSec = 0.0F;
    public static int clientHitFlashTicks = 0;

    public static void updateClientShield(float cur, float max, float rate, int flash) {
        clientCurrentShield = cur;
        clientMaxShield = max;
        clientRechargePerSec = rate;
        clientHitFlashTicks = flash;
    }

    public static ServerShieldState getServerState(Player player) {
        return SERVER_STATES.computeIfAbsent(player.getUUID(), id -> new ServerShieldState());
    }

    public static void tickPlayerShield(ServerPlayer player) {
        float totalMax = 0.0F;
        int capModules = 0;
        int rechargeModules = 0;
        int poweredPieces = 0;

        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack s = player.getItemBySlot(slot);
            if (s.getItem() instanceof MysticArmorItem armor && MysticArmorItem.hasPower(s)) {
                poweredPieces++;
                totalMax += switch (armor.getTier()) {
                    case 4 -> BASE_SHIELD_CELESTIAL;
                    case 3 -> BASE_SHIELD_MYTHIC_MYSTIC;
                    case 2 -> BASE_SHIELD_MYSTIC_STEEL;
                    default -> BASE_SHIELD_RED_STEEL;
                };
                capModules += MysticArmorItem.countInstalledModule(s, ArmorUpgradeItem.ModuleType.SHIELD_CAPACITY);
                rechargeModules += MysticArmorItem.countInstalledModule(s, ArmorUpgradeItem.ModuleType.SHIELD_RECHARGE);
            }
        }

        totalMax += capModules * SHIELD_BONUS_PER_CAPACITY_MODULE;
        float rechargeRate = (poweredPieces > 0 && totalMax > 0.0F)
                ? (BASE_RECHARGE_PER_SECOND + rechargeModules * RECHARGE_BONUS_PER_MODULE)
                : 0.0F;

        ServerShieldState state = getServerState(player);
        state.maxShield = totalMax;
        state.rechargePerSec = rechargeRate;
        if (state.currentShield > totalMax) {
            state.currentShield = totalMax;
        }
        if (state.hitFlashTicks > 0) {
            state.hitFlashTicks--;
        }

        int delayTicks = Math.max(10, BASE_RECHARGE_DELAY_TICKS - rechargeModules * DELAY_REDUCTION_PER_MODULE);
        long now = player.level().getGameTime();
        if (totalMax > 0.0F && state.currentShield < totalMax && (now - state.lastHitGameTime) >= delayTicks) {
            float gain = rechargeRate / 20.0F;
            long feNeeded = Math.max(1L, Math.round(gain * FE_COST_PER_SHIELD_POINT));
            if (drainArmorEnergy(player, feNeeded)) {
                state.currentShield = Math.min(totalMax, state.currentShield + gain);
            }
        }

        if (player.tickCount % 5 == 0 || state.hitFlashTicks > 0) {
            PacketDistributor.sendToPlayer(player,
                    new ShieldSyncPayload(state.currentShield, state.maxShield, state.rechargePerSec, state.hitFlashTicks));
        }
    }

    public static boolean drainArmorEnergy(Player player, long amount) {
        if (amount <= 0L) return true;
        long totalAvailable = 0L;
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        for (EquipmentSlot slot : slots) {
            ItemStack s = player.getItemBySlot(slot);
            if (s.getItem() instanceof MysticArmorItem) {
                totalAvailable += MysticArmorItem.getStoredEnergy(s);
            }
        }
        if (totalAvailable < amount) return false;

        long remaining = amount;
        for (EquipmentSlot slot : slots) {
            if (remaining <= 0L) break;
            ItemStack s = player.getItemBySlot(slot);
            if (s.getItem() instanceof MysticArmorItem) {
                long have = MysticArmorItem.getStoredEnergy(s);
                long take = Math.min(have, remaining);
                if (take > 0L) {
                    MysticArmorItem.consumeEnergy(s, take);
                    remaining -= take;
                }
            }
        }
        return true;
    }

    public static boolean hasFullPoweredCelestial(Player player) {
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack s = player.getItemBySlot(slot);
            if (!(s.getItem() instanceof MysticArmorItem armor) || armor.getTier() < 4 || !MysticArmorItem.hasPower(s)) {
                return false;
            }
        }
        return true;
    }
}
