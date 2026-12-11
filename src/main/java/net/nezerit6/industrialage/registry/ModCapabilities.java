package net.nezerit6.industrialage.registry;

import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.nezerit6.industrialage.energy.EnergyCapabilities;

public final class ModCapabilities {
    public static void register(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(EnergyCapabilities.BLOCK, ModBlockEntities.SOLID_FUEL_GENERATOR.get(), (be, side) -> be.getEnergy());
    }

    private ModCapabilities() {
    }
}