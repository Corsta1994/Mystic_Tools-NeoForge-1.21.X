package net.corstagamingmods.mystictools.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.WorldAndCommandsConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class MysticCommands {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        // /tps & Homes (Available to all players; skips top-level if FTB Essentials or another mod registered them)
        boolean ftbLoaded = ModList.get().isLoaded("ftbessentials");
        if (!ftbLoaded) {
            registerIfUnclaimed(dispatcher, "tps", buildTpsCommand("tps")
                    .requires(src -> WorldAndCommandsConfig.ENABLE_TPS_COMMAND.get()));
            registerIfUnclaimed(dispatcher, "sethome", buildSetHomeCommand("sethome")
                    .requires(src -> WorldAndCommandsConfig.ENABLE_HOMES_COMMAND.get()));
            registerIfUnclaimed(dispatcher, "home", buildHomeCommand("home")
                    .requires(src -> WorldAndCommandsConfig.ENABLE_HOMES_COMMAND.get()));
            registerIfUnclaimed(dispatcher, "delhome", buildDelHomeCommand("delhome")
                    .requires(src -> WorldAndCommandsConfig.ENABLE_HOMES_COMMAND.get()));
            registerIfUnclaimed(dispatcher, "homes", buildHomesListCommand("homes")
                    .requires(src -> WorldAndCommandsConfig.ENABLE_HOMES_COMMAND.get()));
            registerIfUnclaimed(dispatcher, "rtp", buildRtpCommand("rtp")
                    .requires(src -> WorldAndCommandsConfig.ENABLE_RTP_COMMAND.get()));
        }


        // Always register under /mysticadmin <subcommand> (OP level 2 + config enabled)
        LiteralArgumentBuilder<CommandSourceStack> adminRoot = Commands.literal("mysticadmin")
                .requires(src -> src.hasPermission(2) && WorldAndCommandsConfig.ENABLE_ADMIN_COMMANDS.get());


        adminRoot.then(buildTpsCommand("tps"));
        adminRoot.then(buildGodCommand("god"));
        adminRoot.then(buildFlyCommand("fly"));
        adminRoot.then(buildHealCommand("heal"));
        adminRoot.then(buildFeedCommand("feed"));
        adminRoot.then(buildRepairCommand("repair"));
        adminRoot.then(buildTopCommand("top"));
        adminRoot.then(buildClearItemsCommand("clearitems"));
        adminRoot.then(buildChunkInfoCommand("chunkinfo"));
        adminRoot.then(buildTrashCommand("trash"));
        adminRoot.then(buildMiningDimAdminCommand("miningdim"));
        adminRoot.then(buildRetroGenCommand("retrogen"));
        adminRoot.then(buildGamemodeCommand("gms", GameType.SURVIVAL));
        adminRoot.then(buildGamemodeCommand("gmc", GameType.CREATIVE));
        adminRoot.then(buildGamemodeCommand("gmsp", GameType.SPECTATOR));

        dispatcher.register(adminRoot);


        // Register top-level shortcuts ONLY if no other mod has already claimed that command name
        registerAdminShortcut(dispatcher, "god", buildGodCommand("god"));
        registerAdminShortcut(dispatcher, "fly", buildFlyCommand("fly"));
        registerAdminShortcut(dispatcher, "heal", buildHealCommand("heal"));
        registerAdminShortcut(dispatcher, "feed", buildFeedCommand("feed"));
        registerAdminShortcut(dispatcher, "repair", buildRepairCommand("repair"));
        registerAdminShortcut(dispatcher, "top", buildTopCommand("top"));
        registerAdminShortcut(dispatcher, "clearitems", buildClearItemsCommand("clearitems"));
        registerAdminShortcut(dispatcher, "chunkinfo", buildChunkInfoCommand("chunkinfo"));
        registerAdminShortcut(dispatcher, "trash", buildTrashCommand("trash"));
        registerAdminShortcut(dispatcher, "gms", buildGamemodeCommand("gms", GameType.SURVIVAL));
        registerAdminShortcut(dispatcher, "gmc", buildGamemodeCommand("gmc", GameType.CREATIVE));
        registerAdminShortcut(dispatcher, "gmsp", buildGamemodeCommand("gmsp", GameType.SPECTATOR));
    }

    private static void registerIfUnclaimed(CommandDispatcher<CommandSourceStack> dispatcher, String name,
                                            LiteralArgumentBuilder<CommandSourceStack> command) {
        if (dispatcher.getRoot().getChild(name) == null) {
            dispatcher.register(command);
        }
    }

    private static void registerAdminShortcut(CommandDispatcher<CommandSourceStack> dispatcher, String name,
                                              LiteralArgumentBuilder<CommandSourceStack> command) {
        if (dispatcher.getRoot().getChild(name) == null) {
            dispatcher.register(command.requires(src -> src.hasPermission(2) && WorldAndCommandsConfig.ENABLE_ADMIN_COMMANDS.get()));
        }
    }

    // /tps (Per-dimension TPS, MSPT, and loaded chunks)
    private static LiteralArgumentBuilder<CommandSourceStack> buildTpsCommand(String name) {
        return Commands.literal(name).executes(ctx -> {
            CommandSourceStack source = ctx.getSource();
            MinecraftServer server = source.getServer();

            double overallMspt = server.getAverageTickTimeNanos() / 1_000_000.0;
            double overallTps = Math.min(20.0, 1000.0 / Math.max(1.0, overallMspt));

            source.sendSuccess(() -> Component.literal("=== Server TPS & Tick Rate ===")
                    .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD), false);
            source.sendSuccess(() -> formatTpsLine("Overall", overallMspt, overallTps, -1), false);

            for (ServerLevel level : server.getAllLevels()) {
                long[] times = server.getTickTime(level.dimension());
                double calcMspt = overallMspt;
                if (times != null && times.length > 0) {
                    long sum = 0L;
                    for (long t : times) sum += t;
                    calcMspt = (sum / (double) times.length) / 1_000_000.0;
                }
                final double dimMspt = calcMspt;
                final double dimTps = Math.min(20.0, 1000.0 / Math.max(1.0, dimMspt));
                final int chunks = level.getChunkSource().getLoadedChunksCount();
                final String dimName = level.dimension().location().toString();
                source.sendSuccess(() -> formatTpsLine(dimName, dimMspt, dimTps, chunks), false);
            }
            return 1;
        });
    }

    private static Component formatTpsLine(String label, double mspt, double tps, int chunks) {
        ChatFormatting color = tps >= 19.5 ? ChatFormatting.GREEN : (tps >= 15.0 ? ChatFormatting.YELLOW : ChatFormatting.RED);
        String chunkText = chunks >= 0 ? String.format(" | Chunks: %d", chunks) : "";
        return Component.literal(String.format(" • %s: %.2f TPS (%.2f mspt)%s", label, tps, mspt, chunkText))
                .withStyle(color);
    }

    // /clearitems [radius]
    private static LiteralArgumentBuilder<CommandSourceStack> buildClearItemsCommand(String name) {
        return Commands.literal(name)
                .executes(ctx -> clearNearbyItems(ctx.getSource(), 64))
                .then(Commands.argument("radius", IntegerArgumentType.integer(1, 512))
                        .executes(ctx -> clearNearbyItems(ctx.getSource(), IntegerArgumentType.getInteger(ctx, "radius"))));
    }

    private static int clearNearbyItems(CommandSourceStack source, int radius) {
        try {
            ServerPlayer player = source.getPlayerOrException();
            AABB box = player.getBoundingBox().inflate(radius);
            List<ItemEntity> items = player.level().getEntitiesOfClass(ItemEntity.class, box);
            int count = items.size();
            for (ItemEntity item : items) item.discard();
            source.sendSuccess(() -> Component.literal("Cleared " + count + " dropped item stacks within " + radius + " blocks.")
                    .withStyle(ChatFormatting.GREEN), false);
            return count;
        } catch (Exception e) {
            return 0;
        }
    }

    // /chunkinfo
    private static LiteralArgumentBuilder<CommandSourceStack> buildChunkInfoCommand(String name) {
        return Commands.literal(name).executes(ctx -> {
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            ServerLevel level = player.serverLevel();
            var chunkPos = player.chunkPosition();
            var chunk = level.getChunk(chunkPos.x, chunkPos.z);
            int beCount = chunk.getBlockEntities().size();
            ctx.getSource().sendSuccess(() -> Component.literal(String.format(
                    "Chunk [%d, %d] (%s) | BlockEntities: %d",
                    chunkPos.x, chunkPos.z, level.dimension().location(), beCount
            )).withStyle(ChatFormatting.AQUA), false);
            return 1;
        });
    }

    // /trash (Opens a disposable 27-slot chest GUI to void unwanted items)
    private static LiteralArgumentBuilder<CommandSourceStack> buildTrashCommand(String name) {
        return Commands.literal(name).executes(ctx -> {
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            player.openMenu(new SimpleMenuProvider(
                    (id, inv, p) -> ChestMenu.threeRows(id, inv, new SimpleContainer(27)),
                    Component.literal("Mystic Trash Can")
            ));
            return 1;
        });
    }

    // /god [player]
    private static LiteralArgumentBuilder<CommandSourceStack> buildGodCommand(String name) {
        return Commands.literal(name)
                .executes(ctx -> toggleGod(ctx.getSource(), ctx.getSource().getPlayerOrException()))
                .then(Commands.argument("target", EntityArgument.player())
                        .executes(ctx -> toggleGod(ctx.getSource(), EntityArgument.getPlayer(ctx, "target"))));
    }
    private static int toggleGod(CommandSourceStack source, ServerPlayer target) {
        boolean next = !target.getAbilities().invulnerable;
        target.getAbilities().invulnerable = next;
        target.onUpdateAbilities();
        source.sendSuccess(() -> Component.literal("God Mode " + (next ? "Enabled" : "Disabled") + " for " + target.getName().getString())
                .withStyle(next ? ChatFormatting.GREEN : ChatFormatting.YELLOW), true);
        return 1;
    }
    // /fly [player]
    private static LiteralArgumentBuilder buildFlyCommand(String name) {
        return Commands.literal(name)
                .executes(ctx -> toggleFly(ctx.getSource(), ctx.getSource().getPlayerOrException()))
                .then(Commands.argument("target", EntityArgument.player())
                        .executes(ctx -> toggleFly(ctx.getSource(), EntityArgument.getPlayer(ctx, "target"))));
    }
    private static int toggleFly(CommandSourceStack source, ServerPlayer target) {
        boolean next = !target.getAbilities().mayfly;
        target.getAbilities().mayfly = next;
        if (!next && !target.isCreative() && !target.isSpectator()) {
            target.getAbilities().flying = false;
        }
        target.onUpdateAbilities();
        source.sendSuccess(() -> Component.literal("Flight " + (next ? "Enabled" : "Disabled") + " for " + target.getName().getString())
                .withStyle(next ? ChatFormatting.AQUA : ChatFormatting.YELLOW), true);
        return 1;
    }
    // /heal [player]
    private static LiteralArgumentBuilder buildHealCommand(String name) {
        return Commands.literal(name)
                .executes(ctx -> healPlayer(ctx.getSource(), ctx.getSource().getPlayerOrException()))
                .then(Commands.argument("target", EntityArgument.player())
                        .executes(ctx -> healPlayer(ctx.getSource(), EntityArgument.getPlayer(ctx, "target"))));
    }
    private static int healPlayer(CommandSourceStack source, ServerPlayer target) {
        target.setHealth(target.getMaxHealth());
        target.clearFire();
        List<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> harmful = new ArrayList<>();
        for (var inst : target.getActiveEffects()) {
            if (inst.getEffect().value().getCategory() == MobEffectCategory.HARMFUL) {
                harmful.add(inst.getEffect());
            }
        }
        harmful.forEach(target::removeEffect);
        source.sendSuccess(() -> Component.literal("Healed " + target.getName().getString())
                .withStyle(ChatFormatting.GREEN), true);
        return 1;
    }
    // /feed [player]
    private static LiteralArgumentBuilder buildFeedCommand(String name) {
        return Commands.literal(name)
                .executes(ctx -> feedPlayer(ctx.getSource(), ctx.getSource().getPlayerOrException()))
                .then(Commands.argument("target", EntityArgument.player())
                        .executes(ctx -> feedPlayer(ctx.getSource(), EntityArgument.getPlayer(ctx, "target"))));
    }
    private static int feedPlayer(CommandSourceStack source, ServerPlayer target) {
        target.getFoodData().setFoodLevel(20);
        target.getFoodData().setSaturation(20.0F);
        source.sendSuccess(() -> Component.literal("Fed " + target.getName().getString())
                .withStyle(ChatFormatting.GOLD), true);
        return 1;
    }
    // /repair
    private static LiteralArgumentBuilder buildRepairCommand(String name) {
        return Commands.literal(name).executes(ctx -> {
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            ItemStack held = player.getMainHandItem();
            if (held.isEmpty() || !held.isDamageableItem()) {
                ctx.getSource().sendFailure(Component.literal("Hold a damageable item in your main hand to repair it."));
                return 0;
            }
            held.setDamageValue(0);
            ctx.getSource().sendSuccess(() -> Component.literal("Repaired " + held.getHoverName().getString())
                    .withStyle(ChatFormatting.AQUA), false);
            return 1;
        });
    }
    // /top
    private static LiteralArgumentBuilder buildTopCommand(String name) {
        return Commands.literal(name).executes(ctx -> {
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            ServerLevel level = player.serverLevel();
            BlockPos pos = player.blockPosition();
            int topY = level.getHeight(Heightmap.Types.MOTION_BLOCKING, pos.getX(), pos.getZ());
            player.teleportTo(level, pos.getX() + 0.5, topY + 1.0, pos.getZ() + 0.5, player.getYRot(), player.getXRot());
            ctx.getSource().sendSuccess(() -> Component.literal("Teleported to surface (Y=" + (topY + 1) + ")")
                    .withStyle(ChatFormatting.LIGHT_PURPLE), false);
            return 1;
        });
    }
    // /gms, /gmc, /gmsp
    private static LiteralArgumentBuilder buildGamemodeCommand(String name, GameType mode) {
        return Commands.literal(name).executes(ctx -> {
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            player.setGameMode(mode);
            ctx.getSource().sendSuccess(() -> Component.literal("Gamemode set to " + mode.getName().toUpperCase())
                    .withStyle(ChatFormatting.YELLOW), false);
            return 1;
        });
    }
    // --- Homes System (/sethome, /home, /delhome, /homes) ---
    private static LiteralArgumentBuilder<CommandSourceStack> buildSetHomeCommand(String name) {
        return Commands.literal(name)
                .executes(ctx -> setPlayerHome(ctx.getSource(), "home"))
                .then(Commands.argument("homeName", com.mojang.brigadier.arguments.StringArgumentType.word())
                        .executes(ctx -> setPlayerHome(ctx.getSource(), com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "homeName"))));
    }

    private static int setPlayerHome(CommandSourceStack source, String rawName) {
        try {
            ServerPlayer player = source.getPlayerOrException();
            String key = rawName.toLowerCase();
            var homes = player.getPersistentData().getCompound("MysticHomes");
            int max = WorldAndCommandsConfig.MAX_HOMES_PER_PLAYER.get();
            if (!homes.contains(key) && homes.getAllKeys().size() >= max) {
                source.sendFailure(Component.literal("Maximum homes reached (" + max + "). Delete one with /delhome <name>."));
                return 0;
            }
            var tag = new net.minecraft.nbt.CompoundTag();
            tag.putString("Dim", player.level().dimension().location().toString());
            tag.putDouble("X", player.getX());
            tag.putDouble("Y", player.getY());
            tag.putDouble("Z", player.getZ());
            tag.putFloat("Yaw", player.getYRot());
            tag.putFloat("Pitch", player.getXRot());
            homes.put(key, tag);
            player.getPersistentData().put("MysticHomes", homes);

            source.sendSuccess(() -> Component.literal("Saved home '" + key + "' at [" +
                            (int) player.getX() + ", " + (int) player.getY() + ", " + (int) player.getZ() + "]")
                    .withStyle(ChatFormatting.GREEN), false);
            return 1;
        } catch (Exception e) {
            return 0;
        }
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildHomeCommand(String name) {
        return Commands.literal(name)
                .executes(ctx -> teleportToHome(ctx.getSource(), "home"))
                .then(Commands.argument("homeName", com.mojang.brigadier.arguments.StringArgumentType.word())
                        .executes(ctx -> teleportToHome(ctx.getSource(), com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "homeName"))));
    }

    private static int teleportToHome(CommandSourceStack source, String rawName) {
        try {
            ServerPlayer player = source.getPlayerOrException();
            String key = rawName.toLowerCase();
            var homes = player.getPersistentData().getCompound("MysticHomes");
            if (!homes.contains(key)) {
                source.sendFailure(Component.literal("Home '" + key + "' not found. Use /homes to list saved homes."));
                return 0;
            }
            var tag = homes.getCompound(key);
            var dimKey = net.minecraft.resources.ResourceKey.create(
                    net.minecraft.core.registries.Registries.DIMENSION,
                    net.minecraft.resources.ResourceLocation.parse(tag.getString("Dim"))
            );
            ServerLevel targetLevel = source.getServer().getLevel(dimKey);
            if (targetLevel == null) {
                source.sendFailure(Component.literal("Target dimension is not available."));
                return 0;
            }
            player.teleportTo(targetLevel, tag.getDouble("X"), tag.getDouble("Y"), tag.getDouble("Z"),
                    tag.getFloat("Yaw"), tag.getFloat("Pitch"));
            source.sendSuccess(() -> Component.literal("Teleported to home '" + key + "'.")
                    .withStyle(ChatFormatting.AQUA), false);
            return 1;
        } catch (Exception e) {
            return 0;
        }
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildDelHomeCommand(String name) {
        return Commands.literal(name)
                .then(Commands.argument("homeName", com.mojang.brigadier.arguments.StringArgumentType.word())
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            String key = com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "homeName").toLowerCase();
                            var homes = player.getPersistentData().getCompound("MysticHomes");
                            if (!homes.contains(key)) {
                                ctx.getSource().sendFailure(Component.literal("Home '" + key + "' does not exist."));
                                return 0;
                            }
                            homes.remove(key);
                            player.getPersistentData().put("MysticHomes", homes);
                            ctx.getSource().sendSuccess(() -> Component.literal("Deleted home '" + key + "'.")
                                    .withStyle(ChatFormatting.YELLOW), false);
                            return 1;
                        }));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildHomesListCommand(String name) {
        return Commands.literal(name).executes(ctx -> {
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            var homes = player.getPersistentData().getCompound("MysticHomes");
            if (homes.isEmpty()) {
                ctx.getSource().sendSuccess(() -> Component.literal("You have no saved homes. Use /sethome [name].")
                        .withStyle(ChatFormatting.GRAY), false);
                return 1;
            }
            ctx.getSource().sendSuccess(() -> Component.literal("Saved Homes (" + homes.getAllKeys().size() + "/" + WorldAndCommandsConfig.MAX_HOMES_PER_PLAYER.get() + "): " + String.join(", ", homes.getAllKeys()))
                    .withStyle(ChatFormatting.GOLD), false);
            return 1;
        });
    }
    // /rtp (Random safe surface teleport with configurable radius & cooldown)
    private static LiteralArgumentBuilder<CommandSourceStack> buildRtpCommand(String name) {
        return Commands.literal(name).executes(ctx -> {
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            ServerLevel level = player.serverLevel();

            long now = System.currentTimeMillis();
            long cooldownMs = WorldAndCommandsConfig.RTP_COOLDOWN_SECONDS.get() * 1000L;
            long lastUsed = player.getPersistentData().getLong("MysticLastRtp");
            if (cooldownMs > 0 && now - lastUsed < cooldownMs && !player.hasPermissions(2)) {
                long secsLeft = Math.max(1L, (cooldownMs - (now - lastUsed)) / 1000L);
                ctx.getSource().sendFailure(Component.literal("You must wait " + secsLeft + "s before using /rtp again."));
                return 0;
            }

            int maxR = WorldAndCommandsConfig.RTP_MAX_RADIUS.get();
            BlockPos spawn = level.getSharedSpawnPos();

            for (int attempt = 0; attempt != 24; attempt++) {
                int rx = spawn.getX() + level.random.nextInt(maxR * 2 + 1) - maxR;
                int rz = spawn.getZ() + level.random.nextInt(maxR * 2 + 1) - maxR;
                level.getChunk(rx >> 4, rz >> 4); // Ensure chunk is loaded before reading heightmap
                int topY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, rx, rz);
                if (topY <= level.getMinBuildHeight() + 1) continue;

                BlockPos groundPos = new BlockPos(rx, topY - 1, rz);
                var groundState = level.getBlockState(groundPos);
                if (!groundState.liquid() && groundState.isSolid()) {
                    player.getPersistentData().putLong("MysticLastRtp", now);
                    player.teleportTo(level, rx + 0.5, topY + 0.5, rz + 0.5, player.getYRot(), player.getXRot());
                    ctx.getSource().sendSuccess(() -> Component.literal("Randomly teleported to [" + rx + ", " + topY + ", " + rz + "]!")
                            .withStyle(ChatFormatting.AQUA), false);
                    return 1;
                }
            }

            ctx.getSource().sendFailure(Component.literal("Could not find a safe landing spot—please try /rtp again."));
            return 0;
        });
    }

    // /mysticadmin miningdim (Admin instant teleport to Mining Dimension)
    private static LiteralArgumentBuilder<CommandSourceStack> buildMiningDimAdminCommand(String name) {
        return Commands.literal(name).executes(ctx -> {
            if (!WorldAndCommandsConfig.ENABLE_MINING_DIMENSION.get()) {
                ctx.getSource().sendFailure(Component.literal("The Mining Dimension is disabled in the server config."));
                return 0;
            }
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            var miningKey = net.minecraft.resources.ResourceKey.create(
                    net.minecraft.core.registries.Registries.DIMENSION,
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "mining_dimension")
            );
            ServerLevel miningLevel = ctx.getSource().getServer().getLevel(miningKey);
            if (miningLevel == null) {
                ctx.getSource().sendFailure(Component.literal("Mining Dimension level is not loaded."));
                return 0;
            }
            int x = (int) Math.floor(player.getX());
            int z = (int) Math.floor(player.getZ());
            miningLevel.getChunk(x >> 4, z >> 4);
            int topY = Math.max(65, miningLevel.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z));
            player.teleportTo(miningLevel, x + 0.5, topY + 0.5, z + 0.5, player.getYRot(), player.getXRot());
            ctx.getSource().sendSuccess(() -> Component.literal("Teleported to Mining Dimension at [" + x + ", " + topY + ", " + z + "].")
                    .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD), false);
            return 1;
        });
    }
    // /mysticadmin retrogen [chunkRadius] (Safely injects newly configured ores into existing chunks!)
    private static LiteralArgumentBuilder<CommandSourceStack> buildRetroGenCommand(String name) {
        return Commands.literal(name)
                .executes(ctx -> runRetroGen(ctx.getSource(), 4))
                .then(Commands.argument("chunkRadius", IntegerArgumentType.integer(1, 32))
                        .executes(ctx -> runRetroGen(ctx.getSource(), IntegerArgumentType.getInteger(ctx, "chunkRadius"))));
    }

    private static int runRetroGen(CommandSourceStack source, int chunkRadius) {
        try {
            ServerPlayer player = source.getPlayerOrException();
            ServerLevel level = player.serverLevel();
            if (level.dimension() != net.corstagamingmods.mystictools.worldgen.ModWorldGen.MINING_DIMENSION_KEY) {
                source.sendFailure(Component.literal("You must be inside the Mining Dimension to run /mysticadmin retrogen."));
                return 0;
            }

            net.corstagamingmods.mystictools.worldgen.MiningOreManager.rebuildActiveRules();
            var centerChunk = player.chunkPosition();
            int chunksProcessed = 0;
            int oresPlaced = 0;

            for (int dx = -chunkRadius; dx <= chunkRadius; dx++) {
                for (int dz = -chunkRadius; dz <= chunkRadius; dz++) {
                    var chunk = level.getChunk(centerChunk.x + dx, centerChunk.z + dz);
                    var rng = net.minecraft.util.RandomSource.create(chunk.getPos().toLong() ^ System.nanoTime());
                    oresPlaced += net.corstagamingmods.mystictools.worldgen.MiningChunkGenerator.generateOresInChunk(chunk, rng);
                    chunk.setUnsaved(true);
                    chunksProcessed++;
                }
            }

            final int finalChunks = chunksProcessed;
            final int finalOres = oresPlaced;
            source.sendSuccess(() -> Component.literal("Retro-Gen Complete: Injected " + finalOres + " ore blocks across " + finalChunks + " chunks!")
                    .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD), true);
            return 1;
        } catch (Exception e) {
            return 0;
        }
    }
}
