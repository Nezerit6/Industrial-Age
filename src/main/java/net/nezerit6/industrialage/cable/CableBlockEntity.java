package net.nezerit6.industrialage.cable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.nezerit6.industrialage.registry.ModBlockEntities;

public class CableBlockEntity extends BlockEntity {
    public CableBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CABLE.get(), pos, state);
    }

    public CableType getCableType() {
        return ((CableBlock) getBlockState().getBlock()).getCableType();
    }
}