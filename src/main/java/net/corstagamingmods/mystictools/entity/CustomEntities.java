package net.corstagamingmods.mystictools.entity;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.entity.custom.KitFoxEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CustomEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MysticTools.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<KitFoxEntity>> KIT_FOX =
            ENTITY_TYPES.register("kit_fox", () -> EntityType.Builder.of(KitFoxEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 0.7F)
                    .clientTrackingRange(10)
                    .build("kit_fox"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
