package net.corstagamingmods.mystictools.item.tool;

import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class MysticUtilityTools {

    // --- 1. Plasma Igniter (Ranged Block/Portal Ignition + In-World Block Smelting using FE!) ---
    public static class PlasmaIgniterItem extends Item implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;

        public PlasmaIgniterItem(int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots, Properties props) {
            super(props.stacksTo(1).fireResistant());
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
        }

        @Override public int getToolTier() { return tierNum; }
        @Override public long getBaseCapacity() { return cap.getAsLong(); }
        @Override public long getMaxTransfer() { return xfer.getAsLong(); }
        @Override public int getBaseUpgradeSlots() { return slots.getAsInt(); }
        @Override public boolean isDamageable(ItemStack stack) { return false; }
        @Override public boolean isBarVisible(ItemStack stack) { return true; }
        @Override public int getBarWidth(ItemStack stack) { return MysticToolHelper.getBarWidth(stack); }
        @Override public int getBarColor(ItemStack stack) { return MysticToolHelper.getBarColor(tierNum); }

        @Override
        public InteractionResult useOn(UseOnContext ctx) {
            Level level = ctx.getLevel();
            BlockPos pos = ctx.getClickedPos();
            ItemStack stack = ctx.getItemInHand();
            Player player = ctx.getPlayer();

            if (!MysticToolHelper.hasPower(stack)) return InteractionResult.FAIL;

            // Sneak + Right-Click a block -> Plasma-Smelt that block in-world!
            if (player != null && player.isShiftKeyDown()) {
                BlockState state = level.getBlockState(pos);
                ItemStack input = new ItemStack(state.getBlock().asItem());
                if (!input.isEmpty() && level instanceof ServerLevel sl) {
                    var recipeOpt = sl.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), sl);
                    if (recipeOpt.isPresent()) {
                        ItemStack out = recipeOpt.get().value().getResultItem(sl.registryAccess()).copy();
                        if (!out.isEmpty() && out.getItem() instanceof BlockItem bi && MysticToolHelper.consumeEnergy(stack, 150L)) {
                            sl.setBlockAndUpdate(pos, bi.getBlock().defaultBlockState());
                            sl.sendParticles(ParticleTypes.FLAME, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 12, 0.3, 0.3, 0.3, 0.02);
                            sl.playSound(null, pos, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 0.8F, 1.35F);
                            return InteractionResult.SUCCESS;
                        }
                    }
                }
            }

            // Normal Right-Click -> Ignite fire / Nether Portal cleanly
            BlockPos firePos = pos.relative(ctx.getClickedFace());
            if (BaseFireBlock.canBePlacedAt(level, firePos, ctx.getHorizontalDirection()) && MysticToolHelper.consumeEnergy(stack, 50L)) {
                level.playSound(player, firePos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 1.0F, 1.2F);
                if (!level.isClientSide()) {
                    level.setBlockAndUpdate(firePos, BaseFireBlock.getState(level, firePos));
                }
                return InteractionResult.sidedSuccess(level.isClientSide());
            }
            return InteractionResult.PASS;
        }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            // Ranged Plasma Beam Ignition up to 16 + tier*8 blocks!
            BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE);
            if (hit.getType() == HitResult.Type.BLOCK) {
                BlockPos firePos = hit.getBlockPos().relative(hit.getDirection());
                if (BaseFireBlock.canBePlacedAt(level, firePos, player.getDirection()) && MysticToolHelper.consumeEnergy(stack, 100L)) {
                    level.playSound(player, firePos, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 0.8F, 1.4F);
                    if (!level.isClientSide() && level instanceof ServerLevel sl) {
                        sl.setBlockAndUpdate(firePos, BaseFireBlock.getState(sl, firePos));
                        sl.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, firePos.getX() + 0.5, firePos.getY() + 0.3, firePos.getZ() + 0.5, 10, 0.2, 0.2, 0.2, 0.02);
                    }
                    return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                }
            }
            return InteractionResultHolder.pass(stack);
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            tooltip.add(Component.literal("• Sneak + Right-Click Block: Plasma-Smelt in-world").withStyle(ChatFormatting.GOLD));
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }

    // --- 2. Chromatic Shears (Animated Rainbow Shears + Toggleable Random Colored Wool Mode!) ---
    public static class ChromaticShearsItem extends ShearsItem implements IMysticPoweredTool {
        private static final Item[] ALL_WOOL = {
                Items.WHITE_WOOL, Items.ORANGE_WOOL, Items.MAGENTA_WOOL, Items.LIGHT_BLUE_WOOL,
                Items.YELLOW_WOOL, Items.LIME_WOOL, Items.PINK_WOOL, Items.GRAY_WOOL,
                Items.LIGHT_GRAY_WOOL, Items.CYAN_WOOL, Items.PURPLE_WOOL, Items.BLUE_WOOL,
                Items.BROWN_WOOL, Items.GREEN_WOOL, Items.RED_WOOL, Items.BLACK_WOOL
        };

        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;

        public ChromaticShearsItem(int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots, Properties props) {
            super(props.stacksTo(1).fireResistant());
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
        }

        @Override public int getToolTier() { return tierNum; }
        @Override public long getBaseCapacity() { return cap.getAsLong(); }
        @Override public long getMaxTransfer() { return xfer.getAsLong(); }
        @Override public int getBaseUpgradeSlots() { return slots.getAsInt(); }
        @Override public boolean isDamageable(ItemStack stack) { return false; }
        @Override public boolean isBarVisible(ItemStack stack) { return true; }
        @Override public int getBarWidth(ItemStack stack) { return MysticToolHelper.getBarWidth(stack); }
        @Override public int getBarColor(ItemStack stack) { return MysticToolHelper.getBarColor(tierNum); }

        @Override
        public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
            if (target instanceof Sheep sheep && !sheep.level().isClientSide() && sheep.readyForShearing() && MysticToolHelper.consumeEnergy(stack, 40L)) {
                boolean rainbowWool = MysticArmorItem.isModuleSettingEnabled(stack, "chromatic_wool", true);
                sheep.setSheared(true);
                int count = 1 + player.getRandom().nextInt(3);
                for (int i = 0; i < count; i++) {
                    Item woolItem = rainbowWool
                            ? ALL_WOOL[player.getRandom().nextInt(ALL_WOOL.length)]
                            : Block.byItem(Items.WHITE_WOOL).asItem();
                    if (!rainbowWool) {
                        // Use sheep's natural wool color
                        ItemEntity drop = sheep.spawnAtLocation(net.minecraft.world.level.block.Blocks.WHITE_WOOL, 1);
                        if (drop != null) {
                            drop.setItem(new ItemStack(switch (sheep.getColor()) {
                                case ORANGE -> Items.ORANGE_WOOL;
                                case MAGENTA -> Items.MAGENTA_WOOL;
                                case LIGHT_BLUE -> Items.LIGHT_BLUE_WOOL;
                                case YELLOW -> Items.YELLOW_WOOL;
                                case LIME -> Items.LIME_WOOL;
                                case PINK -> Items.PINK_WOOL;
                                case GRAY -> Items.GRAY_WOOL;
                                case LIGHT_GRAY -> Items.LIGHT_GRAY_WOOL;
                                case CYAN -> Items.CYAN_WOOL;
                                case PURPLE -> Items.PURPLE_WOOL;
                                case BLUE -> Items.BLUE_WOOL;
                                case BROWN -> Items.BROWN_WOOL;
                                case GREEN -> Items.GREEN_WOOL;
                                case RED -> Items.RED_WOOL;
                                case BLACK -> Items.BLACK_WOOL;
                                default -> Items.WHITE_WOOL;
                            }, 1));
                        }
                    } else {
                        sheep.spawnAtLocation(woolItem, 1);
                    }
                }
                sheep.level().playSound(null, sheep, SoundEvents.SHEEP_SHEAR, SoundSource.PLAYERS, 1.0F, 1.2F);
                return InteractionResult.SUCCESS;
            }
            return super.interactLivingEntity(stack, player, target, hand);
        }
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            boolean rainbowWool = MysticArmorItem.isModuleSettingEnabled(stack, "chromatic_wool", true);
            tooltip.add(Component.literal("Chromatic Wool Mode: " + (rainbowWool ? "ON (Random Colors)" : "OFF"))
                    .withStyle(rainbowWool ? ChatFormatting.LIGHT_PURPLE : ChatFormatting.GRAY));
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }
    // --- 3. Arcane Angler (FE-Powered Fishing Rod) ---
    public static class ArcaneAnglerItem extends FishingRodItem implements IMysticPoweredTool {
        private final int tierNum;
        private final LongSupplier cap, xfer;
        private final IntSupplier slots;
        public ArcaneAnglerItem(int tierNum, LongSupplier cap, LongSupplier xfer, IntSupplier slots, Properties props) {
            super(props.stacksTo(1).fireResistant());
            this.tierNum = tierNum;
            this.cap = cap;
            this.xfer = xfer;
            this.slots = slots;
        }
        @Override public int getToolTier() { return tierNum; }
        @Override public long getBaseCapacity() { return cap.getAsLong(); }
        @Override public long getMaxTransfer() { return xfer.getAsLong(); }
        @Override public int getBaseUpgradeSlots() { return slots.getAsInt(); }
        @Override public boolean isDamageable(ItemStack stack) { return false; }
        @Override public boolean isBarVisible(ItemStack stack) { return true; }
        @Override public int getBarWidth(ItemStack stack) { return MysticToolHelper.getBarWidth(stack); }
        @Override public int getBarColor(ItemStack stack) { return MysticToolHelper.getBarColor(tierNum); }
        @Override
        public InteractionResultHolder use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!MysticToolHelper.consumeEnergy(stack, 30L)) return InteractionResultHolder.fail(stack);
            return super.use(level, player, hand);
        }
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext ctx, List tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, ctx, tooltip, flag);
            MysticToolHelper.appendToolTooltip(stack, tierNum, tooltip);
        }
    }
}