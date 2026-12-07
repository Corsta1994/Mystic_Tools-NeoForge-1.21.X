package net.corstagamingmods.mystictools.client.renderer;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.event.TomeEvents;
import net.corstagamingmods.mystictools.item.custom.KitCharmItem;
import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.common.Tags;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.OptionalDouble;
import java.util.Set;

@EventBusSubscriber(modid = MysticTools.MOD_ID, value = Dist.CLIENT)
public class KitKeenInstinctsRenderer {

    // True through-wall line RenderType (bypasses depth buffer completely at all angles & distances)
    private static final RenderType THROUGH_WALL_LINES = RenderType.create(
            "mystictools_through_wall_lines",
            DefaultVertexFormat.POSITION_COLOR_NORMAL,
            VertexFormat.Mode.LINES,
            256,
            false,
            false,
            RenderType.CompositeState.builder()
                    .setShaderState(RenderStateShard.RENDERTYPE_LINES_SHADER)
                    .setLineState(new RenderStateShard.LineStateShard(OptionalDouble.of(3.0)))
                    .setLayeringState(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
                    .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                    .setOutputState(RenderStateShard.ITEM_ENTITY_TARGET)
                    .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                    .setDepthTestState(RenderStateShard.NO_DEPTH_TEST)
                    .setCullState(RenderStateShard.NO_CULL)
                    .createCompositeState(false)
    );

    private static final List<BlockPos> CACHED_ORES = new ArrayList<>();
    private static final List<BlockPos> CACHED_CHESTS = new ArrayList<>();
    private static long lastScanTick = -100L;

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        Level level = mc.level;
        if (player == null || level == null) return;

        // 1. Check Kit's Fox Charm (Keen Instincts)
        ItemStack charm = KitCharmItem.findEquippedCharm(player);
        boolean kitActive = !charm.isEmpty() && KitCharmItem.isPerkEnabled(charm, KitCharmItem.KEY_KEEN_INSTINCTS);

        // 2. Check Celestial Tome (Tier 3) for active Ore filter slots
        Set<Block> tomeTargetOres = collectCelestialTomeOres(player);
        boolean tomeOreActive = !tomeTargetOres.isEmpty();

        if (!kitActive && !tomeOreActive) {
            CACHED_ORES.clear();
            CACHED_CHESTS.clear();
            return;
        }

        // Scan every 10 ticks; never culls close-up blocks (0 min distance, only disappears when out of range!)
        if (level.getGameTime() - lastScanTick >= 10L) {
            lastScanTick = level.getGameTime();
            CACHED_ORES.clear();
            CACHED_CHESTS.clear();

            int range = CuriosAndUtilityConfig.KIT_KEEN_INSTINCTS_RANGE.get();
            BlockPos center = player.blockPosition();
            for (BlockPos p : BlockPos.betweenClosed(center.offset(-range, -range, -range), center.offset(range, range, range))) {
                BlockState bs = level.getBlockState(p);
                Block blk = bs.getBlock();
                if (kitActive && (blk instanceof ChestBlock || blk instanceof BarrelBlock)) {
                    CACHED_CHESTS.add(p.immutable());
                } else if ((kitActive && bs.is(Tags.Blocks.ORES)) || (tomeOreActive && tomeTargetOres.contains(blk))) {
                    CACHED_ORES.add(p.immutable());
                }
            }
        }

        if (CACHED_ORES.isEmpty() && CACHED_CHESTS.isEmpty()) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 cam = event.getCamera().getPosition();
        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();

        poseStack.pushPose();
        poseStack.translate(-cam.x, -cam.y, -cam.z);

        VertexConsumer lines = bufferSource.getBuffer(THROUGH_WALL_LINES);

        // Bright Cyan-Emerald outline for Ores (Kit Keen Instincts + Celestial Tome)
        for (BlockPos orePos : CACHED_ORES) {
            LevelRenderer.renderLineBox(poseStack, lines,
                    orePos.getX() + 0.02, orePos.getY() + 0.02, orePos.getZ() + 0.02,
                    orePos.getX() + 0.98, orePos.getY() + 0.98, orePos.getZ() + 0.98,
                    0.15F, 1.0F, 0.78F, 1.0F);
        }

        // Bright Golden-Amber outline for Chests & Barrels (stays visible even right up close!)
        for (BlockPos chestPos : CACHED_CHESTS) {
            LevelRenderer.renderLineBox(poseStack, lines,
                    chestPos.getX() + 0.02, chestPos.getY() + 0.02, chestPos.getZ() + 0.02,
                    chestPos.getX() + 0.98, chestPos.getY() + 0.98, chestPos.getZ() + 0.98,
                    1.0F, 0.85F, 0.15F, 1.0F);
        }

        poseStack.popPose();
        bufferSource.endBatch(THROUGH_WALL_LINES);
    }

    private static Set<Block> collectCelestialTomeOres(Player player) {
        Set<Block> blocks = new HashSet<>();
        ItemStack tome = TomeEvents.findActiveTome(player);
        if (tome.isEmpty() || !(tome.getItem() instanceof MysticTomeItem t) || t.getTier() < 3) return blocks;
        if (!MysticTomeItem.isMasterEnabled(tome)) return blocks;

        var contents = MysticTomeItem.loadContents(tome, player.registryAccess());
        for (int i = 0; i != contents.size(); i++) {
            if (!MysticTomeItem.isSlotEnabled(tome, i)) continue;
            ItemStack s = contents.get(i);
            Item item = s.getItem();
            if (item instanceof BlockItem bi && bi.getBlock().defaultBlockState().is(Tags.Blocks.ORES)) {
                blocks.add(bi.getBlock());
            }
        }
        return blocks;
    }
}
