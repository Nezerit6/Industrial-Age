package net.nezerit6.industrialage.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import net.nezerit6.industrialage.registry.ModMenus;

@Mod(value = IndustrialAge.MODID, dist = Dist.CLIENT)
public final class IndustrialAgeClient {
    public IndustrialAgeClient(IEventBus modBus) {
        modBus.addListener(IndustrialAgeClient::registerScreens);
        modBus.addListener(IndustrialAgeClient::registerRenderers);
    }

    private static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.SOLID_FUEL_GENERATOR.get(), SolidFuelGeneratorScreen::new);
        event.register(ModMenus.ENERGY_CELL.get(), EnergyCellScreen::new);
        event.register(ModMenus.ELECTRIC_FURNACE.get(), ElectricFurnaceScreen::new);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.ENERGY_CELL.get(), EnergyCellRenderer::new);
    }
}