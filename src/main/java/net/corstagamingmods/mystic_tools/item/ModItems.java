package net.corstagamingmods.mystic_tools.item;

import net.corstagamingmods.mystic_tools.MysticTools;
import net.corstagamingmods.mystic_tools.item.custom.FuelItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MysticTools.MOD_ID);
    //Items
    public static final DeferredItem<Item> TIN_INGOT = ITEMS.register("tin_ingot",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TIN = ITEMS.register("raw_tin",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TIN_DUST = ITEMS.register("tin_dust",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.register("tin_nugget",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RED_COAL = ITEMS.register("red_coal",
            () -> new FuelItem(new Item.Properties(),3200));
    //Tools
    //Armor
    //Foods
    public static final DeferredItem<Item> PINEAPPLE = ITEMS.register("pineapple",
                () -> new Item(new Item.Properties().food(ModFoodProperties.PINEAPPLE)));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
