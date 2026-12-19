package net.nezerit6.industrialage.client;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.item.BatteryItem;
import net.nezerit6.industrialage.machine.ExtractorMenu;
import net.nezerit6.industrialage.machine.MetalFormerMenu;
import net.nezerit6.industrialage.machine.CompressorMenu;
import net.nezerit6.industrialage.machine.MaceratorMenu;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import net.nezerit6.industrialage.registry.ModItems;
import net.nezerit6.industrialage.registry.ModMenus;
import net.nezerit6.industrialage.rubber.RubberWoodType;

@Mod(value = IndustrialAge.MODID, dist = Dist.CLIENT)
public final class IndustrialAgeClient {
    public IndustrialAgeClient(IEventBus modBus) {
        modBus.addListener(IndustrialAgeClient::registerScreens);
        modBus.addListener(IndustrialAgeClient::registerRenderers);
        modBus.addListener(IndustrialAgeClient::clientSetup);
    }

    private static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            Sheets.addWoodType(RubberWoodType.WOOD);
            ItemProperties.register(ModItems.BATTERY.get(), IndustrialAge.id("charge"),
                    (stack, level, entity, seed) -> (float) BatteryItem.getStored(stack) / ModItems.BATTERY.get().getCapacity());
        });
    }

    private static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.SOLID_FUEL_GENERATOR.get(), SolidFuelGeneratorScreen::new);
        event.register(ModMenus.ENERGY_CELL.get(), EnergyCellScreen::new);
        event.register(ModMenus.ELECTRIC_FURNACE.get(), ElectricFurnaceScreen::new);
        event.register(ModMenus.MACERATOR.get(), (MaceratorMenu menu, Inventory inventory, Component title) ->
                new ProcessingScreen<>(menu, inventory, title, IndustrialAge.id("textures/gui/container/macerator.png")));
        event.register(ModMenus.EXTRACTOR.get(), (ExtractorMenu menu, Inventory inventory, Component title) ->
                new ProcessingScreen<>(menu, inventory, title, IndustrialAge.id("textures/gui/container/extractor.png")));
        event.register(ModMenus.METAL_FORMER.get(), (MetalFormerMenu menu, Inventory inventory, Component title) ->
                new MetalFormerScreen(menu, inventory, title));
        event.register(ModMenus.COMPRESSOR.get(), (CompressorMenu menu, Inventory inventory, Component title) ->
                new ProcessingScreen<>(menu, inventory, title, IndustrialAge.id("textures/gui/container/compressor.png")));
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.ENERGY_CELL.get(), EnergyCellRenderer::new);
    }
}