package net.nezerit6.industrialage.energy;

import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

public interface IEnergyHandler {
    long getStored();

    long getCapacity();

    boolean canReceiveFrom(@Nullable Direction side);

    boolean canEmitTo(@Nullable Direction side);

    default boolean connectsTo(@Nullable Direction side) {
        return canReceiveFrom(side) || canEmitTo(side);
    }

    VoltageTier getInputTier();

    VoltageTier getOutputTier();

    default int getOutputPackets() {
        return 1;
    }

    long receive(long amount, boolean simulate);

    long extract(long amount, boolean simulate);
}