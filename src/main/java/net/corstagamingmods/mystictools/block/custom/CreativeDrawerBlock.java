package net.corstagamingmods.mystictools.block.custom;

import com.mojang.serialization.MapCodec;
import net.corstagamingmods.mystictools.block.entity.machine.CreativeDrawerBlockEntity;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class CreativeDrawerBlock extends BaseEntityBlock {
    public static final MapCodec<CreativeDrawerBlock> CODEC = simpleCodec(CreativeDrawerBlock::new);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    public CreativeDrawerBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    public CreativeDrawerBlock() {
        this(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_PURPLE)
                .strength(-1.0F, 3600000.0F)
                .sound(SoundType.NETHERITE_BLOCK));
    }

    @Override protected MapCodec<? extends BaseEntityBlock> codec() { return CODEC; }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CreativeDrawerBlockEntity(pos, state);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.getItem() instanceof MysticWrenchItem) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (stack.isEmpty() || player.isShiftKeyDown()) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (level.getBlockEntity(pos) instanceof CreativeDrawerBlockEntity drawer && drawer.getCoreItem().isEmpty()) {
            if (!level.isClientSide()) {
                if (!net.corstagamingmods.mystictools.config.CreativeBlocksConfig.ALLOW_CHANGE_STORED_TYPE.get()) {
                    player.displayClientMessage(Component.literal("Setting Creative Drawer items is disabled in config!").withStyle(ChatFormatting.RED), true);
                    return ItemInteractionResult.FAIL;
                }
                if (net.corstagamingmods.mystictools.config.CreativeBlocksConfig.ENFORCE_BLACKLIST_TAGS.get()
                        && stack.is(net.corstagamingmods.mystictools.util.MysticTagRegister.CREATIVE_DRAWER_BLACKLIST)) {
                    player.displayClientMessage(Component.literal("That item is blacklisted from Creative Drawers!").withStyle(ChatFormatting.RED), true);
                    return ItemInteractionResult.FAIL;
                }
                boolean hasCustomNbt = !stack.getComponentsPatch().isEmpty();
                if (hasCustomNbt
                        && !net.corstagamingmods.mystictools.config.CreativeBlocksConfig.ALLOW_NBT_ITEMS.get()
                        && !stack.is(net.corstagamingmods.mystictools.util.MysticTagRegister.CREATIVE_DRAWER_NBT_WHITELIST)) {
                    player.displayClientMessage(Component.literal("NBT items are disabled in Creative Drawers!").withStyle(ChatFormatting.RED), true);
                    return ItemInteractionResult.FAIL;
                }

                drawer.setCoreItem(stack.copyWithCount(1));
                level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 0.8F, 1.3F);
                player.displayClientMessage(Component.literal("Creative Core set to: ")
                        .withStyle(ChatFormatting.LIGHT_PURPLE)
                        .append(stack.getHoverName().copy().withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD)), true);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }


    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            if (level.getBlockEntity(pos) instanceof CreativeDrawerBlockEntity drawer) {
                serverPlayer.openMenu(drawer, buf -> buf.writeBlockPos(pos));
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    protected void attack(BlockState state, Level level, BlockPos pos, Player player) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof CreativeDrawerBlockEntity drawer) {
            ItemStack core = drawer.getCoreItem();
            if (!core.isEmpty()) {
                int count = player.isShiftKeyDown() ? core.getMaxStackSize() : 1;
                ItemStack give = drawer.createDispensedStack(count);
                if (!player.getInventory().add(give)) {
                    player.drop(give, false);
                }
                level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.4F, 1.4F);
            }
        }
        super.attack(state, level, pos, player);
    }
}
