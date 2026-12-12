package net.nezerit6.industrialage.rubber;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.nezerit6.industrialage.registry.ModWorldgen;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class RubberTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<RubberTrunkPlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance -> trunkPlacerParts(instance).apply(instance, RubberTrunkPlacer::new));

    public RubberTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
        super(baseHeight, heightRandA, heightRandB);
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModWorldgen.RUBBER_TRUNK.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> setter, RandomSource random,
                                                            int height, BlockPos start, TreeConfiguration config) {
        setDirtAt(level, setter, random, start.below(), config);
        for (int y = 0; y < height; y++) {
            placeLog(level, setter, random, start.above(y), config);
        }
        List<Direction> dirs = new ArrayList<>(Direction.Plane.HORIZONTAL.stream().toList());
        Util.shuffle(dirs, random);
        List<FoliagePlacer.FoliageAttachment> crowns = new ArrayList<>();
        crowns.add(new FoliagePlacer.FoliageAttachment(start.above(height - 1), 0, false));
        int limbs = 1 + random.nextInt(3);
        for (int i = 0; i < limbs; i++) {
            BlockPos tip = random.nextBoolean()
                    ? bentLimb(level, setter, random, start.above(height - 2 - random.nextInt(2)), dirs.get(i), config)
                    : leaningLimb(level, setter, random, start.above(height - 1 - random.nextInt(2)), dirs.get(i), config);
            crowns.add(new FoliagePlacer.FoliageAttachment(tip, 0, false));
        }
        return crowns;
    }

    private BlockPos bentLimb(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> setter, RandomSource random,
                              BlockPos from, Direction dir, TreeConfiguration config) {
        placeLog(level, setter, random, from.relative(dir), config, state -> state.trySetValue(RotatedPillarBlock.AXIS, dir.getAxis()));
        BlockPos pos = from.relative(dir, 2);
        int rise = 1 + random.nextInt(2);
        for (int y = 1; y <= rise; y++) {
            placeLog(level, setter, random, pos.above(y), config);
        }
        return pos.above(rise);
    }

    private BlockPos leaningLimb(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> setter, RandomSource random,
                                 BlockPos from, Direction dir, TreeConfiguration config) {
        BlockPos pos = from.relative(dir).above();
        placeLog(level, setter, random, pos, config);
        if (random.nextBoolean()) {
            placeLog(level, setter, random, pos.relative(dir), config, state -> state.trySetValue(RotatedPillarBlock.AXIS, dir.getAxis()));
        }
        placeLog(level, setter, random, pos.above(), config);
        return pos.above();
    }
}