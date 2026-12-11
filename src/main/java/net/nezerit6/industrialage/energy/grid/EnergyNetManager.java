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
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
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