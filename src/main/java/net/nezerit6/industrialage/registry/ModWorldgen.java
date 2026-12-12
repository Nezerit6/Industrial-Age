package net.nezerit6.industrialage.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.rubber.ResinTapDecorator;
import net.nezerit6.industrialage.rubber.RubberCrownFoliagePlacer;
import net.nezerit6.industrialage.rubber.RubberTrunkPlacer;

import java.util.Optional;

public final class ModWorldgen {
    public static final DeferredRegister<TreeDecoratorType<?>> DECORATORS = DeferredRegister.create(Registries.TREE_DECORATOR_TYPE, IndustrialAge.MODID);
    public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACERS = DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, IndustrialAge.MODID);
    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACERS = DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, IndustrialAge.MODID);

    public static final DeferredHolder<TreeDecoratorType<?>, TreeDecoratorType<ResinTapDecorator>> RESIN_TAP =
            DECORATORS.register("resin_tap", () -> new TreeDecoratorType<>(ResinTapDecorator.CODEC));
    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<RubberCrownFoliagePlacer>> RUBBER_CROWN_FOLIAGE =
            FOLIAGE_PLACERS.register("rubber_crown_foliage_placer", () -> new FoliagePlacerType<>(RubberCrownFoliagePlacer.CODEC));
    public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<RubberTrunkPlacer>> RUBBER_TRUNK =
            TRUNK_PLACERS.register("rubber_trunk_placer", () -> new TrunkPlacerType<>(RubberTrunkPlacer.CODEC));

    public static final ResourceKey<ConfiguredFeature<?, ?>> RUBBER_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, IndustrialAge.id("rubber_tree"));
    public static final TreeGrower RUBBER_TREE_GROWER =
            new TreeGrower(IndustrialAge.MODID + ":rubber", Optional.empty(), Optional.of(RUBBER_TREE), Optional.empty());

    private ModWorldgen() {
    }
}