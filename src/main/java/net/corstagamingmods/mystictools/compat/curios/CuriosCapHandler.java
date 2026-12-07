package net.corstagamingmods.mystictools.compat.curios;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.component.ModDataComponents;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.item.curios.CelestialFlightCharmItem;
import net.corstagamingmods.mystictools.item.curios.DragonsWrathAmuletItem;
import net.corstagamingmods.mystictools.item.custom.MagneticAttractionRingItem;
import net.corstagamingmods.mystictools.item.curios.VoidAnchorCharmItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.energy.ComponentEnergyStorage;
import top.theillusivec4.curios.api.CuriosCapability;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.function.IntSupplier;

public class CuriosCapHandler {

    private static final ResourceLocation FLIGHT_MODIFIER_ID =
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_flight_ring_flight");
    private static final ResourceLocation CELESTIAL_FLIGHT_MODIFIER_ID =
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "celestial_flight_charm_flight");
    private static final ResourceLocation DRAGONS_WRATH_HEALTH_ID =
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "dragons_wrath_amulet_health");

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        // --- 1. Forge Energy Storage Capabilities ---
        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (stack, context) -> {
                    if (CuriosAndUtilityConfig.FLIGHT_RING_MODE.get() != CuriosAndUtilityConfig.FlightRingMode.ENERGY) return null;
                    int cap = CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_CAPACITY.get();
                    int xfer = CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_TRANSFER.get();
                    return new ComponentEnergyStorage(stack, ModDataComponents.ENERGY.get(), cap, xfer, xfer);
                },
                CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING.get()
        );
        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (stack, context) -> ((CelestialFlightCharmItem) stack.getItem()).getEnergyCapability(stack),
                CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get()
        );
        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (stack, context) -> ((DragonsWrathAmuletItem) stack.getItem()).getEnergyCapability(stack),
                CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get()
        );
        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (stack, context) -> ((VoidAnchorCharmItem) stack.getItem()).getEnergyCapability(stack),
                CuriosCompat.CuriosItems.VOID_ANCHOR_CHARM.get()
        );

        // --- 2. Core & Ascended Curios ---
        registerFlightItems(event);
        registerNecklaceItems(event);
        registerBeltAndCloak(event);

        // --- 3. Basic & Potency-Configurable Potion Rings ---
        registerPotionRing(event, CuriosCompat.CuriosItems.NIGHT_VISION_RING.get(), MobEffects.NIGHT_VISION, () -> 0, () -> 40, () -> 260);
        registerPotionRing(event, CuriosCompat.CuriosItems.WATER_BREATHING_RING.get(), MobEffects.WATER_BREATHING, () -> 0, () -> 40, () -> 120);
        registerPotionRing(event, CuriosCompat.CuriosItems.FIRE_WARD_RING.get(), MobEffects.FIRE_RESISTANCE, () -> 0, () -> 40, () -> 120);

        registerPotionRing(event, CuriosCompat.CuriosItems.SPEED_RING.get(), MobEffects.MOVEMENT_SPEED, CuriosAndUtilityConfig.RING_SPEED_AMPLIFIER::get, () -> 40, () -> 120);
        registerPotionRing(event, CuriosCompat.CuriosItems.HASTE_RING.get(), MobEffects.DIG_SPEED, CuriosAndUtilityConfig.RING_HASTE_AMPLIFIER::get, () -> 40, () -> 120);
        registerPotionRing(event, CuriosCompat.CuriosItems.STRENGTH_RING.get(), MobEffects.DAMAGE_BOOST, CuriosAndUtilityConfig.RING_STRENGTH_AMPLIFIER::get, () -> 40, () -> 120);
        registerPotionRing(event, CuriosCompat.CuriosItems.RESISTANCE_RING.get(), MobEffects.DAMAGE_RESISTANCE, CuriosAndUtilityConfig.RING_RESISTANCE_AMPLIFIER::get, () -> 40, () -> 120);
        registerPotionRing(event, CuriosCompat.CuriosItems.REGENERATION_RING.get(), MobEffects.REGENERATION, CuriosAndUtilityConfig.RING_REGEN_AMPLIFIER::get, () -> 40, () -> 120);
        registerPotionRing(event, CuriosCompat.CuriosItems.ABSORPTION_RING.get(), MobEffects.ABSORPTION,
                CuriosAndUtilityConfig.RING_ABSORPTION_AMPLIFIER::get,
                CuriosAndUtilityConfig.RING_ABSORPTION_REFRESH_TICKS::get,
                CuriosAndUtilityConfig.RING_ABSORPTION_REFRESH_TICKS::get);

        // --- 4. Mid-Game Debuff Wards, Chrono Ring, Magnet Ring & Void Anchor ---
        registerDebuffWardsAndSpecials(event);
    }

    private static void registerPotionRing(
            RegisterCapabilitiesEvent event,
            Item ringItem,
            Holder<MobEffect> effect,
            IntSupplier amplifierSupplier,
            IntSupplier intervalSupplier,
            IntSupplier durationSupplier
    ) {
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override
                    public ItemStack getStack() { return stack; }

                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (slotContext.entity() instanceof Player player && !player.level().isClientSide()) {
                            int interval = Math.max(1, intervalSupplier.getAsInt());
                            if (player.tickCount % interval == 0) {
                                player.addEffect(new MobEffectInstance(
                                        effect, durationSupplier.getAsInt(), amplifierSupplier.getAsInt(), true, false, false));
                            }
                        }
                    }

                    @Override
                    public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                ringItem
        );
    }

    private static void registerDebuffWardsAndSpecials(RegisterCapabilitiesEvent event) {
        // Abyssal Clarity Charm (Purges Warden Darkness & Blindness)
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (slotContext.entity() instanceof Player player && !player.level().isClientSide()) {
                            if (player.hasEffect(MobEffects.DARKNESS)) player.removeEffect(MobEffects.DARKNESS);
                            if (player.hasEffect(MobEffects.BLINDNESS)) player.removeEffect(MobEffects.BLINDNESS);
                        }
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.ABYSSAL_CLARITY_CHARM.get()
        );

        // Wither Ward Charm (Purges Wither & Poison)
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (slotContext.entity() instanceof Player player && !player.level().isClientSide()) {
                            if (player.hasEffect(MobEffects.WITHER)) player.removeEffect(MobEffects.WITHER);
                            if (player.hasEffect(MobEffects.POISON)) player.removeEffect(MobEffects.POISON);
                        }
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.WITHER_WARD_CHARM.get()
        );

        // Chrono Acceleration Ring (Accelerates nearby crops & ticking block entities)
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (!(slotContext.entity() instanceof Player player) || !(player.level() instanceof ServerLevel level)) return;
                        if (player.tickCount % 5 != 0) return;
                        int r = CuriosAndUtilityConfig.CHRONO_RING_RADIUS.get();
                        int extraTicks = CuriosAndUtilityConfig.CHRONO_RING_EXTRA_TICKS.get();
                        BlockPos center = player.blockPosition();
                        for (int i = 0; i < 6; i++) {
                            BlockPos pos = center.offset(
                                    level.random.nextInt(r * 2 + 1) - r,
                                    level.random.nextInt(3) - 1,
                                    level.random.nextInt(r * 2 + 1) - r
                            );
                            BlockState state = level.getBlockState(pos);
                            if (state.getBlock() instanceof CropBlock && state.isRandomlyTicking()) {
                                for (int t = 0; t < extraTicks; t++) state.randomTick(level, pos, level.random);
                            } else if (state.hasBlockEntity()) {
                                BlockEntity be = level.getBlockEntity(pos);
                                if (be != null) {
                                    @SuppressWarnings("unchecked")
                                    BlockEntityTicker ticker = (BlockEntityTicker) state.getTicker(level, be.getType());
                                    if (ticker != null) {
                                        for (int t = 0; t < extraTicks; t++) ticker.tick(level, pos, state, be);
                                    }
                                }
                            }
                        }
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.CHRONO_ACCELERATION_RING.get()
        );
// Magnetic Attraction Ring (Configurable Item/XP Ranges + Filter + Anti-Magnet Inhibitor Hook)
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (!(slotContext.entity() instanceof Player player) || player.level().isClientSide()) return;
                        if (player.isShiftKeyDown()) return; // Sneak pauses attraction
                        MagneticAttractionRingItem.AttractMode mode = MagneticAttractionRingItem.getAttractMode(stack);
                        if (mode != MagneticAttractionRingItem.AttractMode.XP_ONLY) {
                            double itemRange = MagneticAttractionRingItem.getItemRange(stack);
                            AABB itemBox = player.getBoundingBox().inflate(itemRange);
                            for (ItemEntity itemEntity : player.level().getEntitiesOfClass(ItemEntity.class, itemBox)) {
                                if (!itemEntity.isAlive() || itemEntity.hasPickUpDelay()) continue;
                                ItemStack drop = itemEntity.getItem();
                                if (!MagneticAttractionRingItem.matchesFilter(stack, drop, player.registryAccess())) continue;
                                if (MagneticAttractionRingItem.isBlockedByInhibitor(player.level(), itemEntity.blockPosition(), drop)) continue;
                                Vec3 pull = player.position().add(0, 0.75, 0).subtract(itemEntity.position()).normalize().scale(0.55);
                                itemEntity.setDeltaMovement(pull);
                            }
                        }
                        if (mode != MagneticAttractionRingItem.AttractMode.ITEMS_ONLY) {
                            double xpRange = MagneticAttractionRingItem.getXpRange(stack);
                            AABB xpBox = player.getBoundingBox().inflate(xpRange);
                            for (ExperienceOrb orb : player.level().getEntitiesOfClass(ExperienceOrb.class, xpBox)) {
                                if (!orb.isAlive()) continue;
                                Vec3 pull = player.position().add(0, 0.75, 0).subtract(orb.position()).normalize().scale(0.6);
                                orb.setDeltaMovement(pull);
                            }
                        }
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return false; }
                },
                CuriosCompat.CuriosItems.MAGNETIC_ATTRACTION_RING.get()
        );
// Soul Leech Totem (Base Curio; kill absorption handled in event listener)
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.SOUL_LEECH_TOTEM.get()
        );
// Void Anchor Charm (Teleports player out of the Void back to last safe ground)
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (!(slotContext.entity() instanceof Player player) || !(player.level() instanceof ServerLevel level)) return;
                        String dimKey = level.dimension().location().toString();
                        if (player.onGround() && !player.isInLava() && player.tickCount % 20 == 0) {
                            BlockPos below = player.blockPosition().below();
                            if (!level.getBlockState(below).isAir()) {
                                VoidAnchorCharmItem.saveSafePosition(stack, dimKey, player.blockPosition());
                            }
                        }
                        if (player.getY() < level.getMinBuildHeight() - 3 && !player.getCooldowns().isOnCooldown(stack.getItem())) {
                            long cost = CuriosAndUtilityConfig.VOID_ANCHOR_RESCUE_FE_COST.get();
                            long stored = VoidAnchorCharmItem.getEnergyStored(stack);
                            if (player.isCreative() || stored >= cost) {
                                if (!player.isCreative()) {
                                    VoidAnchorCharmItem.setEnergyStored(stack, stored - cost);
                                }
                                player.getCooldowns().addCooldown(stack.getItem(), CuriosAndUtilityConfig.VOID_ANCHOR_COOLDOWN_TICKS.get());
                                BlockPos safe = VoidAnchorCharmItem.getSafePosition(stack, dimKey);
                                if (safe == null) safe = level.getSharedSpawnPos();
                                player.fallDistance = 0.0F;
                                player.setDeltaMovement(Vec3.ZERO);
                                player.teleportTo(safe.getX() + 0.5, safe.getY() + 1.0, safe.getZ() + 0.5);
                                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 120, 0));
                                level.playSound(null, player.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
                                player.displayClientMessage(Component.literal("Void Anchor pulled you back from the Void!")
                                        .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD), true);
                            }
                        }
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.VOID_ANCHOR_CHARM.get()
        );
    }
    private static void registerFlightItems(RegisterCapabilitiesEvent event) {
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id) {
                        Multimap<Holder<Attribute>, AttributeModifier> modifiers = LinkedHashMultimap.create();
                        if (hasRemainingFuel(stack, CuriosAndUtilityConfig.FLIGHT_RING_MODE.get())) {
                            modifiers.put(NeoForgeMod.CREATIVE_FLIGHT,
                                    new AttributeModifier(FLIGHT_MODIFIER_ID, 1.0, AttributeModifier.Operation.ADD_VALUE));
                        }
                        return modifiers;
                    }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (!(slotContext.entity() instanceof Player player) || player.level().isClientSide()) return;
                        if (player.isCreative() || player.isSpectator()) return;
                        if (player.getAbilities().flying) {
                            consumeFuel(stack, player, CuriosAndUtilityConfig.FLIGHT_RING_MODE.get());
                        }
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.MYSTIC_FLIGHT_RING.get()
        );
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id) {
                        Multimap<Holder<Attribute>, AttributeModifier> modifiers = LinkedHashMultimap.create();
                        boolean powered = (slotContext.entity() instanceof Player p)
                                ? CelestialFlightCharmItem.isPowered(p, stack)
                                : CelestialFlightCharmItem.getEnergyStored(stack) >= Math.max(1, CuriosAndUtilityConfig.CELESTIAL_CHARM_FLIGHT_FE_PER_TICK.get());
                        if (powered) {
                            modifiers.put(NeoForgeMod.CREATIVE_FLIGHT,
                                    new AttributeModifier(CELESTIAL_FLIGHT_MODIFIER_ID, 1.0, AttributeModifier.Operation.ADD_VALUE));
                        }
                        return modifiers;
                    }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (!(slotContext.entity() instanceof Player player)) return;
                        long stored = CelestialFlightCharmItem.getEnergyStored(stack);
                        int baseDrain = CuriosAndUtilityConfig.CELESTIAL_CHARM_FLIGHT_FE_PER_TICK.get();
                        double costMult = (CuriosSetBonusHandler.hasFullMysticSet(player) && CuriosSetBonusHandler.isPlayerSetEffectsEnabled(player))
                                ? CuriosAndUtilityConfig.SET_BONUS_FLIGHT_COST_MULTIPLIER.get()
                                : 1.0;
                        int drain = Math.max(1, (int) Math.round(baseDrain * costMult));
                        boolean hasPower = player.isCreative() || player.isSpectator() || stored >= drain;
                        if (hasPower) {
                            float targetSpeed = player.getAbilities().flying
                                    ? CelestialFlightCharmItem.FLIGHT_SPEED_PRESETS[CelestialFlightCharmItem.getSpeedIndex(stack)]
                                    : 0.05F;
                            if (Math.abs(player.getAbilities().getFlyingSpeed() - targetSpeed) > 0.0001F) {
                                player.getAbilities().setFlyingSpeed(targetSpeed);
                            }
                            if (player.getAbilities().flying && CelestialFlightCharmItem.isHoverBrake(stack)
                                    && player.zza == 0.0F && player.xxa == 0.0F) {
                                Vec3 delta = player.getDeltaMovement();
                                player.setDeltaMovement(delta.x * 0.65, delta.y * 0.75, delta.z * 0.65);
                            }
                            if (!player.level().isClientSide()) {
                                if (player.getAbilities().flying && !player.isCreative() && !player.isSpectator()) {
                                    CelestialFlightCharmItem.setEnergyStored(stack, stored - drain);
                                }
                                if (CelestialFlightCharmItem.isNightVision(stack) && player.tickCount % 40 == 0) {
                                    player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 260, 0, true, false, false));
                                }
                            }
                        } else if (Math.abs(player.getAbilities().getFlyingSpeed() - 0.05F) > 0.0001F) {
                            player.getAbilities().setFlyingSpeed(0.05F);
                        }
                    }
                    @Override
                    public void onUnequip(SlotContext slotContext, ItemStack newStack) {
                        if (slotContext.entity() instanceof Player player) {
                            player.getAbilities().setFlyingSpeed(0.05F);
                        }
                    }
                    @Override
                    public boolean canEquipFromUse(SlotContext slotContext) {
                        return slotContext.entity() instanceof Player player && player.isShiftKeyDown();
                    }
                },
                CuriosCompat.CuriosItems.CELESTIAL_FLIGHT_CHARM.get()
        );
    }
    private static void registerNecklaceItems(RegisterCapabilitiesEvent event) {
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id) {
                        Multimap<Holder<Attribute>, AttributeModifier> modifiers = LinkedHashMultimap.create();
                        double hp = CuriosAndUtilityConfig.NECKLACE_MAX_HEALTH.get();
                        if (hp > 0) {
                            modifiers.put(Attributes.MAX_HEALTH, new AttributeModifier(
                                    ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "vitality_necklace_health"),
                                    hp, AttributeModifier.Operation.ADD_VALUE));
                        }
                        return modifiers;
                    }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        int interval = CuriosAndUtilityConfig.NECKLACE_REGEN_INTERVAL.get();
                        if (interval > 0 && slotContext.entity() instanceof Player player && !player.level().isClientSide()) {
                            if (player.tickCount % interval == 0 && player.getHealth() < player.getMaxHealth()) {
                                player.heal(1.0F);
                            }
                        }
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.MYSTIC_VITALITY_NECKLACE.get()
        );
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id) {
                        Multimap<Holder<Attribute>, AttributeModifier> modifiers = LinkedHashMultimap.create();
                        double hp = DragonsWrathAmuletItem.getConfiguredBonusHealth(stack);
                        if (hp > 0) {
                            modifiers.put(Attributes.MAX_HEALTH, new AttributeModifier(
                                    DRAGONS_WRATH_HEALTH_ID, hp, AttributeModifier.Operation.ADD_VALUE));
                        }
                        return modifiers;
                    }
                    @Override
                    public void curioTick(SlotContext slotContext) {
                        if (slotContext.entity() instanceof Player player && !player.level().isClientSide()) {
                            if (DragonsWrathAmuletItem.isFireImmuneEnabled(stack) && player.tickCount % 40 == 0) {
                                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 100, 0, true, false, false));
                                if (player.isOnFire()) player.clearFire();
                            }
                            int baseInterval = CuriosAndUtilityConfig.NECKLACE_REGEN_INTERVAL.get();
                            if (baseInterval > 0) {
                                int upgradedInterval = Math.max(10, baseInterval / 2);
                                if (player.tickCount % upgradedInterval == 0 && player.getHealth() < player.getMaxHealth()) {
                                    player.heal(2.0F);
                                }
                            }
                        }
                    }
                    @Override
                    public boolean canEquipFromUse(SlotContext slotContext) {
                        return slotContext.entity() instanceof Player player && player.isShiftKeyDown();
                    }
                },
                CuriosCompat.CuriosItems.DRAGONS_WRATH_AMULET.get()
        );
    }
    private static void registerBeltAndCloak(RegisterCapabilitiesEvent event) {
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id) {
                        Multimap<Holder<Attribute>, AttributeModifier> modifiers = LinkedHashMultimap.create();
                        double speed = CuriosAndUtilityConfig.BELT_MOVEMENT_SPEED.get();
                        double step = CuriosAndUtilityConfig.BELT_STEP_HEIGHT.get();
                        if (speed > 0) {
                            modifiers.put(Attributes.MOVEMENT_SPEED, new AttributeModifier(
                                    ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "swiftness_belt_speed"),
                                    speed, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
                        }
                        if (step > 0) {
                            modifiers.put(Attributes.STEP_HEIGHT, new AttributeModifier(
                                    ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "swiftness_belt_step"),
                                    step, AttributeModifier.Operation.ADD_VALUE));
                        }
                        return modifiers;
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.MYSTIC_SWIFTNESS_BELT.get()
        );
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override public ItemStack getStack() { return stack; }
                    @Override
                    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id) {
                        Multimap<Holder<Attribute>, AttributeModifier> modifiers = LinkedHashMultimap.create();
                        double armor = CuriosAndUtilityConfig.CLOAK_ARMOR.get();
                        double kb = CuriosAndUtilityConfig.CLOAK_KNOCKBACK_RESIST.get();
                        double fallRed = CuriosAndUtilityConfig.CLOAK_FALL_REDUCTION.get();
                        if (armor > 0) {
                            modifiers.put(Attributes.ARMOR, new AttributeModifier(
                                    ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "warding_cloak_armor"),
                                    armor, AttributeModifier.Operation.ADD_VALUE));
                        }
                        if (kb > 0) {
                            modifiers.put(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(
                                    ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "warding_cloak_kb"),
                                    kb, AttributeModifier.Operation.ADD_VALUE));
                        }
                        if (fallRed > 0) {
                            modifiers.put(Attributes.FALL_DAMAGE_MULTIPLIER, new AttributeModifier(
                                    ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "warding_cloak_fall"),
                                    -fallRed, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
                        }
                        return modifiers;
                    }
                    @Override public boolean canEquipFromUse(SlotContext slotContext) { return true; }
                },
                CuriosCompat.CuriosItems.MYSTIC_WARDING_CLOAK.get()
        );
    }
    private static boolean hasRemainingFuel(ItemStack stack, CuriosAndUtilityConfig.FlightRingMode mode) {
        return switch (mode) {
            case INFINITE -> true;
            case DURABILITY -> stack.getDamageValue() < CuriosAndUtilityConfig.FLIGHT_RING_MAX_DURABILITY.get();
            case ENERGY -> stack.getOrDefault(ModDataComponents.ENERGY, 0) >= CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_PER_TICK.get();
        };
    }
    private static void consumeFuel(ItemStack stack, Player player, CuriosAndUtilityConfig.FlightRingMode mode) {
        switch (mode) {
            case INFINITE -> {
            }
            case DURABILITY -> {
                int interval = CuriosAndUtilityConfig.FLIGHT_RING_DURABILITY_TICK_INTERVAL.get();
                if (player.tickCount % interval == 0 && player.level() instanceof ServerLevel serverLevel) {
                    int maxDurability = CuriosAndUtilityConfig.FLIGHT_RING_MAX_DURABILITY.get();
                    if (stack.getDamageValue() + 1 >= maxDurability) {
                        stack.setDamageValue(maxDurability);
                    } else {
                        stack.hurtAndBreak(1, serverLevel, player, item -> {});
                    }
                }
            }
            case ENERGY -> {
                int currentEnergy = stack.getOrDefault(ModDataComponents.ENERGY, 0);
                double costMult = (CuriosSetBonusHandler.hasFullMysticSet(player) && CuriosSetBonusHandler.isPlayerSetEffectsEnabled(player))
                        ? CuriosAndUtilityConfig.SET_BONUS_FLIGHT_COST_MULTIPLIER.get()
                        : 1.0;
                int cost = Math.max(1, (int) Math.round(CuriosAndUtilityConfig.FLIGHT_RING_ENERGY_PER_TICK.get() * costMult));
                int nextEnergy = Math.max(0, currentEnergy - cost);
                stack.set(ModDataComponents.ENERGY, nextEnergy);
            }
        }
    }
}