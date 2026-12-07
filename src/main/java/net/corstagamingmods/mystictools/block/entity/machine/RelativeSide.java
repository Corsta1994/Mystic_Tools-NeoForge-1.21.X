package net.corstagamingmods.mystictools.block.entity.machine;

import net.minecraft.core.Direction;

public enum RelativeSide {
    FRONT, BACK, LEFT, RIGHT, TOP, BOTTOM;

    public static RelativeSide fromWorldDirection(Direction blockFacing, Direction worldSide) {
        if (worldSide == Direction.UP) return TOP;
        if (worldSide == Direction.DOWN) return BOTTOM;
        if (worldSide == blockFacing) return FRONT;
        if (worldSide == blockFacing.getOpposite()) return BACK;
        // Looking at the FRONT face: Left is clockwise, Right is counter-clockwise
        if (worldSide == blockFacing.getClockWise()) return LEFT;
        return RIGHT;
    }
}
