package net.nezerit6.industrialage.cable;

import net.minecraft.util.StringRepresentable;

public enum CableType implements StringRepresentable {
    TIN("tin_cable", 4, 200, 32),
    INSULATED_TIN("insulated_tin_cable", 6, 200, 32),
    COPPER("copper_cable", 4, 200, 128),
    INSULATED_COPPER("insulated_copper_cable", 6, 200, 128);

    private final String name;
    private final int thickness;
    private final int milliLoss;
    private final long capacity;

    CableType(String name, int thickness, int milliLoss, long capacity) {
        this.name = name;
        this.thickness = thickness;
        this.milliLoss = milliLoss;
        this.capacity = capacity;
    }

    public int thickness() {
        return thickness;
    }

    public int milliLoss() {
        return milliLoss;
    }

    public long capacity() {
        return capacity;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}