package net.nezerit6.industrialage.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.nezerit6.industrialage.machine.MachineBlock;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class MachineSound extends AbstractTickableSoundInstance {
    private static final Map<BlockPos, MachineSound> PLAYING = new HashMap<>();
    private static final float FADE = 0.1f;
    private static final float FADE_OUT = 0.15f;
    private static final int STOP_DELAY = 5;
    private static final int AUDIBLE = 3;
    private static long rankedAt = Long.MIN_VALUE;

    private final BlockPos pos;
    private final Block block;
    @Nullable
    private final SoundEvent interrupt;
    private int idle;
    private boolean interrupted;
    private boolean stopping;
    private boolean audible = true;

    private MachineSound(BlockPos pos, Block block, SoundEvent loop, @Nullable SoundEvent interrupt) {
        super(loop, SoundSource.BLOCKS, SoundInstance.createUnseededRandom());
        this.pos = pos.immutable();
        this.block = block;
        this.interrupt = interrupt;
        looping = true;
        delay = 0;
        volume = 0.01f;
        pitch = 0.95f + random.nextFloat() * 0.1f;
        x = pos.getX() + 0.5;
        y = pos.getY() + 0.5;
        z = pos.getZ() + 0.5;
    }

    public static void tick(BlockPos pos, BlockState state, SoundEvent loop, @Nullable SoundEvent interrupt) {
        if (!state.getValue(MachineBlock.LIT)) {
            return;
        }
        MachineSound sound = PLAYING.get(pos);
        if (sound == null || sound.isStopped()) {
            sound = new MachineSound(pos, state.getBlock(), loop, interrupt);
            PLAYING.put(sound.pos, sound);
            Minecraft.getInstance().getSoundManager().play(sound);
        }
    }

    public static void interrupt(BlockPos pos) {
        MachineSound sound = PLAYING.get(pos);
        if (sound != null) {
            sound.interrupted = true;
        }
    }

    @Override
    public void tick() {
        ClientLevel level = Minecraft.getInstance().level;
        BlockState state = level == null ? null : level.getBlockState(pos);
        boolean present = state != null && state.is(block);
        rank(level);
        if (present && state.getValue(MachineBlock.LIT)) {
            idle = 0;
            interrupted = false;
            stopping = false;
            volume = audible ? Math.min(1, volume + FADE) : Math.max(0, volume - FADE);
            return;
        }
        idle++;
        if (present && idle < STOP_DELAY) {
            return;
        }
        if (!stopping) {
            stopping = true;
            if (present && audible && interrupted && interrupt != null) {
                Minecraft.getInstance().getSoundManager().play(new SimpleSoundInstance(interrupt, SoundSource.BLOCKS, 1, 1,
                        SoundInstance.createUnseededRandom(), pos));
            }
        }
        volume = Math.max(0, volume - FADE_OUT);
        if (volume <= 0) {
            PLAYING.remove(pos, this);
            stop();
        }
    }

    private static void rank(@Nullable ClientLevel level) {
        if (level == null || level.getGameTime() == rankedAt) {
            return;
        }
        rankedAt = level.getGameTime();
        PLAYING.values().removeIf(MachineSound::isStopped);
        Vec3 ear = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        Map<ResourceLocation, List<MachineSound>> kinds = new HashMap<>();
        for (MachineSound sound : PLAYING.values()) {
            kinds.computeIfAbsent(sound.getLocation(), location -> new ArrayList<>()).add(sound);
        }
        for (List<MachineSound> kind : kinds.values()) {
            kind.sort(Comparator.comparingDouble(sound -> sound.pos.distToCenterSqr(ear)));
            for (int i = 0; i < kind.size(); i++) {
                kind.get(i).audible = i < AUDIBLE;
            }
        }
    }

    @Override
    public boolean canStartSilent() {
        return true;
    }
}