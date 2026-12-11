package net.nezerit6.industrialage.machine;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import net.nezerit6.industrialage.network.MenuSyncPayload;

import java.util.Arrays;
import java.util.function.Supplier;

public abstract class SyncedMenu extends AbstractContainerMenu {
    private final Player player;
    private final Supplier<long[]> source;
    private int machineSlots;
    private long[] data;

    protected SyncedMenu(MenuType<?> type, int id, Inventory inventory, Supplier<long[]> source, int dataSize) {
        super(type, id);
        this.player = inventory.player;
        this.source = source;
        this.data = new long[dataSize];
    }

    protected void addPlayerInventory(Inventory inventory) {
        machineSlots = slots.size();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(inventory, col, 8 + col * 18, 142));
        }
    }

    public long data(int index) {
        return index < data.length ? data[index] : 0;
    }

    public void setSyncData(long[] values) {
        data = values;
    }

    @Override
    public void broadcastChanges() {
        super.broadcastChanges();
        if (player instanceof ServerPlayer serverPlayer) {
            long[] current = source.get();
            if (!Arrays.equals(current, data)) {
                data = current;
                PacketDistributor.sendToPlayer(serverPlayer, new MenuSyncPayload(containerId, current));
            }
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        int inventoryStart = machineSlots;
        int hotbarStart = inventoryStart + 27;
        int end = inventoryStart + 36;
        if (index < machineSlots) {
            if (!moveItemStackTo(stack, inventoryStart, end, true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(stack, 0, machineSlots, false)) {
            boolean moved = index < hotbarStart
                    ? moveItemStackTo(stack, hotbarStart, end, false)
                    : moveItemStackTo(stack, inventoryStart, hotbarStart, false);
            if (!moved) {
                return ItemStack.EMPTY;
            }
        }
        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        if (stack.getCount() == original.getCount()) {
            return ItemStack.EMPTY;
        }
        slot.onTake(player, stack);
        return original;
    }
}