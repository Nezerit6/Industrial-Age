package net.nezerit6.industrialage.generator;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.nezerit6.industrialage.machine.SyncedMenu;
import net.nezerit6.industrialage.registry.ModMenus;

public class SolidFuelGeneratorMenu extends SyncedMenu {
    private final SolidFuelGeneratorBlockEntity generator;

    public SolidFuelGeneratorMenu(int id, Inventory inventory, RegistryFriendlyByteBuf buf) {
        this(id, inventory, (SolidFuelGeneratorBlockEntity) inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public SolidFuelGeneratorMenu(int id, Inventory inventory, SolidFuelGeneratorBlockEntity generator) {
        super(ModMenus.SOLID_FUEL_GENERATOR.get(), id, inventory, generator::getSyncData, 4);
        this.generator = generator;
        addSlot(new SlotItemHandler(generator.getItems(), SolidFuelGeneratorBlockEntity.SLOT_CHARGE, 80, 17));
        addSlot(new SlotItemHandler(generator.getItems(), SolidFuelGeneratorBlockEntity.SLOT_FUEL, 80, 53));
        addPlayerInventory(inventory);
    }

    public long energy() {
        return data(0);
    }

    public long capacity() {
        return data(1);
    }

    public long burnTime() {
        return data(2);
    }

    public long burnDuration() {
        return data(3);
    }

    @Override
    public boolean stillValid(Player player) {
        return !generator.isRemoved() && stillValid(ContainerLevelAccess.create(generator.getLevel(), generator.getBlockPos()),
                player, generator.getBlockState().getBlock());
    }
}