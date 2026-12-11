package net.nezerit6.industrialage.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.machine.SyncedMenu;

public record MenuSyncPayload(int containerId, long[] values) implements CustomPacketPayload {
    public static final Type<MenuSyncPayload> TYPE = new Type<>(IndustrialAge.id("menu_sync"));
    public static final StreamCodec<FriendlyByteBuf, MenuSyncPayload> STREAM_CODEC = StreamCodec.of(MenuSyncPayload::write, MenuSyncPayload::read);

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(TYPE, STREAM_CODEC, MenuSyncPayload::handle);
    }

    private static void write(FriendlyByteBuf buf, MenuSyncPayload payload) {
        buf.writeVarInt(payload.containerId);
        buf.writeVarInt(payload.values.length);
        for (long value : payload.values) {
            buf.writeVarLong(value);
        }
    }

    private static MenuSyncPayload read(FriendlyByteBuf buf) {
        int containerId = buf.readVarInt();
        long[] values = new long[Math.min(buf.readVarInt(), 64)];
        for (int i = 0; i < values.length; i++) {
            values[i] = buf.readVarLong();
        }
        return new MenuSyncPayload(containerId, values);
    }

    private static void handle(MenuSyncPayload payload, IPayloadContext context) {
        if (context.player().containerMenu instanceof SyncedMenu menu && menu.containerId == payload.containerId) {
            menu.setSyncData(payload.values);
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}