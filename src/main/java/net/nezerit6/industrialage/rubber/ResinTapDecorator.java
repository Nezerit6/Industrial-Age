package net.nezerit6.industrialage.rubber;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.nezerit6.industrialage.registry.ModBlocks;
import net.nezerit6.industrialage.registry.ModWorldgen;

import java.util.ArrayList;
import java.util.List;

public class ResinTapDecorator extends TreeDecorator {
    public static final MapCodec<ResinTapDecorator> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.INT.fieldOf("max_height").forGetter(decorator -> decorator.maxHeight),
            Codec.INT.fieldOf("min_count").forGetter(decorator -> decorator.minCount),
            Codec.INT.fieldOf("max_count").forGetter(decorator -> decorator.maxCount)
    ).apply(instance, ResinTapDecorator::new));

    private final int maxHeight;
    private final int minCount;
    private final int maxCount;

    public ResinTapDecorator(int maxHeight, int minCount, int maxCount) {
        this.maxHeight = maxHeight;
        this.minCount = minCount;
        this.maxCount = maxCount;
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return ModWorldgen.RESIN_TAP.get();
    }

    @Override
    public void place(Context context) {
        List<BlockPos> logs = new ArrayList<>();
        for (BlockPos pos : context.logs()) {
            if (context.level().isStateAtPosition(pos, state -> state.getBlock() instanceof RubberLogBlock
                    && state.getValue(RubberLogBlock.AXIS) == Direction.Axis.Y)) {
                logs.add(pos);
            }
        }
        if (logs.isEmpty()) {
            return;
        }
        int minY = logs.stream().mapToInt(BlockPos::getY).min().getAsInt();
        List<BlockPos> low = new ArrayList<>();
        for (BlockPos pos : logs) {
            if (pos.getY() < minY + maxHeight && !open(context, pos).isEmpty()) {
                low.add(pos);
            }
        }
        RandomSource random = context.random();
        int count = minCount + random.nextInt(Math.max(1, maxCount - minCount + 1));
        for (int n = 0; n < count && !low.isEmpty(); n++) {
            BlockPos pos = low.remove(random.nextInt(low.size()));
            List<Direction> open = open(context, pos);
            BlockState state = ModBlocks.RUBBER_LOG.get().defaultBlockState();
            context.setBlock(pos, state.setValue(RubberLogBlock.RESIN, ResinState.WET)
                    .setValue(RubberLogBlock.FACING, open.get(random.nextInt(open.size()))));
        }
    }

    private static List<Direction> open(Context context, BlockPos pos) {
        List<Direction> open = new ArrayList<>();
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            if (context.isAir(pos.relative(dir))) {
                open.add(dir);
            }
        }
        return open;
    }
}