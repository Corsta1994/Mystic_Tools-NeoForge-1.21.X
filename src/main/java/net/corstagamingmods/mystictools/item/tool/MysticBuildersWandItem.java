package net.corstagamingmods.mystictools.item.tool;

import net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class MysticBuildersWandItem extends Item implements IMysticPoweredTool {

    private final boolean isExchangeWand;

    public MysticBuildersWandItem(boolean isExchangeWand, Properties props) {
        super(props.stacksTo(1).fireResistant());
        this.isExchangeWand = isExchangeWand;
    }

    @Override public int getToolTier() { return 3; }
    @Override public long getBaseCapacity() { return 2_500_000L; }
    @Override public long getMaxTransfer() { return 100_000L; }
    @Override public int getBaseUpgradeSlots() { return 3; }
    @Override public boolean isDamageable(ItemStack stack) { return false; }
    @Override public boolean isBarVisible(ItemStack stack) { return true; }
    @Override public int getBarWidth(ItemStack stack) { return MysticToolHelper.getBarWidth(stack); }
    @Override public int getBarColor(ItemStack stack) { return isExchangeWand ? 0x38BDF8 : 0xC084FC; }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        Level level = ctx.getLevel();
        Player player = ctx.getPlayer();
        BlockPos clicked = ctx.getClickedPos();
        Direction face = ctx.getClickedFace();
        ItemStack wand = ctx.getItemInHand();

        if (player == null || !MysticToolHelper.hasPower(wand)) return InteractionResult.PASS;
        BlockState targetState = level.getBlockState(clicked);
        if (targetState.isAir() || targetState.getDestroySpeed(level, clicked) < 0) return InteractionResult.PASS;

        // Exchange Wand: Sneak + Right-Click selects target block type
        if (isExchangeWand && player.isShiftKeyDown()) {
            if (!level.isClientSide()) {
                ResourceLocation id = BuiltInRegistries.BLOCK.getKey(targetState.getBlock());
                CustomData existing = wand.get(DataComponents.CUSTOM_DATA);
                CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
                tag.putString("ExchangeBlock", id.toString());
                CustomData.set(DataComponents.CUSTOM_DATA, wand, tag);
                player.displayClientMessage(Component.literal("Exchange Target: " + targetState.getBlock().getName().getString())
                        .withStyle(ChatFormatting.AQUA), true);
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }

        if (level.isClientSide()) return InteractionResult.SUCCESS;

        int radius = 2; // 5x5 plane
        int placedCount = 0;

        if (!isExchangeWand) {
            // Architect's Spatial Wand: Extends matching face blocks outward!
            Item blockItem = targetState.getBlock().asItem();
            for (int a = -radius; a <= radius; a++) {
                for (int b = -radius; b <= radius; b++) {
                    BlockPos srcPos = offsetOnFacePlane(clicked, face, a, b);
                    BlockPos placePos = srcPos.relative(face);
                    if (level.getBlockState(srcPos).is(targetState.getBlock()) && level.getBlockState(placePos).canBeReplaced()) {
                        if (consumeBlockFromInventory(player, blockItem) && MysticToolHelper.consumeEnergy(wand, 25L)) {
                            level.setBlockAndUpdate(placePos, targetState);
                            placedCount++;
                        }
                    }
                }
            }
        } else {
            // Transmutation Exchange Wand: Swaps matching blocks in a 5x5 plane with the selected block!
            CustomData data = wand.get(DataComponents.CUSTOM_DATA);
            String chosenId = data != null ? data.copyTag().getString("ExchangeBlock") : "";
            ResourceLocation rl = ResourceLocation.tryParse(chosenId);
            if (rl == null || !BuiltInRegistries.BLOCK.containsKey(rl)) {
                player.displayClientMessage(Component.literal("Sneak + Right-Click a block first to select replacement block!")
                        .withStyle(ChatFormatting.YELLOW), true);
                return InteractionResult.FAIL;
            }
            Block replacement = BuiltInRegistries.BLOCK.get(rl);
            if (replacement == targetState.getBlock()) return InteractionResult.PASS;

            Item reqItem = replacement.asItem();
            for (int a = -radius; a <= radius; a++) {
                for (int b = -radius; b <= radius; b++) {
                    BlockPos p = offsetOnFacePlane(clicked, face, a, b);
                    if (level.getBlockState(p).is(targetState.getBlock())) {
                        if (consumeBlockFromInventory(player, reqItem) && MysticToolHelper.consumeEnergy(wand, 40L)) {
                            ItemStack returned = new ItemStack(targetState.getBlock().asItem());
                            level.setBlockAndUpdate(p, replacement.defaultBlockState());
                            if (!player.isCreative() && !returned.isEmpty() && !player.getInventory().add(returned)) {
                                player.drop(returned, false);
                            }
                            placedCount++;
                        }
                    }
                }
            }
        }

        if (placedCount > 0) {
            var sound = targetState.getSoundType(level, clicked, player);
            level.playSound(null, clicked, sound.getPlaceSound(), SoundSource.BLOCKS, 0.8F, 1.1F);
        }
        return InteractionResult.SUCCESS;
    }

    private static BlockPos offsetOnFacePlane(BlockPos origin, Direction face, int a, int b) {
        return switch (face.getAxis()) {
            case Y -> origin.offset(a, 0, b);
            case X -> origin.offset(0, a, b);
            case Z -> origin.offset(a, b, 0);
        };
    }

    private static boolean consumeBlockFromInventory(Player player, Item item) {
        if (player.isCreative()) return true;
        if (item == null || item == net.minecraft.world.item.Items.AIR) return false;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack s = player.getInventory().getItem(i);
            if (s.is(item)) {
                s.shrink(1);
                return true;
            }
        }
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, ctx, tooltip, flag);
        if (isExchangeWand) {
            tooltip.add(Component.literal("• Sneak + Right-Click: Select Target Block").withStyle(ChatFormatting.AQUA));
            tooltip.add(Component.literal("• Right-Click: Swap 5x5 Matching Blocks").withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.add(Component.literal("• Right-Click: Extend 5x5 Matching Block Face").withStyle(ChatFormatting.AQUA));
        }
        MysticToolHelper.appendToolTooltip(stack, 3, tooltip);
    }
}