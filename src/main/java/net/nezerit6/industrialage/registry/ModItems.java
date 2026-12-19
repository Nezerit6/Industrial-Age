package net.nezerit6.industrialage.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SignItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.energy.VoltageTier;
import net.nezerit6.industrialage.item.BatteryItem;
import net.nezerit6.industrialage.item.CraftingToolItem;
import net.nezerit6.industrialage.item.WrenchItem;
import net.nezerit6.industrialage.rubber.RubberBoat;
import net.nezerit6.industrialage.rubber.RubberItem;
import net.nezerit6.industrialage.rubber.TreetapItem;

public final class ModItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(IndustrialAge.MODID);

    public static final DeferredItem<BlockItem> TIN_ORE = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_TIN_ORE = REGISTER.registerSimpleBlockItem(ModBlocks.DEEPSLATE_TIN_ORE);
    public static final DeferredItem<Item> RAW_TIN = REGISTER.registerSimpleItem("raw_tin");
    public static final DeferredItem<Item> TIN_INGOT = REGISTER.registerSimpleItem("tin_ingot");
    public static final DeferredItem<Item> TIN_NUGGET = REGISTER.registerSimpleItem("tin_nugget");
    public static final DeferredItem<BlockItem> TIN_BLOCK = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_BLOCK);
    public static final DeferredItem<BlockItem> BRONZE_BLOCK = REGISTER.registerSimpleBlockItem(ModBlocks.BRONZE_BLOCK);
    public static final DeferredItem<BlockItem> RAW_TIN_BLOCK = REGISTER.registerSimpleBlockItem(ModBlocks.RAW_TIN_BLOCK);
    public static final DeferredItem<BlockItem> RUBBER_LOG = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_LOG);
    public static final DeferredItem<BlockItem> STRIPPED_RUBBER_LOG = REGISTER.registerSimpleBlockItem(ModBlocks.STRIPPED_RUBBER_LOG);
    public static final DeferredItem<BlockItem> RUBBER_WOOD = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_WOOD);
    public static final DeferredItem<BlockItem> STRIPPED_RUBBER_WOOD = REGISTER.registerSimpleBlockItem(ModBlocks.STRIPPED_RUBBER_WOOD);
    public static final DeferredItem<BlockItem> RUBBER_PLANKS = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_PLANKS);
    public static final DeferredItem<BlockItem> RUBBER_STAIRS = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_STAIRS);
    public static final DeferredItem<BlockItem> RUBBER_SLAB = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_SLAB);
    public static final DeferredItem<BlockItem> RUBBER_FENCE = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_FENCE);
    public static final DeferredItem<BlockItem> RUBBER_FENCE_GATE = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_FENCE_GATE);
    public static final DeferredItem<DoubleHighBlockItem> RUBBER_DOOR = REGISTER.registerItem("rubber_door",
            properties -> new DoubleHighBlockItem(ModBlocks.RUBBER_DOOR.get(), properties));
    public static final DeferredItem<BlockItem> RUBBER_TRAPDOOR = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_TRAPDOOR);
    public static final DeferredItem<SignItem> RUBBER_SIGN = REGISTER.registerItem("rubber_sign",
            properties -> new SignItem(properties, ModBlocks.RUBBER_SIGN.get(), ModBlocks.RUBBER_WALL_SIGN.get()), new Item.Properties().stacksTo(16));
    public static final DeferredItem<HangingSignItem> RUBBER_HANGING_SIGN = REGISTER.registerItem("rubber_hanging_sign",
            properties -> new HangingSignItem(ModBlocks.RUBBER_HANGING_SIGN.get(), ModBlocks.RUBBER_WALL_HANGING_SIGN.get(), properties),
            new Item.Properties().stacksTo(16));
    public static final DeferredItem<BoatItem> RUBBER_BOAT = REGISTER.registerItem("rubber_boat",
            properties -> new BoatItem(false, RubberBoat.TYPE.getValue(), properties), new Item.Properties().stacksTo(1));
    public static final DeferredItem<BoatItem> RUBBER_CHEST_BOAT = REGISTER.registerItem("rubber_chest_boat",
            properties -> new BoatItem(true, RubberBoat.TYPE.getValue(), properties), new Item.Properties().stacksTo(1));
    public static final DeferredItem<BlockItem> RUBBER_BUTTON = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_BUTTON);
    public static final DeferredItem<BlockItem> RUBBER_PRESSURE_PLATE = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_PRESSURE_PLATE);
    public static final DeferredItem<BlockItem> RUBBER_LEAVES = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_LEAVES);
    public static final DeferredItem<BlockItem> RUBBER_SAPLING = REGISTER.registerSimpleBlockItem(ModBlocks.RUBBER_SAPLING);
    public static final DeferredItem<TreetapItem> TREETAP = REGISTER.registerItem("treetap", TreetapItem::new, new Item.Properties().durability(16));
    public static final DeferredItem<Item> STICKY_RESIN = REGISTER.registerSimpleItem("sticky_resin");
    public static final DeferredItem<RubberItem> RUBBER = REGISTER.registerItem("rubber", RubberItem::new);
    public static final DeferredItem<BatteryItem> BATTERY = REGISTER.registerItem("battery",
            properties -> new BatteryItem(properties, 10_000, 100, VoltageTier.LOW));
    public static final DeferredItem<Item> CRUSHED_IRON_ORE = REGISTER.registerSimpleItem("crushed_iron_ore");
    public static final DeferredItem<Item> CRUSHED_COPPER_ORE = REGISTER.registerSimpleItem("crushed_copper_ore");
    public static final DeferredItem<Item> CRUSHED_GOLD_ORE = REGISTER.registerSimpleItem("crushed_gold_ore");
    public static final DeferredItem<Item> CRUSHED_TIN_ORE = REGISTER.registerSimpleItem("crushed_tin_ore");
    public static final DeferredItem<Item> IRON_DUST = REGISTER.registerSimpleItem("iron_dust");
    public static final DeferredItem<Item> COPPER_DUST = REGISTER.registerSimpleItem("copper_dust");
    public static final DeferredItem<Item> GOLD_DUST = REGISTER.registerSimpleItem("gold_dust");
    public static final DeferredItem<Item> TIN_DUST = REGISTER.registerSimpleItem("tin_dust");
    public static final DeferredItem<Item> BRONZE_DUST = REGISTER.registerSimpleItem("bronze_dust");
    public static final DeferredItem<Item> BRONZE_INGOT = REGISTER.registerSimpleItem("bronze_ingot");
    public static final DeferredItem<Item> BRONZE_NUGGET = REGISTER.registerSimpleItem("bronze_nugget");
    public static final DeferredItem<Item> CIRCUIT = REGISTER.registerSimpleItem("circuit");
    public static final DeferredItem<Item> IRON_PLATE = REGISTER.registerSimpleItem("iron_plate");
    public static final DeferredItem<Item> COPPER_PLATE = REGISTER.registerSimpleItem("copper_plate");
    public static final DeferredItem<Item> TIN_PLATE = REGISTER.registerSimpleItem("tin_plate");
    public static final DeferredItem<Item> BRONZE_PLATE = REGISTER.registerSimpleItem("bronze_plate");
    public static final DeferredItem<Item> GOLD_PLATE = REGISTER.registerSimpleItem("gold_plate");
    public static final DeferredItem<Item> TIN_CASING = REGISTER.registerSimpleItem("tin_casing");
    public static final DeferredItem<Item> IRON_CASING = REGISTER.registerSimpleItem("iron_casing");
    public static final DeferredItem<Item> COPPER_CASING = REGISTER.registerSimpleItem("copper_casing");
    public static final DeferredItem<Item> BRONZE_CASING = REGISTER.registerSimpleItem("bronze_casing");
    public static final DeferredItem<Item> GOLD_CASING = REGISTER.registerSimpleItem("gold_casing");
    public static final DeferredItem<CraftingToolItem> IRON_FORGE_HAMMER = REGISTER.registerItem("iron_forge_hammer", properties -> new CraftingToolItem(properties, 80));
    public static final DeferredItem<WrenchItem> WRENCH = REGISTER.registerItem("wrench", WrenchItem::new);
    public static final DeferredItem<CraftingToolItem> CUTTER = REGISTER.registerItem("cutter", properties -> new CraftingToolItem(properties, 60));
    public static final DeferredItem<BlockItem> TIN_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_CABLE);
    public static final DeferredItem<BlockItem> INSULATED_TIN_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.INSULATED_TIN_CABLE);
    public static final DeferredItem<BlockItem> COPPER_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.COPPER_CABLE);
    public static final DeferredItem<BlockItem> INSULATED_COPPER_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.INSULATED_COPPER_CABLE);
    public static final DeferredItem<BlockItem> MACHINE_CASING = REGISTER.registerSimpleBlockItem(ModBlocks.MACHINE_CASING);
    public static final DeferredItem<BlockItem> SOLID_FUEL_GENERATOR = REGISTER.registerSimpleBlockItem(ModBlocks.SOLID_FUEL_GENERATOR);

    public static final DeferredItem<BlockItem> ELECTRIC_FURNACE = REGISTER.registerSimpleBlockItem(ModBlocks.ELECTRIC_FURNACE);
    public static final DeferredItem<BlockItem> MACERATOR = REGISTER.registerSimpleBlockItem(ModBlocks.MACERATOR);
    public static final DeferredItem<BlockItem> EXTRACTOR = REGISTER.registerSimpleBlockItem(ModBlocks.EXTRACTOR);
    public static final DeferredItem<BlockItem> METAL_FORMER = REGISTER.registerSimpleBlockItem(ModBlocks.METAL_FORMER);
    public static final DeferredItem<BlockItem> COMPRESSOR = REGISTER.registerSimpleBlockItem(ModBlocks.COMPRESSOR);
    public static final DeferredItem<BlockItem> LV_ENERGY_CELL = REGISTER.registerSimpleBlockItem(ModBlocks.LV_ENERGY_CELL);

    private ModItems() {
    }
}