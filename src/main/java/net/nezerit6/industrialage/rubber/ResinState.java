package net.nezerit6.industrialage.rubber;

import net.minecraft.util.StringRepresentable;

public enum ResinState implements StringRepresentable {
    NONE("none"), DRY("dry"), WET("wet");

    private final String name;

    ResinState(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}