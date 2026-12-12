package net.nezerit6.industrialage.energy.grid;

import net.minecraft.core.BlockPos;
import net.nezerit6.industrialage.cable.CableType;
import net.nezerit6.industrialage.energy.IEnergyHandler;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class EnergyNetwork {
    final Set<BlockPos> nodes = new HashSet<>();
    final Map<BlockPos, CableType> cables = new HashMap<>();
    final Map<BlockPos, IEnergyHandler> machines = new HashMap<>();
    final Map<BlockPos, List<Route>> routes = new HashMap<>();

    public Set<BlockPos> nodes() {
        return Collections.unmodifiableSet(nodes);
    }

    public List<Route> routesFrom(BlockPos source) {
        return routes.getOrDefault(source, List.of());
    }

    public record Route(BlockPos sink, IEnergyHandler handler, long loss, List<BlockPos> path) {
    }
}