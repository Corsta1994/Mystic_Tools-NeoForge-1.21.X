package net.corstagamingmods.mystictools.block.baseblocks;

import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class BaseCropBlock extends CropBlock {
    public BaseCropBlock(Properties properties) {
        super(properties);
    }
    @Override
    public IntegerProperty getAgeProperty() {
        return AGE;
    }
}
