package net.nezerit6.industrialage.energy;

import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class EnergyBuffer implements IEnergyHandler {
    private final LongSupplier capacity;
    @Nullable private final Supplier<VoltageTier> inputTier;
    @Nullable private final Supplier<VoltageTier> outputTier;
    private final IntSupplier outputPackets;
    private final Predicate<Direction> inputSides;
    private final Predicate<Direction> outputSides;
    private final Runnable onChange;

    private long stored;
    private long extractedThisTick;

    public EnergyBuffer(LongSupplier capacity, @Nullable Supplier<VoltageTier> inputTier, @Nullable Supplier<VoltageTier> outputTier,
                        IntSupplier outputPackets, Predicate<Direction> inputSides, Predicate<Direction> outputSides, Runnable onChange) {
        this.capacity = capacity;
        this.inputTier = inputTier;
        this.outputTier = outputTier;
        this.outputPackets = outputPackets;
        this.inputSides = inputSides;
        this.outputSides = outputSides;
        this.onChange = onChange;
    }

    public static EnergyBuffer sink(LongSupplier capacity, Supplier<VoltageTier> inputTier, Predicate<Direction> sides, Runnable onChange) {
        return new EnergyBuffer(capacity, inputTier, null, () -> 1, sides, none(), onChange);
    }

    public static EnergyBuffer source(LongSupplier capacity, Supplier<VoltageTier> outputTier, Predicate<Direction> sides, Runnable onChange) {
        return new EnergyBuffer(capacity, null, outputTier, () -> 1, none(), sides, onChange);
    }

    public static Predicate<Direction> none() {
        return side -> false;
    }

    public static Predicate<Direction> all() {
        return side -> true;
    }

    public void resetTick() {
        extractedThisTick = 0;
    }

    @Override
    public long getStored() {
        return stored;
    }

    @Override
    public long getCapacity() {
        return capacity.getAsLong();
    }

    public long getFreeSpace() {
        return Math.max(0, getCapacity() - stored);
    }

    public void setStored(long value) {
        stored = Math.max(0, Math.min(value, getCapacity()));
    }

    public long generate(long amount) {
        long added = Math.min(amount, getFreeSpace());
        if (added > 0) {
            stored += added;
            onChange.run();
        }
        return added;
    }

    @Override
    public boolean canReceiveFrom(@Nullable Direction side) {
        return inputTier != null && (side == null || inputSides.test(side));
    }

    @Override
    public boolean canEmitTo(@Nullable Direction side) {
        return outputTier != null && (side == null || outputSides.test(side));
    }

    @Override
    public VoltageTier getInputTier() {
        return inputTier != null ? inputTier.get() : VoltageTier.LOW;
    }

    @Override
    public VoltageTier getOutputTier() {
        return outputTier != null ? outputTier.get() : VoltageTier.LOW;
    }

    @Override
    public int getOutputPackets() {
        return outputPackets.getAsInt();
    }

    @Override
    public long receive(long amount, boolean simulate) {
        if (inputTier == null) {
            return 0;
        }
        long accepted = Math.min(amount, getFreeSpace());
        if (accepted <= 0) {
            return 0;
        }
        if (!simulate) {
            stored += accepted;
            onChange.run();
        }
        return accepted;
    }

    @Override
    public long extract(long amount, boolean simulate) {
        if (outputTier == null) {
            return 0;
        }
        long limit = Math.max(0, getOutputTier().maxVoltage() * getOutputPackets() - extractedThisTick);
        long removed = Math.min(amount, Math.min(limit, stored));
        if (removed <= 0) {
            return 0;
        }
        if (!simulate) {
            stored -= removed;
            extractedThisTick += removed;
            onChange.run();
        }
        return removed;
    }
}