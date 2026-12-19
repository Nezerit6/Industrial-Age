package net.nezerit6.industrialage.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.cable.CableBlockEntity;
import net.nezerit6.industrialage.generator.SolidFuelGeneratorBlockEntity;
import net.nezerit6.industrialage.machine.ElectricFurnaceBlockEntity;
import net.nezerit6.industrialage.machine.MaceratorBlockEntity;
import net.nezerit6.industrialage.machine.ExtractorBlockEntity;
import net.nezerit6.industrialage.machine.MetalFormerBlockEntity;
import net.nezerit6.industrialage.machine.CompressorBlockEntity;
import net.nezerit6.industrialage.storage.EnergyCellBlockEntity;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, IndustrialAge.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CableBlockEntity>> CABLE = REGISTER.register("cable",
            () -> BlockEntityType.Builder.of(CableBlockEntity::new, ModBlocks.TIN_CABLE.get(), ModBlocks.INSULATED_TIN_CABLE.get(),
                    ModBlocks.COPPER_CABLE.get(), ModBlocks.INSULATED_COPPER_CABLE.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SolidFuelGeneratorBlockEntity>> SOLID_FUEL_GENERATOR =
            REGISTER.register("solid_fuel_generator",
                    () -> BlockEntityType.Builder.of(SolidFuelGeneratorBlockEntity::new, ModBlocks.SOLID_FUEL_GENERATOR.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyCellBlockEntity>> ENERGY_CELL = REGISTER.register("energy_cell",
            () -> BlockEntityType.Builder.of(EnergyCellBlockEntity::new, ModBlocks.LV_ENERGY_CELL.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectricFurnaceBlockEntity>> ELECTRIC_FURNACE = REGISTER.register("electric_furnace",
            () -> BlockEntityType.Builder.of(ElectricFurnaceBlockEntity::new, ModBlocks.ELECTRIC_FURNACE.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MaceratorBlockEntity>> MACERATOR = REGISTER.register("macerator",
            () -> BlockEntityType.Builder.of(MaceratorBlockEntity::new, ModBlocks.MACERATOR.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ExtractorBlockEntity>> EXTRACTOR = REGISTER.register("extractor",
            () -> BlockEntityType.Builder.of(ExtractorBlockEntity::new, ModBlocks.EXTRACTOR.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MetalFormerBlockEntity>> METAL_FORMER = REGISTER.register("metal_former",
            () -> BlockEntityType.Builder.of(MetalFormerBlockEntity::new, ModBlocks.METAL_FORMER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CompressorBlockEntity>> COMPRESSOR = REGISTER.register("compressor",
            () -> BlockEntityType.Builder.of(CompressorBlockEntity::new, ModBlocks.COMPRESSOR.get()).build(null));

    private ModBlockEntities() {
    }
}