package net.corstagamingmods.mystictools.block.entity.crystal;


import net.corstagamingmods.mystictools.config.MachinesConfig;

public enum CrystalTier {
    MYSTIC("mystic"),
    MYTHIC("mythic");

    public final String idPrefix;

    CrystalTier(String idPrefix) {
        this.idPrefix = idPrefix;
    }

    public long getBufferCapacity() {
        return this == MYSTIC ? MachinesConfig.MYSTIC_CRYSTAL_BUFFER.get() : MachinesConfig.MYTHIC_CRYSTAL_BUFFER.get();
    }

    public long getMaxTransferRate() {
        // Mythic always uses max safe int-compatible FE/t throughput
        return this == MYSTIC ? MachinesConfig.MYSTIC_CRYSTAL_TRANSFER.get() : (long) Integer.MAX_VALUE;
    }

    public int getRange() {
        return this == MYSTIC ? MachinesConfig.MYSTIC_CRYSTAL_RANGE.get() : MachinesConfig.MYTHIC_CRYSTAL_RANGE.get();
    }

    public int getMaxMachineLinks() {
        return this == MYSTIC ? MachinesConfig.MYSTIC_CRYSTAL_MAX_MACHINES.get() : MachinesConfig.MYTHIC_CRYSTAL_MAX_MACHINES.get();
    }

    public int getMaxCrystalLinks() {
        return this == MYSTIC ? MachinesConfig.MYSTIC_CRYSTAL_MAX_CRYSTALS.get() : MachinesConfig.MYTHIC_CRYSTAL_MAX_CRYSTALS.get();
    }
}
