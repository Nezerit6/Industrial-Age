package net.nezerit6.industrialage.rubber;

import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.nezerit6.industrialage.IndustrialAge;

public final class RubberWoodType {
    public static final BlockSetType BLOCK_SET = BlockSetType.register(new BlockSetType(IndustrialAge.MODID + ":rubber"));
    public static final WoodType WOOD = WoodType.register(new WoodType(IndustrialAge.MODID + ":rubber", BLOCK_SET));

    private RubberWoodType() {
    }
}