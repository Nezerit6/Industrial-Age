package net.nezerit6.industrialage.energy;

public enum VoltageTier {
    LOW, MEDIUM, HIGH, EXTREME;

    public static VoltageTier forAmount(long amount) {
        for (VoltageTier tier : values()) {
            if (amount <= tier.maxVoltage()) {
                return tier;
            }
        }
        return EXTREME;
    }

    public int level() {
        return ordinal() + 1;
    }

    public long maxVoltage() {
        return 8L << (2 * level());
    }
}