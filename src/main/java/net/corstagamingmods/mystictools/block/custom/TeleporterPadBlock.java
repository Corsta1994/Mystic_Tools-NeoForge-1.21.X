package net.corstagamingmods.mystictools.block.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public class TeleporterPadBlock extends Block {
    public static final BooleanProperty GENERATED = BooleanProperty.create("generated");
    public static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 3, 15);

    public TeleporterPadBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_CYAN)
                .strength(3.0F, 8.0F)
                .sound(SoundType.AMETHYST)
                .lightLevel(state -> 7)
                .noOcclusion()
                .forceSolidOn());
        this.registerDefaultState(this.stateDefinition.any().setValue(GENERATED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(GENERATED);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        if (state.getValue(GENERATED)) {
            return List.of(); // Auto-spawned Mining Dimension arrival pads drop nothing to prevent pad farming!
        }
        return List.of(new ItemStack(this.asItem()));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            player.displayClientMessage(
                    Component.literal("Teleporter Pad [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "] — Sneak + Right-Click with a Warp Linker to bind!")
                            .withStyle(ChatFormatting.AQUA),
                    true
            );
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
