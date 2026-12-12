package net.nezerit6.industrialage.rubber;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.nezerit6.industrialage.registry.ModWorldgen;

public class RubberCrownFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<RubberCrownFoliagePlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance -> foliagePlacerParts(instance).apply(instance, RubberCrownFoliagePlacer::new));

    public RubberCrownFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ModWorldgen.RUBBER_CROWN_FOLIAGE.get();
    }

    @Override
    protected void createFoliage(LevelSimulatedReader level, FoliageSetter setter, RandomSource random, TreeConfiguration config,
                                 int maxFreeTreeHeight, FoliageAttachment attachment, int foliageHeight, int foliageRadius, int offset) {
        BlockPos tip = attachment.pos();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        layer(level, setter, random, config, pos, tip.below(3), foliageRadius, 2);
        for (int dy = -2; dy <= 0; dy++) {
            layer(level, setter, random, config, pos, tip.above(dy), foliageRadius + 1, 3);
        }
        layer(level, setter, random, config, pos, tip.above(), foliageRadius, 2);
        layer(level, setter, random, config, pos, tip.above(2), 1, 3);
    }

    private static void layer(LevelSimulatedReader level, FoliageSetter setter, RandomSource random, TreeConfiguration config,
                              BlockPos.MutableBlockPos pos, BlockPos center, int reach, int keepEdge) {
        int radius = Math.max(1, reach - 1);
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                int distance = Math.abs(dx) + Math.abs(dz);
                if (distance > reach || distance == reach && random.nextInt(keepEdge) == 0) {
                    continue;
                }
                tryPlaceLeaf(level, setter, random, config, pos.setWithOffset(center, dx, 0, dz));
            }
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int height, TreeConfiguration config) {
        return 6;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int range, boolean large) {
        return false;
    }
}