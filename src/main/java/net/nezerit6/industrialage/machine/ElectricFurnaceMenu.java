package net.nezerit6.industrialage.machine;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.nezerit6.industrialage.registry.ModMenus;

public class ElectricFurnaceMenu extends SyncedMenu {
    private final ElectricFurnaceBlockEntity furnace;

    public ElectricFurnaceMenu(int id, Inventory inventory, RegistryFriendlyByteBuf buf) {
        this(id, inventory, (ElectricFurnaceBlockEntity) inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public ElectricFurnaceMenu(int id, Inventory inventory, ElectricFurnaceBlockEntity furnace) {
        super(ModMenus.ELECTRIC_FURNACE.get(), id, inventory, furnace::getSyncData, 4);
        this.furnace = furnace;
        addSlot(new SlotItemHandler(furnace.getItems(), ElectricFurnaceBlockEntity.SLOT_INPUT, 56, 17));
        addSlot(new SlotItemHandler(furnace.getItems(), ElectricFurnaceBlockEntity.SLOT_BATTERY, 56, 53));
        addSlot(new SlotItemHandler(furnace.getItems(), ElectricFurnaceBlockEntity.SLOT_OUTPUT, 116, 35));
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
    public boolean clickMenuButton(Player player, int id) {
        if (id != 0) {
            return false;
        }
        furnace.collectExperience(player);
        return true;
    }

    @Override
    public boolean stillValid(Player player) {
        return !furnace.isRemoved() && stillValid(ContainerLevelAccess.create(furnace.getLevel(), furnace.getBlockPos()),
                player, furnace.getBlockState().getBlock());
    }
}