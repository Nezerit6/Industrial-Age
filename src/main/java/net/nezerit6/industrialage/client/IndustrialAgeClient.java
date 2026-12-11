package net.nezerit6.industrialage.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.registry.ModMenus;

@Mod(value = IndustrialAge.MODID, dist = Dist.CLIENT)
public final class IndustrialAgeClient {
    public IndustrialAgeClient(IEventBus modBus) {
        modBus.addListener(IndustrialAgeClient::registerScreens);
    }

    private static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.SOLID_FUEL_GENERATOR.get(), SolidFuelGeneratorScreen::new);
    }
}