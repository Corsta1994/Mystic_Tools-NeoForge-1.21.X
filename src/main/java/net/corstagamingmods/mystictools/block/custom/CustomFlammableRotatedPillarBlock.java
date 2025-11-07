package net.corstagamingmods.mystictools.block.custom;

import net.corstagamingmods.mystictools.block.BlockRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;

public class CustomFlammableRotatedPillarBlock extends RotatedPillarBlock {
    public CustomFlammableRotatedPillarBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
    }

    @Override
    public @Nullable BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
        if(context.getItemInHand().getItem()instanceof AxeItem) {
            if(state.is(BlockRegister.BLOODWOOD_LOG)) {
                    BlockRegister.STRIPPED_BLOODWOOD_LOG.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
                    }
            if(state.is(BlockRegister.BLOODWOOD_WOOD)) {
                    BlockRegister.STRIPPED_BLOODWOOD_WOOD.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
                    }
            if(state.is(BlockRegister.BOW_ELDER_LOG)) {
                    BlockRegister.STRIPPED_BOW_ELDER_LOG.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
                    }
            if(state.is(BlockRegister.BOW_ELDER_WOOD)) {
                    BlockRegister.STRIPPED_BOW_ELDER_WOOD.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
                    }
            if(state.is(BlockRegister.PURPLE_HEART_LOG)) {
                    BlockRegister.STRIPPED_PURPLE_HEART_LOG.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
                    }
            if(state.is(BlockRegister.PURPLE_HEART_WOOD)) {
                    BlockRegister.STRIPPED_PURPLE_HEART_WOOD.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
                    }
            if(state.is(BlockRegister.ENCHANTED_MYSTIC_LOG)) {
                    BlockRegister.STRIPPED_ENCHANTED_MYSTIC_LOG.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
                    }
            if(state.is(BlockRegister.ENCHANTED_MYSTIC_WOOD)) {
                    BlockRegister.STRIPPED_ENCHANTED_MYSTIC_WOOD.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
                    }
        }
        return super.getToolModifiedState(state, context, itemAbility, simulate);
    }
}
