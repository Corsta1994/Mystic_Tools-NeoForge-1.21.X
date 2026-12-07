package net.corstagamingmods.mystictools.compat.draconic;

import com.brandon3055.brandonscore.api.power.IOPStorage;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;
import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class DraconicCrystalHandler {

    private static @Nullable Field opStorageField;

    private static @Nullable IOPStorage getOpStorage(TileCrystalBase crystal) {
        try {
            if (opStorageField == null) {
                opStorageField = TileCrystalBase.class.getDeclaredField("opStorage");
                opStorageField.setAccessible(true);
            }
            if (opStorageField.get(crystal) instanceof IOPStorage storage) {
                return storage;
            }
        } catch (Exception e) {
            MysticTools.LOGGER.warn("Could not read TileCrystalBase.opStorage: {}", e.getMessage());
        }
        return null;
    }

    public static boolean isCrystal(@Nullable BlockEntity be) {
        return be instanceof TileCrystalBase;
    }

    private static boolean loggedIoDebug = false;
    public static long transfer(BlockEntity be, long amount, boolean pushToDraconic) {
        if (!(be instanceof TileCrystalBase crystal) || amount <= 0L) return 0L;

        // 1. Try Draconic's native IOPStorage receiveOP / extractOP (works for Draconic Wireless Relays & Storage Crystals)
        IOPStorage baseStorage = getOpStorage(crystal);
        if (baseStorage != null && baseStorage.getMaxOPStored() > 0L) {
            long transferred = pushToDraconic
                    ? baseStorage.receiveOP(amount, false)
                    : baseStorage.extractOP(amount, false);

            if (transferred > 0L) {
                crystal.setChanged();
                return transferred;
            }
        }

        // 2. For Draconic I/O Crystal (TileCrystalIO): transfer directly with the adjacent host block it is mounted on
        Level level = be.getLevel();
        if (level != null) {
            int intAmt = (int) Math.min(Integer.MAX_VALUE, amount);
            BlockPos crystalPos = be.getBlockPos();

            for (Direction dir : Direction.values()) {
                BlockPos hostPos = crystalPos.relative(dir);
                BlockEntity hostBe = level.getBlockEntity(hostPos);
                if (hostBe == null || hostBe instanceof TileCrystalBase) continue;

                // Direct support for Mystic Tools machines/cells (handles long buffers cleanly!)
                if (hostBe instanceof net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity machine) {
                    var sided = machine.getSidedEnergy(dir.getOpposite());
                    if (sided != null) {
                        if (pushToDraconic && sided.canReceive()) {
                            int accepted = sided.receiveEnergy(intAmt, false);
                            if (accepted > 0) {
                                crystal.setChanged();
                                return accepted;
                            }
                        } else if (!pushToDraconic && sided.canExtract()) {
                            int extracted = sided.extractEnergy(intAmt, false);
                            if (extracted > 0) {
                                crystal.setChanged();
                                return extracted;
                            }
                        }
                    }
                    continue;
                }

                // Standard NeoForge Energy capability for any other mod's block
                var hostCap = level.getCapability(Capabilities.EnergyStorage.BLOCK, hostPos, dir.getOpposite());
                if (hostCap == null) {
                    hostCap = level.getCapability(Capabilities.EnergyStorage.BLOCK, hostPos, null);
                }
                if (hostCap == null) continue;

                if (pushToDraconic && hostCap.canReceive()) {
                    int accepted = hostCap.receiveEnergy(intAmt, false);
                    if (accepted > 0) {
                        crystal.setChanged();
                        return accepted;
                    }
                } else if (!pushToDraconic && hostCap.canExtract()) {
                    int extracted = hostCap.extractEnergy(intAmt, false);
                    if (extracted > 0) {
                        crystal.setChanged();
                        return extracted;
                    }
                }
            }
        }

        return 0L;
    }



    /** Invokes Draconic Evolution's native crystal binding method on TileCrystalBase */
    public static boolean linkCrystals(Level level, BlockPos sourceCrystalPos, BlockPos targetPos, Direction face, Player player) {
        if (!(level.getBlockEntity(sourceCrystalPos) instanceof TileCrystalBase sourceCrystal)) return false;

        BlockEntity targetBe = level.getBlockEntity(targetPos);
        boolean validTarget = targetBe instanceof TileCrystalBase;
        if (!validTarget) {
            for (Direction d : Direction.values()) {
                if (level.getCapability(Capabilities.EnergyStorage.BLOCK, targetPos, d) != null) {
                    validTarget = true;
                    break;
                }
            }
        }

        if (!validTarget) {
            player.displayClientMessage(Component.literal("Target cannot be linked to a Draconic Crystal.").withStyle(ChatFormatting.RED), true);
            return true;
        }

        try {
            // Invoke TileCrystalBase's native binding method so Draconic's ManagedData persists the link
            for (Method m : TileCrystalBase.class.getDeclaredMethods()) {
                m.setAccessible(true);
                var p = java.util.List.of(m.getParameterTypes());
                String name = m.getName();

                if (p.size() == 3 && p.get(0) == BlockPos.class && p.get(1) == Direction.class && Player.class.isAssignableFrom(p.get(2))) {
                    m.invoke(sourceCrystal, targetPos, face, player);
                    return true;
                }
                if (p.size() == 3 && Player.class.isAssignableFrom(p.get(0)) && p.get(1) == BlockPos.class && p.get(2) == Direction.class) {
                    m.invoke(sourceCrystal, player, targetPos, face);
                    return true;
                }
                if ((name.contains("bind") || name.contains("link")) && p.size() == 2 && p.get(0) == BlockPos.class && Player.class.isAssignableFrom(p.get(1))) {
                    m.invoke(sourceCrystal, targetPos, player);
                    return true;
                }
            }
        } catch (Exception e) {
            MysticTools.LOGGER.warn("Draconic native bind invocation failed: {}", e.getMessage());
        }


        return false;
    }
}
