package net.nezerit6.industrialage.rubber;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import net.nezerit6.industrialage.registry.ModBlocks;
import net.nezerit6.industrialage.registry.ModItems;
import org.jetbrains.annotations.Nullable;

public class RubberLogBlock extends RotatedPillarBlock {
    public static final EnumProperty<ResinState> RESIN = EnumProperty.create("resin", ResinState.class);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    private static final float REFILL_CHANCE = 0.2f;
    private static final int LEAF_RADIUS = 5;
    private static final int LEAF_BELOW = 1;
    private static final int LEAF_ABOVE = 12;

    public RubberLogBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(RESIN, ResinState.NONE).setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(RESIN, FACING);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return state.getValue(RESIN) == ResinState.DRY;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(RESIN) == ResinState.DRY && random.nextFloat() < REFILL_CHANCE && hasLiveLeaves(level, pos)) {
            level.setBlock(pos, state.setValue(RESIN, ResinState.WET), 3);
        }
    }

    private static boolean hasLiveLeaves(ServerLevel level, BlockPos pos) {
        for (BlockPos near : BlockPos.betweenClosed(pos.offset(-LEAF_RADIUS, -LEAF_BELOW, -LEAF_RADIUS),
                pos.offset(LEAF_RADIUS, LEAF_ABOVE, LEAF_RADIUS))) {
            BlockState state = level.getBlockState(near);
            if (state.is(ModBlocks.RUBBER_LEAVES.get()) && !state.getValue(LeavesBlock.PERSISTENT)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    @Override
    public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility ability, boolean simulate) {
        if (ability != ItemAbilities.AXE_STRIP) {
            return super.getToolModifiedState(state, context, ability, simulate);
        }
        if (!simulate && state.getValue(RESIN) == ResinState.WET && !context.getLevel().isClientSide) {
            Block.popResourceFromFace(context.getLevel(), context.getClickedPos(), state.getValue(FACING),
                    new ItemStack(ModItems.STICKY_RESIN.get()));
        }
        return ModBlocks.STRIPPED_RUBBER_LOG.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
    }
}