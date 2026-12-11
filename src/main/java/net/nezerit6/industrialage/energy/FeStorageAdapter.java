package net.nezerit6.industrialage.energy;

import net.minecraft.core.Direction;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

public record FeStorageAdapter(IEnergyHandler handler, @Nullable Direction side) implements IEnergyStorage {
    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        return canReceive() ? (int) handler.receive(maxReceive, simulate) : 0;
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        return canExtract() ? (int) handler.extract(maxExtract, simulate) : 0;
    }

    @Override
    public int getEnergyStored() {
        return (int) Math.min(Integer.MAX_VALUE, handler.getStored());
    }

    @Override
    public int getMaxEnergyStored() {
        return (int) Math.min(Integer.MAX_VALUE, handler.getCapacity());
    }

    @Override
    public boolean canExtract() {
        return handler.canEmitTo(side);
    }

    @Override
    public boolean canReceive() {
        return handler.canReceiveFrom(side);
    }
}