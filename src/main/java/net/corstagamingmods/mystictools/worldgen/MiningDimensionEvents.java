package net.corstagamingmods.mystictools.worldgen;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.WorldAndCommandsConfig;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class MiningDimensionEvents {

    @SubscribeEvent
    public static void onCheckSpawn(MobSpawnEvent.PositionCheck event) {
        if (event.getLevel().getLevel().dimension() != ModWorldGen.MINING_DIMENSION_KEY) return;

        MobCategory category = event.getEntity().getType().getCategory();
        if (category == MobCategory.MONSTER && !WorldAndCommandsConfig.MINING_DIM_ALLOW_HOSTILE_MOBS.get()) {
            event.setResult(MobSpawnEvent.PositionCheck.Result.FAIL);
        } else if (category != MobCategory.MONSTER && !WorldAndCommandsConfig.MINING_DIM_ALLOW_PASSIVE_MOBS.get()) {
            event.setResult(MobSpawnEvent.PositionCheck.Result.FAIL);
        }
    }
    @SubscribeEvent
    public static void onLevelTick(net.neoforged.neoforge.event.tick.LevelTickEvent.Post event) {
        if (event.getLevel() instanceof net.minecraft.server.level.ServerLevel serverLevel
                && serverLevel.dimension() == ModWorldGen.MINING_DIMENSION_KEY
                && WorldAndCommandsConfig.MINING_DIM_ALWAYS_DAY.get()) {
            if (serverLevel.getDayTime() % 24000L != 6000L) {
                serverLevel.setDayTime(6000L);
            }
            if (serverLevel.getGameTime() % 20 == 0) {
                var packet = new net.minecraft.network.protocol.game.ClientboundSetTimePacket(
                        serverLevel.getGameTime(), 6000L, false);
                for (var player : serverLevel.players()) {
                    player.connection.send(packet);
                }
            }
        }
    }
    @net.neoforged.fml.common.EventBusSubscriber(modid = MysticTools.MOD_ID, value = net.neoforged.api.distmarker.Dist.CLIENT)
    public static class ClientNoonLock {
        @SubscribeEvent
        public static void onRenderFog(net.neoforged.neoforge.client.event.ViewportEvent.ComputeFogColor event) {
            var mc = net.minecraft.client.Minecraft.getInstance();
            if (mc.level != null
                    && mc.level.dimension() == ModWorldGen.MINING_DIMENSION_KEY
                    && WorldAndCommandsConfig.MINING_DIM_ALWAYS_DAY.get()) {
                mc.level.setDayTime(6000L);
            }
        }
    }
}
