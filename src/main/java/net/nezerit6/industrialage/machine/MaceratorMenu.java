package net.nezerit6.industrialage.machine;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.nezerit6.industrialage.registry.ModMenus;

public class MaceratorMenu extends ProcessingMenu {
    public MaceratorMenu(int id, Inventory inventory, RegistryFriendlyByteBuf buf) {
        this(id, inventory, (MaceratorBlockEntity) inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public MaceratorMenu(int id, Inventory inventory, MaceratorBlockEntity macerator) {
        super(ModMenus.MACERATOR.get(), id, inventory, macerator);
    }
}