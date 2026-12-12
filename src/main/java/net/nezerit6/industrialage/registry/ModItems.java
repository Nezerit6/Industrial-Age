package net.nezerit6.industrialage.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;

public final class ModItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(IndustrialAge.MODID);

    public static final DeferredItem<BlockItem> TIN_ORE = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_TIN_ORE = REGISTER.registerSimpleBlockItem(ModBlocks.DEEPSLATE_TIN_ORE);
    public static final DeferredItem<Item> RAW_TIN = REGISTER.registerSimpleItem("raw_tin");
    public static final DeferredItem<Item> TIN_INGOT = REGISTER.registerSimpleItem("tin_ingot");
    public static final DeferredItem<Item> TIN_NUGGET = REGISTER.registerSimpleItem("tin_nugget");
    public static final DeferredItem<BlockItem> TIN_BLOCK = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_BLOCK);
    public static final DeferredItem<BlockItem> TIN_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_CABLE);
    public static final DeferredItem<BlockItem> COPPER_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.COPPER_CABLE);
    public static final DeferredItem<BlockItem> MACHINE_CASING = REGISTER.registerSimpleBlockItem(ModBlocks.MACHINE_CASING);
    public static final DeferredItem<BlockItem> SOLID_FUEL_GENERATOR = REGISTER.registerSimpleBlockItem(ModBlocks.SOLID_FUEL_GENERATOR);

    public static final DeferredItem<BlockItem> ELECTRIC_FURNACE = REGISTER.registerSimpleBlockItem(ModBlocks.ELECTRIC_FURNACE);
    public static final DeferredItem<BlockItem> LV_ENERGY_CELL = REGISTER.registerSimpleBlockItem(ModBlocks.LV_ENERGY_CELL);

    private ModItems() {
    }
}