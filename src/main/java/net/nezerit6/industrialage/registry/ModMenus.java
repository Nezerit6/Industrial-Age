package net.nezerit6.industrialage.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.generator.SolidFuelGeneratorMenu;
import net.nezerit6.industrialage.machine.ElectricFurnaceMenu;
import net.nezerit6.industrialage.machine.MaceratorMenu;
import net.nezerit6.industrialage.machine.ExtractorMenu;
import net.nezerit6.industrialage.machine.MetalFormerMenu;
import net.nezerit6.industrialage.machine.CompressorMenu;
import net.nezerit6.industrialage.storage.EnergyCellMenu;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> REGISTER = DeferredRegister.create(Registries.MENU, IndustrialAge.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<SolidFuelGeneratorMenu>> SOLID_FUEL_GENERATOR =
            REGISTER.register("solid_fuel_generator", () -> IMenuTypeExtension.create(SolidFuelGeneratorMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<EnergyCellMenu>> ENERGY_CELL =
            REGISTER.register("energy_cell", () -> IMenuTypeExtension.create(EnergyCellMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ElectricFurnaceMenu>> ELECTRIC_FURNACE =
            REGISTER.register("electric_furnace", () -> IMenuTypeExtension.create(ElectricFurnaceMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<MaceratorMenu>> MACERATOR =
            REGISTER.register("macerator", () -> IMenuTypeExtension.create(MaceratorMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ExtractorMenu>> EXTRACTOR =
            REGISTER.register("extractor", () -> IMenuTypeExtension.create(ExtractorMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<MetalFormerMenu>> METAL_FORMER =
            REGISTER.register("metal_former", () -> IMenuTypeExtension.create(MetalFormerMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<CompressorMenu>> COMPRESSOR =
            REGISTER.register("compressor", () -> IMenuTypeExtension.create(CompressorMenu::new));

    private ModMenus() {
    }
}