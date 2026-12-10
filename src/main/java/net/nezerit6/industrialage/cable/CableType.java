package net.nezerit6.industrialage.cable;

import net.minecraft.util.StringRepresentable;

public enum CableType implements StringRepresentable {
    TIN("tin_cable", 4);

    private final String name;
    private final int thickness;

    CableType(String name, int thickness) {
        this.name = name;
        this.thickness = thickness;
    }

    public int thickness() {
        return thickness;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}