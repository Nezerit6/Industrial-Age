package net.nezerit6.industrialage.storage;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.nezerit6.industrialage.machine.SyncedMenu;
import net.nezerit6.industrialage.registry.ModMenus;

public class EnergyCellMenu extends SyncedMenu {
    private final EnergyCellBlockEntity cell;

    public EnergyCellMenu(int id, Inventory inventory, RegistryFriendlyByteBuf buf) {
        this(id, inventory, (EnergyCellBlockEntity) inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public EnergyCellMenu(int id, Inventory inventory, EnergyCellBlockEntity cell) {
        super(ModMenus.ENERGY_CELL.get(), id, inventory, cell::getSyncData, 2);
        this.cell = cell;
        addSlot(new SlotItemHandler(cell.getItems(), EnergyCellBlockEntity.SLOT_CHARGE, 56, 17));
        addSlot(new SlotItemHandler(cell.getItems(), EnergyCellBlockEntity.SLOT_DISCHARGE, 56, 53));
        addPlayerInventory(inventory);
    }

    public long energy() {
        return data(0);
    }

    public long capacity() {
        return data(1);
    }

    @Override
    public boolean stillValid(Player player) {
        return !cell.isRemoved() && stillValid(ContainerLevelAccess.create(cell.getLevel(), cell.getBlockPos()),
                player, cell.getBlockState().getBlock());
    }
}