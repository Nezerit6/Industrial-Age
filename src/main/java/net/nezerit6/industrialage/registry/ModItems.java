package net.nezerit6.industrialage.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.item.CraftingToolItem;
import net.nezerit6.industrialage.rubber.TreetapItem;

public final class ModItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(IndustrialAge.MODID);

    public static final DeferredItem<BlockItem> TIN_ORE = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_TIN_ORE = REGISTER.registerSimpleBlockItem(ModBlocks.DEEPSLATE_TIN_ORE);
    public static final DeferredItem<Item> RAW_TIN = REGISTER.registerSimpleItem("raw_tin");
    public static final DeferredItem<Item> TIN_INGOT = REGISTER.registerSimpleItem("tin_ingot");
    public static final DeferredItem<Item> TIN_NUGGET = REGISTER.registerSimpleItem("tin_nugget");
    public static final DeferredItem<BlockItem> TIN_BLOCK = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_BLOCK);
    public static final DeferredItem<BlockItem> RUBBER_LOG = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_LOG);
    public static final DeferredItem<BlockItem> STRIPPED_RUBBER_LOG = REGISTER.registerSimpleBlockItem(ModBlocks.STRIPPED_RUBBER_LOG);
    public static final DeferredItem<BlockItem> RUBBER_WOOD = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_WOOD);
    public static final DeferredItem<BlockItem> STRIPPED_RUBBER_WOOD = REGISTER.registerSimpleBlockItem(ModBlocks.STRIPPED_RUBBER_WOOD);
    public static final DeferredItem<BlockItem> RUBBER_PLANKS = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_PLANKS);
    public static final DeferredItem<BlockItem> RUBBER_STAIRS = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_STAIRS);
    public static final DeferredItem<BlockItem> RUBBER_SLAB = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_SLAB);
    public static final DeferredItem<BlockItem> RUBBER_LEAVES = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_LEAVES);
    public static final DeferredItem<BlockItem> RUBBER_SAPLING = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_SAPLING);
    public static final DeferredItem<TreetapItem> TREETAP = REGISTER.registerItem("treetap", TreetapItem::new, new Item.Properties().durability(16));
    public static final DeferredItem<Item> STICKY_RESIN = REGISTER.registerSimpleItem("sticky_resin");
    public static final DeferredItem<Item> RUBBER = REGISTER.registerSimpleItem("rubber");
    public static final DeferredItem<Item> IRON_PLATE = REGISTER.registerSimpleItem("iron_plate");
    public static final DeferredItem<Item> COPPER_PLATE = REGISTER.registerSimpleItem("copper_plate");
    public static final DeferredItem<Item> TIN_PLATE = REGISTER.registerSimpleItem("tin_plate");
    public static final DeferredItem<CraftingToolItem> IRON_FORGE_HAMMER = REGISTER.registerItem("iron_forge_hammer", properties -> new CraftingToolItem(properties, 80));
    public static final DeferredItem<CraftingToolItem> CUTTER = REGISTER.registerItem("cutter", properties -> new CraftingToolItem(properties, 60));
    public static final DeferredItem<BlockItem> TIN_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_CABLE);
    public static final DeferredItem<BlockItem> COPPER_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.COPPER_CABLE);
    public static final DeferredItem<BlockItem> MACHINE_CASING = REGISTER.registerSimpleBlockItem(ModBlocks.MACHINE_CASING);
    public static final DeferredItem<BlockItem> SOLID_FUEL_GENERATOR = REGISTER.registerSimpleBlockItem(ModBlocks.SOLID_FUEL_GENERATOR);

    public static final DeferredItem<BlockItem> ELECTRIC_FURNACE = REGISTER.registerSimpleBlockItem(ModBlocks.ELECTRIC_FURNACE);
    public static final DeferredItem<BlockItem> LV_ENERGY_CELL = REGISTER.registerSimpleBlockItem(ModBlocks.LV_ENERGY_CELL);

    private ModItems() {
    }
}