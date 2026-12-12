package net.nezerit6.industrialage.rubber;

import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import net.nezerit6.industrialage.registry.ModBlocks;
import org.jetbrains.annotations.Nullable;

public class RubberWoodBlock extends RotatedPillarBlock {
    public RubberWoodBlock(Properties properties) {
        super(properties);
    }

    @Nullable
    @Override
    public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility ability, boolean simulate) {
        if (ability != ItemAbilities.AXE_STRIP) {
            return super.getToolModifiedState(state, context, ability, simulate);
        }
        return ModBlocks.STRIPPED_RUBBER_WOOD.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
    }
}