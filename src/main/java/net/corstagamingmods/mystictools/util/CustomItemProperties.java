package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.weapons.ranged.CustomBowItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;

public class CustomItemProperties {

    public static void addCustomItemProperties() {
        makeCustomBow(ItemsRegister.REINFORCED_BOW.get());
        makeCustomBow(ItemsRegister.MYSTIC_BOW.get());
        makeCustomBow(ItemsRegister.MYTHIC_BOW.get());
        makeCustomBow(ItemsRegister.CELESTIAL_BOW.get());

        makeCustomCrossbow(ItemsRegister.RED_STEEL_CROSSBOW.get());
        makeCustomCrossbow(ItemsRegister.MYSTIC_STEEL_CROSSBOW.get());
        makeCustomCrossbow((Item) ItemsRegister.MYTHIC_CROSSBOW.get());
        makeCustomCrossbow((Item) ItemsRegister.CELESTIAL_CROSSBOW.get());

        makeCustomFishingRod(ItemsRegister.RED_STEEL_FISHING_ROD.get());
        makeCustomFishingRod(ItemsRegister.MYSTIC_STEEL_FISHING_ROD.get());
        makeCustomFishingRod((Item) ItemsRegister.MYTHIC_FISHING_ROD.get());
        makeCustomFishingRod((Item) ItemsRegister.CELESTIAL_FISHING_ROD.get());
    }

    private static void makeCustomBow(Item item) {
        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("pull"), (stack, level, entity, seed) -> {
            if (entity == null || entity.getUseItem() != stack) return 0.0F;
            float maxTicks = (item instanceof CustomBowItem customBow) ? (float) customBow.getDrawTicks() : 20.0F;
            return (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / maxTicks;
        });

        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("pulling"), (stack, level, entity, seed) ->
                entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
    }

    private static void makeCustomCrossbow(Item item) {
        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("pull"), (stack, level, entity, seed) -> {
            if (entity == null || CrossbowItem.isCharged(stack)) return 0.0F;
            return (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / (float) CrossbowItem.getChargeDuration(stack, entity);
        });
        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("pulling"), (stack, level, entity, seed) ->
                entity != null && entity.isUsingItem() && entity.getUseItem() == stack && !CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);
        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("charged"), (stack, level, entity, seed) ->
                CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);
        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("firework"), (stack, level, entity, seed) -> {
            ChargedProjectiles charged = stack.get(DataComponents.CHARGED_PROJECTILES);
            return charged != null && charged.contains(Items.FIREWORK_ROCKET) ? 1.0F : 0.0F;
        });
    }

    private static void makeCustomFishingRod(Item item) {
        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("cast"), (stack, level, entity, seed) -> {
            if (entity == null) return 0.0F;
            boolean main = entity.getMainHandItem() == stack;
            boolean off = entity.getOffhandItem() == stack;
            if (entity.getMainHandItem().getItem() instanceof FishingRodItem) off = false;
            return (main || off) && entity instanceof Player player && player.fishing != null ? 1.0F : 0.0F;
        });
    }
}
