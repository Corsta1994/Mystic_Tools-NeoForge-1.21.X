package net.corstagamingmods.mystictools.block.entity.machine;

import net.neoforged.neoforge.energy.IEnergyStorage;

public record SidedEnergyWrapper(IEnergyStorage internal, SideMode mode) implements IEnergyStorage {
    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        return mode.canInput() ? internal.receiveEnergy(toReceive, simulate) : 0;
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        return mode.canOutput() ? internal.extractEnergy(toExtract, simulate) : 0;
    }

    @Override public int getEnergyStored() { return internal.getEnergyStored(); }
    @Override public int getMaxEnergyStored() { return internal.getMaxEnergyStored(); }
    @Override public boolean canExtract() { return mode.canOutput() && internal.canExtract(); }
    @Override public boolean canReceive() { return mode.canInput() && internal.canReceive(); }
}
