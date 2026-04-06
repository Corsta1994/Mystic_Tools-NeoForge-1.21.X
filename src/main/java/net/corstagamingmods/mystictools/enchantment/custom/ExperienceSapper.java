package net.corstagamingmods.mystictools.enchantment.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;

import net.minecraft.world.phys.Vec3;

//public record ExperienceSapper() implements EnchantmentEntityEffect {
//    public static final MapCodec<ExperienceSapper> CODEC = MapCodec.unit(ExperienceSapper::new);
//
//    @Override
//    public void apply(ServerLevel serverLevel, int enchantmentLevel, EnchantedItemInUse enchantedItemInUse, Entity entity, Vec3 vec3) {
//        if(enchantmentLevel == 1) {
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//        }
//
//        if(enchantmentLevel == 2) {
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//        }
//        if(enchantmentLevel == 3) {
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//        }
//        if(enchantmentLevel == 4) {
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//        }
//        if(enchantmentLevel == 5) {
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.EXPERIENCE_BOTTLE.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
//        }
//    }
//
//    @Override
//    public MapCodec<? extends EnchantmentEntityEffect> codec() {
//        return CODEC;
//    }
//}
public record ExperienceSapper() implements EnchantmentEntityEffect {
    public static final MapCodec<ExperienceSapper> CODEC = MapCodec.unit(ExperienceSapper::new);

    @Override
    public void apply(ServerLevel serverLevel, int enchantmentLevel, EnchantedItemInUse enchantedItemInUse, Entity entity, Vec3 vec3) {
        if(enchantmentLevel == 1) {
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
        }

        if(enchantmentLevel == 2) {
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
        }
        if(enchantmentLevel == 3) {
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
        }
        if(enchantmentLevel == 4) {
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
        }
        if(enchantmentLevel == 5) {
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
            EntityType.EXPERIENCE_ORB.spawn(serverLevel, entity.getOnPos(), MobSpawnType.TRIGGERED);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> codec() {
        return CODEC;
    }
}
