package net.nezerit6.industrialage.registry;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.nezerit6.industrialage.energy.EnergyCapabilities;
import net.nezerit6.industrialage.energy.FeStorageAdapter;
import net.nezerit6.industrialage.generator.SolidFuelGeneratorBlockEntity;
import net.nezerit6.industrialage.item.BatteryEnergyStorage;
import net.nezerit6.industrialage.machine.ElectricFurnaceBlockEntity;
import net.nezerit6.industrialage.machine.ExtractorBlockEntity;
import net.nezerit6.industrialage.machine.MetalFormerBlockEntity;
import net.nezerit6.industrialage.machine.CompressorBlockEntity;
import net.nezerit6.industrialage.machine.MaceratorBlockEntity;
import net.nezerit6.industrialage.storage.EnergyCellBlockEntity;

public final class ModCapabilities {
    public static void register(RegisterCapabilitiesEvent event) {
        var generator = ModBlockEntities.SOLID_FUEL_GENERATOR.get();
        event.registerBlockEntity(EnergyCapabilities.BLOCK, generator, (be, side) -> be.getEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, generator, (be, side) -> new FeStorageAdapter(be.getEnergy(), side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, generator, SolidFuelGeneratorBlockEntity::getItemHandler);
        var furnace = ModBlockEntities.ELECTRIC_FURNACE.get();
        event.registerBlockEntity(EnergyCapabilities.BLOCK, furnace, (be, side) -> be.getEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, furnace, (be, side) -> new FeStorageAdapter(be.getEnergy(), side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, furnace, ElectricFurnaceBlockEntity::getItemHandler);
        var macerator = ModBlockEntities.MACERATOR.get();
        event.registerBlockEntity(EnergyCapabilities.BLOCK, macerator, (be, side) -> be.getEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, macerator, (be, side) -> new FeStorageAdapter(be.getEnergy(), side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, macerator, MaceratorBlockEntity::getItemHandler);
        var extractor = ModBlockEntities.EXTRACTOR.get();
        event.registerBlockEntity(EnergyCapabilities.BLOCK, extractor, (be, side) -> be.getEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, extractor, (be, side) -> new FeStorageAdapter(be.getEnergy(), side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, extractor, ExtractorBlockEntity::getItemHandler);
        var former = ModBlockEntities.METAL_FORMER.get();
        event.registerBlockEntity(EnergyCapabilities.BLOCK, former, (be, side) -> be.getEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, former, (be, side) -> new FeStorageAdapter(be.getEnergy(), side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, former, MetalFormerBlockEntity::getItemHandler);
        var compressor = ModBlockEntities.COMPRESSOR.get();
        event.registerBlockEntity(EnergyCapabilities.BLOCK, compressor, (be, side) -> be.getEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, compressor, (be, side) -> new FeStorageAdapter(be.getEnergy(), side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, compressor, CompressorBlockEntity::getItemHandler);
        var cell = ModBlockEntities.ENERGY_CELL.get();
        event.registerBlockEntity(EnergyCapabilities.BLOCK, cell, (be, side) -> be.getEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, cell, (be, side) -> new FeStorageAdapter(be.getEnergy(), side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, cell, (be, side) -> be.getItems());
        event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, context) -> new BatteryEnergyStorage(stack, ModItems.BATTERY.get()), ModItems.BATTERY);
    }

    private ModCapabilities() {
    }
}