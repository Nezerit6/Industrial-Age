package net.nezerit6.industrialage.registry;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.cable.CableBlock;
import net.nezerit6.industrialage.cable.CableType;
import net.nezerit6.industrialage.generator.SolidFuelGeneratorBlock;
import net.nezerit6.industrialage.machine.ElectricFurnaceBlock;
import net.nezerit6.industrialage.machine.MachineBlock;
import net.nezerit6.industrialage.machine.MaceratorBlock;
import net.nezerit6.industrialage.machine.ExtractorBlock;
import net.nezerit6.industrialage.machine.MetalFormerBlock;
import net.nezerit6.industrialage.machine.CompressorBlock;
import net.nezerit6.industrialage.rubber.RubberLogBlock;
import net.nezerit6.industrialage.rubber.RubberWoodBlock;
import net.nezerit6.industrialage.rubber.RubberWoodType;
import net.nezerit6.industrialage.storage.EnergyCellBlock;

public final class ModBlocks {
    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(IndustrialAge.MODID);

    public static final DeferredBlock<CableBlock> TIN_CABLE = cable(CableType.TIN, MapColor.CLAY, SoundType.METAL);
    public static final DeferredBlock<CableBlock> INSULATED_TIN_CABLE = cable(CableType.INSULATED_TIN, MapColor.COLOR_GRAY, SoundType.WOOL);
    public static final DeferredBlock<CableBlock> COPPER_CABLE = cable(CableType.COPPER, MapColor.COLOR_ORANGE, SoundType.METAL);
    public static final DeferredBlock<CableBlock> INSULATED_COPPER_CABLE = cable(CableType.INSULATED_COPPER, MapColor.COLOR_GRAY, SoundType.WOOL);

    public static final DeferredBlock<SolidFuelGeneratorBlock> SOLID_FUEL_GENERATOR = REGISTER.registerBlock("solid_fuel_generator",
            SolidFuelGeneratorBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f)
                    .sound(SoundType.METAL).lightLevel(state -> state.getValue(MachineBlock.LIT) ? 13 : 0));

    public static final DeferredBlock<Block> TIN_ORE = REGISTER.registerBlock("tin_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 0), properties),
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).requiresCorrectToolForDrops().strength(3.0f, 3.0f));
    public static final DeferredBlock<Block> DEEPSLATE_TIN_ORE = REGISTER.registerBlock("deepslate_tin_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 0), properties),
            BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).requiresCorrectToolForDrops()
                    .strength(4.5f, 3.0f).sound(SoundType.DEEPSLATE));
    public static final DeferredBlock<Block> TIN_BLOCK = REGISTER.registerSimpleBlock("tin_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.CLAY).requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f).sound(SoundType.METAL));
    public static final DeferredBlock<Block> BRONZE_BLOCK = REGISTER.registerSimpleBlock("bronze_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f).sound(SoundType.METAL));
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = REGISTER.registerSimpleBlock("raw_tin_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.CLAY).requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f));

    public static final DeferredBlock<RubberLogBlock> RUBBER_LOG = REGISTER.registerBlock("rubber_log", RubberLogBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final DeferredBlock<RotatedPillarBlock> STRIPPED_RUBBER_LOG = REGISTER.registerBlock("stripped_rubber_log",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).mapColor(MapColor.SAND));
    public static final DeferredBlock<RubberWoodBlock> RUBBER_WOOD = REGISTER.registerBlock("rubber_wood", RubberWoodBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final DeferredBlock<RotatedPillarBlock> STRIPPED_RUBBER_WOOD = REGISTER.registerBlock("stripped_rubber_wood",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD).mapColor(MapColor.SAND));
    public static final DeferredBlock<LeavesBlock> RUBBER_LEAVES = REGISTER.registerBlock("rubber_leaves", LeavesBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_LEAVES));
    public static final DeferredBlock<SaplingBlock> RUBBER_SAPLING = REGISTER.registerBlock("rubber_sapling",
            properties -> new SaplingBlock(ModWorldgen.RUBBER_TREE_GROWER, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING));
    public static final DeferredBlock<Block> RUBBER_PLANKS = REGISTER.registerSimpleBlock("rubber_planks",
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.SAND));
    public static final DeferredBlock<StairBlock> RUBBER_STAIRS = REGISTER.registerBlock("rubber_stairs",
            properties -> new StairBlock(RUBBER_PLANKS.get().defaultBlockState(), properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(MapColor.SAND));
    public static final DeferredBlock<SlabBlock> RUBBER_SLAB = REGISTER.registerBlock("rubber_slab", SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(MapColor.SAND));
    public static final DeferredBlock<FenceBlock> RUBBER_FENCE = REGISTER.registerBlock("rubber_fence", FenceBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(MapColor.SAND));
    public static final DeferredBlock<FenceGateBlock> RUBBER_FENCE_GATE = REGISTER.registerBlock("rubber_fence_gate",
            properties -> new FenceGateBlock(RubberWoodType.WOOD, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(MapColor.SAND));
    public static final DeferredBlock<DoorBlock> RUBBER_DOOR = REGISTER.registerBlock("rubber_door",
            properties -> new DoorBlock(RubberWoodType.BLOCK_SET, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(MapColor.SAND));
    public static final DeferredBlock<TrapDoorBlock> RUBBER_TRAPDOOR = REGISTER.registerBlock("rubber_trapdoor",
            properties -> new TrapDoorBlock(RubberWoodType.BLOCK_SET, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.SAND));
    public static final DeferredBlock<StandingSignBlock> RUBBER_SIGN = REGISTER.registerBlock("rubber_sign",
            properties -> new StandingSignBlock(RubberWoodType.WOOD, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.SAND));
    public static final DeferredBlock<WallSignBlock> RUBBER_WALL_SIGN = REGISTER.registerBlock("rubber_wall_sign",
            properties -> new WallSignBlock(RubberWoodType.WOOD, properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(MapColor.SAND).lootFrom(RUBBER_SIGN));
    public static final DeferredBlock<CeilingHangingSignBlock> RUBBER_HANGING_SIGN = REGISTER.registerBlock("rubber_hanging_sign",
            properties -> new CeilingHangingSignBlock(RubberWoodType.WOOD, properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(MapColor.SAND));
    public static final DeferredBlock<WallHangingSignBlock> RUBBER_WALL_HANGING_SIGN = REGISTER.registerBlock("rubber_wall_hanging_sign",
            properties -> new WallHangingSignBlock(RubberWoodType.WOOD, properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(MapColor.SAND).lootFrom(RUBBER_HANGING_SIGN));
    public static final DeferredBlock<ButtonBlock> RUBBER_BUTTON = REGISTER.registerBlock("rubber_button",
            properties -> new ButtonBlock(RubberWoodType.BLOCK_SET, 30, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON));
    public static final DeferredBlock<PressurePlateBlock> RUBBER_PRESSURE_PLATE = REGISTER.registerBlock("rubber_pressure_plate",
            properties -> new PressurePlateBlock(RubberWoodType.BLOCK_SET, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE).mapColor(MapColor.SAND));

    public static final DeferredBlock<Block> MACHINE_CASING = REGISTER.registerSimpleBlock("machine_casing",
            BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));

    public static final DeferredBlock<ElectricFurnaceBlock> ELECTRIC_FURNACE = REGISTER.registerBlock("electric_furnace",
            ElectricFurnaceBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));
    public static final DeferredBlock<MaceratorBlock> MACERATOR = REGISTER.registerBlock("macerator",
            MaceratorBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));
    public static final DeferredBlock<ExtractorBlock> EXTRACTOR = REGISTER.registerBlock("extractor",
            ExtractorBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));
    public static final DeferredBlock<MetalFormerBlock> METAL_FORMER = REGISTER.registerBlock("metal_former",
            MetalFormerBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));
    public static final DeferredBlock<CompressorBlock> COMPRESSOR = REGISTER.registerBlock("compressor",
            CompressorBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));

    public static final DeferredBlock<EnergyCellBlock> LV_ENERGY_CELL = REGISTER.registerBlock("lv_energy_cell",
            EnergyCellBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));

    private static DeferredBlock<CableBlock> cable(CableType type, MapColor color, SoundType sound) {
        return REGISTER.registerBlock(type.getSerializedName(), properties -> new CableBlock(type, properties),
                BlockBehaviour.Properties.of().mapColor(color).strength(0.4f).sound(sound).noOcclusion()
                        .pushReaction(PushReaction.DESTROY));
    }

    private ModBlocks() {
    }
}