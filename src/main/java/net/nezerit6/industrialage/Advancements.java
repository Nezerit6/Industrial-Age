package net.nezerit6.industrialage;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public final class Advancements {
    public static final String LET_THERE_BE_POWER = "let_there_be_power";
    public static final String WIRED_IN = "wired_in";
    public static final String DOUBLE_TROUBLE = "double_trouble";
    public static final String SMELT_THE_DIFFERENCE = "smelt_the_difference";
    public static final String ASSEMBLY_LINE = "assembly_line";
    public static final String LONG_DISTANCE_CALL = "long_distance_call";
    public static final String RUNNING_ON_EMPTY = "running_on_empty";
    public static final String STICKY_FINGERS = "sticky_fingers";

    private Advancements() {
    }

    public static void award(ServerPlayer player, String advancement) {
        AdvancementHolder holder = player.server.getAdvancements().get(IndustrialAge.id(advancement));
        if (holder != null) {
            player.getAdvancements().award(holder, "done");
        }
    }

    public interface Holder {
        Owner owner();
    }

    public static final class Owner {
        @Nullable
        private UUID id;

        public void set(@Nullable Entity placer) {
            if (placer instanceof ServerPlayer) {
                id = placer.getUUID();
            }
        }

        public void award(@Nullable Level level, String advancement) {
            if (id != null && level != null && level.getServer() != null
                    && level.getServer().getPlayerList().getPlayer(id) instanceof ServerPlayer player) {
                Advancements.award(player, advancement);
            }
        }

        public void save(CompoundTag tag) {
            if (id != null) {
                tag.putUUID("Owner", id);
            }
        }

        public void load(CompoundTag tag) {
            id = tag.hasUUID("Owner") ? tag.getUUID("Owner") : null;
        }
    }
}