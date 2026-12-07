package net.corstagamingmods.mystictools.event;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.player.PlayerXpEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class TomeEvents {

    private static final ResourceLocation STEP_MOD_ID = ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "celestial_tome_step");
    private static final ThreadLocal<Boolean> IS_VEIN_MINING = ThreadLocal.withInitial(() -> false);

    /** Finds the player's active Tome (checks Curios "tome" slot first, then inventory/offhand) */
    public static ItemStack findActiveTome(Player player) {
        if (ModList.get().isLoaded("curios")) {
            ItemStack curioTome = CuriosTomeHelper.getEquippedTome(player);
            if (!curioTome.isEmpty()) return curioTome;
        }
        for (ItemStack hand : new ItemStack[]{player.getMainHandItem(), player.getOffhandItem()}) {
            if (hand.getItem() instanceof MysticTomeItem) return hand;
        }
        for (int i = 0; i != player.getInventory().getContainerSize(); i++) {
            ItemStack s = player.getInventory().getItem(i);
            if (s.getItem() instanceof MysticTomeItem) return s;
        }
        return ItemStack.EMPTY;
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        ItemStack tomeStack = findActiveTome(player);
        AttributeInstance stepAttr = player.getAttribute(Attributes.STEP_HEIGHT);

        if (tomeStack.isEmpty() || !(tomeStack.getItem() instanceof MysticTomeItem tome) || !MysticTomeItem.isMasterEnabled(tomeStack)) {
            if (stepAttr != null && stepAttr.hasModifier(STEP_MOD_ID)) {
                stepAttr.removeModifier(STEP_MOD_ID);
            }
            return;
        }

        // Celestial Step-Assist (1.25 blocks)
        if (stepAttr != null) {
            boolean wantStep = tome.getTier() >= 3
                    && MysticTomeItem.getAbilityFlag(tomeStack, "AbilityStep", true)
                    && MysticTomeItem.getEnergy(tomeStack) > 0;
            if (wantStep && !stepAttr.hasModifier(STEP_MOD_ID)) {
                stepAttr.addTransientModifier(new AttributeModifier(STEP_MOD_ID, 0.65, AttributeModifier.Operation.ADD_VALUE));
            } else if (!wantStep && stepAttr.hasModifier(STEP_MOD_ID)) {
                stepAttr.removeModifier(STEP_MOD_ID);
            }
        }

        // Run energy drain & potion application once per second (every 20 ticks)
        if (player.tickCount % 20 != 0) return;

        NonNullList<ItemStack> contents = MysticTomeItem.loadContents(tomeStack, player.registryAccess());
        int unlocked = tome.getUnlockedSlots();
        long totalCost = 0L;

        for (int i = 0; i != unlocked; i++) {
            if (!MysticTomeItem.isSlotEnabled(tomeStack, i)) continue;
            ItemStack item = contents.get(i);
            if (item.isEmpty()) continue;

            if (item.getItem() instanceof BlockItem) {
                totalCost += CuriosAndUtilityConfig.TOME_FE_PER_ACTIVE_BLOCK.get() * 20L;
            } else if (tome.getTier() >= 2 && item.has(DataComponents.POTION_CONTENTS)) {
                totalCost += CuriosAndUtilityConfig.TOME_FE_PER_ACTIVE_POTION.get() * 20L;
            }
        }

        long stored = MysticTomeItem.getEnergy(tomeStack);
        if (stored < totalCost) return;
        if (totalCost > 0) MysticTomeItem.setEnergy(tomeStack, stored - totalCost);

        // Apply active Potions (Tier 2+ ; Tier 3 boosts amplifier by +1!)
        if (tome.getTier() >= 2) {
            int ampBoost = tome.getTier() >= 3 ? 1 : 0;
            for (int i = 0; i != unlocked; i++) {
                if (!MysticTomeItem.isSlotEnabled(tomeStack, i)) continue;
                ItemStack item = contents.get(i);
                PotionContents pc = item.get(DataComponents.POTION_CONTENTS);
                if (pc == null) continue;

                for (MobEffectInstance inst : pc.getAllEffects()) {
                    player.addEffect(new MobEffectInstance(
                            inst.getEffect(),
                            100, // 5s rolling refresh
                            inst.getAmplifier() + ampBoost,
                            true,
                            false,
                            true
                    ));
                }
            }
        }
    }

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            ItemStack tomeStack = findActiveTome(player);
            if (!tomeStack.isEmpty()
                    && tomeStack.getItem() instanceof MysticTomeItem tome
                    && tome.getTier() >= 3
                    && MysticTomeItem.isMasterEnabled(tomeStack)
                    && MysticTomeItem.getAbilityFlag(tomeStack, "AbilityNoFall", true)
                    && MysticTomeItem.getEnergy(tomeStack) >= 100L) {
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void onPickupXp(PlayerXpEvent.PickupXp event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            ItemStack tomeStack = findActiveTome(player);
            if (!tomeStack.isEmpty()
                    && tomeStack.getItem() instanceof MysticTomeItem tome
                    && tome.getTier() >= 3
                    && MysticTomeItem.isMasterEnabled(tomeStack)
                    && MysticTomeItem.getAbilityFlag(tomeStack, "AbilityXpBoost", true)
                    && MysticTomeItem.getEnergy(tomeStack) >= 50L) {
                int boosted = (int) Math.round(event.getOrb().getValue() * CuriosAndUtilityConfig.CELESTIAL_XP_MULTIPLIER.get());
                event.getOrb().value = Math.max(event.getOrb().getValue(), boosted);
            }
        }
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (IS_VEIN_MINING.get()) return;
        if (!(event.getPlayer() instanceof ServerPlayer player) || !(event.getLevel() instanceof ServerLevel level)) return;

        ItemStack tomeStack = findActiveTome(player);
        if (tomeStack.isEmpty() || !(tomeStack.getItem() instanceof MysticTomeItem tome) || tome.getTier() < 3) return;
        if (!MysticTomeItem.isMasterEnabled(tomeStack)) return;

        BlockState brokenState = event.getState();
        Block targetBlock = brokenState.getBlock();

        // Check if this block is in an active slot inside the Celestial Tome
        NonNullList<ItemStack> contents = MysticTomeItem.loadContents(tomeStack, player.registryAccess());
        boolean isHighlightedBlock = false;
        for (int i = 0; i != tome.getUnlockedSlots(); i++) {
            if (!MysticTomeItem.isSlotEnabled(tomeStack, i)) continue;
            if (contents.get(i).getItem() instanceof BlockItem bi && bi.getBlock() == targetBlock) {
                isHighlightedBlock = true;
                break;
            }
        }
        if (!isHighlightedBlock) return;

        boolean veinMine = MysticTomeItem.getAbilityFlag(tomeStack, "AbilityVeinMine", true);
        boolean autoSmelt = MysticTomeItem.getAbilityFlag(tomeStack, "AbilityAutoSmelt", true);
        boolean toBackpack = MysticTomeItem.getAbilityFlag(tomeStack, "AbilityBackpack", true);
        int fortuneLvl = MysticTomeItem.getEffectiveFortuneLevel(tomeStack);

        if (!veinMine && !autoSmelt && fortuneLvl <= 0 && !toBackpack) return;

        // Collect target blocks (BFS up to CELESTIAL_VEIN_MINE_MAX_BLOCKS if Vein-Mine is ON, otherwise just the broken block)
        List<BlockPos> toHarvest = new java.util.ArrayList<>();
        toHarvest.add(event.getPos());

        if (veinMine) {
            int maxBlocks = CuriosAndUtilityConfig.CELESTIAL_VEIN_MINE_MAX_BLOCKS.get();
            Queue<BlockPos> queue = new ArrayDeque<>();
            Set visited = new HashSet<>();
            queue.add(event.getPos());
            visited.add(event.getPos());
            while (!queue.isEmpty() && toHarvest.size() < maxBlocks) {
                BlockPos cur = queue.poll();
                for (BlockPos next : BlockPos.betweenClosed(cur.offset(-1, -1, -1), cur.offset(1, 1, 1))) {
                    BlockPos imm = next.immutable();
                    if (visited.add(imm) && level.getBlockState(imm).is(targetBlock)) {
                        toHarvest.add(imm);
                        queue.add(imm);
                        if (toHarvest.size() >= maxBlocks) break;
                    }
                }
            }
        }
        long costPerBlock = CuriosAndUtilityConfig.CELESTIAL_VEIN_MINE_FE_PER_BLOCK.get();
        long availableFe = MysticTomeItem.getEnergy(tomeStack);
// Build virtual Fortune tool for loot calculation
        ItemStack fortuneTool = new ItemStack(Items.NETHERITE_PICKAXE);
        if (fortuneLvl > 0) {
            var fortuneHolder = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
            fortuneTool.enchant(fortuneHolder, fortuneLvl);
        }
        event.setCanceled(true);
        IS_VEIN_MINING.set(true);
        try {
            int mined = 0;
            for (BlockPos bPos : toHarvest) {
                if (availableFe < costPerBlock && !player.isCreative()) break;
                BlockState st = level.getBlockState(bPos);
                if (!st.is(targetBlock)) continue;
                List drops = Block.getDrops(st, level, bPos, level.getBlockEntity(bPos), player, fortuneTool);
                level.removeBlock(bPos, false);
                if (!player.isCreative()) availableFe -= costPerBlock;
                mined++;
                for (Object drop : drops) {
                    ItemStack processed = (ItemStack) drop;
                    if (autoSmelt) {
                        var smeltOpt = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput((ItemStack) drop), level);
                        if (smeltOpt.isPresent()) {
                            ItemStack smelted = smeltOpt.get().value().getResultItem(level.registryAccess()).copy();
                            smelted.setCount(((ItemStack) drop).getCount() * smelted.getCount());
                            processed = smelted;
                        }
                    }
                    routeDropToBackpackOrPlayer(player, processed, toBackpack);
                }
            }
            if (mined > 0 && !player.isCreative()) {
                MysticTomeItem.setEnergy(tomeStack, availableFe);
            }
        } finally {
            IS_VEIN_MINING.set(false);
        }
    }
    /** Inserts mined drops into any equipped Curios/Inventory Backpack first (if enabled), then Player Inventory! */
    private static void routeDropToBackpackOrPlayer(ServerPlayer player, ItemStack stack, boolean tryBackpacksFirst) {
        if (stack.isEmpty()) return;
        ItemStack remaining = stack.copy();
        if (tryBackpacksFirst) {
// 1. Check Curios equipped backpacks (Sophisticated Backpacks, Traveler's Backpack, etc.)
            if (ModList.get().isLoaded("curios")) {
                remaining = CuriosTomeHelper.insertIntoEquippedBackpacks(player, remaining);
            }
// 2. Check inventory items exposing IItemHandler (backpacks / pouches in inventory)
            if (!remaining.isEmpty()) {
                for (int i = 0; i != player.getInventory().getContainerSize(); i++) {
                    ItemStack invItem = player.getInventory().getItem(i);
                    if (invItem.isEmpty() || invItem.getItem() instanceof MysticTomeItem) continue;
                    IItemHandler handler = invItem.getCapability(Capabilities.ItemHandler.ITEM);
                    if (handler != null) {
                        remaining = ItemHandlerHelper.insertItemStacked(handler, remaining, false);
                        if (remaining.isEmpty()) return;
                    }
                }
            }
        }
        if (!remaining.isEmpty() && !player.getInventory().add(remaining)) {
            player.drop(remaining, false);
        }
    }
}