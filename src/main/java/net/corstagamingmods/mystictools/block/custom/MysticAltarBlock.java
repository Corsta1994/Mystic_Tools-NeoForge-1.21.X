package net.corstagamingmods.mystictools.block.custom;

import com.mojang.serialization.MapCodec;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.block.entity.machine.MysticAltarBlockEntity;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class MysticAltarBlock extends BaseEntityBlock {
    public static final MapCodec<MysticAltarBlock> CODEC = simpleCodec(props -> new MysticAltarBlock());
    public static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 14, 15);

    public MysticAltarBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_PURPLE)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 12.0F)
                .sound(SoundType.STONE)
                .noOcclusion()
                .lightLevel(state -> 7));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() { return CODEC; }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MysticAltarBlockEntity(pos, state);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof MysticAltarBlockEntity altar)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        // 1. Mystic Wrench in Configure mode toggles Auto-Start vs Manual/Redstone
        if (stack.getItem() instanceof MysticWrenchItem
                && MysticWrenchItem.getMode(stack) == MysticWrenchItem.WrenchMode.CONFIGURE) {
            if (!level.isClientSide()) {
                altar.toggleAutoStart(player);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }

        ItemStack onAltar = altar.inventory.getStackInSlot(0);

        // 2. Empty Altar + Holding an Item -> Place 1 item onto center
        if (onAltar.isEmpty() && !stack.isEmpty() && !altar.isCrafting()) {
            if (!level.isClientSide()) {
                altar.inventory.setStackInSlot(0, stack.copyWithCount(1));
                stack.shrink(1);
                level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1.0F, 1.6F);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }

        // 3. Occupied Altar + Empty Hand -> Sneak takes item off; Normal Right-Click starts the Ritual!
        if (!onAltar.isEmpty() && stack.isEmpty() && !altar.isCrafting()) {
            if (!level.isClientSide()) {
                if (player.isShiftKeyDown()) {
                    ItemStack extracted = altar.inventory.extractItem(0, 1, false);
                    player.setItemInHand(hand, extracted);
                    level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1.0F, 1.0F);
                } else {
                    altar.tryStartCraft(player);
                }
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (state.getBlock() != newState.getBlock()) {
            if (level.getBlockEntity(pos) instanceof MysticAltarBlockEntity altar) {
                altar.drops();
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) return null;
        return createTickerHelper(type, CustomBlockEntities.MYSTIC_ALTAR_BE.get(), MysticAltarBlockEntity::serverTick);
    }
}