package net.nezerit6.industrialage.energy.grid;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.nezerit6.industrialage.cable.CableBlockEntity;
import net.nezerit6.industrialage.energy.EnergyCapabilities;
import net.nezerit6.industrialage.energy.IEnergyHandler;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public final class EnergyNetManager {
    private static final Map<ServerLevel, EnergyNetManager> MANAGERS = new WeakHashMap<>();

    private final ServerLevel level;
    private final Set<BlockPos> dirty = new HashSet<>();
    private final Map<BlockPos, EnergyNetwork> byPos = new HashMap<>();
    private final Set<EnergyNetwork> networks = Collections.newSetFromMap(new IdentityHashMap<>());

    private EnergyNetManager(ServerLevel level) {
        this.level = level;
    }

    public static void register(IEventBus bus) {
        bus.addListener(LevelTickEvent.Post.class, event -> {
            if (event.getLevel() instanceof ServerLevel serverLevel) {
                get(serverLevel).tick();
            }
        });
        bus.addListener(ServerStoppedEvent.class, event -> MANAGERS.clear());
    }

    public static EnergyNetManager get(ServerLevel level) {
        return MANAGERS.computeIfAbsent(level, EnergyNetManager::new);
    }

    public static void markDirty(@Nullable Level level, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel) {
            get(serverLevel).dirty.add(pos.immutable());
        }
    }

    @Nullable
    public EnergyNetwork networkAt(BlockPos pos) {
        return byPos.get(pos);
    }

    private void tick() {
        if (!dirty.isEmpty()) {
            rebuild();
        }
        for (EnergyNetwork network : networks) {
            distribute(network);
        }
    }

    private void distribute(EnergyNetwork network) {
        boolean shuffle = (level.getGameTime() & 3) != 0;
        for (Map.Entry<BlockPos, List<EnergyNetwork.Route>> entry : network.routes.entrySet()) {
            IEnergyHandler source = network.machines.get(entry.getKey());
            List<EnergyNetwork.Route> routes = entry.getValue();
            long left = source.extract(Long.MAX_VALUE, true);
            int offset = shuffle && routes.size() > 1 ? level.random.nextInt(routes.size()) : 0;
            for (int i = 0; i < routes.size() && left > 0; i++) {
                EnergyNetwork.Route route = routes.get((offset + i) % routes.size());
                if (left <= route.loss()) {
                    continue;
                }
                long accepted = route.handler().receive(left - route.loss(), false);
                if (accepted > 0) {
                    source.extract(accepted + route.loss(), false);
                    left -= accepted + route.loss();
                }
            }
        }
    }

    private void findRoutes(EnergyNetwork network) {
        for (Map.Entry<BlockPos, IEnergyHandler> entry : network.machines.entrySet()) {
            BlockPos start = entry.getKey();
            IEnergyHandler source = entry.getValue();
            Map<BlockPos, Long> loss = new HashMap<>();
            Set<BlockPos> done = new HashSet<>();
            PriorityQueue<Map.Entry<BlockPos, Long>> queue = new PriorityQueue<>(Map.Entry.comparingByValue());
            List<EnergyNetwork.Route> routes = new ArrayList<>();
            for (Direction dir : Direction.values()) {
                if (source.canEmitTo(dir)) {
                    reach(network, start.relative(dir), dir, 0, source, loss, routes, queue);
                }
            }
            while (!queue.isEmpty()) {
                Map.Entry<BlockPos, Long> next = queue.poll();
                BlockPos pos = next.getKey();
                if (!done.add(pos)) {
                    continue;
                }
                long total = next.getValue() + network.cables.get(pos).milliLoss();
                for (Direction dir : Direction.values()) {
                    reach(network, pos.relative(dir), dir, total, source, loss, routes, queue);
                }
            }
            if (!routes.isEmpty()) {
                routes.sort(Comparator.comparingLong(EnergyNetwork.Route::loss));
                network.routes.put(start, routes);
            }
        }
    }

    private void reach(EnergyNetwork network, BlockPos pos, Direction dir, long milliLoss, IEnergyHandler source,
                       Map<BlockPos, Long> loss, List<EnergyNetwork.Route> routes, PriorityQueue<Map.Entry<BlockPos, Long>> queue) {
        Long known = loss.get(pos);
        if (known != null && known <= milliLoss) {
            return;
        }
        if (network.cables.containsKey(pos)) {
            loss.put(pos, milliLoss);
            queue.add(Map.entry(pos, milliLoss));
            return;
        }
        IEnergyHandler sink = network.machines.get(pos);
        if (sink != null && sink != source && sink.canReceiveFrom(dir.getOpposite())) {
            loss.put(pos, milliLoss);
            routes.removeIf(route -> route.sink().equals(pos));
            routes.add(new EnergyNetwork.Route(pos, sink, milliLoss / 1000));
        }
    }

    private void rebuild() {
        Set<BlockPos> seeds = new HashSet<>();
        for (BlockPos pos : dirty) {
            seeds.add(pos);
            dissolve(byPos.get(pos), seeds);
            for (Direction dir : Direction.values()) {
                BlockPos next = pos.relative(dir);
                seeds.add(next);
                dissolve(byPos.get(next), seeds);
            }
        }
        dirty.clear();
        for (BlockPos seed : seeds) {
            if (!byPos.containsKey(seed) && kindAt(seed) != Kind.NONE) {
                build(seed);
            }
        }
    }

    private void dissolve(@Nullable EnergyNetwork network, Set<BlockPos> seeds) {
        if (network == null || !networks.remove(network)) {
            return;
        }
        for (BlockPos pos : network.nodes) {
            byPos.remove(pos);
            seeds.add(pos);
        }
    }

    private void build(BlockPos start) {
        EnergyNetwork network = new EnergyNetwork();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        queue.add(start);
        network.nodes.add(start);
        while (!queue.isEmpty()) {
            BlockPos pos = queue.poll();
            IEnergyHandler machine = null;
            if (level.getBlockEntity(pos) instanceof CableBlockEntity cable) {
                network.cables.put(pos, cable.getCableType());
            } else {
                machine = handlerAt(pos);
                if (machine == null) {
                    continue;
                }
                network.machines.put(pos, machine);
            }
            byPos.put(pos, network);
            for (Direction dir : Direction.values()) {
                BlockPos next = pos.relative(dir);
                if (!network.nodes.contains(next) && !byPos.containsKey(next) && connected(machine, dir, next)) {
                    network.nodes.add(next);
                    queue.add(next);
                }
            }
        }
        network.nodes.retainAll(byPos.keySet());
        if (!network.nodes.isEmpty()) {
            findRoutes(network);
            networks.add(network);
        }
    }

    private boolean connected(@Nullable IEnergyHandler machine, Direction dir, BlockPos next) {
        Kind kind = kindAt(next);
        if (kind == Kind.NONE) {
            return false;
        }
        if (kind == Kind.CABLE) {
            return machine == null || machine.connectsTo(dir);
        }
        IEnergyHandler other = handlerAt(next);
        Direction back = dir.getOpposite();
        if (machine == null) {
            return other.connectsTo(back);
        }
        return machine.canEmitTo(dir) && other.canReceiveFrom(back) || other.canEmitTo(back) && machine.canReceiveFrom(dir);
    }

    private Kind kindAt(BlockPos pos) {
        if (!level.isLoaded(pos)) {
            return Kind.NONE;
        }
        BlockEntity be = level.getBlockEntity(pos);
        if (be == null || be.isRemoved()) {
            return Kind.NONE;
        }
        if (be instanceof CableBlockEntity) {
            return Kind.CABLE;
        }
        return handlerAt(pos) != null ? Kind.MACHINE : Kind.NONE;
    }

    @Nullable
    private IEnergyHandler handlerAt(BlockPos pos) {
        return level.getCapability(EnergyCapabilities.BLOCK, pos, null);
    }

    private enum Kind {
        NONE, CABLE, MACHINE
    }
}