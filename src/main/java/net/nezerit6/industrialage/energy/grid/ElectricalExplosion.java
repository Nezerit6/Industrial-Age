package net.nezerit6.industrialage.energy.grid;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.EventHooks;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class ElectricalExplosion {
    private static final float DROP_RATE = 0.75f;

    private final ServerLevel level;
    private final double x, y, z;
    private final float power;
    private final double maxDistance;
    private final Explosion explosion;
    private final DamageSource damageSource;
    private final RandomSource random;
    private final List<Hit> hits = new ArrayList<>();
    private final Map<BlockPos, Boolean> destroyed = new HashMap<>();

    private ElectricalExplosion(ServerLevel level, Vec3 center, float power) {
        this.level = level;
        this.x = center.x;
        this.y = center.y;
        this.z = center.z;
        this.power = power;
        this.maxDistance = power / 0.4;
        this.explosion = new Explosion(level, null, x, y, z, power, false, Explosion.BlockInteraction.DESTROY);
        this.damageSource = level.damageSources().explosion(explosion);
        this.random = level.random;
    }

    public static void explode(ServerLevel level, Vec3 center, float power) {
        if (power > 0) new ElectricalExplosion(level, center, power).run();
    }

    private void run() {
        if (EventHooks.onExplosionStart(level, explosion)) return;
        int range = Mth.ceil(maxDistance);
        BlockPos at = BlockPos.containing(x, y, z);
        AABB box = new AABB(Vec3.atLowerCornerOf(at.offset(-range, -range, -range)), Vec3.atLowerCornerOf(at.offset(range, range, range)));
        for (Entity entity : level.getEntities((Entity) null, box, e -> e instanceof LivingEntity && !e.ignoreExplosion(explosion))) {
            hits.add(new Hit(entity, (int) (Mth.square(entity.getX() - x) + Mth.square(entity.getY() - y) + Mth.square(entity.getZ() - z))));
        }
        hits.sort(Comparator.comparingInt(h -> h.distance));

        int steps = (int) Math.ceil(Math.PI / Math.atan(1.0 / maxDistance));
        for (int phiN = 0; phiN < 2 * steps; phiN++) {
            for (int thetaN = 0; thetaN < steps; thetaN++) {
                double phi = 2 * Math.PI / steps * phiN;
                double theta = Math.PI / steps * thetaN;
                shootRay(x, y, z, phi, theta, power, !hits.isEmpty() && phiN % 8 == 0 && thetaN % 8 == 0);
            }
        }

        for (Hit hit : hits) {
            if (hit.damage > 0) hit.entity.hurt(damageSource, (float) hit.damage);
            double motion = Mth.square(hit.motionX) + Mth.square(hit.motionY) + Mth.square(hit.motionZ);
            if (motion == 0) continue;
            double reduction = motion > 3600 ? Math.sqrt(3600 / motion) : 1;
            hit.entity.setDeltaMovement(hit.entity.getDeltaMovement().add(hit.motionX * reduction, hit.motionY * reduction, hit.motionZ * reduction));
            hit.entity.hurtMarked = true;
        }

        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, x, y, z, 1, 0, 0, 0, 0);
        breakBlocks();
    }

    private void shootRay(double x, double y, double z, double phi, double theta, double power, boolean hurtEntities) {
        double dx = Math.sin(theta) * Math.cos(phi);
        double dy = Math.cos(theta);
        double dz = Math.sin(theta) * Math.sin(phi);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int step = 0; ; step++) {
            int blockY = Mth.floor(y);
            if (level.isOutsideBuildHeight(blockY)) break;
            pos.set(Mth.floor(x), blockY, Mth.floor(z));
            BlockState state = level.getBlockState(pos);
            double absorption = absorption(state, pos);
            if (absorption < 0) break;
            if (absorption > 1000) {
                absorption = 0.5;
            } else {
                if (absorption > power) break;
                if (!state.isAir()) destroyed.merge(pos.immutable(), power > 8, Boolean::logicalOr);
            }
            if (hurtEntities && (step + 4) % 8 == 0 && power >= 0.25) hurtEntities(x, y, z, step, power);
            if (absorption > 10) {
                for (int i = 0; i < 5; i++) {
                    shootRay(x, y, z, random.nextDouble() * 2 * Math.PI, random.nextDouble() * Math.PI, absorption * 0.4, false);
                }
            }
            power -= absorption;
            x += dx;
            y += dy;
            z += dz;
        }
    }

    private double absorption(BlockState state, BlockPos pos) {
        if (state.isAir()) return 0.5;
        if (state.is(Blocks.WATER)) return 1.5;
        float resistance = state.getExplosionResistance(level, pos, explosion);
        if (resistance < 0) return resistance;
        return 0.5 + (resistance + 4) * 0.3;
    }
    private void hurtEntities(double x, double y, double z, int step, double power) {
        int index = 0;
        if (step != 4) {
            int distanceMin = Mth.square(step - 5);
            int start = 0, end = hits.size() - 1;
            do {
                index = (start + end) / 2;
                int distance = hits.get(index).distance;
                if (distance < distanceMin) start = index + 1;
                else if (distance > distanceMin) end = index - 1;
                else end = index;
            } while (start < end);
        }
        int distanceMax = Mth.square(step + 5);
        for (int i = index; i < hits.size(); i++) {
            Hit hit = hits.get(i);
            if (hit.distance >= distanceMax) break;
            Entity entity = hit.entity;
            if (Mth.square(entity.getX() - x) + Mth.square(entity.getY() - y) + Mth.square(entity.getZ() - z) > 25) continue;
            hit.damage += 4 * power;
            double dx = entity.getX() - this.x, dy = entity.getY() - this.y, dz = entity.getZ() - this.z;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance == 0) continue;
            hit.motionX += dx / distance * 0.0875 * power;
            hit.motionY += dy / distance * 0.0875 * power;
            hit.motionZ += dz / distance * 0.0875 * power;
        }
    }

    private void breakBlocks() {
        boolean doDrops = level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS);
        Map<Long, List<Drop>> columns = new HashMap<>();
        List<BlockPos> order = new ArrayList<>(destroyed.keySet());
        order.sort(Comparator.comparingInt(BlockPos::getY));
        for (BlockPos pos : order) {
            BlockState state = level.getBlockState(pos);
            if (state.isAir()) continue;
            if (doDrops && !destroyed.get(pos) && state.canDropFromExplosion(level, pos, explosion)) {
                for (ItemStack stack : Block.getDrops(state, level, pos, level.getBlockEntity(pos))) {
                    if (random.nextFloat() > DROP_RATE) continue;
                    List<Drop> column = columns.computeIfAbsent(BlockPos.asLong(Math.floorDiv(pos.getX(), 2), 0, Math.floorDiv(pos.getZ(), 2)), k -> new ArrayList<>());
                    Drop same = null;
                    for (Drop drop : column) {
                        if (ItemStack.isSameItemSameComponents(drop.stack, stack)) same = drop;
                    }
                    if (same == null) {
                        column.add(new Drop(stack.copy(), pos.getY()));
                    } else {
                        same.stack.grow(stack.getCount());
                        same.maxY = Math.max(same.maxY, pos.getY());
                    }
                }
            }
            state.onBlockExploded(level, pos, explosion);
        }
        for (Map.Entry<Long, List<Drop>> column : columns.entrySet()) {
            BlockPos key = BlockPos.of(column.getKey());
            for (Drop drop : column.getValue()) {
                int count = drop.stack.getCount();
                while (count > 0) {
                    int size = Math.min(count, drop.stack.getMaxStackSize());
                    ItemEntity item = new ItemEntity(level, (key.getX() + random.nextFloat()) * 2, drop.maxY + 0.5,
                            (key.getZ() + random.nextFloat()) * 2, drop.stack.copyWithCount(size));
                    item.setDefaultPickUpDelay();
                    level.addFreshEntity(item);
                    count -= size;
                }
            }
        }
    }

    private static final class Hit {
        final Entity entity;
        final int distance;
        double damage, motionX, motionY, motionZ;

        Hit(Entity entity, int distance) {
            this.entity = entity;
            this.distance = distance;
        }
    }

    private static final class Drop {
        final ItemStack stack;
        int maxY;

        Drop(ItemStack stack, int maxY) {
            this.stack = stack;
            this.maxY = maxY;
        }
    }
}