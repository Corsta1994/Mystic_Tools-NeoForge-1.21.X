package net.corstagamingmods.mystictools.worldgen;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.WorldAndCommandsConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddReloadListenerEvent;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class MiningOreManager extends SimpleJsonResourceReloadListener {

    public record OreRule(BlockState oreState, int minY, int maxY, int veinSize, int veinsPerChunk) {}

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final TagKey<Block> COMMON_ORES = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "ores"));
    private static final TagKey<Block> FORGE_ORES = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("forge", "ores"));

    private static final Map<ResourceLocation, OreRule> DATAPACK_RULES = new HashMap<>();
    private static volatile List<OreRule> ACTIVE_ORE_RULES = List.of();

    public MiningOreManager() {
        super(GSON, "mystic_mining_ores");
    }

    @SubscribeEvent
    public static void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new MiningOreManager());
    }

    @SubscribeEvent
    public static void onLevelLoad(net.neoforged.neoforge.event.level.LevelEvent.Load event) {
        if (event.getLevel() instanceof net.minecraft.server.level.ServerLevel serverLevel
                && serverLevel.dimension() == net.minecraft.world.level.Level.OVERWORLD) {
            MiningChunkGenerator.bindOverworldDelegate(serverLevel);
            rebuildActiveRules();
        }
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> objects, ResourceManager resourceManager, ProfilerFiller profiler) {
        DATAPACK_RULES.clear();
        for (var entry : objects.entrySet()) {
            try {
                JsonObject json = GsonHelper.convertToJsonObject(entry.getValue(), "mining_ore");
                ResourceLocation blockId = ResourceLocation.parse(GsonHelper.getAsString(json, "block"));
                Block block = BuiltInRegistries.BLOCK.get(blockId);
                if (block != Blocks.AIR) {
                    int minY = GsonHelper.getAsInt(json, "min_y", -64);
                    int maxY = GsonHelper.getAsInt(json, "max_y", 64);
                    int veinSize = Math.max(1, GsonHelper.getAsInt(json, "vein_size", 7));
                    int veinsPerChunk = Math.max(1, GsonHelper.getAsInt(json, "veins_per_chunk", 5));
                    DATAPACK_RULES.put(blockId, new OreRule(block.defaultBlockState(), minY, maxY, veinSize, veinsPerChunk));
                }
            } catch (Exception ignored) {
            }
        }
        ACTIVE_ORE_RULES = List.of();
    }

    public static void rebuildActiveRules() {
        String mode = WorldAndCommandsConfig.MINING_DIM_ORE_MODE.get().toUpperCase();
        Set<ResourceLocation> filterSet = new HashSet<>();
        for (String raw : WorldAndCommandsConfig.MINING_DIM_ORE_LIST.get()) {
            ResourceLocation parsed = ResourceLocation.tryParse(raw.trim());
            if (parsed != null) filterSet.add(parsed);
        }

        // Parse custom config Y-level rules ("modid:ore_id|minY|maxY|veinSize|veinsPerChunk")
        Map<ResourceLocation, OreRule> mergedRules = new HashMap<>(DATAPACK_RULES);
        for (String rawRule : WorldAndCommandsConfig.MINING_DIM_CUSTOM_ORE_RULES.get()) {
            try {
                String[] parts = rawRule.split("\\|");
                if (parts.length >= 5) {
                    ResourceLocation id = ResourceLocation.parse(parts[0].trim());
                    Block block = BuiltInRegistries.BLOCK.get(id);
                    if (block != Blocks.AIR) {
                        int minY = Integer.parseInt(parts[1].trim());
                        int maxY = Integer.parseInt(parts[2].trim());
                        int size = Math.max(1, Integer.parseInt(parts[3].trim()));
                        int count = Math.max(1, Integer.parseInt(parts[4].trim()));
                        mergedRules.put(id, new OreRule(block.defaultBlockState(), minY, maxY, size, count));
                    }
                }
            } catch (Exception ignored) {
            }
        }

        // Scan all registered blocks for #c:ores / #forge:ores (automatic cross-mod discovery!)
        List<OreRule> finalList = new ArrayList<>();
        double densityMult = WorldAndCommandsConfig.MINING_DIM_ORE_DENSITY_MULTIPLIER.get();

        for (Block block : BuiltInRegistries.BLOCK) {
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
            BlockState state = block.defaultBlockState();
            boolean isOre = state.is(COMMON_ORES) || state.is(FORGE_ORES)
                    || id.getPath().endsWith("_ore") || id.getPath().equals("ancient_debris");

            if (!isOre && !mergedRules.containsKey(id)) continue;

            if ("WHITELIST_ONLY".equals(mode) && !filterSet.contains(id)) continue;
            if ("BLACKLIST".equals(mode) && filterSet.contains(id)) continue;

            OreRule base = mergedRules.getOrDefault(id, inferDefaultRule(id, state));
            int scaledVeins = Math.max(1, (int) Math.round(base.veinsPerChunk() * densityMult));
            finalList.add(new OreRule(base.oreState(), base.minY(), base.maxY(), base.veinSize(), scaledVeins));
        }

        ACTIVE_ORE_RULES = List.copyOf(finalList);
    }

    private static OreRule inferDefaultRule(ResourceLocation id, BlockState state) {
        String path = id.getPath();
        if (path.contains("deepslate")) {
            return new OreRule(state, -64, 0, 7, 5);
        }
        if (path.contains("diamond") || path.contains("emerald") || path.contains("ancient_debris") || path.contains("mythic")) {
            return new OreRule(state, -64, 16, 5, 3);
        }
        if (path.contains("gold") || path.contains("redstone") || path.contains("lapis") || path.contains("mystic")) {
            return new OreRule(state, -48, 32, 7, 5);
        }
        if (path.contains("coal") || path.contains("copper") || path.contains("tin") || path.contains("iron")) {
            return new OreRule(state, -16, 64, 9, 8);
        }
        // Any other modded ore defaults to full underground range (-56 to 56)
        return new OreRule(state, -56, 56, 7, 5);
    }

    public static List<OreRule> getActiveOreRules() {
        if (ACTIVE_ORE_RULES.isEmpty()) {
            rebuildActiveRules();
        }
        return ACTIVE_ORE_RULES;
    }
}
