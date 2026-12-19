package net.nezerit6.industrialage.machine;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.items.SlotItemHandler;

public abstract class ProcessingMenu extends SyncedMenu {
    protected final ProcessingMachineBlockEntity machine;

    protected ProcessingMenu(MenuType<?> type, int id, Inventory inventory, ProcessingMachineBlockEntity machine) {
        this(type, id, inventory, machine, 4);
    }

    protected ProcessingMenu(MenuType<?> type, int id, Inventory inventory, ProcessingMachineBlockEntity machine, int dataSize) {
        super(type, id, inventory, machine::getSyncData, dataSize);
        this.machine = machine;
        addSlot(new SlotItemHandler(machine.getItems(), ProcessingMachineBlockEntity.SLOT_INPUT, 56, 17));
        addSlot(new SlotItemHandler(machine.getItems(), ProcessingMachineBlockEntity.SLOT_BATTERY, 56, 53));
        addSlot(new SlotItemHandler(machine.getItems(), ProcessingMachineBlockEntity.SLOT_OUTPUT, 116, 35));
        addPlayerInventory(inventory);
    }

    public long energy() {
        return data(0);
    }

    public long capacity() {
        return data(1);
    }

    public long progress() {
        return data(2);
    }

    public long duration() {
        return data(3);
    }

    @Override
    public boolean stillValid(Player player) {
        return !machine.isRemoved() && stillValid(ContainerLevelAccess.create(machine.getLevel(), machine.getBlockPos()),
                player, machine.getBlockState().getBlock());
    }
}