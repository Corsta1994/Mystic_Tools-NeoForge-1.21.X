package net.corstagamingmods.mystictools.recipe;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddReloadListenerEvent;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class FertilizerDataManager extends SimpleJsonResourceReloadListener {

    public record FertilizerStats(int growthTicks, int usesPerItem) {}

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Map<Item, FertilizerStats> FERTILIZERS = new ConcurrentHashMap<>();

    public FertilizerDataManager() {
        super(GSON, "mystic_fertilizers");
    }

    @SubscribeEvent
    public static void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new FertilizerDataManager());
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> objects, ResourceManager resourceManager, ProfilerFiller profiler) {
        FERTILIZERS.clear();
        // Built-in defaults (can be overridden by any datapack JSON in data/<mod>/mystic_fertilizers/)
        FERTILIZERS.put(Items.BONE_MEAL, new FertilizerStats(3, 8));
        Item mysticDust = BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mystic_dust"));
        if (mysticDust != Items.AIR) {
            FERTILIZERS.put(mysticDust, new FertilizerStats(8, 16));
        }

        for (var entry : objects.entrySet()) {
            try {
                JsonObject json = GsonHelper.convertToJsonObject(entry.getValue(), "fertilizer");
                ResourceLocation itemId = ResourceLocation.parse(GsonHelper.getAsString(json, "item"));
                Item item = BuiltInRegistries.ITEM.get(itemId);
                if (item != Items.AIR) {
                    int growthTicks = Math.max(1, GsonHelper.getAsInt(json, "growth_ticks", 3));
                    int uses = Math.max(1, GsonHelper.getAsInt(json, "uses", 8));
                    FERTILIZERS.put(item, new FertilizerStats(growthTicks, uses));
                }
            } catch (Exception ignored) {
            }
        }
    }

    public static boolean isFertilizer(ItemStack stack) {
        return !stack.isEmpty() && FERTILIZERS.containsKey(stack.getItem());
    }

    public static FertilizerStats getStats(ItemStack stack) {
        return FERTILIZERS.getOrDefault(stack.getItem(), new FertilizerStats(3, 8));
    }
}
