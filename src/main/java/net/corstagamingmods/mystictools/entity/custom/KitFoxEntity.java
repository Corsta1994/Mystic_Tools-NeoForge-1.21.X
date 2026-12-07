package net.corstagamingmods.mystictools.entity.custom;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.item.custom.KitCharmItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class KitFoxEntity extends Fox {

    public static final TagKey<Item> KIT_DIG_LOOT = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "kit_dig_loot"));

    private static final EntityDataAccessor<Optional<UUID>> DATA_OWNER_UUID =
            SynchedEntityData.defineId(KitFoxEntity.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<String> DATA_OWNER_NAME =
            SynchedEntityData.defineId(KitFoxEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> DATA_VARIANT =
            SynchedEntityData.defineId(KitFoxEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_NAME_COLOR =
            SynchedEntityData.defineId(KitFoxEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_FLYING_STATE =
            SynchedEntityData.defineId(KitFoxEntity.class, EntityDataSerializers.BOOLEAN);

    private int luckyPounceCooldown = 200;
    private int keenInstinctsTimer = 0;

    public KitFoxEntity(EntityType type, Level level) {
        super(type, level);
        this.setCanPickUpLoot(false);
        this.setInvulnerable(true);
        this.noPhysics = false;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.34)
                .add(Attributes.FLYING_SPEED, 0.45);
    }
    @Override public boolean isFood(ItemStack stack) { return false; }
    @Override public boolean canMate(net.minecraft.world.entity.animal.Animal otherAnimal) { return false; }
    @Override public Fox.Type getVariant() {
        return isSnowFox() ? Fox.Type.SNOW : Fox.Type.RED;
    }


    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_OWNER_UUID, Optional.empty());
        builder.define(DATA_OWNER_NAME, "");
        builder.define(DATA_VARIANT, 0); // 0 = Baby Snow Fox (Default), 1 = Snow Fox, 2 = Baby Red Fox, 3 = Red Fox
        builder.define(DATA_NAME_COLOR, 0x38BDF8);
        builder.define(DATA_FLYING_STATE, false);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.removeAllGoals(g -> true);
        this.targetSelector.removeAllGoals(g -> true);
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 8.0F));
    }



    public void setOwner(Player player) {
        this.entityData.set(DATA_OWNER_UUID, Optional.of(player.getUUID()));
        this.entityData.set(DATA_OWNER_NAME, player.getGameProfile().getName());
    }

    public @Nullable UUID getOwnerUuid() {
        return this.entityData.get(DATA_OWNER_UUID).orElse(null);
    }

    public String getOwnerName() {
        return this.entityData.get(DATA_OWNER_NAME);
    }

    /** 0 = Baby Snow Fox, 1 = Snow Fox, 2 = Baby Red Fox, 3 = Red Fox */
    public int getFoxVariant() {
        return this.entityData.get(DATA_VARIANT);
    }

    public void setFoxVariant(int variant) {
        this.entityData.set(DATA_VARIANT, Math.max(0, Math.min(3, variant)));
        this.refreshDimensions();
    }

    public boolean isSnowFox() {
        int v = getFoxVariant();
        return v == 0 || v == 1;
    }

    @Override
    public boolean isBaby() {
        int v = getFoxVariant();
        return v == 0 || v == 2;
    }

    public int getNameColor() {
        return this.entityData.get(DATA_NAME_COLOR);
    }

    public void setNameColor(int color) {
        this.entityData.set(DATA_NAME_COLOR, color);
        updateStyledCustomName();
    }

    public boolean isKitFlying() {
        return this.entityData.get(DATA_FLYING_STATE);
    }

    public void updateStyledCustomName() {
        this.setCustomName(Component.literal("Kit").withStyle(s -> s.withColor(getNameColor()).withBold(true)));
        this.setCustomNameVisible(true);
    }
    @Override
    public void playAmbientSound() {
        if (!this.isSilent()) {
            super.playAmbientSound();
        }
    }

    @Override
    public void playSound(net.minecraft.sounds.SoundEvent sound, float volume, float pitch) {
        if (!this.isSilent()) {
            super.playSound(sound, volume, pitch);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) return;
        if (!(this.level() instanceof ServerLevel serverLevel)) return;

        UUID ownerId = getOwnerUuid();
        if (ownerId == null) {
            this.discard();
            return;
        }

        ServerPlayer owner = serverLevel.getServer().getPlayerList().getPlayer(ownerId);
        if (owner == null || !owner.isAlive()) {
            this.discard();
            return;
        }

        // Verify owner still has Kit's Fox Charm equipped in Curios; otherwise despawn cleanly
        ItemStack charm = KitCharmItem.findEquippedCharm(owner);
        if (charm.isEmpty()) {
            serverLevel.sendParticles(ParticleTypes.SNOWFLAKE, getX(), getY() + 0.3, getZ(), 10, 0.2, 0.2, 0.2, 0.02);
            this.discard();
            return;
        }

        // Sync variant & name color from Charm
        int desiredVariant = KitCharmItem.getVariant(charm);
        if (getFoxVariant() != desiredVariant) setFoxVariant(desiredVariant);
        int desiredColor = KitCharmItem.getNameColor(charm);
        if (getNameColor() != desiredColor) setNameColor(desiredColor);
        if (!hasCustomName()) updateStyledCustomName();

        boolean shouldMute = KitCharmItem.isMuted(charm);
        if (this.isSilent() != shouldMute) {
            this.setSilent(shouldMute);
        }


        // Cross-dimension or > 20 blocks away -> teleport smoothly beside owner
        if (owner.level() != this.level() || this.distanceToSqr(owner) > 400.0) {
            this.teleportTo(serverLevel, owner.getX() + 0.8, owner.getY() + 0.2, owner.getZ() + 0.8, Set.of(), owner.getYRot(), 0.0F);
            this.setDeltaMovement(Vec3.ZERO);
            return;
        }

        // Flight & Following Behavior: flies smoothly alongside owner whenever owner flies or hovers!
        boolean ownerFlying = owner.getAbilities().flying || owner.isFallFlying() || !owner.onGround();
        this.entityData.set(DATA_FLYING_STATE, ownerFlying);
        this.setNoGravity(ownerFlying);

        Vec3 targetPos = owner.position().add(-Math.sin(Math.toRadians(owner.getYRot() + 55)) * 1.35,
                ownerFlying ? 0.55 : 0.0,
                Math.cos(Math.toRadians(owner.getYRot() + 55)) * 1.35);

        Vec3 diff = targetPos.subtract(this.position());
        double dist = diff.length();
        this.getLookControl().setLookAt(owner, 30.0F, 30.0F);

        if (ownerFlying) {
            if (dist > 0.4) {
                double speed = Math.min(0.65, dist * 0.22);
                this.setDeltaMovement(diff.normalize().scale(speed));
            } else {
                this.setDeltaMovement(this.getDeltaMovement().scale(0.6));
            }
            if (tickCount % 6 == 0) {
                serverLevel.sendParticles(isSnowFox() ? ParticleTypes.SNOWFLAKE : ParticleTypes.END_ROD,
                        getX(), getY() + 0.15, getZ(), 1, 0.1, 0.05, 0.1, 0.01);
            }
        } else {
            if (dist > 2.2) {
                this.getNavigation().moveTo(targetPos.x, targetPos.y, targetPos.z, 1.35);
            } else {
                this.getNavigation().stop();
            }
        }

        // --- Toggleable Charm Perks ---
        // 1. Swift Tail (+10% Movement Speed)
        if (KitCharmItem.isPerkEnabled(charm, KitCharmItem.KEY_SWIFT_TAIL)) {
            owner.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false, false));
        }

        // 2. Lucky Pounce (Luck I + Periodic Digging from #mystictools:kit_dig_loot)
        if (KitCharmItem.isPerkEnabled(charm, KitCharmItem.KEY_LUCKY_POUNCE)) {
            owner.addEffect(new MobEffectInstance(MobEffects.LUCK, 40, 0, true, false, false));
            if (luckyPounceCooldown > 0) {
                luckyPounceCooldown--;
            } else {
                luckyPounceCooldown = CuriosAndUtilityConfig.KIT_LUCKY_POUNCE_COOLDOWN_TICKS.get();
                double chance = CuriosAndUtilityConfig.KIT_LUCKY_POUNCE_CHANCE.get();
                if (this.random.nextDouble() <= chance) {
                    ItemStack dug = rollDigLoot();
                    if (!dug.isEmpty()) {
                        ItemEntity drop = new ItemEntity(serverLevel, getX(), getY() + 0.25, getZ(), dug);
                        drop.setPickUpDelay(5);
                        serverLevel.addFreshEntity(drop);
                        serverLevel.playSound(null, blockPosition(), SoundEvents.FOX_AMBIENT, SoundSource.NEUTRAL, 0.7F, 1.3F);
                        serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, getX(), getY() + 0.4, getZ(), 8, 0.25, 0.2, 0.25, 0.02);
                    }
                }
            }
        }
// 3. Fox's Keen Instincts (Through-wall glow pulse on nearby ores & loot chests)
        if (KitCharmItem.isPerkEnabled(charm, KitCharmItem.KEY_KEEN_INSTINCTS)) {
            if (++keenInstinctsTimer >= 40) {
                keenInstinctsTimer = 0;
                pulseKeenInstincts(serverLevel, owner);
            }
        }
    }
    private ItemStack rollDigLoot() {
        List pool = new ArrayList<>();
        BuiltInRegistries.ITEM.getTagOrEmpty(KIT_DIG_LOOT).forEach(holder -> pool.add(holder.value()));
        if (pool.isEmpty()) {
            pool.add(Items.SWEET_BERRIES);
            pool.add(Items.GLOW_BERRIES);
            pool.add(Items.EMERALD);
            pool.add(Items.GOLD_NUGGET);
        }
        Item chosen = (Item) pool.get(this.random.nextInt(pool.size()));
        return new ItemStack(chosen, 1);
    }
    private void pulseKeenInstincts(ServerLevel level, ServerPlayer owner) {
        int range = CuriosAndUtilityConfig.KIT_KEEN_INSTINCTS_RANGE.get();
        BlockPos center = owner.blockPosition();
        int foundCount = 0;
        for (BlockPos p : BlockPos.betweenClosed(center.offset(-range, -range, -range), center.offset(range, range, range))) {
            BlockState bs = level.getBlockState(p);
            if (bs.is(Tags.Blocks.ORES) || bs.getBlock() instanceof ChestBlock) {
// Spawn glowing end-rod / soul-flame glint visible through blocks
                level.sendParticles(owner, ParticleTypes.GLOW, true, p.getX() + 0.5, p.getY() + 0.5, p.getZ() + 0.5, 2, 0.15, 0.15, 0.15, 0.0);
                if (++foundCount >= 18) break;
            }
        }
    }
    // Completely invincible, peaceful, never picks up or holds items, never takes fall damage
    @Override public boolean isInvulnerableTo(DamageSource source) { return true; }
    @Override public boolean hurt(DamageSource source, float amount) { return false; }
    @Override public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) { return false; }
    @Override public boolean canHoldItem(ItemStack stack) { return false; }
    @Override public boolean canTakeItem(ItemStack stack) { return false; }
    @Override public ItemStack getItemBySlot(EquipmentSlot slot) { return ItemStack.EMPTY; }
    @Override public void setItemSlot(EquipmentSlot slot, ItemStack stack) {}
    @Override public boolean isPushable() { return false; }
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        getOwnerUuid();
        if (getOwnerUuid() != null) tag.putUUID("OwnerUUID", getOwnerUuid());
        tag.putString("OwnerName", getOwnerName());
        tag.putInt("FoxVariant", getFoxVariant());
        tag.putInt("NameColor", getNameColor());
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("OwnerUUID")) this.entityData.set(DATA_OWNER_UUID, Optional.of(tag.getUUID("OwnerUUID")));
        this.entityData.set(DATA_OWNER_NAME, tag.getString("OwnerName"));
        setFoxVariant(tag.getInt("FoxVariant"));
        if (tag.contains("NameColor")) setNameColor(tag.getInt("NameColor"));
    }
}