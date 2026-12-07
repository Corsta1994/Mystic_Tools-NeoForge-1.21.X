package net.corstagamingmods.mystictools.network.payloads;

import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.custom.RedstonePulseClockBlock;
import net.corstagamingmods.mystictools.block.custom.RedstoneSignalDialBlock;
import net.corstagamingmods.mystictools.block.custom.SilentRedstoneLatchBlock;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.ArcaneHarvesterBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.ArcaneMagnetInhibitorBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.ArcanePlanterBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.SolarPanelBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.WirelessRedstoneBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Nameable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ComparatorBlock;
import net.minecraft.world.level.block.DaylightDetectorBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.ArrayList;
import java.util.List;

public record WrenchInspectPayload(
        BlockPos pos,
        String title,
        List<String> lines
) implements CustomPacketPayload {

    public static final Type<WrenchInspectPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "wrench_inspect"));

    public static final StreamCodec<ByteBuf, WrenchInspectPayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, WrenchInspectPayload::pos,
            ByteBufCodecs.STRING_UTF8, WrenchInspectPayload::title,
            ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), WrenchInspectPayload::lines,
            WrenchInspectPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleClient(WrenchInspectPayload payload, IPayloadContext context) {
        context.enqueueWork(() ->
                net.corstagamingmods.mystictools.client.hud.WrenchInspectorHud.updateCache(
                        payload.pos(), payload.title(), payload.lines()
                )
        );
    }

    /** Called on the server when a client requests live inspection data for the block they are looking at */
    public static void sendInspectData(ServerPlayer player, BlockPos pos) {
        ServerLevel level = player.serverLevel();
        if (!level.isLoaded(pos) || player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 144.0) {
            return;
        }

        BlockState state = level.getBlockState(pos);
        Block block = state.getBlock();
        BlockEntity be = level.getBlockEntity(pos);

        // Resolve Custom Anvil Name if present, otherwise block name
        String title = block.getName().getString();
        if (be instanceof Nameable nameable && nameable.hasCustomName() && nameable.getCustomName() != null) {
            title = nameable.getCustomName().getString();
        }

        List<String> lines = new ArrayList<>();
        boolean hasSignal = level.hasNeighborSignal(pos);
        int bestSignal = level.getBestNeighborSignal(pos);

        // 1. Solar Panels
        if (be instanceof SolarPanelBlockEntity solar) {
            lines.add(String.format("§bFE: §f%,d / %,d FE", solar.getEnergyStoredPublic(), solar.getMaxEnergyPublic()));
            lines.add(String.format("§aGeneration: §f%,d FE/t  §7|  §eSun: §f%d%%", solar.getCurrentFePerTickPublic(), solar.getSkyEfficiencyPublic()));
            lines.add("§7Redstone: §f" + solar.getRedstoneMode().name() + (hasSignal ? " §a(Signal: " + bestSignal + ")" : " §8(No Signal)"));
        }
        // 2. General AbstractMachineBlockEntity Machines
        else if (be instanceof AbstractMachineBlockEntity machine) {
            IEnergyStorage energy = level.getCapability(Capabilities.EnergyStorage.BLOCK, pos, null);
            if (energy != null && energy.getMaxEnergyStored() > 0) {
                lines.add(String.format("§bFE: §f%,d / %,d FE", energy.getEnergyStored(), energy.getMaxEnergyStored()));
            }
            lines.add(String.format("§dSpeed: §f%.2fx  §7|  §aEfficiency: §f%.0f%%",
                    machine.getSpeedMultiplier(), (1.0 / machine.getEfficiencyMultiplier()) * 100.0));
            lines.add("§7Redstone: §f" + machine.getRedstoneMode().name() + (hasSignal ? " §a(Signal: " + bestSignal + ")" : " §8(No Signal)"));

            if (be instanceof ArcanePlanterBlockEntity planter) {
                int size = planter.getRadius() * 2 + 1;
                lines.add(String.format("§9Water: §f%,d / %,d mB  §7|  §aArea: §f%dx%d",
                        planter.waterTank.getFluidAmount(), planter.waterTank.getCapacity(), size, size));
            } else if (be instanceof ArcaneHarvesterBlockEntity harvester) {
                int size = harvester.getRadius() * 2 + 1;
                lines.add("§aArea: §f" + size + "x" + size + "  §7|  §eMode: §f" + (harvester.isPreserveSeeds() ? "Preserve" : "Collect All"));
            }
        }
        // 3. Arcane Magnet Inhibitor
        else if (be instanceof ArcaneMagnetInhibitorBlockEntity inhibitor) {
            String rsLabel = switch (inhibitor.getRedstoneMode()) {
                case 1 -> "RS: High";
                case 2 -> "RS: Low";
                default -> "Always On";
            };
            lines.add("§dRadius: §f" + inhibitor.getRadius() + " blocks  §7|  §b" + (inhibitor.isWhitelist() ? "Whitelist" : "Blacklist"));
            lines.add("§7Control: §f" + rsLabel + " §7(" + (inhibitor.isRedstoneEnabled() ? "§aACTIVE" : "§cPAUSED") + "§7)");
        }
        // 4. Wireless & Dimensional Redstone Transceivers
        else if (be instanceof WirelessRedstoneBlockEntity wireless) {
            String modeStr = wireless.isReceiverMode() ? "§bRX (Receiver)" : "§cTX (Transmitter)";
            String scopeStr = wireless.isPublic()
                    ? "§aPublic"
                    : "§ePrivate §7(" + (wireless.getOwnerName().isEmpty() ? "Unknown" : wireless.getOwnerName()) + ")";
            lines.add(modeStr + "  §7|  §fSignal: §c" + wireless.getCurrentOutputPower());
            lines.add("§7Freq: §f\"" + wireless.getFrequency() + "\"  §7|  " + scopeStr);
        }
        // 5. Mystic Redstone Utility Blocks
        else if (block instanceof RedstoneSignalDialBlock) {
            lines.add("§cOutput Power: §f" + state.getValue(RedstoneSignalDialBlock.POWER) + " / 15");
        } else if (block instanceof SilentRedstoneLatchBlock) {
            boolean lit = state.getValue(SilentRedstoneLatchBlock.LIT);
            lines.add("§6Stored State: " + (lit ? "§aON (Comparator: 15)" : "§8OFF (Comparator: 0)"));
            lines.add("§7Input Signal: " + (hasSignal ? "§a" + bestSignal : "§80"));
        } else if (block instanceof RedstonePulseClockBlock) {
            int preset = state.getValue(RedstonePulseClockBlock.PRESET);
            int totalTicks = RedstonePulseClockBlock.INTERVAL_TICKS[preset];
            int elapsedTicks = state.getValue(RedstonePulseClockBlock.STEP) * 10;
            int remainingTicks = Math.max(0, totalTicks - elapsedTicks);
            double remainingSec = remainingTicks / 20.0;
            lines.add("§bInterval: §f" + RedstonePulseClockBlock.INTERVAL_LABELS[preset]);
            if (hasSignal) {
                lines.add("§cStatus: PAUSED (Redstone Locked)");
            } else {
                lines.add(String.format("§aNext Pulse: §f%.1fs §7(%d ticks)", remainingSec, remainingTicks));
            }
        }
        // 6. Vanilla Redstone Components
        else if (block instanceof RedStoneWireBlock) {
            lines.add("§cRedstone Power: §f" + state.getValue(RedStoneWireBlock.POWER) + " / 15");
        } else if (block instanceof RepeaterBlock) {
            int delayTicks = state.getValue(RepeaterBlock.DELAY) * 2;
            lines.add("§cPowered: " + (state.getValue(RepeaterBlock.POWERED) ? "§aYES" : "§8NO")
                    + "  §7|  §bDelay: §f" + delayTicks + "t (" + (delayTicks / 20.0) + "s)");
            if (state.getValue(RepeaterBlock.LOCKED)) lines.add("§eStatus: LOCKED");
        } else if (block instanceof ComparatorBlock) {
            String mode = state.getValue(ComparatorBlock.MODE).name();
            lines.add("§cPowered: " + (state.getValue(ComparatorBlock.POWERED) ? "§aYES" : "§8NO")
                    + "  §7|  §dMode: §f" + mode);
        } else if (block instanceof DaylightDetectorBlock) {
            lines.add("§eSignal Output: §f" + state.getValue(DaylightDetectorBlock.POWER) + " / 15"
                    + (state.getValue(DaylightDetectorBlock.INVERTED) ? " §9(Inverted)" : " §6(Daylight)"));
        } else if (block instanceof LeverBlock || state.hasProperty(BlockStateProperties.POWERED)) {
            boolean powered = state.getValue(BlockStateProperties.POWERED);
            lines.add("§cPowered: " + (powered ? "§aYES (15)" : "§8NO (0)"));
        } else if (state.hasProperty(BlockStateProperties.POWER)) {
            lines.add("§cSignal Strength: §f" + state.getValue(BlockStateProperties.POWER) + " / 15");
        }
        PacketDistributor.sendToPlayer(player, new WrenchInspectPayload(pos, title, lines));
    }
}