package net.corstagamingmods.mystictools.event;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.item.armor.MysticArmorItem;
import net.corstagamingmods.mystictools.item.tool.MysticToolHelper;
import net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool;
import net.corstagamingmods.mystictools.item.tool.ToolUpgradeItem.ToolModuleType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.*;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class MysticToolEvents {

    private static final Set<UUID> ACTIVE_MINERS = new HashSet<>();

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (!(event.getPlayer() instanceof ServerPlayer player)) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (ACTIVE_MINERS.contains(player.getUUID())) return;

        ItemStack tool = player.getMainHandItem();
        if (!(tool.getItem() instanceof IMysticPoweredTool) || !MysticToolHelper.hasPower(tool)) return;

        BlockPos origin = event.getPos();
        BlockState originState = event.getState();

        // Determine Area Excavation Radius (0 = 1x1, 1 = 3x3, 2 = 5x5, 3 = 7x7)
        int aoeRadius = 0;
        if (MysticToolHelper.hasModule(tool, ToolModuleType.AREA_EXCAVATION)
                && MysticArmorItem.isModuleSettingEnabled(tool, "aoe_enabled", true)) {
            aoeRadius = Math.max(0, Math.min(3, MysticArmorItem.getModuleSettingInt(tool, "aoe_radius", 1)));
        }

        boolean doVeinTimber = player.isShiftKeyDown()
                && MysticToolHelper.hasModule(tool, ToolModuleType.VEIN_TIMBER)
                && MysticArmorItem.isModuleSettingEnabled(tool, "vein_enabled", true)
                && (originState.is(Tags.Blocks.ORES) || originState.is(BlockTags.LOGS));

        if (aoeRadius <= 0 && !doVeinTimber && !MysticToolHelper.hasModule(tool, ToolModuleType.SMELT_FORTUNE)
                && !MysticToolHelper.hasModule(tool, ToolModuleType.MAGNET_VOID)) {
            return;
        }

        List<BlockPos> targets = new ArrayList<>();
        if (doVeinTimber) {
            collectConnectedVeins(level, origin, originState.getBlock(), targets, 64);
        } else if (aoeRadius > 0) {
            HitResult hit = player.pick(6.0, 0.0F, false);
            Direction face = (hit instanceof BlockHitResult bhr) ? bhr.getDirection() : Direction.UP;
            for (int a = -aoeRadius; a <= aoeRadius; a++) {
                for (int b = -aoeRadius; b <= aoeRadius; b++) {
                    if (a == 0 && b == 0) continue;
                    BlockPos p = switch (face.getAxis()) {
                        case Y -> origin.offset(a, 0, b);
                        case X -> origin.offset(0, a, b);
                        case Z -> origin.offset(a, b, 0);
                    };
                    BlockState bs = level.getBlockState(p);
                    if (!bs.isAir() && bs.getDestroySpeed(level, p) >= 0 && tool.isCorrectToolForDrops(bs)) {
                        targets.add(p);
                    }
                }
            }
        }

        boolean autoSmelt = MysticToolHelper.hasModule(tool, ToolModuleType.SMELT_FORTUNE)
                && MysticArmorItem.isModuleSettingEnabled(tool, "auto_smelt", true);
        boolean magnetDrops = MysticToolHelper.hasModule(tool, ToolModuleType.MAGNET_VOID)
                && MysticArmorItem.isModuleSettingEnabled(tool, "magnet_drops", true);
        boolean voidJunk = MysticToolHelper.hasModule(tool, ToolModuleType.MAGNET_VOID)
                && MysticArmorItem.isModuleSettingEnabled(tool, "void_junk", false);

        ACTIVE_MINERS.add(player.getUUID());
        try {
            // Process extra AoE / Vein blocks
            for (BlockPos p : targets) {
                if (!MysticToolHelper.consumeEnergy(tool, 25L)) break;
                BlockState bs = level.getBlockState(p);
                List<ItemStack> drops = Block.getDrops(bs, level, p, level.getBlockEntity(p), player, tool);
                level.destroyBlock(p, false, player);
                handleProcessedDrops(level, player, p, drops, autoSmelt, magnetDrops, voidJunk);
            }

            // Also process origin block drops if Auto-Smelt, Magnet, or Void Junk is active
            if (autoSmelt || magnetDrops || voidJunk) {
                event.setCanceled(true);
                List<ItemStack> originDrops = Block.getDrops(originState, level, origin, level.getBlockEntity(origin), player, tool);
                level.destroyBlock(origin, false, player);
                handleProcessedDrops(level, player, origin, originDrops, autoSmelt, magnetDrops, voidJunk);
            }
        } finally {
            ACTIVE_MINERS.remove(player.getUUID());
        }
    }

    private static void collectConnectedVeins(ServerLevel level, BlockPos start, Block targetBlock, List<BlockPos> out, int maxBlocks) {
        Queue<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty() && out.size() < maxBlocks) {
            BlockPos cur = queue.poll();
            if (!cur.equals(start)) out.add(cur);
            for (BlockPos neighbor : BlockPos.betweenClosed(cur.offset(-1, -1, -1), cur.offset(1, 1, 1))) {
                BlockPos imm = neighbor.immutable();
                if (!visited.contains(imm) && level.getBlockState(imm).is(targetBlock)) {
                    visited.add(imm);
                    queue.add(imm);
                }
            }
        }
    }

    private static void handleProcessedDrops(ServerLevel level, ServerPlayer player, BlockPos pos,
                                             List<ItemStack> drops, boolean autoSmelt, boolean magnetDrops, boolean voidJunk) {
        for (ItemStack drop : drops) {
            if (drop.isEmpty()) continue;
            if (voidJunk && (drop.is(Blocks.COBBLESTONE.asItem()) || drop.is(Blocks.DIRT.asItem())
                    || drop.is(Blocks.NETHERRACK.asItem()) || drop.is(Blocks.GRAVEL.asItem()))) {
                continue;
            }
            ItemStack finalDrop = drop;
            if (autoSmelt) {
                var smeltOpt = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(drop), level);
                if (smeltOpt.isPresent()) {
                    ItemStack smelted = smeltOpt.get().value().getResultItem(level.registryAccess()).copy();
                    if (!smelted.isEmpty()) {
                        smelted.setCount(drop.getCount());
                        finalDrop = smelted;
                    }
                }
            }
            if (magnetDrops) {
                if (!player.getInventory().add(finalDrop)) {
                    level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, finalDrop));
                }
            } else {
                level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, finalDrop));
            }
        }
    }
}
