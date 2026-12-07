package net.corstagamingmods.mystictools.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.corstagamingmods.mystictools.config.WorldAndCommandsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class MiningChunkGenerator extends ChunkGenerator {

    public static final MapCodec<MiningChunkGenerator> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            Biome.CODEC.fieldOf("biome").forGetter(gen -> gen.biome)
    ).apply(inst, MiningChunkGenerator::new));

    private static volatile @Nullable ChunkGenerator OVERWORLD_DELEGATE = null;
    private static volatile @Nullable RandomState OVERWORLD_RANDOM_STATE = null;
    private final Holder<Biome> biome;

    public MiningChunkGenerator(Holder<Biome> biome) {
        super(new FixedBiomeSource(biome));
        this.biome = biome;
    }

    /** Called on ServerAboutToStart/ServerStarted so OVERWORLD_CLONE uses the exact Overworld BiomeSource & RandomState! */
    public static void bindOverworldDelegate(ServerLevel overworld) {
        OVERWORLD_DELEGATE = overworld.getChunkSource().getGenerator();
        OVERWORLD_RANDOM_STATE = overworld.getChunkSource().randomState();
    }

    private static boolean isOverworldClone() {
        String style = WorldAndCommandsConfig.MINING_DIM_TERRAIN_STYLE.get().toUpperCase();
        return ("OVERWORLD_CLONE".equals(style) || "OVERWORLD_HILLS".equals(style))
                && OVERWORLD_DELEGATE != null && OVERWORLD_RANDOM_STATE != null;
    }

    @Override
    public BiomeSource getBiomeSource() {
        return isOverworldClone() && OVERWORLD_DELEGATE != null
                ? OVERWORLD_DELEGATE.getBiomeSource()
                : super.getBiomeSource();
    }

    @Override
    public CompletableFuture<ChunkAccess> createBiomes(RandomState randomState, Blender blender, StructureManager structureManager, ChunkAccess chunk) {
        if (isOverworldClone() && OVERWORLD_DELEGATE != null && OVERWORLD_RANDOM_STATE != null) {
            return OVERWORLD_DELEGATE.createBiomes(OVERWORLD_RANDOM_STATE, blender, structureManager, chunk);
        }
        return super.createBiomes(randomState, blender, structureManager, chunk);
    }


    @Override
    protected MapCodec<? extends ChunkGenerator> codec() {
        return CODEC;
    }

    @Override
    public void applyCarvers(WorldGenRegion level, long seed, RandomState random, BiomeManager biomeManager,
                             StructureManager structureManager, ChunkAccess chunk, GenerationStep.Carving step) {
        if (isOverworldClone() && OVERWORLD_DELEGATE != null && OVERWORLD_RANDOM_STATE != null) {
            OVERWORLD_DELEGATE.applyCarvers(level, seed, OVERWORLD_RANDOM_STATE, biomeManager, structureManager, chunk, step);
        }
    }

    @Override
    public void buildSurface(WorldGenRegion level, StructureManager structureManager, RandomState random, ChunkAccess chunk) {
        if (isOverworldClone() && OVERWORLD_DELEGATE != null && OVERWORLD_RANDOM_STATE != null) {
            OVERWORLD_DELEGATE.buildSurface(level, structureManager, OVERWORLD_RANDOM_STATE, chunk);
        }
    }

    @Override
    public void applyBiomeDecoration(WorldGenLevel level, ChunkAccess chunk, StructureManager structureManager) {
        if (isOverworldClone() && OVERWORLD_DELEGATE != null) {
            OVERWORLD_DELEGATE.applyBiomeDecoration(level, chunk, structureManager);
        }
        RandomSource rng = RandomSource.create(chunk.getPos().toLong() ^ 0x4D5953544943L);
        generateOresInChunk(chunk, rng);
    }

    @Override
    public void spawnOriginalMobs(WorldGenRegion level) {
        if (isOverworldClone() && OVERWORLD_DELEGATE != null && WorldAndCommandsConfig.MINING_DIM_ALLOW_PASSIVE_MOBS.get()) {
            OVERWORLD_DELEGATE.spawnOriginalMobs(level);
        }
    }

    @Override
    public int getGenDepth() {
        return isOverworldClone() && OVERWORLD_DELEGATE != null ? OVERWORLD_DELEGATE.getGenDepth() : 384;
    }

    @Override
    public CompletableFuture<ChunkAccess> fillFromNoise(Blender blender, RandomState randomState, StructureManager structureManager, ChunkAccess chunk) {
        if (isOverworldClone() && OVERWORLD_DELEGATE != null && OVERWORLD_RANDOM_STATE != null) {
            return OVERWORLD_DELEGATE.fillFromNoise(blender, OVERWORLD_RANDOM_STATE, structureManager, chunk);
        }

        ChunkPos chunkPos = chunk.getPos();
        String style = WorldAndCommandsConfig.MINING_DIM_TERRAIN_STYLE.get().toUpperCase();
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

        int minY = chunk.getMinBuildHeight();
        int maxY = chunk.getMaxBuildHeight();

        for (int lx = 0; lx != 16; lx++) {
            for (int lz = 0; lz != 16; lz++) {
                int wx = chunkPos.getMinBlockX() + lx;
                int wz = chunkPos.getMinBlockZ() + lz;

                for (int y = minY; y != maxY; y++) {
                    mutable.set(lx, y, lz);

                    if (y == minY) {
                        chunk.setBlockState(mutable, Blocks.BEDROCK.defaultBlockState(), false);
                        continue;
                    }

                    if ("CRYSTAL_CAVERNS".equals(style)) {
                        if (y == 127) {
                            chunk.setBlockState(mutable, Blocks.BEDROCK.defaultBlockState(), false);
                            continue;
                        }
                        if (y > 127) continue;

                        double caveWave = Math.sin(wx * 0.06) * Math.cos(wz * 0.06) + Math.sin(y * 0.09) * 0.7;
                        if (y > -35 && y < 105 && caveWave > 0.35) continue;
                        chunk.setBlockState(mutable, (y < 0 ? Blocks.DEEPSLATE : Blocks.STONE).defaultBlockState(), false);
                    } else {
                        // FLAT_QUARRY
                        if (y > 64) continue;
                        if (y == 64) chunk.setBlockState(mutable, Blocks.GRASS_BLOCK.defaultBlockState(), false);
                        else if (y >= 61) chunk.setBlockState(mutable, Blocks.DIRT.defaultBlockState(), false);
                        else if (y < 0) chunk.setBlockState(mutable, Blocks.DEEPSLATE.defaultBlockState(), false);
                        else chunk.setBlockState(mutable, Blocks.STONE.defaultBlockState(), false);
                    }
                }
            }
        }

        Heightmap.primeHeightmaps(chunk, chunk.getPersistedStatus().heightmapsAfter());
        return CompletableFuture.completedFuture(chunk);
    }

    public static int generateOresInChunk(ChunkAccess chunk, RandomSource rng) {
        List<MiningOreManager.OreRule> rules = MiningOreManager.getActiveOreRules();
        if (rules.isEmpty()) return 0;

        int placedBlocks = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int minBuild = chunk.getMinBuildHeight() + 1;
        int maxBuild = chunk.getMaxBuildHeight() - 1;

        for (MiningOreManager.OreRule rule : rules) {
            int lowY = Mth.clamp(rule.minY(), minBuild, maxBuild);
            int highY = Mth.clamp(rule.maxY(), lowY, maxBuild);

            for (int v = 0; v != rule.veinsPerChunk(); v++) {
                int cx = rng.nextInt(16);
                int cz = rng.nextInt(16);
                int cy = lowY + (highY > lowY ? rng.nextInt(highY - lowY + 1) : 0);

                for (int b = 0; b != rule.veinSize(); b++) {
                    int bx = Mth.clamp(cx + rng.nextInt(3) - 1, 0, 15);
                    int by = Mth.clamp(cy + rng.nextInt(3) - 1, minBuild, maxBuild);
                    int bz = Mth.clamp(cz + rng.nextInt(3) - 1, 0, 15);
                    pos.set(bx, by, bz);

                    BlockState existing = chunk.getBlockState(pos);
                    if (existing.is(Blocks.STONE) || existing.is(Blocks.DEEPSLATE)) {
                        chunk.setBlockState(pos, rule.oreState(), false);
                        placedBlocks++;
                    }
                    cx = bx;
                    cy = by;
                    cz = bz;
                }
            }
        }
        return placedBlocks;
    }

    @Override
    public int getSeaLevel() {
        return isOverworldClone() && OVERWORLD_DELEGATE != null ? OVERWORLD_DELEGATE.getSeaLevel() : 63;
    }

    @Override
    public int getMinY() {
        return isOverworldClone() && OVERWORLD_DELEGATE != null ? OVERWORLD_DELEGATE.getMinY() : -64;
    }

    @Override
    public int getBaseHeight(int x, int z, Heightmap.Types type, LevelHeightAccessor level, RandomState random) {
        if (isOverworldClone() && OVERWORLD_DELEGATE != null && OVERWORLD_RANDOM_STATE != null) {
            return OVERWORLD_DELEGATE.getBaseHeight(x, z, type, level, OVERWORLD_RANDOM_STATE);
        }
        return 65;
    }

    @Override
    public NoiseColumn getBaseColumn(int x, int z, LevelHeightAccessor height, RandomState random) {
        if (isOverworldClone() && OVERWORLD_DELEGATE != null && OVERWORLD_RANDOM_STATE != null) {
            return OVERWORLD_DELEGATE.getBaseColumn(x, z, height, OVERWORLD_RANDOM_STATE);
        }
        int minY = height.getMinBuildHeight();
        int total = height.getHeight();
        BlockState[] states = new BlockState[total];
        for (int i = 0; i != total; i++) {
            int y = minY + i;
            if (y == minY) states[i] = Blocks.BEDROCK.defaultBlockState();
            else if (y > 64) states[i] = Blocks.AIR.defaultBlockState();
            else if (y == 64) states[i] = Blocks.GRASS_BLOCK.defaultBlockState();
            else if (y < 0) states[i] = Blocks.DEEPSLATE.defaultBlockState();
            else states[i] = Blocks.STONE.defaultBlockState();
        }
        return new NoiseColumn(minY, states);
    }
    @Override
    public void addDebugScreenInfo(List info, RandomState random, BlockPos pos) {
        info.add("Mystic Mining Style: " + WorldAndCommandsConfig.MINING_DIM_TERRAIN_STYLE.get());
    }
}