package net.corstagamingmods.mystictools.event;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.armor.ArmorUpgradeItem.ModuleType;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.item.armor.MysticShieldHelper;
import net.corstagamingmods.mystictools.network.payloads.ShieldSyncPayload;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class MysticArmorEvents {

    private static final ResourceLocation SPEED_MOD_ID = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "kinetic_stride_speed");
    private static final ResourceLocation STEP_MOD_ID = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "kinetic_stride_step");
    private static final ResourceLocation JUMP_MOD_ID = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "shock_absorber_jump");
    private static final Set<UUID> FLIGHT_GRANTED_PLAYERS = new HashSet<>();

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || !(player instanceof ServerPlayer serverPlayer)) return;

        // 1. Tick Draconic-Style Recharging Energy Shield
        MysticShieldHelper.tickPlayerShield(serverPlayer);

        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack legs = player.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack feet = player.getItemBySlot(EquipmentSlot.FEET);

        // 2. Solar & Kinetic Recharger Module on any piece
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack piece = player.getItemBySlot(slot);
            if (piece.getItem() instanceof MysticArmorItem && MysticArmorItem.hasInstalledModule(piece, ModuleType.SOLAR_KINETIC)) {
                long gen = 0L;
                if (player.level().isDay() && player.level().canSeeSky(player.blockPosition().above())) {
                    gen += 40L;
                }
                if (player.getDeltaMovement().horizontalDistanceSqr() > 0.002) {
                    gen += 25L;
                }
                if (gen > 0L) {
                    MysticArmorItem.setStoredEnergy(piece, MysticArmorItem.getStoredEnergy(piece) + gen);
                }
            }
        }

        // 3. Helmet Effects (Powered > 0 FE)
        if (head.getItem() instanceof MysticArmorItem headArmor && MysticArmorItem.hasPower(head)) {
            // Built-in Celestial Helmet Toggleable Saturation (disabled easily for Spice of Life / food buffs!)
            if (headArmor.getTier() >= 4 && MysticArmorItem.isModuleSettingEnabled(head, "celestial_saturation", true)) {
                if (player.getFoodData().needsFood() || player.getFoodData().getSaturationLevel() < 6.0F) {
                    if (MysticArmorItem.consumeEnergy(head, 20L)) {
                        player.getFoodData().eat(1, 0.8F);
                    }
                }
            }
            // Abyssal & Night Optics Module
            if (MysticArmorItem.hasInstalledModule(head, ModuleType.OPTICS_ABYSSAL)) {
                if (MysticArmorItem.isModuleSettingEnabled(head, "night_vision", true) && MysticArmorItem.consumeEnergy(head, 5L)) {
                    player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, true, false, false));
                }
                if (MysticArmorItem.isModuleSettingEnabled(head, "water_breathing", true) && player.getAirSupply() < player.getMaxAirSupply()) {
                    if (MysticArmorItem.consumeEnergy(head, 10L)) {
                        player.setAirSupply(player.getMaxAirSupply());
                    }
                }
            }
            // Purification & Vitality Module
            if (MysticArmorItem.hasInstalledModule(head, ModuleType.PURIFICATION_VITALITY)
                    && MysticArmorItem.isModuleSettingEnabled(head, "purification", true)) {
                if (player.hasEffect(MobEffects.WITHER)) player.removeEffect(MobEffects.WITHER);
                if (player.hasEffect(MobEffects.POISON)) player.removeEffect(MobEffects.POISON);
                if (player.hasEffect(MobEffects.BLINDNESS)) player.removeEffect(MobEffects.BLINDNESS);
                if (player.hasEffect(MobEffects.DARKNESS)) player.removeEffect(MobEffects.DARKNESS);
                if (player.getHealth() < player.getMaxHealth() && player.tickCount % 20 == 0 && MysticArmorItem.consumeEnergy(head, 80L)) {
                    player.heal(1.5F);
                }
            }
            // Auto-Feed & Saturation Module
            if (MysticArmorItem.hasInstalledModule(head, ModuleType.AUTO_FEED)
                    && MysticArmorItem.isModuleSettingEnabled(head, "auto_feed", true)) {
                if (player.getFoodData().needsFood() && MysticArmorItem.consumeEnergy(head, 40L)) {
                    player.getFoodData().eat(2, 1.0F);
                }
            }
        }

        // 4. Chestplate Effects (Elytra FE Rocket Boost + Creative Flight + Thermal/Wither + Magnetism/Fortune)
        boolean allowCreativeFlight = false;
        if (chest.getItem() instanceof MysticArmorItem chestArmor && MysticArmorItem.hasPower(chest)) {
            // Elytra & FE Jet-Boost: Hold Shift while gliding to fire FE rocket thrust!
            if (MysticArmorItem.hasInstalledModule(chest, ModuleType.ELYTRA_JET_BOOST)
                    && MysticArmorItem.isModuleSettingEnabled(chest, "elytra_enabled", true)) {
                if (player.isFallFlying() && player.isShiftKeyDown()) {
                    int boostPower = Math.max(1, Math.min(3, MysticArmorItem.getModuleSettingInt(chest, "elytra_boost", 2)));
                    long feCost = 120L * boostPower;
                    if (MysticArmorItem.consumeEnergy(chest, feCost)) {
                        Vec3 look = player.getLookAngle();
                        Vec3 vel = player.getDeltaMovement();
                        double targetSpeed = 1.15 + (boostPower * 0.35);
                        Vec3 boosted = vel.add(
                                look.x * 0.14 + (look.x * targetSpeed - vel.x) * 0.35,
                                look.y * 0.14 + (look.y * targetSpeed - vel.y) * 0.35,
                                look.z * 0.14 + (look.z * targetSpeed - vel.z) * 0.35
                        );
                        player.setDeltaMovement(boosted);
                        player.hurtMarked = true;
                        if (player.level() instanceof ServerLevel sl) {
                            sl.sendParticles(ParticleTypes.FIREWORK, player.getX(), player.getY() + 0.4, player.getZ(),
                                    3, 0.15, 0.15, 0.15, 0.04);
                            if (player.tickCount % 6 == 0) {
                                sl.playSound(null, player.blockPosition(), SoundEvents.FIREWORK_ROCKET_LAUNCH,
                                        SoundSource.PLAYERS, 0.45F, 1.25F);
                            }
                        }
                    }
                }
            }
            // Celestial Phase / No-Clip Module (Tier 4 Celestial Only)
            boolean phaseActive = chestArmor.getTier() >= 4
                    && net.corstagamingmods.mystictools.config.ArmorConfig.ENABLE_CELESTIAL_PHASE_MODULE.get()
                    && MysticArmorItem.hasInstalledModule(chest, ModuleType.CELESTIAL_PHASE)
                    && MysticArmorItem.isModuleSettingEnabled(chest, "celestial_phase", false)
                    && (player.getAbilities().flying || !player.onGround())
                    && MysticArmorItem.consumeEnergy(chest, net.corstagamingmods.mystictools.config.ArmorConfig.CELESTIAL_PHASE_FE_PER_TICK.get());

            if (phaseActive) {
                player.noPhysics = true;
                player.fallDistance = 0.0F;
            } else if (!player.isSpectator() && player.noPhysics) {
                player.noPhysics = false;
                // Safely nudge player upward to open air if they disabled Phase while inside solid blocks!
                while (player.isInWall() && player.getY() < player.level().getMaxBuildHeight()) {
                    player.teleportTo(player.getX(), player.getY() + 1.0, player.getZ());
                }
            }


            // Creative Flight Module
            if (MysticArmorItem.hasInstalledModule(chest, ModuleType.CREATIVE_FLIGHT)
                    && MysticArmorItem.isModuleSettingEnabled(chest, "flight_enabled", true)) {
                if (!player.getAbilities().flying || MysticArmorItem.consumeEnergy(chest, 35L)) {
                    allowCreativeFlight = true;
                    int speedLevel = Math.max(1, Math.min(4, MysticArmorItem.getModuleSettingInt(chest, "flight_speed", 1)));
                    float flySpd = 0.05F * speedLevel;
                    if (player.getAbilities().getFlyingSpeed() != flySpd) {
                        player.getAbilities().setFlyingSpeed(flySpd);
                        player.onUpdateAbilities();
                    }
                }
            }


            // Thermal & Wither Core Module
            if (MysticArmorItem.hasInstalledModule(chest, ModuleType.THERMAL_WITHER_CORE)
                    && MysticArmorItem.isModuleSettingEnabled(chest, "thermal_core", true)) {
                if (player.isOnFire()) player.clearFire();
                if (player.hasEffect(MobEffects.WITHER)) player.removeEffect(MobEffects.WITHER);
            }

            // Magnetism & Fortune Aura Module
            if (MysticArmorItem.hasInstalledModule(chest, ModuleType.MAGNETISM_FORTUNE)
                    && MysticArmorItem.isModuleSettingEnabled(chest, "magnet_aura", true)) {
                player.addEffect(new MobEffectInstance(MobEffects.LUCK, 40, 1, true, false, false));
                if (player.tickCount % 4 == 0 && MysticArmorItem.consumeEnergy(chest, 15L)) {
                    AABB box = player.getBoundingBox().inflate(8.0);
                    for (ItemEntity item : player.level().getEntitiesOfClass(ItemEntity.class, box)) {
                        item.playerTouch(player);
                    }
                    for (ExperienceOrb xp : player.level().getEntitiesOfClass(ExperienceOrb.class, box)) {
                        xp.playerTouch(player);
                    }
                }
            }
        }
// Manage Creative Flight state safely without breaking Creative/Spectator players
        if (!player.isCreative() && !player.isSpectator()) {
            if (allowCreativeFlight) {
                if (!player.getAbilities().mayfly) {
                    player.getAbilities().mayfly = true;
                    player.onUpdateAbilities();
                }
                FLIGHT_GRANTED_PLAYERS.add(player.getUUID());
            } else if (FLIGHT_GRANTED_PLAYERS.remove(player.getUUID())) {
                player.getAbilities().mayfly = false;
                player.getAbilities().flying = false;
                player.getAbilities().setFlyingSpeed(0.05F);
                player.onUpdateAbilities();
            }
        }
// 5. Leggings Effects (Kinetic Stride & Step + Combat Power + Mythic Void Rescue)
        var moveAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
        var stepAttr = player.getAttribute(Attributes.STEP_HEIGHT);
        if (moveAttr != null) moveAttr.removeModifier(SPEED_MOD_ID);
        if (stepAttr != null) stepAttr.removeModifier(STEP_MOD_ID);
        if (legs.getItem() instanceof MysticArmorItem legsArmor && MysticArmorItem.hasPower(legs)) {
// Built-in Mythic+ Void Rescue
            if (legsArmor.getTier() >= 3 && player.getY() < player.level().getMinBuildHeight() - 8) {
                if (MysticArmorItem.consumeEnergy(legs, 25_000L)) {
                    player.teleportTo(player.getX(), Math.max(80.0, player.level().getSeaLevel() + 10), player.getZ());
                    player.setDeltaMovement(Vec3.ZERO);
                    player.fallDistance = 0.0F;
                }
            }
            if (MysticArmorItem.hasInstalledModule(legs, ModuleType.KINETIC_STRIDE)) {
                if (MysticArmorItem.isModuleSettingEnabled(legs, "speed_enabled", true) && moveAttr != null) {
                    int spdLvl = Math.max(1, Math.min(5, MysticArmorItem.getModuleSettingInt(legs, "speed_level", 2)));
                    if (MysticArmorItem.consumeEnergy(legs, 5L * spdLvl)) {
                        moveAttr.addTransientModifier(new AttributeModifier(SPEED_MOD_ID, 0.12 * spdLvl, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
                    }
                }
                if (MysticArmorItem.isModuleSettingEnabled(legs, "step_enabled", true) && stepAttr != null) {
                    stepAttr.addTransientModifier(new AttributeModifier(STEP_MOD_ID, 0.5, AttributeModifier.Operation.ADD_VALUE));
                }
            }
            if (MysticArmorItem.hasInstalledModule(legs, ModuleType.COMBAT_POWER)
                    && MysticArmorItem.isModuleSettingEnabled(legs, "combat_power", true)) {
                if (MysticArmorItem.consumeEnergy(legs, 15L)) {
                    int amp = Math.max(0, legsArmor.getTier() - 2);
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, amp, true, false, false));
                }
            }
        }
// 6. Boots Effects (Shock Absorber High Jump + Elemental Strider Water/Lava Walking)
        var jumpAttr = player.getAttribute(Attributes.JUMP_STRENGTH);
        if (jumpAttr != null) jumpAttr.removeModifier(JUMP_MOD_ID);
        if (feet.getItem() instanceof MysticArmorItem && MysticArmorItem.hasPower(feet)) {
            if (MysticArmorItem.hasInstalledModule(feet, ModuleType.SHOCK_ABSORBER)
                    && MysticArmorItem.isModuleSettingEnabled(feet, "high_jump", true) && jumpAttr != null) {
                int jmpLvl = Math.max(0, Math.min(3, MysticArmorItem.getModuleSettingInt(feet, "jump_level", 1)));
                if (jmpLvl > 0) {
                    jumpAttr.addTransientModifier(new AttributeModifier(JUMP_MOD_ID, 0.14 * jmpLvl, AttributeModifier.Operation.ADD_VALUE));
                }
            }
            if (MysticArmorItem.hasInstalledModule(feet, ModuleType.ELEMENTAL_STRIDER)
                    && MysticArmorItem.isModuleSettingEnabled(feet, "liquid_walk", true) && !player.isShiftKeyDown()) {
                BlockPos below = player.blockPosition().below();
                for (BlockPos p : BlockPos.betweenClosed(below.offset(-1, 0, -1), below.offset(1, 0, 1))) {
                    BlockState bs = player.level().getBlockState(p);
                    if (bs.is(Blocks.WATER) && bs.getFluidState().isSource() && MysticArmorItem.consumeEnergy(feet, 10L)) {
                        player.level().setBlockAndUpdate(p, Blocks.FROSTED_ICE.defaultBlockState());
                    } else if (bs.is(Blocks.LAVA) && bs.getFluidState().isSource() && MysticArmorItem.consumeEnergy(feet, 25L)) {
                        player.level().setBlockAndUpdate(p, Blocks.MAGMA_BLOCK.defaultBlockState());
                    }
                }
            }
        }
    }
    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        ItemStack feet = player.getItemBySlot(EquipmentSlot.FEET);
        if (feet.getItem() instanceof MysticArmorItem && MysticArmorItem.hasPower(feet)) {
            if (MysticArmorItem.hasInstalledModule(feet, ModuleType.SHOCK_ABSORBER)
                    && MysticArmorItem.isModuleSettingEnabled(feet, "no_fall", true)) {
                long cost = Math.max(10L, Math.round(event.getDistance() * 15L));
                if (MysticArmorItem.consumeEnergy(feet, cost)) {
                    event.setCanceled(true);
                }
            }
        }
    }
    @SubscribeEvent
    public static void onLivingDamagePre(LivingDamageEvent.Pre event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        float dmg = event.getNewDamage();
        if (dmg <= 0.0F) return;
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack legs = player.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack feet = player.getItemBySlot(EquipmentSlot.FEET);
// Built-in & Module Environmental Immunities
        if (head.getItem() instanceof MysticArmorItem headArmor && MysticArmorItem.hasPower(head)) {
            if (event.getSource().is(DamageTypes.FLY_INTO_WALL) || event.getSource().is(DamageTypes.DROWN)) {
                player.setAirSupply(player.getMaxAirSupply());
                event.setNewDamage(0.0F);
                return;
            }
            if (event.getSource().is(DamageTypes.SONIC_BOOM) && headArmor.getTier() >= 2) {
                dmg *= (headArmor.getTier() >= 3 ? 0.15F : 0.50F);
            }
        }
        if (chest.getItem() instanceof MysticArmorItem && MysticArmorItem.hasPower(chest)
                && MysticArmorItem.hasInstalledModule(chest, ModuleType.THERMAL_WITHER_CORE)
                && MysticArmorItem.isModuleSettingEnabled(chest, "thermal_core", true)) {
            if (event.getSource().is(DamageTypeTags.IS_FIRE) || event.getSource().is(DamageTypes.FREEZE) || event.getSource().is(DamageTypes.WITHER)) {
                player.clearFire();
                event.setNewDamage(0.0F);
                return;
            }
        }
        if (legs.getItem() instanceof MysticArmorItem legsArmor && MysticArmorItem.hasPower(legs)) {
            if (event.getSource().is(DamageTypes.SWEET_BERRY_BUSH)) {
                event.setNewDamage(0.0F);
                return;
            }
            if ((event.getSource().is(DamageTypes.MAGIC) || event.getSource().is(DamageTypes.INDIRECT_MAGIC)) && legsArmor.getTier() >= 2) {
                dmg *= (legsArmor.getTier() >= 3 ? 0.15F : 0.50F);
            }
        }
        if (feet.getItem() instanceof MysticArmorItem && MysticArmorItem.hasPower(feet) && event.getSource().is(DamageTypes.HOT_FLOOR)) {
            event.setNewDamage(0.0F);
            return;
        }
// 1. Draconic-Style Energy Shield Interception
        var shieldState = MysticShieldHelper.getServerState(player);
        shieldState.lastHitGameTime = player.level().getGameTime();
        if (shieldState.currentShield > 0.0F) {
            float absorbed = Math.min(shieldState.currentShield, dmg);
            shieldState.currentShield -= absorbed;
            dmg -= absorbed;
            shieldState.hitFlashTicks = 10;
            PacketDistributor.sendToPlayer(player,
                    new ShieldSyncPayload(shieldState.currentShield, shieldState.maxShield, shieldState.rechargePerSec, shieldState.hitFlashTicks));
        }
// 2. Celestial Armor Cosmic Invulnerability (Redirects any remaining damage directly into FE!)
        if (dmg > 0.0F && MysticShieldHelper.hasFullPoweredCelestial(player)) {
            long feCost = Math.max(100L, Math.round(dmg * MysticShieldHelper.CELESTIAL_FE_PER_DAMAGE));
            if (MysticShieldHelper.drainArmorEnergy(player, feCost)) {
                dmg = 0.0F;
            }
        }
        event.setNewDamage(Math.max(0.0F, dmg));
    }
}