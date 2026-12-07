package net.corstagamingmods.mystictools.util;

import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.item.weapons.ranged.CustomBowItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public class CustomItemProperties {

    public static void addCustomItemProperties() {
        makeCustomBow(ItemsRegister.REINFORCED_BOW.get());
        makeCustomBow(ItemsRegister.MYSTIC_BOW.get());
        makeCustomBow(ItemsRegister.MYTHIC_BOW.get());
    }

    private static void makeCustomBow(Item item) {
        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("pull"), (stack, level, entity, seed) -> {
            if (entity == null || entity.getUseItem() != stack) {
                return 0.0F;
            }
            float maxTicks = (item instanceof CustomBowItem customBow)
                    ? (float) customBow.getDrawTicks()
                    : 20.0F;
            return (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / maxTicks;
        });

        ItemProperties.register(
                item,
                ResourceLocation.withDefaultNamespace("pulling"),
                (stack, level, entity, seed) ->
                        entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F
        );
    }
}
