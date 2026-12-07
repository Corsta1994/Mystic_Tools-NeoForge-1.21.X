package net.corstagamingmods.mystictools.block.baseblocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.IntSupplier;

public class BaseSaplingBlock extends SaplingBlock implements BonemealableBlock {
    private final IntSupplier growthRollChance;
    private int getSafeGrowthRoll() {
        try {
            return Math.max(1, this.growthRollChance.getAsInt());
        } catch (IllegalStateException e) {
            return 3; // Fallback if config isn't loaded yet
        }
    }


    // Default constructor matching vanilla speed (1-in-7)
    public BaseSaplingBlock(TreeGrower treeGrower, Properties properties) {
        this(treeGrower, properties, () -> 7);
    }

    // Configurable constructor: lower number = faster growth (minimum 1)
    public BaseSaplingBlock(TreeGrower treeGrower, Properties properties, IntSupplier growthRollChance) {
        super(treeGrower, properties);
        this.growthRollChance = growthRollChance;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!level.isAreaLoaded(pos, 1)) return;
        int roll = getSafeGrowthRoll();
//        int roll = Math.max(1, this.growthRollChance.getAsInt());
        if (level.getMaxLocalRawBrightness(pos.above()) >= 9 && random.nextInt(roll) == 0) {
            this.advanceTree(level, pos, state, random);
        }
    }
}