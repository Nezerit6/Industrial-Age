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

public class RubberFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<RubberFoliagePlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance -> foliagePlacerParts(instance).apply(instance, RubberFoliagePlacer::new));

    public RubberFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ModWorldgen.RUBBER_FOLIAGE.get();
    }

    private static int lowestLeafyLog(int height) {
        return height < 4 ? 0 : height < 7 ? 2 : 3;
    }

    @Override
    protected void createFoliage(LevelSimulatedReader level, FoliageSetter setter, RandomSource random, TreeConfiguration config,
                                 int maxFreeTreeHeight, FoliageAttachment attachment, int foliageHeight, int foliageRadius, int offset) {
        int height = maxFreeTreeHeight;
        BlockPos top = attachment.pos();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int log = lowestLeafyLog(height); log < height; log++) {
            int wingChance = Math.max(1, 3 - (height - 1 - log));
            for (int dx = -foliageRadius; dx <= foliageRadius; dx++) {
                for (int dz = -foliageRadius; dz <= foliageRadius; dz++) {
                    boolean edgeX = Math.abs(dx) == foliageRadius;
                    boolean edgeZ = Math.abs(dz) == foliageRadius;
                    if (edgeX && edgeZ || (edgeX || edgeZ) && random.nextInt(wingChance) != 0) {
                        continue;
                    }
                    tryPlaceLeaf(level, setter, random, config, pos.setWithOffset(top, dx, log - height, dz));
                }
            }
        }
        int spike = height / 4 + 1 + random.nextInt(2);
        for (int y = 0; y < spike; y++) {
            tryPlaceLeaf(level, setter, random, config, top.above(y));
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int height, TreeConfiguration config) {
        return height - lowestLeafyLog(height);
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int range, boolean large) {
        return false;
    }
}