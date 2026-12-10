package net.nezerit6.industrialage.energy;

import net.minecraft.core.Direction;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.nezerit6.industrialage.IndustrialAge;
import org.jetbrains.annotations.Nullable;

public final class EnergyCapabilities {
    public static final BlockCapability<IEnergyHandler, @Nullable Direction> BLOCK =
            BlockCapability.createSided(IndustrialAge.id("energy"), IEnergyHandler.class);

    private EnergyCapabilities() {
    }
}