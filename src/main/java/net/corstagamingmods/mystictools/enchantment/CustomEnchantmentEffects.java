package net.corstagamingmods.mystictools.enchantment;

import com.mojang.serialization.MapCodec;
import net.corstagamingmods.mystictools.enchantment.custom.ExperienceSapper;
import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CustomEnchantmentEffects {
    public static final DeferredRegister<MapCodec<? extends EnchantmentEntityEffect>> ENTITY_ENCHANTMENT_EFFECTS =
            DeferredRegister.create(Registries.ENCHANTMENT_ENTITY_EFFECT_TYPE, MysticTools.MOD_ID);

    public static final Supplier<MapCodec<? extends EnchantmentEntityEffect>> EXPERIENCE_SAPPER =
            ENTITY_ENCHANTMENT_EFFECTS.register("experience_sapper", () -> ExperienceSapper.CODEC);

    public static void register(IEventBus eventBus) {
        ENTITY_ENCHANTMENT_EFFECTS.register(eventBus);
    }
}
