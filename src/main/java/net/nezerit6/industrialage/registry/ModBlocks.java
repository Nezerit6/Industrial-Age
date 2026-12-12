package net.nezerit6.industrialage.registry;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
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
import net.nezerit6.industrialage.storage.EnergyCellBlock;

public final class ModBlocks {
    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(IndustrialAge.MODID);

    public static final DeferredBlock<CableBlock> TIN_CABLE = cable(CableType.TIN, MapColor.CLAY, SoundType.METAL);
    public static final DeferredBlock<CableBlock> COPPER_CABLE = cable(CableType.COPPER, MapColor.COLOR_ORANGE, SoundType.METAL);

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

    public static final DeferredBlock<Block> MACHINE_CASING = REGISTER.registerSimpleBlock("machine_casing",
            BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));

    public static final DeferredBlock<ElectricFurnaceBlock> ELECTRIC_FURNACE = REGISTER.registerBlock("electric_furnace",
            ElectricFurnaceBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5f, 6.0f).sound(SoundType.METAL));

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